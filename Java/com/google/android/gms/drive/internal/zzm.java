package com.google.android.gms.drive.internal;

import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class zzm extends Metadata {
    private final MetadataBundle zzTv;

    public zzm(MetadataBundle metadataBundle) {
        this.zzTv = metadataBundle;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return this.zzTv != null;
    }

    public String toString() {
        return "Metadata [mImpl=" + this.zzTv + "]";
    }

    @Override // com.google.android.gms.drive.Metadata
    public <T> T zza(MetadataField<T> metadataField) {
        return (T) this.zzTv.zza(metadataField);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzkw, reason: merged with bridge method [inline-methods] */
    public Metadata freeze() {
        return new zzm(MetadataBundle.zza(this.zzTv));
    }
}
