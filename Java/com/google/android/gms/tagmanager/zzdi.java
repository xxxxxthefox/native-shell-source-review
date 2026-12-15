package com.google.android.gms.tagmanager;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
class zzdi {
    private static zzbv<com.google.android.gms.internal.zzd.zza> zza(zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar) {
        try {
            return new zzbv<>(zzde.zzx(zzdv(zzde.zzg(zzbvVar.getObject()))), zzbvVar.zztu());
        } catch (UnsupportedEncodingException e) {
            zzbf.zzb("Escape URI: unsupported encoding", e);
            return zzbvVar;
        }
    }

    private static zzbv<com.google.android.gms.internal.zzd.zza> zza(zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar, int i) {
        if (!zzn(zzbvVar.getObject())) {
            zzbf.zzZ("Escaping can only be applied to strings.");
            return zzbvVar;
        }
        switch (i) {
            case 12:
                return zza(zzbvVar);
            default:
                zzbf.zzZ("Unsupported Value Escaping: " + i);
                return zzbvVar;
        }
    }

    static zzbv<com.google.android.gms.internal.zzd.zza> zza(zzbv<com.google.android.gms.internal.zzd.zza> zzbvVar, int... iArr) {
        for (int i : iArr) {
            zzbvVar = zza(zzbvVar, i);
        }
        return zzbvVar;
    }

    static String zzdv(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
    }

    private static boolean zzn(com.google.android.gms.internal.zzd.zza zzaVar) {
        return zzde.zzl(zzaVar) instanceof String;
    }
}
