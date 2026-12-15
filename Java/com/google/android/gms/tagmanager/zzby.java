package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzby extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.PLATFORM.toString();
    private static final com.google.android.gms.internal.zzd.zza zzazu = zzde.zzx("Android");

    public zzby() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return zzazu;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
