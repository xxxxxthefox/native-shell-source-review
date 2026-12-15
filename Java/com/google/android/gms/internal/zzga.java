package com.google.android.gms.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzga extends zzfy {
    zzga(Context context, zzhe.zza zzaVar, zzic zzicVar, zzgc.zza zzaVar2) {
        super(context, zzaVar, zzicVar, zzaVar2);
    }

    @Override // com.google.android.gms.internal.zzgb
    protected void zzg(long j) throws zzgb.zza {
        int i;
        int i2;
        zzba zzbaVarZzad = this.zzmu.zzad();
        if (zzbaVarZzad.zzpb) {
            i = this.mContext.getResources().getDisplayMetrics().widthPixels;
            i2 = this.mContext.getResources().getDisplayMetrics().heightPixels;
        } else {
            i = zzbaVarZzad.widthPixels;
            i2 = zzbaVarZzad.heightPixels;
        }
        final zzfz zzfzVar = new zzfz(this, this.zzmu, i, i2);
        zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzga.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (zzga.this.zznh) {
                    if (zzga.this.zzvO.errorCode != -2) {
                        return;
                    }
                    zzga.this.zzmu.zzeG().zza(zzga.this);
                    zzfzVar.zza(zzga.this.zzvO);
                }
            }
        });
        zzf(j);
        if (zzfzVar.zzdE()) {
            zzhx.zzY("Ad-Network indicated no fill with passback URL.");
            throw new zzgb.zza("AdNetwork sent passback url", 3);
        }
        if (!zzfzVar.zzdF()) {
            throw new zzgb.zza("AdNetwork timed out", 2);
        }
    }
}
