package com.google.android.gms.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.native.iab.IabHelper;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzff extends zzfp.zza implements ServiceConnection {
    private final Activity zzoi;
    private zzfc zzuY;
    zzfi zzuZ;
    private zzfl zzvb;
    private Context zzvh;
    private zzfn zzvi;
    private zzfg zzvj;
    private zzfk zzvk;
    private String zzvl = null;

    public zzff(Activity activity) {
        this.zzoi = activity;
        this.zzuZ = zzfi.zzm(this.zzoi.getApplicationContext());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[Catch: RemoteException -> 0x003f, all -> 0x004d, Merged into TryCatch #1 {all -> 0x004d, RemoteException -> 0x003f, blocks: (B:5:0x0006, B:7:0x0011, B:9:0x0016, B:12:0x0021, B:15:0x0037, B:18:0x0040), top: B:23:0x0006 }, TRY_ENTER, TRY_LEAVE] */
    @Override // com.google.android.gms.internal.zzfp
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1001) {
            boolean z = false;
            try {
                int iZzd = zzab.zzaU().zzd(data);
                if (resultCode == -1) {
                    zzab.zzaU();
                    if (iZzd != 0) {
                        this.zzuZ.zza(this.zzvj);
                    } else if (this.zzvb.zza(this.zzvl, resultCode, data)) {
                        z = true;
                    }
                } else {
                    this.zzuZ.zza(this.zzvj);
                }
                this.zzvi.recordPlayBillingResolution(iZzd);
                this.zzoi.finish();
                zza(this.zzvi.getProductId(), z, resultCode, data);
            } catch (RemoteException e) {
                zzhx.zzac("Fail to process purchase result.");
                this.zzoi.finish();
            } finally {
                this.zzvl = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfp
    public void onCreate() {
        zzfb zzfbVarZzc = zzfb.zzc(this.zzoi.getIntent());
        this.zzvk = zzfbVarZzc.zzuU;
        this.zzvb = zzfbVarZzc.zzmg;
        this.zzvi = zzfbVarZzc.zzuS;
        this.zzuY = new zzfc(this.zzoi.getApplicationContext());
        this.zzvh = zzfbVarZzc.zzuT;
        if (this.zzoi.getResources().getConfiguration().orientation == 2) {
            this.zzoi.setRequestedOrientation(zzab.zzaO().zzex());
        } else {
            this.zzoi.setRequestedOrientation(zzab.zzaO().zzey());
        }
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage(GooglePlayServicesUtil.GOOGLE_PLAY_STORE_PACKAGE);
        this.zzoi.bindService(intent, this, 1);
    }

    @Override // com.google.android.gms.internal.zzfp
    public void onDestroy() {
        this.zzoi.unbindService(this);
        this.zzuY.destroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.zzuY.zzx(service);
        try {
            this.zzvl = this.zzvb.zzdB();
            Bundle bundleZzb = this.zzuY.zzb(this.zzoi.getPackageName(), this.zzvi.getProductId(), this.zzvl);
            PendingIntent pendingIntent = (PendingIntent) bundleZzb.getParcelable(IabHelper.RESPONSE_BUY_INTENT);
            if (pendingIntent == null) {
                int iZzf = zzab.zzaU().zzf(bundleZzb);
                this.zzvi.recordPlayBillingResolution(iZzf);
                zza(this.zzvi.getProductId(), false, iZzf, null);
                this.zzoi.finish();
            } else {
                this.zzvj = new zzfg(this.zzvi.getProductId(), this.zzvl);
                this.zzuZ.zzb(this.zzvj);
                Integer num = 0;
                Integer num2 = 0;
                Integer num3 = 0;
                this.zzoi.startIntentSenderForResult(pendingIntent.getIntentSender(), 1001, new Intent(), num.intValue(), num2.intValue(), num3.intValue());
            }
        } catch (IntentSender.SendIntentException | RemoteException e) {
            zzhx.zzd("Error when connecting in-app billing service", e);
            this.zzoi.finish();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        zzhx.zzaa("In-app billing service disconnected.");
        this.zzuY.destroy();
    }

    protected void zza(String str, boolean z, int i, Intent intent) {
        if (this.zzvk != null) {
            this.zzvk.zza(str, z, i, intent, this.zzvj);
        }
    }
}
