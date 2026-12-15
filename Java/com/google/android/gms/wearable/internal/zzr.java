package com.google.android.gms.wearable.internal;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends com.google.android.gms.common.data.zzd implements DataItem {
    private final int zzadF;

    public zzr(DataHolder dataHolder, int i, int i2) {
        super(dataHolder, i);
        this.zzadF = i2;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public Map<String, DataItemAsset> getAssets() {
        HashMap map = new HashMap(this.zzadF);
        for (int i = 0; i < this.zzadF; i++) {
            zzn zznVar = new zzn(this.zzMd, this.zzNQ + i);
            if (zznVar.getDataItemKey() != null) {
                map.put(zznVar.getDataItemKey(), zznVar);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public byte[] getData() {
        return getByteArray(ShareConstants.WEB_DIALOG_PARAM_DATA);
    }

    @Override // com.google.android.gms.wearable.DataItem
    public Uri getUri() {
        return Uri.parse(getString("path"));
    }

    @Override // com.google.android.gms.wearable.DataItem
    public DataItem setData(byte[] data) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzvj, reason: merged with bridge method [inline-methods] */
    public DataItem freeze() {
        return new zzo(this);
    }
}
