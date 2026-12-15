package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzbe {
    private static final Object zzmz = new Object();
    private static zzbe zzpg;
    private final zzhw zzph = new zzhw();
    private final zzaw zzpi = new zzaw();
    private final zzbf zzpj = new zzbf();
    private final zzbr zzpk = new zzbr();

    static {
        zza(new zzbe());
    }

    protected zzbe() {
    }

    protected static void zza(zzbe zzbeVar) {
        synchronized (zzmz) {
            zzpg = zzbeVar;
        }
    }

    private static zzbe zzbC() {
        zzbe zzbeVar;
        synchronized (zzmz) {
            zzbeVar = zzpg;
        }
        return zzbeVar;
    }

    public static zzhw zzbD() {
        return zzbC().zzph;
    }

    public static zzaw zzbE() {
        return zzbC().zzpi;
    }

    public static zzbf zzbF() {
        return zzbC().zzpj;
    }
}
