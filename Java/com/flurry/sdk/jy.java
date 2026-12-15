package com.flurry.sdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class jy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jy f347a = null;
    private static final String b = jy.class.getSimpleName();
    private final jt<String, km<jx<?>>> c = new jt<>();
    private final jt<km<jx<?>>, String> d = new jt<>();

    public static synchronized jy a() {
        if (f347a == null) {
            f347a = new jy();
        }
        return f347a;
    }

    public static synchronized void b() {
        if (f347a != null) {
            f347a.c();
            f347a = null;
        }
    }

    private jy() {
    }

    public synchronized void a(String str, jx<?> jxVar) {
        if (!TextUtils.isEmpty(str) && jxVar != null) {
            km<jx<?>> kmVar = new km<>(jxVar);
            if (!this.c.c(str, kmVar)) {
                this.c.a(str, kmVar);
                this.d.a(kmVar, str);
            }
        }
    }

    public synchronized void b(String str, jx<?> jxVar) {
        if (!TextUtils.isEmpty(str)) {
            km<jx<?>> kmVar = new km<>(jxVar);
            this.c.b(str, kmVar);
            this.d.b(kmVar, str);
        }
    }

    public synchronized void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Iterator<km<jx<?>>> it = this.c.a(str).iterator();
            while (it.hasNext()) {
                this.d.b(it.next(), str);
            }
            this.c.b(str);
        }
    }

    public synchronized void a(jx<?> jxVar) {
        if (jxVar != null) {
            km<jx<?>> kmVar = new km<>(jxVar);
            Iterator<String> it = this.d.a(kmVar).iterator();
            while (it.hasNext()) {
                this.c.b(it.next(), kmVar);
            }
            this.d.b(kmVar);
        }
    }

    public synchronized void c() {
        this.c.a();
        this.d.a();
    }

    public synchronized int b(String str) {
        return TextUtils.isEmpty(str) ? 0 : this.c.a(str).size();
    }

    public synchronized List<jx<?>> c(String str) {
        List<jx<?>> listEmptyList;
        if (TextUtils.isEmpty(str)) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<km<jx<?>>> it = this.c.a(str).iterator();
            while (it.hasNext()) {
                jx jxVar = (jx) it.next().get();
                if (jxVar == null) {
                    it.remove();
                } else {
                    arrayList.add(jxVar);
                }
            }
            listEmptyList = arrayList;
        }
        return listEmptyList;
    }

    public void a(final jw jwVar) {
        if (jwVar != null) {
            for (final jx<?> jxVar : c(jwVar.a())) {
                jo.a().b(new lr() { // from class: com.flurry.sdk.jy.1
                    @Override // com.flurry.sdk.lr
                    public void a() {
                        jxVar.a(jwVar);
                    }
                });
            }
        }
    }
}
