package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.zzwm;
import com.google.android.gms.internal.zzwy;

/* JADX INFO: loaded from: classes.dex */
public class PutDataMapRequest {
    private final DataMap zzaFy = new DataMap();
    private final PutDataRequest zzaFz;

    private PutDataMapRequest(PutDataRequest putDataRequest, DataMap dataMap) {
        this.zzaFz = putDataRequest;
        if (dataMap != null) {
            this.zzaFy.putAll(dataMap);
        }
    }

    public static PutDataMapRequest create(String path) {
        return new PutDataMapRequest(PutDataRequest.create(path), null);
    }

    public static PutDataMapRequest createFromDataMapItem(DataMapItem source) {
        return new PutDataMapRequest(PutDataRequest.zzn(source.getUri()), source.getDataMap());
    }

    public static PutDataMapRequest createWithAutoAppendedId(String pathPrefix) {
        return new PutDataMapRequest(PutDataRequest.createWithAutoAppendedId(pathPrefix), null);
    }

    public PutDataRequest asPutDataRequest() {
        zzwm.zza zzaVarZza = zzwm.zza(this.zzaFy);
        this.zzaFz.setData(zzwy.zzf(zzaVarZza.zzaGQ));
        int size = zzaVarZza.zzaGR.size();
        for (int i = 0; i < size; i++) {
            String string = Integer.toString(i);
            Asset asset = zzaVarZza.zzaGR.get(i);
            if (string == null) {
                throw new IllegalStateException("asset key cannot be null: " + asset);
            }
            if (asset == null) {
                throw new IllegalStateException("asset cannot be null: key=" + string);
            }
            if (Log.isLoggable(DataMap.TAG, 3)) {
                Log.d(DataMap.TAG, "asPutDataRequest: adding asset: " + string + " " + asset);
            }
            this.zzaFz.putAsset(string, asset);
        }
        return this.zzaFz;
    }

    public DataMap getDataMap() {
        return this.zzaFy;
    }

    public Uri getUri() {
        return this.zzaFz.getUri();
    }
}
