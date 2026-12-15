package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes.dex */
public class zzt extends zzy implements DriveFile {

    private static class zza implements DriveFile.DownloadProgressListener {
        private final com.google.android.gms.common.api.zze<DriveFile.DownloadProgressListener> zzTW;

        public zza(com.google.android.gms.common.api.zze<DriveFile.DownloadProgressListener> zzeVar) {
            this.zzTW = zzeVar;
        }

        @Override // com.google.android.gms.drive.DriveFile.DownloadProgressListener
        public void onProgress(final long bytesDownloaded, final long bytesExpected) {
            this.zzTW.zza(new com.google.android.gms.common.api.zze.zzb<DriveFile.DownloadProgressListener>() { // from class: com.google.android.gms.drive.internal.zzt.zza.1
                @Override // com.google.android.gms.common.api.zze.zzb
                /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
                public void zze(DriveFile.DownloadProgressListener downloadProgressListener) {
                    downloadProgressListener.onProgress(bytesDownloaded, bytesExpected);
                }

                @Override // com.google.android.gms.common.api.zze.zzb
                public void zzhX() {
                }
            });
        }
    }

    public zzt(DriveId driveId) {
        super(driveId);
    }

    private static DriveFile.DownloadProgressListener zza(GoogleApiClient googleApiClient, DriveFile.DownloadProgressListener downloadProgressListener) {
        if (downloadProgressListener == null) {
            return null;
        }
        return new zza(googleApiClient.zzf(downloadProgressListener));
    }

    @Override // com.google.android.gms.drive.DriveFile
    public PendingResult<DriveApi.DriveContentsResult> open(GoogleApiClient apiClient, final int mode, DriveFile.DownloadProgressListener listener) {
        if (mode != 268435456 && mode != 536870912 && mode != 805306368) {
            throw new IllegalArgumentException("Invalid mode provided.");
        }
        final DriveFile.DownloadProgressListener downloadProgressListenerZza = zza(apiClient, listener);
        return apiClient.zza(new zzp.zzb(apiClient) { // from class: com.google.android.gms.drive.internal.zzt.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new OpenContentsRequest(zzt.this.getDriveId(), mode, 0), new zzbe(this, downloadProgressListenerZza));
            }
        });
    }
}
