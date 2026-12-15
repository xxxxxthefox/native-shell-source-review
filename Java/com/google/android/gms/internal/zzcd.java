package com.google.android.gms.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class zzcd {
    private boolean zzqO = false;

    private zzcc zzb(zzcb zzcbVar, int i) {
        zzcc zzccVar = new zzcc(zzcbVar.getContext(), zzcbVar.zzaX(), zzcbVar.zzce(), zzcbVar.zzcf(), zzcbVar.zzcg(), zzcbVar.zzch(), zzcbVar.zzci(), zzcbVar.zzcj(), i);
        this.zzqO = true;
        return zzccVar;
    }

    public zzcc zza(zzcb zzcbVar) {
        return zza(zzcbVar, 1);
    }

    public zzcc zza(zzcb zzcbVar, int i) {
        if (zzcbVar == null) {
            throw new IllegalArgumentException("CSI configuration can't be null. ");
        }
        if (!zzcbVar.zzcd()) {
            zzhx.zzaa("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
            return null;
        }
        if (zzcbVar.getContext() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zzcbVar.zzaX())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        return zzb(zzcbVar, i);
    }

    public zzcc zzb(zzcb zzcbVar) {
        return zza(zzcbVar, 2);
    }

    public boolean zzcd() {
        return this.zzqO;
    }
}
