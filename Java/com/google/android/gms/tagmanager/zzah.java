package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzah extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.EVENT.toString();
    private final zzco zzaxy;

    public zzah(zzco zzcoVar) {
        super(ID, new String[0]);
        this.zzaxy = zzcoVar;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZztH = this.zzaxy.zztH();
        return strZztH == null ? zzde.zzuf() : zzde.zzx(strZztH);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
