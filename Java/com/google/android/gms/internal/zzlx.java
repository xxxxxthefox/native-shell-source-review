package com.google.android.gms.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class zzlx implements zzlv {
    private static zzlx zzRO;

    public static synchronized zzlv zzkc() {
        if (zzRO == null) {
            zzRO = new zzlx();
        }
        return zzRO;
    }

    @Override // com.google.android.gms.internal.zzlv
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.internal.zzlv
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
