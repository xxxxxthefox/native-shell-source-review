package com.google.android.gms.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzfl {
    private final String zzpH;

    public zzfl(String str) {
        this.zzpH = str;
    }

    public boolean zza(String str, int i, Intent intent) {
        if (str == null || intent == null) {
            return false;
        }
        String strZze = zzab.zzaU().zze(intent);
        String strZzf = zzab.zzaU().zzf(intent);
        if (strZze == null || strZzf == null) {
            return false;
        }
        if (!str.equals(zzab.zzaU().zzL(strZze))) {
            zzhx.zzac("Developer payload not match.");
            return false;
        }
        if (this.zzpH == null || zzfm.zzc(this.zzpH, strZze, strZzf)) {
            return true;
        }
        zzhx.zzac("Fail to verify signature.");
        return false;
    }

    public String zzdB() {
        return zzab.zzaM().zzeu();
    }
}
