package com.flurry.sdk;

import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class jn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f332a = jn.class.getSimpleName();
    private WeakReference<lb> c;
    private String i;
    private String j;
    private Map<String, String> k;
    private final jx<lc> b = new jx<lc>() { // from class: com.flurry.sdk.jn.1
        @Override // com.flurry.sdk.jx
        public void a(lc lcVar) {
            if (jn.this.c == null || lcVar.b == jn.this.c.get()) {
                switch (AnonymousClass4.f336a[lcVar.c.ordinal()]) {
                    case 1:
                        jn.this.a(lcVar.b, lcVar.f413a.get());
                        break;
                    case 2:
                        jn.this.a(lcVar.f413a.get());
                        break;
                    case 3:
                        jn.this.b(lcVar.f413a.get());
                        break;
                    case 4:
                        jy.a().b("com.flurry.android.sdk.FlurrySessionEvent", jn.this.b);
                        jn.this.a();
                        break;
                }
            }
        }
    };
    private volatile long d = 0;
    private volatile long e = 0;
    private volatile long f = -1;
    private volatile long g = 0;
    private volatile long h = 0;

    /* JADX INFO: renamed from: com.flurry.sdk.jn$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f336a = new int[lc.a.values().length];

        static {
            try {
                f336a[lc.a.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f336a[lc.a.START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f336a[lc.a.END.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f336a[lc.a.FINALIZE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public jn() {
        jy.a().a("com.flurry.android.sdk.FlurrySessionEvent", this.b);
        this.k = new LinkedHashMap<String, String>() { // from class: com.flurry.sdk.jn.2
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
                return size() > 10;
            }
        };
    }

    public void a(lb lbVar, Context context) {
        this.c = new WeakReference<>(lbVar);
        this.d = System.currentTimeMillis();
        this.e = SystemClock.elapsedRealtime();
        b(lbVar, context);
        jo.a().b(new lr() { // from class: com.flurry.sdk.jn.3
            @Override // com.flurry.sdk.lr
            public void a() {
                jg.a().c();
            }
        });
    }

    private void b(lb lbVar, Context context) {
        if (lbVar == null || context == null) {
            kc.a(3, f332a, "Flurry session id cannot be created.");
            return;
        }
        kc.a(3, f332a, "Flurry session id started:" + this.d);
        lc lcVar = new lc();
        lcVar.f413a = new WeakReference<>(context);
        lcVar.b = lbVar;
        lcVar.c = lc.a.SESSION_ID_CREATED;
        lcVar.b();
    }

    public void a(Context context) {
        long jC = ld.a().c();
        if (jC > 0) {
            this.g = (System.currentTimeMillis() - jC) + this.g;
        }
    }

    public void b(Context context) {
        this.f = SystemClock.elapsedRealtime() - this.e;
    }

    public void a() {
    }

    public String b() {
        return Long.toString(this.d);
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.e;
    }

    public long e() {
        return this.f;
    }

    public long f() {
        return this.g;
    }

    public synchronized long g() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (jElapsedRealtime <= this.h) {
            jElapsedRealtime = this.h + 1;
            this.h = jElapsedRealtime;
        }
        this.h = jElapsedRealtime;
        return this.h;
    }

    public synchronized void a(String str) {
        this.i = str;
    }

    public synchronized void b(String str) {
        this.j = str;
    }

    public synchronized String h() {
        return this.i;
    }

    public synchronized String i() {
        return this.j;
    }

    public synchronized void a(String str, String str2) {
        this.k.put(str, str2);
    }

    public synchronized Map<String, String> j() {
        return this.k;
    }
}
