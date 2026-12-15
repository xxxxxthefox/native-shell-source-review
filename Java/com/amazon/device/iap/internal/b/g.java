package com.amazon.device.iap.internal.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KiwiImplementationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements com.amazon.device.iap.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class, Class> f181a = new HashMap();

    static {
        f181a.put(com.amazon.device.iap.internal.c.class, c.class);
        f181a.put(com.amazon.device.iap.internal.a.class, f.class);
    }

    @Override // com.amazon.device.iap.internal.b
    public <T> Class<T> a(Class<T> cls) {
        return f181a.get(cls);
    }
}
