package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzu extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.CUSTOM_VAR.toString();
    private static final String NAME = com.google.android.gms.internal.zzb.NAME.toString();
    private static final String zzaym = com.google.android.gms.internal.zzb.DEFAULT_VALUE.toString();
    private final DataLayer zzaxx;

    public zzu(DataLayer dataLayer) {
        super(ID, NAME);
        this.zzaxx = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        Object obj = this.zzaxx.get(zzde.zzg(map.get(NAME)));
        if (obj != null) {
            return zzde.zzx(obj);
        }
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzaym);
        return zzaVar != null ? zzaVar : zzde.zzuf();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
