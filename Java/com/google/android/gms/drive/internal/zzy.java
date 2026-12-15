package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.Drive;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.DriveResource;
import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.MetadataBuffer;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.drive.events.ChangeListener;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzy implements DriveResource {
    protected final DriveId zzRX;

    private static class zza extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveApi.MetadataBufferResult> zzHa;

        public zza(com.google.android.gms.common.api.zza.zzb<DriveApi.MetadataBufferResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnListParentsResponse onListParentsResponse) throws RemoteException {
            this.zzHa.zzd(new zzp.zzf(Status.zzNo, new MetadataBuffer(onListParentsResponse.zzkT()), false));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzp.zzf(status, null, false));
        }
    }

    private static class zzb extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveResource.MetadataResult> zzHa;

        public zzb(com.google.android.gms.common.api.zza.zzb<DriveResource.MetadataResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnMetadataResponse onMetadataResponse) throws RemoteException {
            this.zzHa.zzd(new zzc(Status.zzNo, new zzm(onMetadataResponse.zzkU())));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzc(status, null));
        }
    }

    private static class zzc implements DriveResource.MetadataResult {
        private final Status zzHb;
        private final Metadata zzUo;

        public zzc(Status status, Metadata metadata) {
            this.zzHb = status;
            this.zzUo = metadata;
        }

        @Override // com.google.android.gms.drive.DriveResource.MetadataResult
        public Metadata getMetadata() {
            return this.zzUo;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private abstract class zzd extends zzq<DriveResource.MetadataResult> {
        private zzd(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
        public DriveResource.MetadataResult createFailedResult(Status status) {
            return new zzc(status, null);
        }
    }

    protected zzy(DriveId driveId) {
        this.zzRX = driveId;
    }

    private PendingResult<DriveResource.MetadataResult> zza(GoogleApiClient googleApiClient, final boolean z) {
        return googleApiClient.zza(new zzd(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzy.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new GetMetadataRequest(zzy.this.zzRX, z), new zzb(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> addChangeListener(GoogleApiClient apiClient, ChangeListener listener) {
        return ((zzr) apiClient.zza(Drive.zzGR)).zza(apiClient, this.zzRX, 1, listener);
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> addChangeSubscription(GoogleApiClient apiClient) {
        return ((zzr) apiClient.zza(Drive.zzGR)).zza(apiClient, this.zzRX, 1);
    }

    @Override // com.google.android.gms.drive.DriveResource
    public DriveId getDriveId() {
        return this.zzRX;
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<DriveResource.MetadataResult> getMetadata(GoogleApiClient apiClient) {
        return zza(apiClient, false);
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<DriveApi.MetadataBufferResult> listParents(GoogleApiClient apiClient) {
        return apiClient.zza(new zzp.zzg(apiClient) { // from class: com.google.android.gms.drive.internal.zzy.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new ListParentsRequest(zzy.this.zzRX), new zza(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> removeChangeListener(GoogleApiClient apiClient, ChangeListener listener) {
        return ((zzr) apiClient.zza(Drive.zzGR)).zzb(apiClient, this.zzRX, 1, listener);
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> removeChangeSubscription(GoogleApiClient apiClient) {
        return ((zzr) apiClient.zza(Drive.zzGR)).zzb(apiClient, this.zzRX, 1);
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> setParents(GoogleApiClient apiClient, Set<DriveId> parentIds) {
        if (parentIds == null) {
            throw new IllegalArgumentException("ParentIds must be provided.");
        }
        if (parentIds.isEmpty()) {
            throw new IllegalArgumentException("ParentIds must contain at least one parent.");
        }
        final ArrayList arrayList = new ArrayList(parentIds);
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzy.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new SetResourceParentsRequest(zzy.this.zzRX, arrayList), new zzbl(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> trash(GoogleApiClient apiClient) {
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzy.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new TrashResourceRequest(zzy.this.zzRX), new zzbl(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<Status> untrash(GoogleApiClient apiClient) {
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzy.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new UntrashResourceRequest(zzy.this.zzRX), new zzbl(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveResource
    public PendingResult<DriveResource.MetadataResult> updateMetadata(GoogleApiClient apiClient, final MetadataChangeSet changeSet) {
        if (changeSet == null) {
            throw new IllegalArgumentException("ChangeSet must be provided.");
        }
        return apiClient.zzb(new zzd(apiClient) { // from class: com.google.android.gms.drive.internal.zzy.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                changeSet.zzkx().setContext(zzrVar.getContext());
                zzrVar.zzkF().zza(new UpdateMetadataRequest(zzy.this.zzRX, changeSet.zzkx()), new zzb(this));
            }
        });
    }
}
