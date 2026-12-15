package com.google.android.gms.tagmanager;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbz extends zzaj {
    private static final String zzayC = com.google.android.gms.internal.zzb.ARG0.toString();
    private static final String zzazv = com.google.android.gms.internal.zzb.ARG1.toString();

    public zzbz(String str) {
        super(str, zzayC, zzazv);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        Iterator<com.google.android.gms.internal.zzd.zza> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next() == zzde.zzuf()) {
                return zzde.zzx(false);
            }
        }
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzayC);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzazv);
        return zzde.zzx(Boolean.valueOf((zzaVar == null || zzaVar2 == null) ? false : zza(zzaVar, zzaVar2, map)));
    }

    protected abstract boolean zza(com.google.android.gms.internal.zzd.zza zzaVar, com.google.android.gms.internal.zzd.zza zzaVar2, Map<String, com.google.android.gms.internal.zzd.zza> map);

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ String zzth() {
        return super.zzth();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public /* bridge */ /* synthetic */ Set zzti() {
        return super.zzti();
    }
}
