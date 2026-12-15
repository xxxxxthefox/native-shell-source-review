package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class zzkq implements zzkp {

    private static class zza extends zzkn {
        private final com.google.android.gms.common.api.zza.zzb<Status> zzHa;

        public zza(com.google.android.gms.common.api.zza.zzb<Status> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzkn, com.google.android.gms.internal.zzkt
        public void zzaQ(int i) throws RemoteException {
            this.zzHa.zzd(new Status(i));
        }
    }

    @Override // com.google.android.gms.internal.zzkp
    public PendingResult<Status> zzc(GoogleApiClient googleApiClient) {
        return googleApiClient.zzb(new zzkr.zza(googleApiClient) { // from class: com.google.android.gms.internal.zzkq.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzks zzksVar) throws RemoteException {
                zzksVar.zzjb().zza(new zza(this));
            }
        });
    }
}
