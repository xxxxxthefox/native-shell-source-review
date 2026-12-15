package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzcy extends zzbz {
    public zzcy(String str) {
        super(str);
    }

    @Override // com.google.android.gms.tagmanager.zzbz
    protected boolean zza(com.google.android.gms.internal.zzd.zza zzaVar, com.google.android.gms.internal.zzd.zza zzaVar2, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzg = zzde.zzg(zzaVar);
        String strZzg2 = zzde.zzg(zzaVar2);
        if (strZzg == zzde.zzue() || strZzg2 == zzde.zzue()) {
            return false;
        }
        return zza(strZzg, strZzg2, map);
    }

    protected abstract boolean zza(String str, String str2, Map<String, com.google.android.gms.internal.zzd.zza> map);
}
