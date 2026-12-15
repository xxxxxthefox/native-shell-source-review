package com.google.android.gms.tagmanager;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzs extends zzaj {
    private final zza zzayc;
    private static final String ID = com.google.android.gms.internal.zza.FUNCTION_CALL.toString();
    private static final String zzayb = com.google.android.gms.internal.zzb.FUNCTION_CALL_NAME.toString();
    private static final String zzaxp = com.google.android.gms.internal.zzb.ADDITIONAL_PARAMS.toString();

    public interface zza {
        Object zzc(String str, Map<String, Object> map);
    }

    public zzs(zza zzaVar) {
        super(ID, zzayb);
        this.zzayc = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzg = zzde.zzg(map.get(zzayb));
        HashMap map2 = new HashMap();
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzaxp);
        if (zzaVar != null) {
            Object objZzl = zzde.zzl(zzaVar);
            if (!(objZzl instanceof Map)) {
                zzbf.zzac("FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.");
                return zzde.zzuf();
            }
            for (Map.Entry entry : ((Map) objZzl).entrySet()) {
                map2.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzde.zzx(this.zzayc.zzc(strZzg, map2));
        } catch (Exception e) {
            zzbf.zzac("Custom macro/tag " + strZzg + " threw exception " + e.getMessage());
            return zzde.zzuf();
        }
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
