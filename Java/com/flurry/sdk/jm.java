package com.flurry.sdk;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class jm extends kb<kl> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jm f331a = null;

    public static synchronized jm a() {
        if (f331a == null) {
            f331a = new jm();
        }
        return f331a;
    }

    public static synchronized void b() {
        if (f331a != null) {
            f331a.c();
        }
        f331a = null;
    }

    protected jm() {
        super(jm.class.getName(), 0, 5, 5000L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new jz()));
    }
}
