package com.google.android.gms.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class zzoh extends zznv.zza {
    private final com.google.android.gms.common.api.zza.zzb<Status> zzHa;

    public zzoh(com.google.android.gms.common.api.zza.zzb<Status> zzbVar) {
        this.zzHa = zzbVar;
    }

    @Override // com.google.android.gms.internal.zznv
    public void zzi(Status status) {
        this.zzHa.zzd(status);
    }
}
