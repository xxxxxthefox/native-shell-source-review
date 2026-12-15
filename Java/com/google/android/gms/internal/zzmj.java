package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class zzmj extends com.google.android.gms.drive.metadata.internal.zzj<AppVisibleCustomProperties> {
    public zzmj(int i) {
        super("customProperties", Collections.singleton("customProperties"), Arrays.asList("customPropertiesExtra"), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public AppVisibleCustomProperties zzc(DataHolder dataHolder, int i, int i2) {
        return (AppVisibleCustomProperties) dataHolder.zziu().getSparseParcelableArray("customPropertiesExtra").get(i, AppVisibleCustomProperties.zzVl);
    }
}
