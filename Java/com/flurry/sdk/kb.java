package com.flurry.sdk;

import com.flurry.sdk.ls;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class kb<T extends ls> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f351a = kb.class.getSimpleName();
    private final jt<Object, T> b = new jt<>();
    private final HashMap<T, Object> c = new HashMap<>();
    private final HashMap<T, Future<?>> d = new HashMap<>();
    private final ThreadPoolExecutor e;

    public kb(String str, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        this.e = new ThreadPoolExecutor(i, i2, j, timeUnit, blockingQueue) { // from class: com.flurry.sdk.kb.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void beforeExecute(Thread thread, Runnable runnable) {
                super.beforeExecute(thread, runnable);
                final ls lsVarA = kb.this.a(runnable);
                if (lsVarA != null) {
                    new lr() { // from class: com.flurry.sdk.kb.1.1
                        @Override // com.flurry.sdk.lr
                        public void a() {
                            lsVarA.o();
                        }
                    }.run();
                }
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                final ls lsVarA = kb.this.a(runnable);
                if (lsVarA != null) {
                    synchronized (kb.this.d) {
                        kb.this.d.remove(lsVarA);
                    }
                    kb.this.b(lsVarA);
                    new lr() { // from class: com.flurry.sdk.kb.1.2
                        @Override // com.flurry.sdk.lr
                        public void a() {
                            lsVarA.p();
                        }
                    }.run();
                }
            }

            @Override // java.util.concurrent.AbstractExecutorService
            protected <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
                throw new UnsupportedOperationException("Callable not supported");
            }

            @Override // java.util.concurrent.AbstractExecutorService
            protected <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
                ka kaVar = new ka(runnable, v);
                synchronized (kb.this.d) {
                    kb.this.d.put((ls) runnable, kaVar);
                }
                return kaVar;
            }
        };
        this.e.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy() { // from class: com.flurry.sdk.kb.2
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                final ls lsVarA = kb.this.a(runnable);
                if (lsVarA != null) {
                    synchronized (kb.this.d) {
                        kb.this.d.remove(lsVarA);
                    }
                    kb.this.b(lsVarA);
                    new lr() { // from class: com.flurry.sdk.kb.2.1
                        @Override // com.flurry.sdk.lr
                        public void a() {
                            lsVarA.q();
                        }
                    }.run();
                }
            }
        });
        this.e.setThreadFactory(new li(str, 1));
    }

    public synchronized void a(Object obj, T t) {
        if (obj != null && t != null) {
            b(obj, t);
            this.e.submit(t);
        }
    }

    public synchronized void a(Object obj) {
        if (obj != null) {
            HashSet hashSet = new HashSet();
            hashSet.addAll(this.b.a(obj));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                a((ls) it.next());
            }
        }
    }

    public synchronized void a(final T t) {
        Future<?> futureRemove;
        if (t != null) {
            synchronized (this.d) {
                futureRemove = this.d.remove(t);
            }
            b((ls) t);
            if (futureRemove != null) {
                futureRemove.cancel(true);
            }
            new lr() { // from class: com.flurry.sdk.kb.3
                @Override // com.flurry.sdk.lr
                public void a() {
                    t.m();
                }
            }.run();
        }
    }

    public synchronized void c() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.b.c());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public synchronized long b(Object obj) {
        return obj == null ? 0L : this.b.a(obj).size();
    }

    private synchronized void b(Object obj, T t) {
        this.b.a(obj, t);
        this.c.put(t, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(T t) {
        c(this.c.get(t), t);
    }

    private synchronized void c(Object obj, T t) {
        this.b.b(obj, t);
        this.c.remove(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public T a(Runnable runnable) {
        if (runnable instanceof ka) {
            return (T) ((ka) runnable).a();
        }
        if (runnable instanceof ls) {
            return (T) runnable;
        }
        kc.a(6, f351a, "Unknown runnable class: " + runnable.getClass().getName());
        return null;
    }
}
