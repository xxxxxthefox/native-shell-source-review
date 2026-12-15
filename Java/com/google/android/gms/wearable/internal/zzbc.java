package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.NodeApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
final class zzbc {

    static abstract class zza<T> extends com.google.android.gms.wearable.internal.zza {
        private com.google.android.gms.common.api.zza.zzb<T> zzGC;

        public zza(com.google.android.gms.common.api.zza.zzb<T> zzbVar) {
            this.zzGC = zzbVar;
        }

        public void zzE(T t) {
            com.google.android.gms.common.api.zza.zzb<T> zzbVar = this.zzGC;
            if (zzbVar != null) {
                zzbVar.zzd(t);
                this.zzGC = null;
            }
        }
    }

    static final class zzb extends zza<DataApi.DeleteDataItemsResult> {
        public zzb(com.google.android.gms.common.api.zza.zzb<DataApi.DeleteDataItemsResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzs zzsVar) {
            zzE(new com.google.android.gms.wearable.internal.zzi.zzc(zzay.zzep(zzsVar.statusCode), zzsVar.zzaGh));
        }
    }

    static final class zzc extends zza<NodeApi.GetConnectedNodesResult> {
        public zzc(com.google.android.gms.common.api.zza.zzb<NodeApi.GetConnectedNodesResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzy zzyVar) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(zzyVar.zzaGk);
            zzE(new zzan.zzb(zzay.zzep(zzyVar.statusCode), arrayList));
        }
    }

    static final class zzd extends zza<DataApi.DataItemResult> {
        public zzd(com.google.android.gms.common.api.zza.zzb<DataApi.DataItemResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzaa zzaaVar) {
            zzE(new com.google.android.gms.wearable.internal.zzi.zzb(zzay.zzep(zzaaVar.statusCode), zzaaVar.zzaGl));
        }
    }

    static final class zze extends zza<DataItemBuffer> {
        public zze(com.google.android.gms.common.api.zza.zzb<DataItemBuffer> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zzac(DataHolder dataHolder) {
            zzE(new DataItemBuffer(dataHolder));
        }
    }

    static final class zzf extends zza<DataApi.GetFdForAssetResult> {
        public zzf(com.google.android.gms.common.api.zza.zzb<DataApi.GetFdForAssetResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzac zzacVar) {
            zzE(new com.google.android.gms.wearable.internal.zzi.zzd(zzay.zzep(zzacVar.statusCode), zzacVar.zzaGm));
        }
    }

    static final class zzg extends zza<NodeApi.GetLocalNodeResult> {
        public zzg(com.google.android.gms.common.api.zza.zzb<NodeApi.GetLocalNodeResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzae zzaeVar) {
            zzE(new zzan.zzc(zzay.zzep(zzaeVar.statusCode), zzaeVar.zzaGn));
        }
    }

    static final class zzh extends com.google.android.gms.wearable.internal.zza {
        zzh() {
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(Status status) {
        }
    }

    static final class zzi extends zza<DataApi.DataItemResult> {
        private final List<FutureTask<Boolean>> zzaGF;

        zzi(com.google.android.gms.common.api.zza.zzb<DataApi.DataItemResult> zzbVar, List<FutureTask<Boolean>> list) {
            super(zzbVar);
            this.zzaGF = list;
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzas zzasVar) {
            zzE(new com.google.android.gms.wearable.internal.zzi.zzb(zzay.zzep(zzasVar.statusCode), zzasVar.zzaGl));
            if (zzasVar.statusCode != 0) {
                Iterator<FutureTask<Boolean>> it = this.zzaGF.iterator();
                while (it.hasNext()) {
                    it.next().cancel(true);
                }
            }
        }
    }

    static final class zzj extends zza<MessageApi.SendMessageResult> {
        public zzj(com.google.android.gms.common.api.zza.zzb<MessageApi.SendMessageResult> zzbVar) {
            super(zzbVar);
        }

        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(zzaw zzawVar) {
            zzE(new zzak.zzb(zzay.zzep(zzawVar.statusCode), zzawVar.zzaGD));
        }
    }
}
