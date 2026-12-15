package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzad extends zzcy {
    private static final String ID = com.google.android.gms.internal.zza.ENDS_WITH.toString();

    public zzad() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzcy
    protected boolean zza(String str, String str2, Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return str.endsWith(str2);
    }
}
