package com.google.android.gms.internal;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public final class zzqr extends com.google.android.gms.common.data.zze<zzqq> implements Result {
    private final Status zzHb;

    public zzqr(DataHolder dataHolder) {
        this(dataHolder, new Status(dataHolder.getStatusCode()));
    }

    private zzqr(DataHolder dataHolder, Status status) {
        super(dataHolder, zzqq.CREATOR);
        com.google.android.gms.common.internal.zzx.zzO(dataHolder == null || dataHolder.getStatusCode() == status.getStatusCode());
        this.zzHb = status;
    }

    public static zzqr zzaE(Status status) {
        return new zzqr(null, status);
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }
}
