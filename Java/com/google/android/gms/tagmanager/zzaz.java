package com.google.android.gms.tagmanager;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
class zzaz<K, V> implements zzk<K, V> {
    private LruCache<K, V> zzazc;

    zzaz(int i, final zzl.zza<K, V> zzaVar) {
        this.zzazc = new LruCache<K, V>(i) { // from class: com.google.android.gms.tagmanager.zzaz.1
            @Override // android.util.LruCache
            protected int sizeOf(K key, V value) {
                return zzaVar.sizeOf(key, value);
            }
        };
    }

    @Override // com.google.android.gms.tagmanager.zzk
    public V get(K key) {
        return this.zzazc.get(key);
    }

    @Override // com.google.android.gms.tagmanager.zzk
    public void zze(K k, V v) {
        this.zzazc.put(k, v);
    }
}
