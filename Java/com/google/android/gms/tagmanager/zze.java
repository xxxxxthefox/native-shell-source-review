package com.google.android.gms.tagmanager;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zze extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzaxn = com.google.android.gms.internal.zzb.COMPONENT.toString();
    private static final String zzaxo = com.google.android.gms.internal.zzb.CONVERSION_ID.toString();
    private final Context zzlN;

    public zze(Context context) {
        super(ID, zzaxo);
        this.zzlN = context;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzaxo);
        if (zzaVar == null) {
            return zzde.zzuf();
        }
        String strZzg = zzde.zzg(zzaVar);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzaxn);
        String strZzf = zzaw.zzf(this.zzlN, strZzg, zzaVar2 != null ? zzde.zzg(zzaVar2) : null);
        return strZzf != null ? zzde.zzx(strZzf) : zzde.zzuf();
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return true;
    }
}
