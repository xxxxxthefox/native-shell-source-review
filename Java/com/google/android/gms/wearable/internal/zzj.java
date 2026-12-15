package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;

/* JADX INFO: loaded from: classes.dex */
public class zzj implements DataEvent {
    private int zzJp;
    private DataItem zzaGc;

    public zzj(DataEvent dataEvent) {
        this.zzJp = dataEvent.getType();
        this.zzaGc = dataEvent.getDataItem().freeze();
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public DataItem getDataItem() {
        return this.zzaGc;
    }

    @Override // com.google.android.gms.wearable.DataEvent
    public int getType() {
        return this.zzJp;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzvh, reason: merged with bridge method [inline-methods] */
    public DataEvent freeze() {
        return this;
    }
}
