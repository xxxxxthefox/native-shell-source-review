package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.ConfigApi;
import com.google.android.gms.fitness.request.DataTypeCreateRequest;
import com.google.android.gms.fitness.result.DataTypeResult;

/* JADX INFO: loaded from: classes.dex */
public class zzob implements ConfigApi {

    private static class zza extends zzni.zza {
        private final com.google.android.gms.common.api.zza.zzb<DataTypeResult> zzHa;

        private zza(com.google.android.gms.common.api.zza.zzb<DataTypeResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzni
        public void zza(DataTypeResult dataTypeResult) {
            this.zzHa.zzd(dataTypeResult);
        }
    }

    @Override // com.google.android.gms.fitness.ConfigApi
    public PendingResult<DataTypeResult> createCustomDataType(GoogleApiClient client, final DataTypeCreateRequest request) {
        return client.zzb(new zzna.zza<DataTypeResult>(client) { // from class: com.google.android.gms.internal.zzob.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzna zznaVar) throws RemoteException {
                ((zznk) zznaVar.zzjb()).zza(new DataTypeCreateRequest(request, new zza(this), zznaVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
            public DataTypeResult createFailedResult(Status status) {
                return DataTypeResult.zzD(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.ConfigApi
    public PendingResult<Status> disableFit(GoogleApiClient client) {
        return client.zzb(new zzna.zzc(client) { // from class: com.google.android.gms.internal.zzob.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzna zznaVar) throws RemoteException {
                ((zznk) zznaVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzp(new zzoh(this), zznaVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.ConfigApi
    public PendingResult<DataTypeResult> readDataType(GoogleApiClient client, final String dataTypeName) {
        return client.zza(new zzna.zza<DataTypeResult>(client) { // from class: com.google.android.gms.internal.zzob.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzna zznaVar) throws RemoteException {
                ((zznk) zznaVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzl(dataTypeName, new zza(this), zznaVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
            public DataTypeResult createFailedResult(Status status) {
                return DataTypeResult.zzD(status);
            }
        });
    }
}
