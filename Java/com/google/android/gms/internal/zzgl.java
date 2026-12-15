package com.google.android.gms.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzgl {

    public interface zza {
        void zzb(zzgq zzgqVar);
    }

    interface zzb {
        boolean zzc(zzgo zzgoVar);
    }

    public static zzhl zza(Context context, zzgo zzgoVar, zza zzaVar) {
        return zza(context, zzgoVar, zzaVar, new zzb() { // from class: com.google.android.gms.internal.zzgl.1
            @Override // com.google.android.gms.internal.zzgl.zzb
            public boolean zzc(zzgo zzgoVar2) {
                return zzgoVar2.zzlP.zzzK;
            }
        });
    }

    static zzhl zza(Context context, zzgo zzgoVar, zza zzaVar, zzb zzbVar) {
        return zzbVar.zzc(zzgoVar) ? zzb(context, zzgoVar, zzaVar) : zzc(context, zzgoVar, zzaVar);
    }

    private static zzhl zzb(Context context, zzgo zzgoVar, zza zzaVar) {
        zzhx.zzY("Fetching ad response from local ad request service.");
        zzgm.zza zzaVar2 = new zzgm.zza(context, zzgoVar, zzaVar);
        zzaVar2.start();
        return zzaVar2;
    }

    private static zzhl zzc(Context context, zzgo zzgoVar, zza zzaVar) {
        zzhx.zzY("Fetching ad response from remote ad request service.");
        if (zzbe.zzbD().zzA(context)) {
            return new zzgm.zzb(context, zzgoVar, zzaVar);
        }
        zzhx.zzac("Failed to connect to remote ad request service.");
        return null;
    }
}
