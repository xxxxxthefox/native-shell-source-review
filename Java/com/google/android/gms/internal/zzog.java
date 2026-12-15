package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.SessionsApi;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.fitness.request.SessionInsertRequest;
import com.google.android.gms.fitness.request.SessionReadRequest;
import com.google.android.gms.fitness.result.SessionReadResult;
import com.google.android.gms.fitness.result.SessionStopResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class zzog implements SessionsApi {

    private static class zza extends zznt.zza {
        private final com.google.android.gms.common.api.zza.zzb<SessionReadResult> zzHa;

        private zza(com.google.android.gms.common.api.zza.zzb<SessionReadResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zznt
        public void zza(SessionReadResult sessionReadResult) throws RemoteException {
            this.zzHa.zzd(sessionReadResult);
        }
    }

    private static class zzb extends zznu.zza {
        private final com.google.android.gms.common.api.zza.zzb<SessionStopResult> zzHa;

        private zzb(com.google.android.gms.common.api.zza.zzb<SessionStopResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zznu
        public void zza(SessionStopResult sessionStopResult) {
            this.zzHa.zzd(sessionStopResult);
        }
    }

    private PendingResult<SessionStopResult> zza(GoogleApiClient googleApiClient, final String str, final String str2) {
        return googleApiClient.zzb(new zznf.zza<SessionStopResult>(googleApiClient) { // from class: com.google.android.gms.internal.zzog.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzam(str, str2, new zzb(this), zznfVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
            public SessionStopResult createFailedResult(Status status) {
                return SessionStopResult.zzG(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<Status> insertSession(GoogleApiClient client, final SessionInsertRequest request) {
        return client.zza(new zznf.zzc(client) { // from class: com.google.android.gms.internal.zzog.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new SessionInsertRequest(request, new zzoh(this), zznfVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<SessionReadResult> readSession(GoogleApiClient client, final SessionReadRequest request) {
        return client.zza(new zznf.zza<SessionReadResult>(client) { // from class: com.google.android.gms.internal.zzog.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzA, reason: merged with bridge method [inline-methods] */
            public SessionReadResult createFailedResult(Status status) {
                return SessionReadResult.zzF(status);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new SessionReadRequest(request, new zza(this), zznfVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<Status> registerForSessions(GoogleApiClient client, final PendingIntent intent) {
        return client.zzb(new zznf.zzc(client) { // from class: com.google.android.gms.internal.zzog.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzai(intent, new zzoh(this), zznfVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<Status> startSession(GoogleApiClient client, final Session session) {
        com.google.android.gms.common.internal.zzx.zzb(session, "Session cannot be null");
        com.google.android.gms.common.internal.zzx.zzb(session.getEndTime(TimeUnit.MILLISECONDS) == 0, "Cannot start a session which has already ended");
        return client.zzb(new zznf.zzc(client) { // from class: com.google.android.gms.internal.zzog.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzak(session, new zzoh(this), zznfVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<SessionStopResult> stopSession(GoogleApiClient client, String identifier) {
        return zza(client, null, identifier);
    }

    @Override // com.google.android.gms.fitness.SessionsApi
    public PendingResult<Status> unregisterForSessions(GoogleApiClient client, final PendingIntent intent) {
        return client.zzb(new zznf.zzc(client) { // from class: com.google.android.gms.internal.zzog.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zznf zznfVar) throws RemoteException {
                ((zznp) zznfVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzao(intent, new zzoh(this), zznfVar.getContext().getPackageName()));
            }
        });
    }
}
