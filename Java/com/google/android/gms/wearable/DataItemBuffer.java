package com.google.android.gms.wearable;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzr;

/* JADX INFO: loaded from: classes.dex */
public class DataItemBuffer extends com.google.android.gms.common.data.zzg<DataItem> implements Result {
    private final Status zzHb;

    public DataItemBuffer(DataHolder dataHolder) {
        super(dataHolder);
        this.zzHb = new Status(dataHolder.getStatusCode());
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    @Override // com.google.android.gms.common.data.zzg
    protected String zziB() {
        return "path";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzg
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public DataItem zzj(int i, int i2) {
        return new zzr(this.zzMd, i, i2);
    }
}
