package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdm extends zzdt.zza {
    private final Object zznh = new Object();
    private zzdo.zza zzsA;
    private zzdl zzsB;

    @Override // com.google.android.gms.internal.zzdt
    public void onAdClicked() {
        synchronized (this.zznh) {
            if (this.zzsB != null) {
                this.zzsB.zzah();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzdt
    public void onAdClosed() {
        synchronized (this.zznh) {
            if (this.zzsB != null) {
                this.zzsB.zzai();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzdt
    public void onAdFailedToLoad(int error) {
        synchronized (this.zznh) {
            if (this.zzsA != null) {
                this.zzsA.zzm(error == 3 ? 1 : 2);
                this.zzsA = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzdt
    public void onAdLeftApplication() {
        synchronized (this.zznh) {
            if (this.zzsB != null) {
                this.zzsB.zzaj();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzdt
    public void onAdLoaded() {
        synchronized (this.zznh) {
            if (this.zzsA != null) {
                this.zzsA.zzm(0);
                this.zzsA = null;
            } else {
                if (this.zzsB != null) {
                    this.zzsB.zzal();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzdt
    public void onAdOpened() {
        synchronized (this.zznh) {
            if (this.zzsB != null) {
                this.zzsB.zzak();
            }
        }
    }

    public void zza(zzdl zzdlVar) {
        synchronized (this.zznh) {
            this.zzsB = zzdlVar;
        }
    }

    public void zza(zzdo.zza zzaVar) {
        synchronized (this.zznh) {
            this.zzsA = zzaVar;
        }
    }
}
