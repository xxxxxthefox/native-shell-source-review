package com.google.android.gms.drive;

import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.internal.zzm;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.google.android.gms.internal.zzmi;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataBuffer extends AbstractDataBuffer<Metadata> {
    private zza zzSt;

    private static class zza extends Metadata {
        private final DataHolder zzMd;
        private final int zzNR;
        private final int zzSu;

        public zza(DataHolder dataHolder, int i) {
            this.zzMd = dataHolder;
            this.zzSu = i;
            this.zzNR = dataHolder.zzax(i);
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return !this.zzMd.isClosed();
        }

        @Override // com.google.android.gms.drive.Metadata
        public <T> T zza(MetadataField<T> metadataField) {
            return metadataField.zza(this.zzMd, this.zzSu, this.zzNR);
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzkw, reason: merged with bridge method [inline-methods] */
        public Metadata freeze() {
            MetadataBundle metadataBundleZzkZ = MetadataBundle.zzkZ();
            for (MetadataField<?> metadataField : com.google.android.gms.drive.metadata.internal.zze.zzkY()) {
                if (metadataField != zzmi.zzVU) {
                    metadataField.zza(this.zzMd, metadataBundleZzkZ, this.zzSu, this.zzNR);
                }
            }
            return new zzm(metadataBundleZzkZ);
        }
    }

    public MetadataBuffer(DataHolder dataHolder) {
        super(dataHolder);
        dataHolder.zziu().setClassLoader(MetadataBuffer.class.getClassLoader());
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public Metadata get(int row) {
        zza zzaVar = this.zzSt;
        if (zzaVar != null && zzaVar.zzSu == row) {
            return zzaVar;
        }
        zza zzaVar2 = new zza(this.zzMd, row);
        this.zzSt = zzaVar2;
        return zzaVar2;
    }

    @Deprecated
    public String getNextPageToken() {
        return null;
    }
}
