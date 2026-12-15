package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzcb extends zzaj {
    private static final String ID = com.google.android.gms.internal.zza.RANDOM.toString();
    private static final String zzazF = com.google.android.gms.internal.zzb.MIN.toString();
    private static final String zzazG = com.google.android.gms.internal.zzb.MAX.toString();

    public zzcb() {
        super(ID, new String[0]);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    @Override // com.google.android.gms.tagmanager.zzaj
    public com.google.android.gms.internal.zzd.zza zzH(Map<String, com.google.android.gms.internal.zzd.zza> map) {
        double dDoubleValue;
        double d;
        com.google.android.gms.internal.zzd.zza zzaVar = map.get(zzazF);
        com.google.android.gms.internal.zzd.zza zzaVar2 = map.get(zzazG);
        if (zzaVar == null || zzaVar == zzde.zzuf() || zzaVar2 == null || zzaVar2 == zzde.zzuf()) {
            dDoubleValue = 2.147483647E9d;
            d = 0.0d;
        } else {
            zzdd zzddVarZzh = zzde.zzh(zzaVar);
            zzdd zzddVarZzh2 = zzde.zzh(zzaVar2);
            if (zzddVarZzh == zzde.zzud() || zzddVarZzh2 == zzde.zzud()) {
                dDoubleValue = 2.147483647E9d;
                d = 0.0d;
            } else {
                double dDoubleValue2 = zzddVarZzh.doubleValue();
                dDoubleValue = zzddVarZzh2.doubleValue();
                if (dDoubleValue2 <= dDoubleValue) {
                    d = dDoubleValue2;
                } else {
                    dDoubleValue = 2.147483647E9d;
                    d = 0.0d;
                }
            }
        }
        return zzde.zzx(Long.valueOf(Math.round(((dDoubleValue - d) * Math.random()) + d)));
    }

    @Override // com.google.android.gms.tagmanager.zzaj
    public boolean zzsD() {
        return false;
    }
}
