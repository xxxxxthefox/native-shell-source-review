package com.google.android.gms.drive.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.Drive;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzq<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zzr> {

    public static abstract class zza extends zzq<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public Status createFailedResult(Status status) {
            return status;
        }
    }

    public zzq(GoogleApiClient googleApiClient) {
        super(Drive.zzGR, googleApiClient);
    }
}
