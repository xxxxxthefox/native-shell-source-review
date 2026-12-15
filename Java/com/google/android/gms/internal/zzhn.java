package com.google.android.gms.internal;

import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzhn {
    private static final ThreadFactory zzzk = new ThreadFactory() { // from class: com.google.android.gms.internal.zzhn.4
        private final AtomicInteger zzzp = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AdWorker #" + this.zzzp.getAndIncrement());
        }
    };
    private static final ExecutorService zzzl = Executors.newFixedThreadPool(10, zzzk);
    private static final ExecutorService zzzm = Executors.newFixedThreadPool(5, zzzk);

    public static <T> Future<T> submit(Callable<T> callable) {
        return zza(zzzl, callable);
    }

    public static Future<Void> zza(int i, final Runnable runnable) {
        return i == 1 ? zza(zzzm, new Callable<Void>() { // from class: com.google.android.gms.internal.zzhn.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: zzer, reason: merged with bridge method [inline-methods] */
            public Void call() {
                runnable.run();
                return null;
            }
        }) : zza(zzzl, new Callable<Void>() { // from class: com.google.android.gms.internal.zzhn.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: zzer, reason: merged with bridge method [inline-methods] */
            public Void call() {
                runnable.run();
                return null;
            }
        });
    }

    public static <T> Future<T> zza(ExecutorService executorService, final Callable<T> callable) {
        try {
            return executorService.submit(new Callable<T>() { // from class: com.google.android.gms.internal.zzhn.3
                @Override // java.util.concurrent.Callable
                public T call() throws Exception {
                    try {
                        Process.setThreadPriority(10);
                        return (T) callable.call();
                    } catch (Exception e) {
                        zzab.zzaP().zze(e);
                        throw e;
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            zzhx.zzd("Thread execution is rejected.", e);
            return new zzhr(null);
        }
    }

    public static Future<Void> zzb(Runnable runnable) {
        return zza(0, runnable);
    }
}
