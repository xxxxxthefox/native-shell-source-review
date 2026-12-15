package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzai {
    private static void zza(DataLayer dataLayer, com.google.android.gms.internal.zzc.zzd zzdVar) {
        for (com.google.android.gms.internal.zzd.zza zzaVar : zzdVar.zzfB) {
            dataLayer.zzcU(zzde.zzg(zzaVar));
        }
    }

    public static void zza(DataLayer dataLayer, com.google.android.gms.internal.zzc.zzi zziVar) {
        if (zziVar.zzgq == null) {
            zzbf.zzac("supplemental missing experimentSupplemental");
            return;
        }
        zza(dataLayer, zziVar.zzgq);
        zzb(dataLayer, zziVar.zzgq);
        zzc(dataLayer, zziVar.zzgq);
    }

    private static void zzb(DataLayer dataLayer, com.google.android.gms.internal.zzc.zzd zzdVar) {
        for (com.google.android.gms.internal.zzd.zza zzaVar : zzdVar.zzfA) {
            Map<String, Object> mapZzc = zzc(zzaVar);
            if (mapZzc != null) {
                dataLayer.push(mapZzc);
            }
        }
    }

    private static Map<String, Object> zzc(com.google.android.gms.internal.zzd.zza zzaVar) {
        Object objZzl = zzde.zzl(zzaVar);
        if (objZzl instanceof Map) {
            return (Map) objZzl;
        }
        zzbf.zzac("value: " + objZzl + " is not a map value, ignored.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    private static void zzc(DataLayer dataLayer, com.google.android.gms.internal.zzc.zzd zzdVar) {
        Map<String, Object> mapZzc;
        Object obj;
        for (com.google.android.gms.internal.zzc.C0064zzc c0064zzc : zzdVar.zzfC) {
            if (c0064zzc.zzfv == null) {
                zzbf.zzac("GaExperimentRandom: No key");
            } else {
                Object objValueOf = dataLayer.get(c0064zzc.zzfv);
                Long lValueOf = !(objValueOf instanceof Number) ? null : Long.valueOf(((Number) objValueOf).longValue());
                long j = c0064zzc.zzfw;
                long j2 = c0064zzc.zzfx;
                if (c0064zzc.zzfy && lValueOf != null && lValueOf.longValue() >= j && lValueOf.longValue() <= j2) {
                    dataLayer.zzcU(c0064zzc.zzfv);
                    mapZzc = dataLayer.zzc(c0064zzc.zzfv, objValueOf);
                    if (c0064zzc.zzfz > 0) {
                        if (mapZzc.containsKey("gtm")) {
                            obj = mapZzc.get("gtm");
                            if (obj instanceof Map) {
                                ((Map) obj).put("lifetime", Long.valueOf(c0064zzc.zzfz));
                            } else {
                                zzbf.zzac("GaExperimentRandom: gtm not a map");
                            }
                        } else {
                            mapZzc.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(c0064zzc.zzfz)));
                        }
                    }
                    dataLayer.push(mapZzc);
                } else if (j <= j2) {
                    objValueOf = Long.valueOf(Math.round((Math.random() * (j2 - j)) + j));
                    dataLayer.zzcU(c0064zzc.zzfv);
                    mapZzc = dataLayer.zzc(c0064zzc.zzfv, objValueOf);
                    if (c0064zzc.zzfz > 0) {
                        if (mapZzc.containsKey("gtm")) {
                            mapZzc.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(c0064zzc.zzfz)));
                        } else {
                            obj = mapZzc.get("gtm");
                            if (obj instanceof Map) {
                                ((Map) obj).put("lifetime", Long.valueOf(c0064zzc.zzfz));
                            } else {
                                zzbf.zzac("GaExperimentRandom: gtm not a map");
                            }
                        }
                    }
                    dataLayer.push(mapZzc);
                } else {
                    zzbf.zzac("GaExperimentRandom: random range invalid");
                }
            }
        }
    }
}
