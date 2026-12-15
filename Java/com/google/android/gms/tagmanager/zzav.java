package com.google.android.gms.tagmanager;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzav extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.INSTALL_REFERRER.toString();
    private static final String zzaxn = com.google.android.gms.internal.zzb.COMPONENT.toString();
    private final Context zzlN;

    public zzav(Context context) {
        super(ID, new String[0]);
        this.zzlN = context;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzi = zzaw.zzi(this.zzlN, map.get(zzaxn) != null ? zzde.zzg(map.get(zzaxn)) : null);
        return strZzi != null ? zzde.zzx(strZzi) : zzde.zzuf();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
