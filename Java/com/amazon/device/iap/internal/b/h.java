package com.amazon.device.iap.internal.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KiwiRequestContext.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    static final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f184a = new HashMap();

    static {
        b = !h.class.desiredAssertionStatus();
    }

    public Object a(String str) {
        return this.f184a.get(str);
    }

    public void a(String str, Object obj) {
        this.f184a.put(str, obj);
    }

    public void a(Object obj) {
        if (!b && obj == null) {
            throw new AssertionError();
        }
        this.f184a.put("RESPONSE", obj);
    }

    public Object a() {
        return this.f184a.get("RESPONSE");
    }

    public void b() {
        this.f184a.remove("RESPONSE");
    }
}
