package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzhk {
    private static final Object zzmz = new Object();
    private static zzcc zzzg;
    private static String zzzh;

    public static String zza(Context context, String str, String str2) {
        String str3;
        synchronized (zzmz) {
            if (zzzh == null && !TextUtils.isEmpty(str)) {
                zzb(context, str, str2);
            }
            str3 = zzzh;
        }
        return str3;
    }

    private static void zzb(Context context, String str, String str2) {
        try {
            ClassLoader classLoader = context.createPackageContext(str2, 3).getClassLoader();
            Class<?> cls = Class.forName("com.google.ads.mediation.MediationAdapter", false, classLoader);
            BigInteger bigInteger = new BigInteger(new byte[1]);
            String[] strArrSplit = str.split(",");
            BigInteger bit = bigInteger;
            for (int i = 0; i < strArrSplit.length; i++) {
                if (zzab.zzaM().zza(classLoader, cls, strArrSplit[i])) {
                    bit = bit.setBit(i);
                }
            }
            zzzh = String.format(Locale.US, "%X", bit);
        } catch (Throwable th) {
            zzzh = "err";
        }
    }

    public static void zzd(Context context, String str) {
        synchronized (zzmz) {
            if (zzzg == null) {
                zzcb zzcbVar = new zzcb();
                zzcbVar.zzb(context, str);
                try {
                    zzzg = zzab.zzaR().zzb(zzcbVar);
                } catch (IllegalArgumentException e) {
                    zzhx.zzac("Cannot initialize CSI reporter." + e.getMessage());
                }
            }
        }
    }

    public static zzcc zzeg() {
        zzcc zzccVar;
        synchronized (zzmz) {
            zzccVar = zzzg;
        }
        return zzccVar;
    }

    public static String zzep() {
        String str;
        synchronized (zzmz) {
            str = zzzh;
        }
        return str;
    }
}
