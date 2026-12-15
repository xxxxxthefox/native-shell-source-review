package com.google.android.gms.tagmanager;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzcv<K, V> implements zzk<K, V> {
    private final Map<K, V> zzaAI = new HashMap();
    private final int zzaAJ;
    private final zzl.zza<K, V> zzaAK;
    private int zzaAL;

    zzcv(int i, zzl.zza<K, V> zzaVar) {
        this.zzaAJ = i;
        this.zzaAK = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzk
    public synchronized V get(K key) {
        return this.zzaAI.get(key);
    }

    @Override // com.google.android.gms.tagmanager.zzk
    public synchronized void zze(K k, V v) {
        try {
            if (k == null || v == null) {
                throw new NullPointerException("key == null || value == null");
            }
            this.zzaAL += this.zzaAK.sizeOf(k, v);
            if (this.zzaAL > this.zzaAJ) {
                Iterator<Map.Entry<K, V>> it = this.zzaAI.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<K, V> next = it.next();
                    this.zzaAL -= this.zzaAK.sizeOf(next.getKey(), next.getValue());
                    it.remove();
                    if (this.zzaAL <= this.zzaAJ) {
                        break;
                    }
                }
            }
            this.zzaAI.put(k, v);
        } catch (Throwable th) {
            throw th;
        }
    }
}
