package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public final class PendingResults {

    private static final class zza<R extends Result> extends AbstractPendingResult<R> {
        private final R zzNm;

        public zza(R r) {
            super(Looper.getMainLooper());
            this.zzNm = r;
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        protected R createFailedResult(Status status) {
            if (status.getStatusCode() != this.zzNm.getStatus().getStatusCode()) {
                throw new UnsupportedOperationException("Creating failed results is not supported");
            }
            return this.zzNm;
        }
    }

    private static final class zzb<R extends Result> extends AbstractPendingResult<R> {
        public zzb() {
            super(Looper.getMainLooper());
        }

        @Override // com.google.android.gms.common.api.AbstractPendingResult
        protected R createFailedResult(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    private PendingResults() {
    }

    public static PendingResult<Status> canceledPendingResult() {
        zzg zzgVar = new zzg(Looper.getMainLooper());
        zzgVar.cancel();
        return zzgVar;
    }

    public static <R extends Result> PendingResult<R> canceledPendingResult(R result) {
        zzx.zzb(result, "Result must not be null");
        zzx.zzb(result.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zza zzaVar = new zza(result);
        zzaVar.cancel();
        return zzaVar;
    }

    public static <R extends Result> PendingResult<R> immediatePendingResult(R result) {
        zzx.zzb(result, "Result must not be null");
        zzb zzbVar = new zzb();
        zzbVar.setResult(result);
        return zzbVar;
    }

    public static PendingResult<Status> immediatePendingResult(Status result) {
        zzx.zzb(result, "Result must not be null");
        zzg zzgVar = new zzg(Looper.getMainLooper());
        zzgVar.setResult(result);
        return zzgVar;
    }
}
