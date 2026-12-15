package com.google.android.gms.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgc {

    public interface zza {
        void zza(zzhe zzheVar);
    }

    public zzhl zza(Context context, zzt zztVar, zzhe.zza zzaVar, zzic zzicVar, zzdr zzdrVar, zza zzaVar2) {
        zzhl zzgeVar;
        zzgq zzgqVar = zzaVar.zzyz;
        if (zzgqVar.zzwS) {
            zzgeVar = new zzgg(context, zztVar, new zzai(), zzaVar, zzaVar2);
        } else if (zzgqVar.zzwI) {
            zzgeVar = new zzgf(context, zzaVar, zzicVar, zzdrVar, zzaVar2);
        } else if (zzgqVar.zzwO) {
            zzgeVar = new zzga(context, zzaVar, zzicVar, zzaVar2);
        } else {
            zzgeVar = (zzca.zzqI.get().booleanValue() && zzme.zzkj() && !zzme.zzkk() && zzicVar.zzad().zzpb) ? new zzge(context, zzaVar, zzicVar, zzaVar2) : new zzgd(context, zzaVar, zzicVar, zzaVar2);
        }
        zzgeVar.start();
        return zzgeVar;
    }
}
