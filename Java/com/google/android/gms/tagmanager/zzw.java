package com.google.android.gms.tagmanager;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzw extends zzdc {
    private static final String ID = com.google.android.gms.internal.zza.DATA_LAYER_WRITE.toString();
    private static final String VALUE = com.google.android.gms.internal.zzb.VALUE.toString();
    private static final String zzayx = com.google.android.gms.internal.zzb.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzaxx;

    public zzw(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzaxx = dataLayer;
    }

    private void zza(com.google.android.gms.internal.zzd.zza zzaVar) {
        String strZzg;
        if (zzaVar == null || zzaVar == zzde.zztZ() || (strZzg = zzde.zzg(zzaVar)) == zzde.zzue()) {
            return;
        }
        this.zzaxx.zzcU(strZzg);
    }

    private void zzb(com.google.android.gms.internal.zzd.zza zzaVar) {
        if (zzaVar == null || zzaVar == zzde.zztZ()) {
            return;
        }
        Object objZzl = zzde.zzl(zzaVar);
        if (objZzl instanceof List) {
            for (Object obj : (List) objZzl) {
                if (obj instanceof Map) {
                    this.zzaxx.push((Map) obj);
                }
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdc
    public void zzJ(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        zzb(map.get(VALUE));
        zza(map.get(zzayx));
    }
}
