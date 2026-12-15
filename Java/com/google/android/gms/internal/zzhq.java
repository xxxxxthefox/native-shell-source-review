package com.google.android.gms.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzhq<T> implements Future<T> {
    private final Object zznh = new Object();
    private T zzzt = null;
    private boolean zzzu = false;
    private boolean zzsg = false;

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        boolean z = false;
        if (mayInterruptIfRunning) {
            synchronized (this.zznh) {
                if (!this.zzzu) {
                    this.zzsg = true;
                    this.zzzu = true;
                    this.zznh.notifyAll();
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        T t;
        synchronized (this.zznh) {
            if (!this.zzzu) {
                try {
                    this.zznh.wait();
                } catch (InterruptedException e) {
                }
            }
            if (this.zzsg) {
                throw new CancellationException("CallbackFuture was cancelled.");
            }
            t = this.zzzt;
        }
        return t;
    }

    @Override // java.util.concurrent.Future
    public T get(long timeout, TimeUnit unit) throws TimeoutException {
        T t;
        synchronized (this.zznh) {
            if (!this.zzzu) {
                try {
                    long millis = unit.toMillis(timeout);
                    if (millis != 0) {
                        this.zznh.wait(millis);
                    }
                } catch (InterruptedException e) {
                }
            }
            if (!this.zzzu) {
                throw new TimeoutException("CallbackFuture timed out.");
            }
            if (this.zzsg) {
                throw new CancellationException("CallbackFuture was cancelled.");
            }
            t = this.zzzt;
        }
        return t;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzsg;
        }
        return z;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzzu;
        }
        return z;
    }

    public void zzb(T t) {
        synchronized (this.zznh) {
            if (this.zzzu) {
                throw new IllegalStateException("Provided CallbackFuture with multiple values.");
            }
            this.zzzu = true;
            this.zzzt = t;
            this.zznh.notifyAll();
        }
    }
}
