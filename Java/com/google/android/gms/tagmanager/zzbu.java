package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbu extends zzbz {
    public zzbu(String str) {
        super(str);
    }

    @Override // com.google.android.gms.tagmanager.zzbz
    protected boolean zza(com.google.android.gms.internal.zzd.zza zzaVar, com.google.android.gms.internal.zzd.zza zzaVar2, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        zzdd zzddVarZzh = zzde.zzh(zzaVar);
        zzdd zzddVarZzh2 = zzde.zzh(zzaVar2);
        if (zzddVarZzh == zzde.zzud() || zzddVarZzh2 == zzde.zzud()) {
            return false;
        }
        return zza(zzddVarZzh, zzddVarZzh2, map);
    }

    protected abstract boolean zza(zzdd zzddVar, zzdd zzddVar2, Map<String, com.google.android.gms.internal.zzd.zza> map);
}
