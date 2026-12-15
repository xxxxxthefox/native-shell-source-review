package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public class lk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f426a = 100;
    private static lk b = null;
    private final ll c = new ll();

    public static synchronized lk a() {
        if (b == null) {
            b = new lk();
        }
        return b;
    }

    public static synchronized void b() {
        if (b != null) {
            b.c();
            b = null;
        }
    }

    public lk() {
        this.c.a(f426a);
        this.c.a(true);
    }

    public synchronized void a(jx<lj> jxVar) {
        jy.a().a("com.flurry.android.sdk.TickEvent", jxVar);
        if (jy.a().b("com.flurry.android.sdk.TickEvent") > 0) {
            this.c.a();
        }
    }

    public synchronized void b(jx<lj> jxVar) {
        jy.a().b("com.flurry.android.sdk.TickEvent", jxVar);
        if (jy.a().b("com.flurry.android.sdk.TickEvent") == 0) {
            this.c.b();
        }
    }

    public synchronized void c() {
        jy.a().a("com.flurry.android.sdk.TickEvent");
        this.c.b();
    }
}
