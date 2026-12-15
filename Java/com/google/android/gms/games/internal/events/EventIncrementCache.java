package com.google.android.gms.games.internal.events;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class EventIncrementCache {
    private Handler zzahO;
    private boolean zzahP;
    private int zzahR;
    final Object zzahN = new Object();
    private HashMap<String, AtomicInteger> zzahQ = new HashMap<>();

    public EventIncrementCache(Looper looper, int flushIntervalMillis) {
        this.zzahO = new Handler(looper);
        this.zzahR = flushIntervalMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzog() {
        synchronized (this.zzahN) {
            this.zzahP = false;
            flush();
        }
    }

    public void flush() {
        synchronized (this.zzahN) {
            for (Map.Entry<String, AtomicInteger> entry : this.zzahQ.entrySet()) {
                zzs(entry.getKey(), entry.getValue().get());
            }
            this.zzahQ.clear();
        }
    }

    protected abstract void zzs(String str, int i);

    public void zzz(String str, int i) {
        synchronized (this.zzahN) {
            if (!this.zzahP) {
                this.zzahP = true;
                this.zzahO.postDelayed(new Runnable() { // from class: com.google.android.gms.games.internal.events.EventIncrementCache.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EventIncrementCache.this.zzog();
                    }
                }, this.zzahR);
            }
            AtomicInteger atomicInteger = this.zzahQ.get(str);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
                this.zzahQ.put(str, atomicInteger);
            }
            atomicInteger.addAndGet(i);
        }
    }
}
