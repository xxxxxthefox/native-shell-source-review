package com.google.android.gms.internal;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.HistoryApi;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.request.DataDeleteRequest;
import com.google.android.gms.fitness.request.DataReadRequest;
import com.google.android.gms.fitness.result.DataReadResult;

/* JADX INFO: loaded from: classes.dex */
public class zzoc implements HistoryApi {

    private static class zza extends zzng.zza {
        private final com.google.android.gms.common.api.zza.zzb<DataReadResult> zzHa;
        private int zzaam;
        private DataReadResult zzaan;

        private zza(com.google.android.gms.common.api.zza.zzb<DataReadResult> zzbVar) {
            this.zzaam = 0;
            this.zzaan = null;
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzng
        public void zza(DataReadResult dataReadResult) {
            synchronized (this) {
                Log.v("Fitness", "Received batch result");
                if (this.zzaan == null) {
                    this.zzaan = dataReadResult;
                } else {
                    this.zzaan.zzb(dataReadResult);
                }
                this.zzaam++;
                if (this.zzaam == this.zzaan.zzmn()) {
                    this.zzHa.zzd(this.zzaan);
                }
            }
        }
    }

    private PendingResult<Status> zza(GoogleApiClient googleApiClient, final DataSet dataSet, final boolean z) {
        com.google.android.gms.common.internal.zzx.zzb(dataSet, "Must set the data set");
        com.google.android.gms.common.internal.zzx.zza(!dataSet.getDataPoints().isEmpty(), "Cannot use an empty data set");
        com.google.android.gms.common.internal.zzx.zzb(dataSet.getDataSource().zzlz(), "Must set the app package name for the data source");
        return googleApiClient.zza(new zznb.zzc(googleApiClient) { // from class: com.google.android.gms.internal.zzoc.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznb zznbVar) throws RemoteException {
                ((zznl) zznbVar.zzjb()).zza(new com.google.android.gms.fitness.request.zze(dataSet, new zzoh(this), zznbVar.getContext().getPackageName(), z));
            }
        });
    }

    @Override // com.google.android.gms.fitness.HistoryApi
    public PendingResult<Status> deleteData(GoogleApiClient client, final DataDeleteRequest request) {
        return client.zza(new zznb.zzc(client) { // from class: com.google.android.gms.internal.zzoc.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznb zznbVar) throws RemoteException {
                ((zznl) zznbVar.zzjb()).zza(new DataDeleteRequest(request, new zzoh(this), zznbVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.HistoryApi
    public PendingResult<Status> insertData(GoogleApiClient client, DataSet dataSet) {
        return zza(client, dataSet, false);
    }

    @Override // com.google.android.gms.fitness.HistoryApi
    public PendingResult<DataReadResult> readData(GoogleApiClient client, final DataReadRequest request) {
        return client.zza(new zznb.zza<DataReadResult>(client) { // from class: com.google.android.gms.internal.zzoc.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznb zznbVar) throws RemoteException {
                ((zznl) zznbVar.zzjb()).zza(new DataReadRequest(request, new zza(this), zznbVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
            public DataReadResult createFailedResult(Status status) {
                return DataReadResult.zza(status, request);
            }
        });
    }
}
