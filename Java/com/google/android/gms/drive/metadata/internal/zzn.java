package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public class zzn extends com.google.android.gms.drive.metadata.zza<String> {
    public zzn(String str, int i) {
        super(str, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    public void zza(Bundle bundle, String str) {
        bundle.putString(getName(), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public String zzc(DataHolder dataHolder, int i, int i2) {
        return dataHolder.zzc(getName(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public String zzl(Bundle bundle) {
        return bundle.getString(getName());
    }
}
