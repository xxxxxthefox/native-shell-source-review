package com.google.android.gms.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class zzvs {
    int zzsF() {
        return Build.VERSION.SDK_INT;
    }

    public zzvr zzuO() {
        return zzsF() < 8 ? new zzvp() : new zzvq();
    }
}
