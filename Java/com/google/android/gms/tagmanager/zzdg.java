package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzdg extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.UPPERCASE_STRING.toString();
    private static final String zzayC = com.google.android.gms.internal.zzb.ARG0.toString();

    public zzdg() {
        super(ID, zzayC);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return zzde.zzx(zzde.zzg(map.get(zzayC)).toUpperCase());
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
