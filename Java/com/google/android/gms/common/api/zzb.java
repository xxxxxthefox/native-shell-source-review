package com.google.android.gms.common.api;

import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzb<L> implements zze.zzb<L> {
    private final DataHolder zzMd;

    protected zzb(DataHolder dataHolder) {
        this.zzMd = dataHolder;
    }

    protected abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.common.api.zze.zzb
    public final void zze(L l) {
        zza(l, this.zzMd);
    }

    @Override // com.google.android.gms.common.api.zze.zzb
    public void zzhX() {
        if (this.zzMd != null) {
            this.zzMd.close();
        }
    }
}
