package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.drive.query.Filters;
import com.google.android.gms.drive.query.Query;
import com.google.android.gms.drive.query.SearchableField;

/* JADX INFO: loaded from: classes.dex */
public class zzv extends zzy implements DriveFolder {

    private static class zza extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveFolder.DriveFileResult> zzHa;

        public zza(com.google.android.gms.common.api.zza.zzb<DriveFolder.DriveFileResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnDriveIdResponse onDriveIdResponse) throws RemoteException {
            this.zzHa.zzd(new zzc(Status.zzNo, new zzt(onDriveIdResponse.getDriveId())));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzc(status, null));
        }
    }

    private static class zzb extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DriveFolder.DriveFolderResult> zzHa;

        public zzb(com.google.android.gms.common.api.zza.zzb<DriveFolder.DriveFolderResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnDriveIdResponse onDriveIdResponse) throws RemoteException {
            this.zzHa.zzd(new zze(Status.zzNo, new zzv(onDriveIdResponse.getDriveId())));
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zze(status, null));
        }
    }

    private static class zzc implements DriveFolder.DriveFileResult {
        private final Status zzHb;
        private final DriveFile zzUf;

        public zzc(Status status, DriveFile driveFile) {
            this.zzHb = status;
            this.zzUf = driveFile;
        }

        @Override // com.google.android.gms.drive.DriveFolder.DriveFileResult
        public DriveFile getDriveFile() {
            return this.zzUf;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    static abstract class zzd extends zzq<DriveFolder.DriveFileResult> {
        zzd(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
        public DriveFolder.DriveFileResult createFailedResult(Status status) {
            return new zzc(status, null);
        }
    }

    private static class zze implements DriveFolder.DriveFolderResult {
        private final Status zzHb;
        private final DriveFolder zzUg;

        public zze(Status status, DriveFolder driveFolder) {
            this.zzHb = status;
            this.zzUg = driveFolder;
        }

        @Override // com.google.android.gms.drive.DriveFolder.DriveFolderResult
        public DriveFolder getDriveFolder() {
            return this.zzUg;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    static abstract class zzf extends zzq<DriveFolder.DriveFolderResult> {
        zzf(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
        public DriveFolder.DriveFolderResult createFailedResult(Status status) {
            return new zze(status, null);
        }
    }

    public zzv(DriveId driveId) {
        super(driveId);
    }

    private PendingResult<DriveFolder.DriveFileResult> zza(GoogleApiClient googleApiClient, final MetadataChangeSet metadataChangeSet, final int i, final int i2, final ExecutionOptions executionOptions) {
        ExecutionOptions.zza(googleApiClient, executionOptions);
        return googleApiClient.zzb(new zzd(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzv.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                metadataChangeSet.zzkx().setContext(zzrVar.getContext());
                zzrVar.zzkF().zza(new CreateFileRequest(zzv.this.getDriveId(), metadataChangeSet.zzkx(), i, i2, executionOptions), new zza(this));
            }
        });
    }

    private PendingResult<DriveFolder.DriveFileResult> zza(GoogleApiClient googleApiClient, MetadataChangeSet metadataChangeSet, DriveContents driveContents, ExecutionOptions executionOptions) {
        int requestId;
        if (driveContents == null) {
            requestId = 1;
        } else {
            if (!(driveContents instanceof zzs)) {
                throw new IllegalArgumentException("Only DriveContents obtained from the Drive API are accepted.");
            }
            if (driveContents.getDriveId() != null) {
                throw new IllegalArgumentException("Only DriveContents obtained through DriveApi.newDriveContents are accepted for file creation.");
            }
            if (driveContents.zzks()) {
                throw new IllegalArgumentException("DriveContents are already closed.");
            }
            requestId = driveContents.zzkq().getRequestId();
            driveContents.zzkr();
        }
        if (metadataChangeSet == null) {
            throw new IllegalArgumentException("MetadataChangeSet must be provided.");
        }
        if (DriveFolder.MIME_TYPE.equals(metadataChangeSet.getMimeType())) {
            throw new IllegalArgumentException("May not create folders (mimetype: application/vnd.google-apps.folder) using this method. Use DriveFolder.createFolder() instead.");
        }
        return zza(googleApiClient, metadataChangeSet, requestId, 0, executionOptions);
    }

    private Query zza(Query query) {
        Query.Builder builderAddFilter = new Query.Builder().addFilter(Filters.in(SearchableField.PARENTS, getDriveId()));
        if (query != null) {
            if (query.getFilter() != null) {
                builderAddFilter.addFilter(query.getFilter());
            }
            builderAddFilter.setPageToken(query.getPageToken());
            builderAddFilter.setSortOrder(query.getSortOrder());
        }
        return builderAddFilter.build();
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public PendingResult<DriveFolder.DriveFileResult> createFile(GoogleApiClient apiClient, MetadataChangeSet changeSet, DriveContents driveContents) {
        return createFile(apiClient, changeSet, driveContents, null);
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public PendingResult<DriveFolder.DriveFileResult> createFile(GoogleApiClient apiClient, MetadataChangeSet changeSet, DriveContents driveContents, ExecutionOptions executionOptions) {
        if (executionOptions == null) {
            executionOptions = new ExecutionOptions.Builder().build();
        }
        if (executionOptions.zzkv() != 0) {
            throw new IllegalStateException("May not set a conflict strategy for calls to createFile.");
        }
        return zza(apiClient, changeSet, driveContents, executionOptions);
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public PendingResult<DriveFolder.DriveFolderResult> createFolder(GoogleApiClient apiClient, final MetadataChangeSet changeSet) {
        if (changeSet == null) {
            throw new IllegalArgumentException("MetadataChangeSet must be provided.");
        }
        if (changeSet.getMimeType() == null || changeSet.getMimeType().equals(DriveFolder.MIME_TYPE)) {
            return apiClient.zzb(new zzf(apiClient) { // from class: com.google.android.gms.drive.internal.zzv.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
                public void zza(zzr zzrVar) throws RemoteException {
                    changeSet.zzkx().setContext(zzrVar.getContext());
                    zzrVar.zzkF().zza(new CreateFolderRequest(zzv.this.getDriveId(), changeSet.zzkx()), new zzb(this));
                }
            });
        }
        throw new IllegalArgumentException("The mimetype must be of type application/vnd.google-apps.folder");
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public PendingResult<DriveApi.MetadataBufferResult> listChildren(GoogleApiClient apiClient) {
        return queryChildren(apiClient, null);
    }

    @Override // com.google.android.gms.drive.DriveFolder
    public PendingResult<DriveApi.MetadataBufferResult> queryChildren(GoogleApiClient apiClient, Query query) {
        return new zzp().query(apiClient, zza(query));
    }
}
