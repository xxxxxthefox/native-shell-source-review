package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class jo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jo f337a;
    private static final String b = jo.class.getSimpleName();
    private final Context c;
    private final Handler e;
    private final String g;
    private final ke h;
    private final Handler d = new Handler(Looper.getMainLooper());
    private final HandlerThread f = new HandlerThread("FlurryAgent");

    public static jo a() {
        return f337a;
    }

    public static synchronized void a(Context context, String str) {
        if (f337a != null) {
            if (!f337a.d().equals(str)) {
                throw new IllegalStateException("Only one API key per application is supported!");
            }
        } else {
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("API key must be specified");
            }
            f337a = new jo(context, str);
            f337a.a(context);
        }
    }

    public static synchronized void b() {
        if (f337a != null) {
            f337a.h();
            f337a = null;
        }
    }

    private jo(Context context, String str) {
        this.c = context.getApplicationContext();
        this.f.start();
        this.e = new Handler(this.f.getLooper());
        this.g = str;
        this.h = new ke();
    }

    private void h() {
        i();
        this.f.quit();
    }

    private void a(Context context) {
        this.h.a(context);
    }

    private void i() {
        this.h.a();
    }

    public Context c() {
        return this.c;
    }

    public String d() {
        return this.g;
    }

    public PackageManager e() {
        return this.c.getPackageManager();
    }

    public Handler f() {
        return this.d;
    }

    public void a(Runnable runnable) {
        if (runnable != null) {
            this.d.post(runnable);
        }
    }

    public void a(Runnable runnable, long j) {
        if (runnable != null) {
            this.d.postDelayed(runnable, j);
        }
    }

    public Handler g() {
        return this.e;
    }

    public void b(Runnable runnable) {
        if (runnable != null) {
            this.e.post(runnable);
        }
    }

    public void b(Runnable runnable, long j) {
        if (runnable != null) {
            this.e.postDelayed(runnable, j);
        }
    }

    public void c(Runnable runnable) {
        if (runnable != null) {
            this.e.removeCallbacks(runnable);
        }
    }

    public kf a(Class<? extends kf> cls) {
        return this.h.a(cls);
    }
}
