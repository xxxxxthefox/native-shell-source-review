package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzcl extends zzco.zza implements zzcn.zza {
    private final Object zznh = new Object();
    private final String zzrk;
    private final Drawable zzrl;
    private final String zzrm;
    private final Drawable zzrn;
    private final String zzro;
    private final double zzrp;
    private final String zzrq;
    private final String zzrr;
    private zzcn zzrs;

    public zzcl(String str, Drawable drawable, String str2, Drawable drawable2, String str3, double d, String str4, String str5) {
        this.zzrk = str;
        this.zzrl = drawable;
        this.zzrm = str2;
        this.zzrn = drawable2;
        this.zzro = str3;
        this.zzrp = d;
        this.zzrq = str4;
        this.zzrr = str5;
    }

    @Override // com.google.android.gms.internal.zzco
    public String getBody() {
        return this.zzrm;
    }

    @Override // com.google.android.gms.internal.zzco
    public void recordImpression() {
        synchronized (this.zznh) {
            if (this.zzrs == null) {
                zzhx.zzZ("Attempt to record impression before app install ad initialized.");
            } else {
                this.zzrs.recordImpression();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzcn.zza
    public void zza(zzcn zzcnVar) {
        synchronized (this.zznh) {
            this.zzrs = zzcnVar;
        }
    }

    @Override // com.google.android.gms.internal.zzco
    public double zzcA() {
        return this.zzrp;
    }

    @Override // com.google.android.gms.internal.zzco
    public String zzcB() {
        return this.zzrq;
    }

    @Override // com.google.android.gms.internal.zzco
    public String zzcC() {
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.zzco
    public String zzcw() {
        return this.zzrk;
    }

    @Override // com.google.android.gms.internal.zzco
    public com.google.android.gms.dynamic.zzd zzcx() {
        return com.google.android.gms.dynamic.zze.zzn(this.zzrl);
    }

    @Override // com.google.android.gms.internal.zzco
    public com.google.android.gms.dynamic.zzd zzcy() {
        return com.google.android.gms.dynamic.zze.zzn(this.zzrn);
    }

    @Override // com.google.android.gms.internal.zzco
    public String zzcz() {
        return this.zzro;
    }

    @Override // com.google.android.gms.internal.zzco
    public void zzl(int i) {
        synchronized (this.zznh) {
            if (this.zzrs == null) {
                zzhx.zzZ("Attempt to perform click before app install ad initialized.");
            } else {
                this.zzrs.zzb("2", i);
            }
        }
    }
}
