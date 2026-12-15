package com.flurry.sdk;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class lr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f432a = lr.class.getSimpleName();
    PrintStream h;
    PrintWriter i;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            if (this.h != null) {
                th.printStackTrace(this.h);
            } else if (this.i != null) {
                th.printStackTrace(this.i);
            } else {
                th.printStackTrace();
            }
            kc.a(6, f432a, "", th);
        }
    }
}
