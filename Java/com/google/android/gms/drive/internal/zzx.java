package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DrivePreferencesApi;
import com.google.android.gms.drive.FileUploadPreferences;

/* JADX INFO: loaded from: classes.dex */
public class zzx implements DrivePreferencesApi {

    private class zza extends com.google.android.gms.drive.internal.zzc {
        private final com.google.android.gms.common.api.zza.zzb<DrivePreferencesApi.FileUploadPreferencesResult> zzHa;

        private zza(com.google.android.gms.common.api.zza.zzb<DrivePreferencesApi.FileUploadPreferencesResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zza(OnDeviceUsagePreferenceResponse onDeviceUsagePreferenceResponse) throws RemoteException {
            this.zzHa.zzd(new zzb(Status.zzNo, onDeviceUsagePreferenceResponse.zzkN()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.drive.internal.zzc, com.google.android.gms.drive.internal.zzah
        public void zzm(Status status) throws RemoteException {
            this.zzHa.zzd(new zzb(status, null));
        }
    }

    private class zzb implements DrivePreferencesApi.FileUploadPreferencesResult {
        private final Status zzHb;
        private final FileUploadPreferences zzUk;

        private zzb(Status status, FileUploadPreferences fileUploadPreferences) {
            this.zzHb = status;
            this.zzUk = fileUploadPreferences;
        }

        @Override // com.google.android.gms.drive.DrivePreferencesApi.FileUploadPreferencesResult
        public FileUploadPreferences getFileUploadPreferences() {
            return this.zzUk;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.zzHb;
        }
    }

    private abstract class zzc extends zzq<DrivePreferencesApi.FileUploadPreferencesResult> {
        public zzc(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
        public DrivePreferencesApi.FileUploadPreferencesResult createFailedResult(Status status) {
            return new zzb(status, null);
        }
    }

    @Override // com.google.android.gms.drive.DrivePreferencesApi
    public PendingResult<DrivePreferencesApi.FileUploadPreferencesResult> getFileUploadPreferences(GoogleApiClient apiClient) {
        return apiClient.zza(new zzc(apiClient) { // from class: com.google.android.gms.drive.internal.zzx.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zzh(new zza(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DrivePreferencesApi
    public PendingResult<Status> setFileUploadPreferences(GoogleApiClient apiClient, FileUploadPreferences fileUploadPreferences) {
        if (!(fileUploadPreferences instanceof FileUploadPreferencesImpl)) {
            throw new IllegalArgumentException("Invalid preference value");
        }
        final FileUploadPreferencesImpl fileUploadPreferencesImpl = (FileUploadPreferencesImpl) fileUploadPreferences;
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzx.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new SetFileUploadPreferencesRequest(fileUploadPreferencesImpl), new zzbl(this));
            }
        });
    }
}
