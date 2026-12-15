package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.zzx;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class BatchResult implements Result {
    private final Status zzHb;
    private final PendingResult<?>[] zzLZ;

    BatchResult(Status status, PendingResult<?>[] pendingResults) {
        this.zzHb = status;
        this.zzLZ = pendingResults;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    public <R extends Result> R take(BatchResultToken<R> batchResultToken) {
        zzx.zzb(batchResultToken.mId < this.zzLZ.length, "The result token does not belong to this batch");
        return (R) this.zzLZ[batchResultToken.mId].await(0L, TimeUnit.MILLISECONDS);
    }
}
