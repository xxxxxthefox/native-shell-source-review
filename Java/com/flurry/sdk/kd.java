package com.flurry.sdk;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends kf> f359a;
    private final int b;

    public kd(Class<? extends kf> cls, int i) {
        this.f359a = cls;
        this.b = i;
    }

    public Class<? extends kf> a() {
        return this.f359a;
    }

    public boolean b() {
        return this.f359a != null && Build.VERSION.SDK_INT >= this.b;
    }
}
