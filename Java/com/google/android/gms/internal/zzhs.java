package com.google.android.gms.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzhs {
    private final Context mContext;
    private int mState;
    private final float zztH;
    private String zzzv;
    private float zzzw;
    private float zzzx;
    private float zzzy;

    public zzhs(Context context) {
        this.mState = 0;
        this.mContext = context;
        this.zztH = context.getResources().getDisplayMetrics().density;
    }

    public zzhs(Context context, String str) {
        this(context);
        this.zzzv = str;
    }

    private void showDialog() {
        final String strTrim;
        if (!(this.mContext instanceof Activity)) {
            zzhx.zzaa("Can not create dialog without Activity Context");
            return;
        }
        if (TextUtils.isEmpty(this.zzzv)) {
            strTrim = "No debug information";
        } else {
            Uri uriBuild = new Uri.Builder().encodedQuery(this.zzzv).build();
            StringBuilder sb = new StringBuilder();
            Map<String, String> mapZzd = zzab.zzaM().zzd(uriBuild);
            for (String str : mapZzd.keySet()) {
                sb.append(str).append(" = ").append(mapZzd.get(str)).append("\n\n");
            }
            strTrim = sb.toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                strTrim = "No debug information";
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setMessage(strTrim);
        builder.setTitle("Ad Information");
        builder.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzhs.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                zzhs.this.mContext.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", strTrim), "Share via"));
            }
        });
        builder.setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzhs.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        });
        builder.create().show();
    }

    public void zzV(String str) {
        this.zzzv = str;
    }

    void zza(int i, float f, float f2) {
        if (i == 0) {
            this.mState = 0;
            this.zzzw = f;
            this.zzzx = f2;
            this.zzzy = f2;
            return;
        }
        if (this.mState != -1) {
            if (i != 2) {
                if (i == 1 && this.mState == 4) {
                    showDialog();
                    return;
                }
                return;
            }
            if (f2 > this.zzzx) {
                this.zzzx = f2;
            } else if (f2 < this.zzzy) {
                this.zzzy = f2;
            }
            if (this.zzzx - this.zzzy > 30.0f * this.zztH) {
                this.mState = -1;
                return;
            }
            if (this.mState == 0 || this.mState == 2) {
                if (f - this.zzzw >= 50.0f * this.zztH) {
                    this.zzzw = f;
                    this.mState++;
                }
            } else if ((this.mState == 1 || this.mState == 3) && f - this.zzzw <= (-50.0f) * this.zztH) {
                this.zzzw = f;
                this.mState++;
            }
            if (this.mState == 1 || this.mState == 3) {
                if (f > this.zzzw) {
                    this.zzzw = f;
                }
            } else {
                if (this.mState != 2 || f >= this.zzzw) {
                    return;
                }
                this.zzzw = f;
            }
        }
    }

    public void zzc(MotionEvent motionEvent) {
        int historySize = motionEvent.getHistorySize();
        for (int i = 0; i < historySize; i++) {
            zza(motionEvent.getActionMasked(), motionEvent.getHistoricalX(0, i), motionEvent.getHistoricalY(0, i));
        }
        zza(motionEvent.getActionMasked(), motionEvent.getX(), motionEvent.getY());
    }
}
