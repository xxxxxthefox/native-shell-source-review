package com.google.android.gms.analytics;

import com.google.android.gms.internal.zzra;
import com.google.android.gms.internal.zzrg;

/* JADX INFO: loaded from: classes.dex */
class zzai implements zzq {
    private final zzra zzAM;

    zzai(zzra zzraVar) {
        com.google.android.gms.common.internal.zzx.zzl(zzraVar);
        this.zzAM = zzraVar;
    }

    @Override // com.google.android.gms.analytics.zzq
    public String getValue(String field) {
        if ("&sr".equals(field)) {
            return zzgC();
        }
        return null;
    }

    public boolean zzaj(String str) {
        return "&sr".equals(str);
    }

    protected String zzgC() {
        zzrg zzrgVarZzqV = this.zzAM.zzqV();
        return zzrgVarZzqV.zzrb() + "x" + zzrgVarZzqV.zzrc();
    }
}
