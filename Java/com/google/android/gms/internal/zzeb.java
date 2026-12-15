package com.google.android.gms.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdSize;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzeb extends zzeg {
    static final Set<String> zztg = new HashSet(Arrays.asList("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center"));
    private int zzli;
    private int zzlj;
    private final zzic zzmu;
    private final Object zznh;
    private zzba zzsF;
    private String zzth;
    private boolean zzti;
    private int zztj;
    private int zztk;
    private int zztl;
    private int zztm;
    private final Activity zztn;
    private ImageView zzto;
    private LinearLayout zztp;
    private zzeh zztq;
    private PopupWindow zztr;
    private RelativeLayout zzts;
    private ViewGroup zztt;

    public zzeb(zzic zzicVar, zzeh zzehVar) {
        super(zzicVar, "resize");
        this.zzth = "top-right";
        this.zzti = true;
        this.zztj = 0;
        this.zztk = 0;
        this.zzlj = -1;
        this.zztl = 0;
        this.zztm = 0;
        this.zzli = -1;
        this.zznh = new Object();
        this.zzmu = zzicVar;
        this.zztn = zzicVar.zzeD();
        this.zztq = zzehVar;
    }

    private int[] zzcO() {
        if (!zzcQ()) {
            return null;
        }
        if (this.zzti) {
            return new int[]{this.zztj + this.zztl, this.zztk + this.zztm};
        }
        int[] iArrZzh = zzab.zzaM().zzh(this.zztn);
        int[] iArrZzj = zzab.zzaM().zzj(this.zztn);
        int i = iArrZzh[0];
        int i2 = this.zztj + this.zztl;
        int i3 = this.zztk + this.zztm;
        if (i2 < 0) {
            i2 = 0;
        } else if (this.zzli + i2 > i) {
            i2 = i - this.zzli;
        }
        if (i3 < iArrZzj[0]) {
            i3 = iArrZzj[0];
        } else if (this.zzlj + i3 > iArrZzj[1]) {
            i3 = iArrZzj[1] - this.zzlj;
        }
        return new int[]{i2, i3};
    }

    private void zzf(Map<String, String> map) {
        if (!TextUtils.isEmpty(map.get("width"))) {
            this.zzli = zzab.zzaM().zzT(map.get("width"));
        }
        if (!TextUtils.isEmpty(map.get("height"))) {
            this.zzlj = zzab.zzaM().zzT(map.get("height"));
        }
        if (!TextUtils.isEmpty(map.get("offsetX"))) {
            this.zztl = zzab.zzaM().zzT(map.get("offsetX"));
        }
        if (!TextUtils.isEmpty(map.get("offsetY"))) {
            this.zztm = zzab.zzaM().zzT(map.get("offsetY"));
        }
        if (!TextUtils.isEmpty(map.get("allowOffscreen"))) {
            this.zzti = Boolean.parseBoolean(map.get("allowOffscreen"));
        }
        String str = map.get("customClosePosition");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zzth = str;
    }

    public void zzb(int i, int i2) {
        synchronized (this.zznh) {
            this.zztj = i;
            this.zztk = i2;
            if (this.zztr != null) {
                int[] iArrZzcO = zzcO();
                if (iArrZzcO != null) {
                    this.zztr.update(zzbe.zzbD().zzb(this.zztn, iArrZzcO[0]), zzbe.zzbD().zzb(this.zztn, iArrZzcO[1]), this.zztr.getWidth(), this.zztr.getHeight());
                    zzd(iArrZzcO[0], iArrZzcO[1]);
                } else {
                    zzm(true);
                }
            }
        }
    }

    void zzc(int i, int i2) {
        if (this.zztq != null) {
            this.zztq.zza(i, i2, this.zzli, this.zzlj);
        }
    }

    boolean zzcN() {
        return this.zzli > -1 && this.zzlj > -1;
    }

    public boolean zzcP() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zztr != null;
        }
        return z;
    }

    boolean zzcQ() {
        int i;
        int i2;
        int[] iArrZzh = zzab.zzaM().zzh(this.zztn);
        int[] iArrZzj = zzab.zzaM().zzj(this.zztn);
        int i3 = iArrZzh[0];
        int i4 = iArrZzh[1];
        if (this.zzli < 50 || this.zzli > i3) {
            zzhx.zzac("Width is too small or too large.");
            return false;
        }
        if (this.zzlj < 50 || this.zzlj > i4) {
            zzhx.zzac("Height is too small or too large.");
            return false;
        }
        if (this.zzlj == i4 && this.zzli == i3) {
            zzhx.zzac("Cannot resize to a full-screen ad.");
            return false;
        }
        if (this.zzti) {
            switch (this.zzth) {
                case "top-left":
                    i = this.zztl + this.zztj;
                    i2 = this.zztk + this.zztm;
                    break;
                case "top-center":
                    i = ((this.zztj + this.zztl) + (this.zzli / 2)) - 25;
                    i2 = this.zztk + this.zztm;
                    break;
                case "center":
                    i = ((this.zztj + this.zztl) + (this.zzli / 2)) - 25;
                    i2 = ((this.zztk + this.zztm) + (this.zzlj / 2)) - 25;
                    break;
                case "bottom-left":
                    i = this.zztl + this.zztj;
                    i2 = ((this.zztk + this.zztm) + this.zzlj) - 50;
                    break;
                case "bottom-center":
                    i = ((this.zztj + this.zztl) + (this.zzli / 2)) - 25;
                    i2 = ((this.zztk + this.zztm) + this.zzlj) - 50;
                    break;
                case "bottom-right":
                    i = ((this.zztj + this.zztl) + this.zzli) - 50;
                    i2 = ((this.zztk + this.zztm) + this.zzlj) - 50;
                    break;
                default:
                    i = ((this.zztj + this.zztl) + this.zzli) - 50;
                    i2 = this.zztk + this.zztm;
                    break;
            }
            if (i < 0 || i + 50 > i3 || i2 < iArrZzj[0] || i2 + 50 > iArrZzj[1]) {
                return false;
            }
        }
        return true;
    }

    void zzd(int i, int i2) {
        zzb(i, i2 - zzab.zzaM().zzj(this.zztn)[0], this.zzli, this.zzlj);
    }

    public void zze(int i, int i2) {
        this.zztj = i;
        this.zztk = i2;
    }

    public void zzg(Map<String, String> map) {
        synchronized (this.zznh) {
            if (this.zztn == null) {
                zzH("Not an activity context. Cannot resize.");
                return;
            }
            if (this.zzmu.zzad() == null) {
                zzH("Webview is not yet available, size is not set.");
                return;
            }
            if (this.zzmu.zzad().zzpb) {
                zzH("Is interstitial. Cannot resize an interstitial.");
                return;
            }
            if (this.zzmu.zzeK()) {
                zzH("Cannot resize an expanded banner.");
                return;
            }
            zzf(map);
            if (!zzcN()) {
                zzH("Invalid width and height options. Cannot resize.");
                return;
            }
            Window window = this.zztn.getWindow();
            if (window == null || window.getDecorView() == null) {
                zzH("Activity context is not ready, cannot get window or decor view.");
                return;
            }
            int[] iArrZzcO = zzcO();
            if (iArrZzcO == null) {
                zzH("Resize location out of screen or close button is not visible.");
                return;
            }
            int iZzb = zzbe.zzbD().zzb(this.zztn, this.zzli);
            int iZzb2 = zzbe.zzbD().zzb(this.zztn, this.zzlj);
            ViewParent parent = this.zzmu.getWebView().getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                zzH("Webview is detached, probably in the middle of a resize or expand.");
                return;
            }
            ((ViewGroup) parent).removeView(this.zzmu.getWebView());
            if (this.zztr == null) {
                this.zztt = (ViewGroup) parent;
                Bitmap bitmapZzh = zzab.zzaM().zzh(this.zzmu.getWebView());
                this.zzto = new ImageView(this.zztn);
                this.zzto.setImageBitmap(bitmapZzh);
                this.zzsF = this.zzmu.zzad();
                this.zztt.addView(this.zzto);
            } else {
                this.zztr.dismiss();
            }
            this.zzts = new RelativeLayout(this.zztn);
            this.zzts.setBackgroundColor(0);
            this.zzts.setLayoutParams(new ViewGroup.LayoutParams(iZzb, iZzb2));
            this.zztr = zzab.zzaM().zza((View) this.zzts, iZzb, iZzb2, false);
            this.zztr.setOutsideTouchable(true);
            this.zztr.setTouchable(true);
            this.zztr.setClippingEnabled(!this.zzti);
            this.zzts.addView(this.zzmu.getWebView(), -1, -1);
            this.zztp = new LinearLayout(this.zztn);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(zzbe.zzbD().zzb(this.zztn, 50), zzbe.zzbD().zzb(this.zztn, 50));
            switch (this.zzth) {
                case "top-left":
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case "top-center":
                    layoutParams.addRule(10);
                    layoutParams.addRule(14);
                    break;
                case "center":
                    layoutParams.addRule(13);
                    break;
                case "bottom-left":
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
                case "bottom-center":
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    break;
                case "bottom-right":
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
                default:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
            }
            this.zztp.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.internal.zzeb.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zzeb.this.zzm(true);
                }
            });
            this.zztp.setContentDescription("Close button");
            this.zzts.addView(this.zztp, layoutParams);
            try {
                this.zztr.showAtLocation(window.getDecorView(), 0, zzbe.zzbD().zzb(this.zztn, iArrZzcO[0]), zzbe.zzbD().zzb(this.zztn, iArrZzcO[1]));
                zzc(iArrZzcO[0], iArrZzcO[1]);
                this.zzmu.zza(new zzba(this.zztn, new AdSize(this.zzli, this.zzlj)));
                zzd(iArrZzcO[0], iArrZzcO[1]);
                zzJ("resized");
            } catch (RuntimeException e) {
                zzH("Cannot show popup window: " + e.getMessage());
                this.zzts.removeView(this.zzmu.getWebView());
                if (this.zztt != null) {
                    this.zztt.removeView(this.zzto);
                    this.zztt.addView(this.zzmu.getWebView());
                    this.zzmu.zza(this.zzsF);
                }
            }
        }
    }

    public void zzm(boolean z) {
        synchronized (this.zznh) {
            if (this.zztr != null) {
                this.zztr.dismiss();
                this.zzts.removeView(this.zzmu.getWebView());
                if (this.zztt != null) {
                    this.zztt.removeView(this.zzto);
                    this.zztt.addView(this.zzmu.getWebView());
                    this.zzmu.zza(this.zzsF);
                }
                if (z) {
                    zzJ("default");
                    if (this.zztq != null) {
                        this.zztq.zzam();
                    }
                }
                this.zztr = null;
                this.zzts = null;
                this.zztt = null;
                this.zztp = null;
            }
        }
    }
}
