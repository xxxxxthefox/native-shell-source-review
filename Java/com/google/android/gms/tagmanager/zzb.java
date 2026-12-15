package com.google.android.gms.tagmanager;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzb extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.ADVERTISER_ID.toString();
    private final zza zzaxm;

    public zzb(Context context) {
        this(zza.zzaj(context));
    }

    zzb(zza zzaVar) {
        super(ID, new String[0]);
        this.zzaxm = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        String strZzsz = this.zzaxm.zzsz();
        return strZzsz == null ? zzde.zzuf() : zzde.zzx(strZzsz);
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
