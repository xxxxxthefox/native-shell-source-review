package com.google.android.gms.analytics;

import com.google.android.gms.internal.zzra;
import com.google.android.gms.internal.zzrf;

/* JADX INFO: loaded from: classes.dex */
class zzg implements zzq {
    protected String zzBa;
    protected String zzBb;
    protected String zzBc;
    protected String zzBd;

    zzg(zzra zzraVar) {
        zzrf zzrfVarZzqU = zzraVar.zzqU();
        this.zzBc = zzrfVarZzqU.zznE();
        this.zzBd = zzrfVarZzqU.zzra();
        this.zzBa = zzrfVarZzqU.zzga();
        this.zzBb = zzrfVarZzqU.zzgc();
    }

    @Override // com.google.android.gms.analytics.zzq
    public String getValue(String field) {
        if (field == null) {
            return null;
        }
        if (field.equals("&an")) {
            return this.zzBa;
        }
        if (field.equals("&av")) {
            return this.zzBb;
        }
        if (field.equals("&aid")) {
            return this.zzBc;
        }
        if (field.equals("&aiid")) {
            return this.zzBd;
        }
        return null;
    }

    public boolean zzaj(String str) {
        return "&an".equals(str) || "&av".equals(str) || "&aid".equals(str) || "&aiid".equals(str);
    }
}
