package com.amazon.device.iap.internal.b.f;

import com.amazon.device.iap.internal.b.e;
import com.native.hybrid.BuildConfig;

/* JADX INFO: compiled from: ResponseReceivedCommandV1.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f179a = b.class.getSimpleName();

    public b(e eVar, String str) {
        super(eVar, BuildConfig.VERSION_NAME);
        getCommandData().put("requestId", str);
    }
}
