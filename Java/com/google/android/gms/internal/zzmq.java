package com.google.android.gms.internal;

import com.google.android.gms.fitness.data.Field;

/* JADX INFO: loaded from: classes.dex */
public class zzmq {
    public static final zzmq zzZV = new zzmq();

    public zzxc.zzd zzb(Field field) {
        zzxc.zzd zzdVar = new zzxc.zzd();
        zzdVar.name = field.getName();
        zzdVar.zzaIh = Integer.valueOf(field.getFormat());
        return zzdVar;
    }
}
