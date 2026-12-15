package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class zzbl extends zzc {
    private final com.google.android.gms.common.api.zza.zzb<Status> zzHa;

    public zzbl(com.google.android.gms.common.api.zza.zzb<Status> zzbVar) {
        this.zzHa = zzbVar;
    }

    @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
    public void onSuccess() throws RemoteException {
        this.zzHa.zzd(Status.zzNo);
    }

    @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
    public void zzm(Status status) throws RemoteException {
        this.zzHa.zzd(status);
    }
}
