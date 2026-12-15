package com.google.android.gms.games.internal.events;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class EventIncrementManager {
    private final AtomicReference<EventIncrementCache> zzahT = new AtomicReference<>();

    public void flush() {
        EventIncrementCache eventIncrementCache = this.zzahT.get();
        if (eventIncrementCache != null) {
            eventIncrementCache.flush();
        }
    }

    protected abstract EventIncrementCache zznM();

    public void zzp(String str, int i) {
        EventIncrementCache eventIncrementCacheZznM = this.zzahT.get();
        if (eventIncrementCacheZznM == null) {
            eventIncrementCacheZznM = zznM();
            if (!this.zzahT.compareAndSet(null, eventIncrementCacheZznM)) {
                eventIncrementCacheZznM = this.zzahT.get();
            }
        }
        eventIncrementCacheZznM.zzz(str, i);
    }
}
