package com.flurry.sdk;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f360a = ke.class.getSimpleName();
    private static final Map<Class<? extends kf>, kd> b = new LinkedHashMap();
    private final Map<Class<? extends kf>, kf> c = new LinkedHashMap();

    public static void a(Class<? extends kf> cls, int i) {
        if (cls != null) {
            synchronized (b) {
                b.put(cls, new kd(cls, i));
            }
        }
    }

    public synchronized void a(Context context) {
        ArrayList<kd> arrayList;
        if (context == null) {
            kc.a(5, f360a, "Null context.");
        } else {
            synchronized (b) {
                arrayList = new ArrayList(b.values());
            }
            for (kd kdVar : arrayList) {
                try {
                    if (kdVar.b()) {
                        kf kfVarNewInstance = kdVar.a().newInstance();
                        kfVarNewInstance.a(context);
                        this.c.put(kdVar.a(), kfVarNewInstance);
                    }
                } catch (Exception e) {
                    kc.a(5, f360a, "Flurry Module for class " + kdVar.a() + " is not available:", e);
                }
            }
            ld.a().a(context);
            js.a();
        }
    }

    public synchronized void a() {
        js.b();
        ld.b();
        List<kf> listB = b();
        for (int size = listB.size() - 1; size >= 0; size--) {
            try {
                this.c.remove(listB.get(size).getClass()).b();
            } catch (Exception e) {
                kc.a(5, f360a, "Error destroying module:", e);
            }
        }
    }

    public kf a(Class<? extends kf> cls) {
        kf kfVar;
        if (cls == null) {
            return null;
        }
        synchronized (this.c) {
            kfVar = this.c.get(cls);
        }
        if (kfVar == null) {
            throw new IllegalStateException("Module was not registered/initialized. " + cls);
        }
        return kfVar;
    }

    private List<kf> b() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            arrayList.addAll(this.c.values());
        }
        return arrayList;
    }
}
