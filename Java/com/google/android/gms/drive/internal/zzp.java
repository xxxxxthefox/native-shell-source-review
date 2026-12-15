package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.CreateFileActivityBuilder;
import com.google.android.gms.drive.Drive;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.MetadataBuffer;
import com.google.android.gms.drive.OpenFileActivityBuilder;
import com.google.android.gms.drive.query.Query;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzp implements DriveApi {

    static class zza implements DriveApi.DriveContentsResult {
        private final Status zzHb;
        private final DriveContents zzSa;

        public zza(Status status, DriveContents driveContents) {
            this.zzHb = status;
            this.zzSa = driveContents;
        }

        @Override // com.google.android.gms.drive.DriveApi.DriveContentsResult
        public DriveContents getDriveContents() {
            return this.zzSa;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    static abstract class zzb extends zzq<DriveApi.DriveContentsResult> {
        zzb(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
        public DriveApi.DriveContentsResult createFailedResult(Status status) {
            return new zza(status, null);
        }
    }

    static class zzc extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveApi.DriveIdResult> zzHa;

        public zzc(com.google.android.gms.common.api.zza.zzb<DriveApi.DriveIdResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnDriveIdResponse onDriveIdResponse) throws RemoteException {
            this.zzHa.zzd(new zzd(Status.zzNo, onDriveIdResponse.getDriveId()));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnMetadataResponse onMetadataResponse) throws RemoteException {
            this.zzHa.zzd(new zzd(Status.zzNo, new zzm(onMetadataResponse.zzkU()).getDriveId()));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzd(status, null));
        }
    }

    private static class zzd implements DriveApi.DriveIdResult {
        private final Status zzHb;
        private final DriveId zzRX;

        public zzd(Status status, DriveId driveId) {
            this.zzHb = status;
            this.zzRX = driveId;
        }

        @Override // com.google.android.gms.drive.DriveApi.DriveIdResult
        public DriveId getDriveId() {
            return this.zzRX;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    static abstract class zze extends zzq<DriveApi.DriveIdResult> {
        zze(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
        public DriveApi.DriveIdResult createFailedResult(Status status) {
            return new zzd(status, null);
        }
    }

    static class zzf implements DriveApi.MetadataBufferResult {
        private final Status zzHb;
        private final MetadataBuffer zzTA;
        private final boolean zzTB;

        public zzf(Status status, MetadataBuffer metadataBuffer, boolean z) {
            this.zzHb = status;
            this.zzTA = metadataBuffer;
            this.zzTB = z;
        }

        @Override // com.google.android.gms.drive.DriveApi.MetadataBufferResult
        public MetadataBuffer getMetadataBuffer() {
            return this.zzTA;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    static abstract class zzg extends zzq<DriveApi.MetadataBufferResult> {
        zzg(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
        public DriveApi.MetadataBufferResult createFailedResult(Status status) {
            return new zzf(status, null, false);
        }
    }

    private static class zzh extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveApi.DriveContentsResult> zzHa;

        public zzh(com.google.android.gms.common.api.zza.zzb<DriveApi.DriveContentsResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnContentsResponse onContentsResponse) throws RemoteException {
            this.zzHa.zzd(new zza(Status.zzNo, new zzs(onContentsResponse.zzkL())));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zza(status, null));
        }
    }

    private static class zzi extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveApi.MetadataBufferResult> zzHa;

        public zzi(com.google.android.gms.common.api.zza.zzb<DriveApi.MetadataBufferResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnListEntriesResponse onListEntriesResponse) throws RemoteException {
            this.zzHa.zzd(new zzf(Status.zzNo, new MetadataBuffer(onListEntriesResponse.zzkR()), onListEntriesResponse.zzkS()));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzf(status, null, false));
        }
    }

    static class zzj extends zzq.zza {
        zzj(GoogleApiClient googleApiClient, Status status) {
            super(googleApiClient);
            setResult(status);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
        public void zza(zzr zzrVar) {
        }
    }

    @Override // com.google.android.gms.drive.DriveApi
    public PendingResult<Status> cancelPendingActions(GoogleApiClient apiClient, List<String> trackingTags) {
        return ((zzr) apiClient.zza(Drive.zzGR)).cancelPendingActions(apiClient, trackingTags);
    }

    @Override // com.google.android.gms.drive.DriveApi
    public PendingResult<DriveApi.DriveIdResult> fetchDriveId(GoogleApiClient apiClient, final String resourceId) {
        return apiClient.zza(new zze(apiClient) { // from class: com.google.android.gms.drive.internal.zzp.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new GetMetadataRequest(DriveId.zzbu(resourceId), false), new zzc(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveApi
    public DriveFolder getAppFolder(GoogleApiClient apiClient) {
        if (!apiClient.isConnected()) {
            throw new IllegalStateException("Client must be connected");
        }
        DriveId driveIdZzkH = ((zzr) apiClient.zza(Drive.zzGR)).zzkH();
        if (driveIdZzkH != null) {
            return new zzv(driveIdZzkH);
        }
        return null;
    }

    @Override // com.google.android.gms.drive.DriveApi
    public DriveFile getFile(GoogleApiClient apiClient, DriveId driveId) {
        if (driveId == null) {
            throw new IllegalArgumentException("Id must be provided.");
        }
        if (apiClient.isConnected()) {
            return new zzt(driveId);
        }
        throw new IllegalStateException("Client must be connected");
    }

    @Override // com.google.android.gms.drive.DriveApi
    public DriveFolder getFolder(GoogleApiClient apiClient, DriveId driveId) {
        if (driveId == null) {
            throw new IllegalArgumentException("Id must be provided.");
        }
        if (apiClient.isConnected()) {
            return new zzv(driveId);
        }
        throw new IllegalStateException("Client must be connected");
    }

    @Override // com.google.android.gms.drive.DriveApi
    public DriveFolder getRootFolder(GoogleApiClient apiClient) {
        if (apiClient.isConnected()) {
            return new zzv(((zzr) apiClient.zza(Drive.zzGR)).zzkG());
        }
        throw new IllegalStateException("Client must be connected");
    }

    @Override // com.google.android.gms.drive.DriveApi
    public CreateFileActivityBuilder newCreateFileActivityBuilder() {
        return new CreateFileActivityBuilder();
    }

    @Override // com.google.android.gms.drive.DriveApi
    public PendingResult<DriveApi.DriveContentsResult> newDriveContents(GoogleApiClient apiClient) {
        return zza(apiClient, DriveFile.MODE_WRITE_ONLY);
    }

    @Override // com.google.android.gms.drive.DriveApi
    public OpenFileActivityBuilder newOpenFileActivityBuilder() {
        return new OpenFileActivityBuilder();
    }

    @Override // com.google.android.gms.drive.DriveApi
    public PendingResult<DriveApi.MetadataBufferResult> query(GoogleApiClient apiClient, final Query query) {
        if (query == null) {
            throw new IllegalArgumentException("Query must be provided.");
        }
        return apiClient.zza(new zzg(apiClient) { // from class: com.google.android.gms.drive.internal.zzp.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new QueryRequest(query), new zzi(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveApi
    public PendingResult<Status> requestSync(GoogleApiClient apiClient) {
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzp.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new zzbl(this));
            }
        });
    }

    public PendingResult<DriveApi.DriveContentsResult> zza(GoogleApiClient googleApiClient, final int i) {
        return googleApiClient.zza(new zzb(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzp.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new CreateContentsRequest(i), new zzh(this));
            }
        });
    }
}
