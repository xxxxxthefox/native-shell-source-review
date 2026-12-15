package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.DataItemAsset;

/* JADX INFO: loaded from: classes.dex */
public class zzl implements DataItemAsset {
    private final String zzFA;
    private final String zzqd;

    public zzl(DataItemAsset dataItemAsset) {
        this.zzFA = dataItemAsset.getId();
        this.zzqd = dataItemAsset.getDataItemKey();
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getDataItemKey() {
        return this.zzqd;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getId() {
        return this.zzFA;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DataItemAssetEntity[");
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        if (this.zzFA == null) {
            sb.append(",noid");
        } else {
            sb.append(",");
            sb.append(this.zzFA);
        }
        sb.append(", key=");
        sb.append(this.zzqd);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzvi, reason: merged with bridge method [inline-methods] */
    public DataItemAsset freeze() {
        return this;
    }
}
