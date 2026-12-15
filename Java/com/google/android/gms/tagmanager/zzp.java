package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzp extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.CONTAINER_VERSION.toString();
    private final String zzYw;

    public zzp(String str) {
        super(ID, new String[0]);
        this.zzYw = str;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return this.zzYw == null ? zzde.zzuf() : zzde.zzx(this.zzYw);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
