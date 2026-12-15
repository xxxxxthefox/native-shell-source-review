package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzm extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.CONSTANT.toString();
    private static final String VALUE = com.google.android.gms.internal.zzb.VALUE.toString();

    public zzm() {
        super(ID, VALUE);
    }

    public static String zzsG() {
        return ID;
    }

    public static String zzsH() {
        return VALUE;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return map.get(VALUE);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
