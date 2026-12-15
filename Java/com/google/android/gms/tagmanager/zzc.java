package com.google.android.gms.tagmanager;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzc extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.ADVERTISING_TRACKING_ENABLED.toString();
    private final zza zzaxm;

    public zzc(Context context) {
        this(zza.zzaj(context));
    }

    zzc(zza zzaVar) {
        super(ID, new String[0]);
        this.zzaxm = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        return zzde.zzx(Boolean.valueOf(!this.zzaxm.isLimitAdTrackingEnabled()));
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
