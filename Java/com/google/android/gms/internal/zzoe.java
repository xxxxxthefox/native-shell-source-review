package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.RecordingApi;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Subscription;
import com.google.android.gms.fitness.result.ListSubscriptionsResult;

/* JADX INFO: loaded from: classes.dex */
public class zzoe implements RecordingApi {

    private static class zza extends zznq.zza {
        private final com.google.android.gms.common.api.zza.zzb<ListSubscriptionsResult> zzHa;

        private zza(com.google.android.gms.common.api.zza.zzb<ListSubscriptionsResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zznq
        public void zza(ListSubscriptionsResult listSubscriptionsResult) {
            this.zzHa.zzd(listSubscriptionsResult);
        }
    }

    private PendingResult<Status> zza(GoogleApiClient googleApiClient, final Subscription subscription) {
        return googleApiClient.zza(new zznd.zzc(googleApiClient) { // from class: com.google.android.gms.internal.zzoe.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznd zzndVar) throws RemoteException {
                ((zznn) zzndVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzat(subscription, false, new zzoh(this), zzndVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<ListSubscriptionsResult> listSubscriptions(GoogleApiClient client) {
        return client.zza(new zznd.zza<ListSubscriptionsResult>(client) { // from class: com.google.android.gms.internal.zzoe.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznd zzndVar) throws RemoteException {
                ((zznn) zzndVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzw(null, new zza(this), zzndVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
            public ListSubscriptionsResult createFailedResult(Status status) {
                return ListSubscriptionsResult.zzE(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<ListSubscriptionsResult> listSubscriptions(GoogleApiClient client, final DataType dataType) {
        return client.zza(new zznd.zza<ListSubscriptionsResult>(client) { // from class: com.google.android.gms.internal.zzoe.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznd zzndVar) throws RemoteException {
                ((zznn) zzndVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzw(dataType, new zza(this), zzndVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
            public ListSubscriptionsResult createFailedResult(Status status) {
                return ListSubscriptionsResult.zzE(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<Status> subscribe(GoogleApiClient client, DataSource dataSource) {
        return zza(client, new Subscription.zza().zzb(dataSource).zzlK());
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<Status> subscribe(GoogleApiClient client, DataType dataType) {
        return zza(client, new Subscription.zza().zzb(dataType).zzlK());
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<Status> unsubscribe(GoogleApiClient client, final DataSource dataSource) {
        return client.zzb(new zznd.zzc(client) { // from class: com.google.android.gms.internal.zzoe.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznd zzndVar) throws RemoteException {
                ((zznn) zzndVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzax(null, dataSource, new zzoh(this), zzndVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<Status> unsubscribe(GoogleApiClient client, final DataType dataType) {
        return client.zzb(new zznd.zzc(client) { // from class: com.google.android.gms.internal.zzoe.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznd zzndVar) throws RemoteException {
                ((zznn) zzndVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzax(dataType, null, new zzoh(this), zzndVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.RecordingApi
    public PendingResult<Status> unsubscribe(GoogleApiClient client, Subscription subscription) {
        return subscription.getDataType() == null ? unsubscribe(client, subscription.getDataSource()) : unsubscribe(client, subscription.getDataType());
    }
}
