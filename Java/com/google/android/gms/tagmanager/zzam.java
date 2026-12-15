package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzam extends zzbu {
    private static final String ID = com.google.android.gms.internal.zza.GREATER_THAN.toString();

    public zzam() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    protected boolean zza(zzdd zzddVar, zzdd zzddVar2, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return zzddVar.compareTo(zzddVar2) > 0;
    }
}
