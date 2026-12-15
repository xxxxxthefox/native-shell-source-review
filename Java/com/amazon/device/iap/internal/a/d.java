package com.amazon.device.iap.internal.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SandboxImplementationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements com.amazon.device.iap.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class, Class> f164a = new HashMap();

    static {
        f164a.put(com.amazon.device.iap.internal.c.class, c.class);
        f164a.put(com.amazon.device.iap.internal.a.class, a.class);
    }

    @Override // com.amazon.device.iap.internal.b
    public <T> Class<T> a(Class<T> cls) {
        return f164a.get(cls);
    }
}
