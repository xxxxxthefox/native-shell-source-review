package com.google.android.gms.internal;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzcg extends zzci.zza {
    private final zzv zzrg;
    private final String zzrh;
    private final String zzri;

    public zzcg(zzv zzvVar, String str, String str2) {
        this.zzrg = zzvVar;
        this.zzrh = str;
        this.zzri = str2;
    }

    @Override // com.google.android.gms.internal.zzci
    public String getContent() {
        return this.zzri;
    }

    @Override // com.google.android.gms.internal.zzci
    public void recordClick() {
        this.zzrg.recordClick();
    }

    @Override // com.google.android.gms.internal.zzci
    public void recordImpression() {
        this.zzrg.recordImpression();
    }

    @Override // com.google.android.gms.internal.zzci
    public void zza(com.google.android.gms.dynamic.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        this.zzrg.zzb((View) com.google.android.gms.dynamic.zze.zzf(zzdVar));
    }

    @Override // com.google.android.gms.internal.zzci
    public String zzcv() {
        return this.zzrh;
    }
}
