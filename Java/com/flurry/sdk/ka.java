package com.flurry.sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class ka<V> extends FutureTask<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Callable<V>> f350a;
    private final WeakReference<Runnable> b;

    public ka(Runnable runnable, V v) {
        super(runnable, v);
        this.f350a = new WeakReference<>(null);
        this.b = new WeakReference<>(runnable);
    }

    public Runnable a() {
        return this.b.get();
    }
}
