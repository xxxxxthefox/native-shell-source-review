package com.google.android.gms.common.api;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Batch extends AbstractPendingResult<BatchResult> {
    private int zzLW;
    private boolean zzLX;
    private boolean zzLY;
    private final PendingResult<?>[] zzLZ;
    private final Object zznh;

    public static final class Builder {
        private List<PendingResult<?>> zzMb = new ArrayList();
        private Looper zzMc;

        public Builder(GoogleApiClient googleApiClient) {
            this.zzMc = googleApiClient.getLooper();
        }

        public <R extends Result> BatchResultToken<R> add(PendingResult<R> pendingResult) {
            BatchResultToken<R> batchResultToken = new BatchResultToken<>(this.zzMb.size());
            this.zzMb.add(pendingResult);
            return batchResultToken;
        }

        public Batch build() {
            return new Batch(this.zzMb, this.zzMc);
        }
    }

    private Batch(List<PendingResult<?>> pendingResultList, Looper looper) {
        super(new AbstractPendingResult.CallbackHandler(looper));
        this.zznh = new Object();
        this.zzLW = pendingResultList.size();
        this.zzLZ = new PendingResult[this.zzLW];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= pendingResultList.size()) {
                return;
            }
            PendingResult<?> pendingResult = pendingResultList.get(i2);
            this.zzLZ[i2] = pendingResult;
            pendingResult.addBatchCallback(new PendingResult.BatchCallback() { // from class: com.google.android.gms.common.api.Batch.1
                @Override // com.google.android.gms.common.api.PendingResult.BatchCallback
                public void zzl(Status status) {
                    synchronized (Batch.this.zznh) {
                        if (Batch.this.isCanceled()) {
                            return;
                        }
                        if (status.isCanceled()) {
                            Batch.this.zzLY = true;
                        } else if (!status.isSuccess()) {
                            Batch.this.zzLX = true;
                        }
                        Batch.zzb(Batch.this);
                        if (Batch.this.zzLW == 0) {
                            if (Batch.this.zzLY) {
                                Batch.super.cancel();
                            } else {
                                Batch.this.setResult(new BatchResult(Batch.this.zzLX ? new Status(13) : Status.zzNo, Batch.this.zzLZ));
                            }
                        }
                    }
                }
            });
            i = i2 + 1;
        }
    }

    static /* synthetic */ int zzb(Batch batch) {
        int i = batch.zzLW;
        batch.zzLW = i - 1;
        return i;
    }

    @Override // com.google.android.gms.common.api.AbstractPendingResult, com.google.android.gms.common.api.PendingResult
    public void cancel() {
        super.cancel();
        for (PendingResult<?> pendingResult : this.zzLZ) {
            pendingResult.cancel();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractPendingResult
    public BatchResult createFailedResult(Status status) {
        return new BatchResult(status, this.zzLZ);
    }
}
