package com.flurry.sdk;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ld implements lh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ld f415a;
    private static final String b = ld.class.getSimpleName();
    private long f;
    private long g;
    private lb h;
    private final Map<Context, lb> c = new WeakHashMap();
    private final le d = new le();
    private final Object e = new Object();
    private jx<lf> i = new jx<lf>() { // from class: com.flurry.sdk.ld.1
        @Override // com.flurry.sdk.jx
        public void a(lf lfVar) {
            ld.this.i();
        }
    };
    private jx<jr> j = new jx<jr>() { // from class: com.flurry.sdk.ld.2
        @Override // com.flurry.sdk.jx
        public void a(jr jrVar) {
            switch (AnonymousClass5.f420a[jrVar.b.ordinal()]) {
                case 1:
                    kc.a(3, ld.b, "Automatic onStartSession for context:" + jrVar.f340a);
                    ld.this.e(jrVar.f340a);
                    break;
                case 2:
                    kc.a(3, ld.b, "Automatic onEndSession for context:" + jrVar.f340a);
                    ld.this.d(jrVar.f340a);
                    break;
                case 3:
                    kc.a(3, ld.b, "Automatic onEndSession (destroyed) for context:" + jrVar.f340a);
                    ld.this.d(jrVar.f340a);
                    break;
            }
        }
    };

    public static synchronized ld a() {
        if (f415a == null) {
            f415a = new ld();
        }
        return f415a;
    }

    public static synchronized void b() {
        if (f415a != null) {
            jy.a().a(f415a.i);
            jy.a().a(f415a.j);
            lg.a().b("ContinueSessionMillis", (lh.a) f415a);
        }
        f415a = null;
    }

    /* JADX INFO: renamed from: com.flurry.sdk.ld$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f420a = new int[jr.a.values().length];

        static {
            try {
                f420a[jr.a.kStarted.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f420a[jr.a.kStopped.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f420a[jr.a.kDestroyed.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    private ld() {
        lg lgVarA = lg.a();
        this.f = 0L;
        this.g = ((Long) lgVarA.a("ContinueSessionMillis")).longValue();
        lgVarA.a("ContinueSessionMillis", (lh.a) this);
        kc.a(4, b, "initSettings, ContinueSessionMillis = " + this.g);
        jy.a().a("com.flurry.android.sdk.ActivityLifecycleEvent", this.j);
        jy.a().a("com.flurry.android.sdk.FlurrySessionTimerEvent", this.i);
    }

    public long c() {
        return this.f;
    }

    public synchronized int d() {
        return this.c.size();
    }

    public lb e() {
        lb lbVar;
        synchronized (this.e) {
            lbVar = this.h;
        }
        return lbVar;
    }

    private void a(lb lbVar) {
        synchronized (this.e) {
            this.h = lbVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(lb lbVar) {
        synchronized (this.e) {
            if (this.h == lbVar) {
                this.h = null;
            }
        }
    }

    public synchronized void a(Context context) {
        if ((context instanceof Activity) && js.a().c()) {
            kc.a(3, b, "bootstrap for context:" + context);
            e(context);
        }
    }

    public synchronized void b(Context context) {
        if (!js.a().c() || !(context instanceof Activity)) {
            kc.a(3, b, "Manual onStartSession for context:" + context);
            e(context);
        }
    }

    public synchronized void c(Context context) {
        if (!js.a().c() || !(context instanceof Activity)) {
            kc.a(3, b, "Manual onEndSession for context:" + context);
            d(context);
        }
    }

    public synchronized boolean f() {
        boolean z;
        if (e() == null) {
            kc.a(2, b, "Session not found. No active session");
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public synchronized void g() {
        for (Map.Entry<Context, lb> entry : this.c.entrySet()) {
            lc lcVar = new lc();
            lcVar.f413a = new WeakReference<>(entry.getKey());
            lcVar.b = entry.getValue();
            lcVar.c = lc.a.END;
            lcVar.d = jb.a().d();
            lcVar.b();
        }
        this.c.clear();
        jo.a().b(new lr() { // from class: com.flurry.sdk.ld.3
            @Override // com.flurry.sdk.lr
            public void a() {
                ld.this.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e(Context context) {
        if (this.c.get(context) != null) {
            if (js.a().c()) {
                kc.a(3, b, "Session already started with context:" + context);
            } else {
                kc.e(b, "Session already started with context:" + context);
            }
        } else {
            this.d.a();
            lb lbVarE = e();
            if (lbVarE == null) {
                lbVarE = new lb();
                kc.e(b, "Flurry session started for context:" + context);
                lc lcVar = new lc();
                lcVar.f413a = new WeakReference<>(context);
                lcVar.b = lbVarE;
                lcVar.c = lc.a.CREATE;
                lcVar.b();
            }
            this.c.put(context, lbVarE);
            a(lbVarE);
            kc.e(b, "Flurry session resumed for context:" + context);
            lc lcVar2 = new lc();
            lcVar2.f413a = new WeakReference<>(context);
            lcVar2.b = lbVarE;
            lcVar2.c = lc.a.START;
            lcVar2.b();
            this.f = 0L;
        }
    }

    synchronized void d(Context context) {
        lb lbVarRemove = this.c.remove(context);
        if (lbVarRemove == null) {
            if (js.a().c()) {
                kc.a(3, b, "Session cannot be ended, session not found for context:" + context);
            } else {
                kc.e(b, "Session cannot be ended, session not found for context:" + context);
            }
        } else {
            kc.e(b, "Flurry session paused for context:" + context);
            lc lcVar = new lc();
            lcVar.f413a = new WeakReference<>(context);
            lcVar.b = lbVarRemove;
            lcVar.d = jb.a().d();
            lcVar.c = lc.a.END;
            lcVar.b();
            if (d() == 0) {
                this.d.a(this.g);
                this.f = System.currentTimeMillis();
            } else {
                this.f = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        int iD = d();
        if (iD > 0) {
            kc.a(5, b, "Session cannot be finalized, sessionContextCount:" + iD);
        } else {
            final lb lbVarE = e();
            if (lbVarE == null) {
                kc.a(5, b, "Session cannot be finalized, current session not found");
            } else {
                kc.e(b, "Flurry session ended");
                lc lcVar = new lc();
                lcVar.b = lbVarE;
                lcVar.c = lc.a.FINALIZE;
                lcVar.d = jb.a().d();
                lcVar.b();
                jo.a().b(new lr() { // from class: com.flurry.sdk.ld.4
                    @Override // com.flurry.sdk.lr
                    public void a() {
                        ld.this.b(lbVarE);
                    }
                });
            }
        }
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        if (str.equals("ContinueSessionMillis")) {
            this.g = ((Long) obj).longValue();
            kc.a(4, b, "onSettingUpdate, ContinueSessionMillis = " + this.g);
        } else {
            kc.a(6, b, "onSettingUpdate internal error!");
        }
    }
}
