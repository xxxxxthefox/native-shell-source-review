package com.google.android.gms.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzkv<K, V> {
    private int size;
    private final LinkedHashMap<K, V> zzQA;
    private int zzQB;
    private int zzQC;
    private int zzQD;
    private int zzQE;
    private int zzQF;
    private int zzQG;

    public zzkv(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.zzQB = i;
        this.zzQA = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int zzc(K k, V v) {
        int iSizeOf = sizeOf(k, v);
        if (iSizeOf < 0) {
            throw new IllegalStateException("Negative size: " + k + "=" + v);
        }
        return iSizeOf;
    }

    protected V create(K key) {
        return null;
    }

    protected void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final V get(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.zzQA.get(k);
            if (v != null) {
                this.zzQF++;
                return v;
            }
            this.zzQG++;
            V vCreate = create(k);
            if (vCreate == null) {
                return null;
            }
            synchronized (this) {
                this.zzQD++;
                vPut = this.zzQA.put(k, vCreate);
                if (vPut != null) {
                    this.zzQA.put(k, vPut);
                } else {
                    this.size += zzc(k, vCreate);
                }
            }
            if (vPut != null) {
                entryRemoved(false, k, vCreate, vPut);
                return vPut;
            }
            trimToSize(this.zzQB);
            return vCreate;
        }
    }

    public final V put(K key, V value) {
        V vPut;
        if (key == null || value == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.zzQC++;
            this.size += zzc(key, value);
            vPut = this.zzQA.put(key, value);
            if (vPut != null) {
                this.size -= zzc(key, vPut);
            }
        }
        if (vPut != null) {
            entryRemoved(false, key, vPut, value);
        }
        trimToSize(this.zzQB);
        return vPut;
    }

    public final synchronized int size() {
        return this.size;
    }

    protected int sizeOf(K key, V value) {
        return 1;
    }

    public final synchronized String toString() {
        String str;
        synchronized (this) {
            int i = this.zzQF + this.zzQG;
            str = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.zzQB), Integer.valueOf(this.zzQF), Integer.valueOf(this.zzQG), Integer.valueOf(i != 0 ? (this.zzQF * 100) / i : 0));
        }
        return str;
    }

    public void trimToSize(int maxSize) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.size < 0 || (this.zzQA.isEmpty() && this.size != 0)) {
                    break;
                }
                if (this.size <= maxSize || this.zzQA.isEmpty()) {
                    return;
                }
                Map.Entry<K, V> next = this.zzQA.entrySet().iterator().next();
                key = next.getKey();
                value = next.getValue();
                this.zzQA.remove(key);
                this.size -= zzc(key, value);
                this.zzQE++;
            }
            entryRemoved(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }
}
