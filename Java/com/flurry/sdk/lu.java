package com.flurry.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class lu implements kf, lh.a, Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f435a = lu.class.getSimpleName();
    private boolean b;

    @Override // com.flurry.sdk.kf
    public void a(Context context) {
        lg lgVarA = lg.a();
        this.b = ((Boolean) lgVarA.a("CaptureUncaughtExceptions")).booleanValue();
        lgVarA.a("CaptureUncaughtExceptions", (lh.a) this);
        kc.a(4, f435a, "initSettings, CrashReportingEnabled = " + this.b);
        lv.a().a(this);
    }

    @Override // com.flurry.sdk.kf
    public void b() {
        lv.b();
        lg.a().b("CaptureUncaughtExceptions", (lh.a) this);
    }

    @Override // com.flurry.sdk.lh.a
    public void a(String str, Object obj) {
        if (str.equals("CaptureUncaughtExceptions")) {
            this.b = ((Boolean) obj).booleanValue();
            kc.a(4, f435a, "onSettingUpdate, CrashReportingEnabled = " + this.b);
        } else {
            kc.a(6, f435a, "onSettingUpdate internal error!");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        th.printStackTrace();
        if (this.b) {
            String message = "";
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                StringBuilder sb = new StringBuilder();
                if (th.getMessage() != null) {
                    sb.append(" (" + th.getMessage() + ")\n");
                }
                message = sb.toString();
            } else if (th.getMessage() != null) {
                message = th.getMessage();
            }
            hi.a().a("uncaught", message, th);
        }
        ld.a().g();
        jg.a().d();
    }
}
