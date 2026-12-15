package com.flurry.sdk;

import android.content.Context;
import com.flurry.android.FlurryEventRecordStatus;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class hi implements kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f211a = hi.class.getSimpleName();
    private id b;
    private iv c;
    private Cif d;

    public static synchronized hi a() {
        return (hi) jo.a().a(hi.class);
    }

    @Override // com.flurry.sdk.kf
    public void a(Context context) {
        lb.a(iy.class);
        this.c = new iv();
        this.b = new id();
        this.d = new Cif();
        b(context);
    }

    private void b(Context context) {
        if (!lp.a(context, "android.permission.INTERNET")) {
            kc.b(f211a, "Application must declare permission: android.permission.INTERNET");
        }
        if (!lp.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            kc.e(f211a, "It is highly recommended that the application declare permission: android.permission.ACCESS_NETWORK_STATE");
        }
    }

    @Override // com.flurry.sdk.kf
    public void b() {
        if (this.d != null) {
            this.d.c();
            this.d = null;
        }
        if (this.c != null) {
            this.c.a();
            this.c = null;
        }
        if (this.b != null) {
            this.b.a();
            this.b = null;
        }
        lb.b(iy.class);
    }

    public id c() {
        return this.b;
    }

    public iv d() {
        return this.c;
    }

    public Cif e() {
        return this.d;
    }

    public void f() {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a();
        }
    }

    public FlurryEventRecordStatus a(String str) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, (Map<String, String>) null, false);
        }
        return flurryEventRecordStatus;
    }

    public FlurryEventRecordStatus a(String str, Map<String, String> map) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, map, false);
        }
        return flurryEventRecordStatus;
    }

    public FlurryEventRecordStatus a(String str, String str2, Map<String, String> map) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, str2, map, false);
        }
        return flurryEventRecordStatus;
    }

    public FlurryEventRecordStatus b(String str, String str2, Map<String, String> map) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, ja.a(str2), map, false);
        }
        return flurryEventRecordStatus;
    }

    public FlurryEventRecordStatus a(String str, boolean z) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, (Map<String, String>) null, z);
        }
        return flurryEventRecordStatus;
    }

    public FlurryEventRecordStatus a(String str, Map<String, String> map, boolean z) {
        iy iyVarH = h();
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (iyVarH != null) {
            return iyVarH.a(str, map, z);
        }
        return flurryEventRecordStatus;
    }

    public void b(String str) {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, (Map<String, String>) null);
        }
    }

    public void b(String str, Map<String, String> map) {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, map);
        }
    }

    @Deprecated
    public void a(String str, String str2, String str3) {
        StackTraceElement[] stackTraceElementArr;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null || stackTrace.length <= 2) {
            stackTraceElementArr = stackTrace;
        } else {
            stackTraceElementArr = new StackTraceElement[stackTrace.length - 2];
            System.arraycopy(stackTrace, 2, stackTraceElementArr, 0, stackTraceElementArr.length);
        }
        Throwable th = new Throwable(str2);
        th.setStackTrace(stackTraceElementArr);
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, str2, str3, th);
        }
    }

    public void a(String str, String str2, Throwable th) {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, str2, th.getClass().getName(), th);
        }
    }

    public void c(String str) {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, (Map<String, String>) null, false);
        }
    }

    public void c(String str, Map<String, String> map) {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.a(str, map, false);
        }
    }

    public void g() {
        iy iyVarH = h();
        if (iyVarH != null) {
            iyVarH.b();
        }
    }

    private iy h() {
        return a(ld.a().e());
    }

    private iy a(lb lbVar) {
        if (lbVar == null) {
            return null;
        }
        return (iy) lbVar.c(iy.class);
    }
}
