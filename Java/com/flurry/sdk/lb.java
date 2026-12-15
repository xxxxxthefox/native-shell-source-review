package com.flurry.sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class lb {
    private static final List<Class> b = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f412a = lb.class.getSimpleName();
    private final Map<Class, Object> c = new LinkedHashMap();

    public static void a(Class cls) {
        if (cls != null) {
            synchronized (b) {
                b.add(cls);
            }
        }
    }

    public static void b(Class cls) {
        if (cls != null) {
            synchronized (b) {
                b.remove(cls);
            }
        }
    }

    public lb() {
        ArrayList<Class> arrayList;
        synchronized (b) {
            arrayList = new ArrayList(b);
        }
        for (Class cls : arrayList) {
            try {
                Object objNewInstance = cls.newInstance();
                synchronized (this.c) {
                    try {
                        this.c.put(cls, objNewInstance);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                kc.a(5, this.f412a, "Module data " + cls + " is not available:", e);
            }
        }
    }

    public Object c(Class cls) {
        Object obj;
        if (cls == null) {
            return null;
        }
        synchronized (this.c) {
            obj = this.c.get(cls);
        }
        return obj;
    }
}
