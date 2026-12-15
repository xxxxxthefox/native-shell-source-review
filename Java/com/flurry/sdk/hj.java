package com.flurry.sdk;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class hj {
    private static final String b = hj.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f212a;
    private final hk c;
    private final File d;
    private String e;

    public hj() {
        this(jo.a().c());
    }

    public hj(Context context) {
        this.c = new hk();
        this.d = context.getFileStreamPath(".flurryinstallreceiver.");
        kc.a(3, b, "Referrer file name if it exists:  " + this.d);
    }

    public synchronized void a() {
        this.d.delete();
        this.e = null;
        this.f212a = true;
    }

    public synchronized Map<String, List<String>> a(boolean z) {
        Map<String, List<String>> mapA;
        c();
        mapA = this.c.a(this.e);
        if (z) {
            a();
        }
        return mapA;
    }

    public synchronized String b() {
        c();
        return this.e;
    }

    public synchronized void a(String str) {
        this.f212a = true;
        b(str);
        d();
    }

    private void b(String str) {
        if (str != null) {
            this.e = str;
        }
    }

    private void c() throws Throwable {
        if (!this.f212a) {
            this.f212a = true;
            kc.a(4, b, "Loading referrer info from file: " + this.d.getAbsolutePath());
            String strC = lo.c(this.d);
            kc.a(b, "Referrer file contents: " + strC);
            b(strC);
        }
    }

    private void d() throws Throwable {
        lo.a(this.d, this.e);
    }
}
