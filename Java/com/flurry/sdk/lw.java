package com.flurry.sdk;

/* JADX INFO: loaded from: classes.dex */
public class lw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f438a = lw.class.getSimpleName();
    private static boolean b;

    public static synchronized void a() {
        if (!b) {
            ke.a(jb.class, 10);
            try {
                ke.a(hi.class, 10);
            } catch (NoClassDefFoundError e) {
                kc.a(3, f438a, "Analytics module not available");
            }
            try {
                ke.a(lu.class, 10);
            } catch (NoClassDefFoundError e2) {
                kc.a(3, f438a, "Crash module not available");
            }
            try {
                ke.a(i.class, 10);
            } catch (NoClassDefFoundError e3) {
                kc.a(3, f438a, "Ads module not available");
            }
            b = true;
        }
    }
}
