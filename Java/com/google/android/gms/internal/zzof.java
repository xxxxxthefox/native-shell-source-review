package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.SensorsApi;
import com.google.android.gms.fitness.request.DataSourcesRequest;
import com.google.android.gms.fitness.request.OnDataPointListener;
import com.google.android.gms.fitness.request.SensorRequest;
import com.google.android.gms.fitness.result.DataSourcesResult;

/* JADX INFO: loaded from: classes.dex */
public class zzof implements SensorsApi {

    private interface zza {
        void zzlN();
    }

    private static class zzb extends zznh.zza {
        private final com.google.android.gms.common.api.zza.zzb<DataSourcesResult> zzHa;

        private zzb(com.google.android.gms.common.api.zza.zzb<DataSourcesResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zznh
        public void zza(DataSourcesResult dataSourcesResult) {
            this.zzHa.zzd(dataSourcesResult);
        }
    }

    private static class zzc extends zznv.zza {
        private final com.google.android.gms.common.api.zza.zzb<Status> zzHa;
        private final zza zzaaB;

        private zzc(com.google.android.gms.common.api.zza.zzb<Status> zzbVar, zza zzaVar) {
            this.zzHa = zzbVar;
            this.zzaaB = zzaVar;
        }

        @Override // com.google.android.gms.internal.zznv
        public void zzi(Status status) {
            if (this.zzaaB != null && status.isSuccess()) {
                this.zzaaB.zzlN();
            }
            this.zzHa.zzd(status);
        }
    }

    private PendingResult<Status> zza(GoogleApiClient googleApiClient, final com.google.android.gms.fitness.data.zzk zzkVar, final PendingIntent pendingIntent, final zza zzaVar) {
        return googleApiClient.zzb(new zzne.zzc(googleApiClient) { // from class: com.google.android.gms.internal.zzof.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzne zzneVar) throws RemoteException {
                ((zzno) zzneVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzae(zzkVar, pendingIntent, new zzc(this, zzaVar), zzneVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzne.zzc, com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzb */
            public Status createFailedResult(Status status) {
                return status;
            }
        });
    }

    private PendingResult<Status> zza(GoogleApiClient googleApiClient, final SensorRequest sensorRequest, final com.google.android.gms.fitness.data.zzk zzkVar, final PendingIntent pendingIntent) {
        return googleApiClient.zza(new zzne.zzc(googleApiClient) { // from class: com.google.android.gms.internal.zzof.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzne zzneVar) throws RemoteException {
                ((zzno) zzneVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzac(sensorRequest, zzkVar, pendingIntent, new zzoh(this), zzneVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzne.zzc, com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzb */
            public Status createFailedResult(Status status) {
                return status;
            }
        });
    }

    @Override // com.google.android.gms.fitness.SensorsApi
    public PendingResult<Status> add(GoogleApiClient client, SensorRequest request, PendingIntent intent) {
        return zza(client, request, (com.google.android.gms.fitness.data.zzk) null, intent);
    }

    @Override // com.google.android.gms.fitness.SensorsApi
    public PendingResult<Status> add(GoogleApiClient client, SensorRequest request, OnDataPointListener listener) {
        return zza(client, request, com.google.android.gms.fitness.data.zzl.zza.zzlG().zza(listener), (PendingIntent) null);
    }

    @Override // com.google.android.gms.fitness.SensorsApi
    public PendingResult<DataSourcesResult> findDataSources(GoogleApiClient client, final DataSourcesRequest request) {
        return client.zza(new zzne.zza<DataSourcesResult>(client) { // from class: com.google.android.gms.internal.zzof.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzne zzneVar) throws RemoteException {
                ((zzno) zzneVar.zzjb()).zza(new DataSourcesRequest(request, new zzb(this), zzneVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
            public DataSourcesResult createFailedResult(Status status) {
                return DataSourcesResult.zzC(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.SensorsApi
    public PendingResult<Status> remove(GoogleApiClient client, PendingIntent pendingIntent) {
        return zza(client, (com.google.android.gms.fitness.data.zzk) null, pendingIntent, (zza) null);
    }

    @Override // com.google.android.gms.fitness.SensorsApi
    public PendingResult<Status> remove(GoogleApiClient client, final OnDataPointListener listener) {
        com.google.android.gms.fitness.data.zzl zzlVarZzb = com.google.android.gms.fitness.data.zzl.zza.zzlG().zzb(listener);
        return zzlVarZzb == null ? new zznx(Status.zzNo) : zza(client, zzlVarZzb, (PendingIntent) null, new zza() { // from class: com.google.android.gms.internal.zzof.3
            @Override // com.google.android.gms.internal.zzof.zza
            public void zzlN() {
                com.google.android.gms.fitness.data.zzl.zza.zzlG().zzc(listener);
            }
        });
    }
}
