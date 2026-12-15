package com.google.android.gms.tagmanager;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
class zzl<K, V> {
    final zza<K, V> zzaxu = new zza<K, V>() { // from class: com.google.android.gms.tagmanager.zzl.1
        @Override // com.google.android.gms.tagmanager.zzl.zza
        public int sizeOf(K key, V value) {
            return 1;
        }
    };

    public interface zza<K, V> {
        int sizeOf(K k, V v);
    }

    public zzk<K, V> zza(int i, zza<K, V> zzaVar) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        return zzsF() < 12 ? new zzcv(i, zzaVar) : new zzaz(i, zzaVar);
    }

    int zzsF() {
        return Build.VERSION.SDK_INT;
    }
}
