package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzh implements SafeParcelable {
    private static final Object zzPv = new Object();
    private static ClassLoader zzPw = null;
    private static Integer zzPx = null;
    private boolean zzPy = false;

    private static boolean zza(Class<?> cls) {
        try {
            return SafeParcelable.NULL.equals(cls.getField("NULL").get(null));
        } catch (IllegalAccessException e) {
            return false;
        } catch (NoSuchFieldException e2) {
            return false;
        }
    }

    protected static boolean zzbf(String str) {
        ClassLoader classLoaderZziW = zziW();
        if (classLoaderZziW == null) {
            return true;
        }
        try {
            return zza(classLoaderZziW.loadClass(str));
        } catch (Exception e) {
            return false;
        }
    }

    protected static ClassLoader zziW() {
        ClassLoader classLoader;
        synchronized (zzPv) {
            classLoader = zzPw;
        }
        return classLoader;
    }

    protected static Integer zziX() {
        Integer num;
        synchronized (zzPv) {
            num = zzPx;
        }
        return num;
    }

    protected boolean zziY() {
        return this.zzPy;
    }
}
