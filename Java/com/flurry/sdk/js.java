package com.flurry.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class js {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static js f342a;
    private static final String b = js.class.getSimpleName();
    private Object c;

    public static synchronized js a() {
        if (f342a == null) {
            f342a = new js();
        }
        return f342a;
    }

    public static synchronized void b() {
        if (f342a != null) {
            f342a.f();
        }
        f342a = null;
    }

    private js() {
        e();
    }

    public boolean c() {
        return this.c != null;
    }

    @TargetApi(14)
    private void e() {
        if (Build.VERSION.SDK_INT >= 14 && this.c == null) {
            Context contextC = jo.a().c();
            if (contextC instanceof Application) {
                this.c = new Application.ActivityLifecycleCallbacks() { // from class: com.flurry.sdk.js.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        kc.a(3, js.b, "onActivityCreated for activity:" + activity);
                        a(activity, jr.a.kCreated);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                        kc.a(3, js.b, "onActivityStarted for activity:" + activity);
                        a(activity, jr.a.kStarted);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        kc.a(3, js.b, "onActivityResumed for activity:" + activity);
                        a(activity, jr.a.kResumed);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        kc.a(3, js.b, "onActivityPaused for activity:" + activity);
                        a(activity, jr.a.kPaused);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                        kc.a(3, js.b, "onActivityStopped for activity:" + activity);
                        a(activity, jr.a.kStopped);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        kc.a(3, js.b, "onActivitySaveInstanceState for activity:" + activity);
                        a(activity, jr.a.kSaveState);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        kc.a(3, js.b, "onActivityDestroyed for activity:" + activity);
                        a(activity, jr.a.kDestroyed);
                    }

                    protected void a(Activity activity, jr.a aVar) {
                        jr jrVar = new jr();
                        jrVar.f340a = activity;
                        jrVar.b = aVar;
                        jrVar.b();
                    }
                };
                ((Application) contextC).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) this.c);
            }
        }
    }

    @TargetApi(14)
    private void f() {
        if (Build.VERSION.SDK_INT >= 14 && this.c != null) {
            Context contextC = jo.a().c();
            if (contextC instanceof Application) {
                ((Application) contextC).unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) this.c);
                this.c = null;
            }
        }
    }
}
