package com.google.android.gms.wearable;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzk;

/* JADX INFO: loaded from: classes.dex */
public class DataEventBuffer extends com.google.android.gms.common.data.zzg<DataEvent> implements Result {
    private final Status zzHb;

    public DataEventBuffer(DataHolder dataHolder) {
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
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public DataEvent zzj(int i, int i2) {
        return new zzk(this.zzMd, i, i2);
    }
}
