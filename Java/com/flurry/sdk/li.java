package com.flurry.sdk;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class li implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadGroup f425a;
    private final int b;

    public li(String str, int i) {
        this.f425a = new ThreadGroup(str);
        this.b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f425a, runnable);
        thread.setName(this.f425a.getName() + ":" + thread.getId());
        thread.setPriority(this.b);
        return thread;
    }
}
