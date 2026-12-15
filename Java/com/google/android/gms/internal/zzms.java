package com.google.android.gms.internal;

import com.google.android.gms.fitness.data.RawBucket;

/* JADX INFO: loaded from: classes.dex */
public class zzms {
    public static zzxd.zza zzb(RawBucket rawBucket) {
        zzxd.zza zzaVar = new zzxd.zza();
        zzaVar.zzaIq = rawBucket.zzON;
        zzaVar.zzaIr = rawBucket.zzYq;
        zzaVar.zzaIt = rawBucket.zzYs == null ? null : zzmw.zzZW.zzb(rawBucket.zzYs);
        zzaVar.zzaIu = rawBucket.zzZI;
        zzaVar.zzaIv = zzmv.zzm(rawBucket.zzYD);
        zzaVar.zzaIx = rawBucket.zzYF;
        zzaVar.zzaIw = rawBucket.zzYE;
        return zzaVar;
    }
}
