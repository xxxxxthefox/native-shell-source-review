package com.google.android.gms.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgd extends zzfy {
    zzgd(Context context, zzhe.zza zzaVar, zzic zzicVar, zzgc.zza zzaVar2) {
        super(context, zzaVar, zzicVar, zzaVar2);
    }

    protected void zzdG() {
    }

    @Override // com.google.android.gms.internal.zzgb
    protected void zzg(long j) throws zzgb.zza {
        zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgd.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (zzgd.this.zznh) {
                    if (zzgd.this.zzvO.errorCode != -2) {
                        return;
                    }
                    zzgd.this.zzmu.zzeG().zza(zzgd.this);
                    zzgd.this.zzdG();
                    zzhx.zzab("Loading HTML in WebView.");
                    zzgd.this.zzmu.loadDataWithBaseURL(zzab.zzaM().zzS(zzgd.this.zzvO.zzus), zzgd.this.zzvO.zzwG, "text/html", "UTF-8", null);
                }
            }
        });
        zzf(j);
    }
}
