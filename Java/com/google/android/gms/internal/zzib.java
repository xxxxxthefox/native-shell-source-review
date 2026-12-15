package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzib<T> implements zzia<T> {
    private final Object zznh = new Object();
    protected int zzrX = 0;
    protected final BlockingQueue<zzib<T>.zza> zzzL = new LinkedBlockingQueue();
    protected T zzzM;

    class zza {
        public final zzia.zzd<T> zzzN;
        public final zzia.zza zzzO;

        public zza(zzia.zzd<T> zzdVar, zzia.zza zzaVar) {
            this.zzzN = zzdVar;
            this.zzzO = zzaVar;
        }
    }

    @Override // com.google.android.gms.internal.zzia
    public int getStatus() {
        return this.zzrX;
    }

    @Override // com.google.android.gms.internal.zzia
    public void reject() {
        synchronized (this.zznh) {
            if (this.zzrX != 0) {
                throw new UnsupportedOperationException();
            }
            this.zzrX = -1;
            Iterator it = this.zzzL.iterator();
            while (it.hasNext()) {
                ((zza) it.next()).zzzO.run();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzia
    public void zza(zzia.zzd<T> zzdVar, zzia.zza zzaVar) {
        synchronized (this.zznh) {
            if (this.zzrX == 1) {
                zzdVar.zza(this.zzzM);
            } else if (this.zzrX == -1) {
                zzaVar.run();
            } else if (this.zzrX == 0) {
                this.zzzL.add(new zza(zzdVar, zzaVar));
            }
        }
    }

    @Override // com.google.android.gms.internal.zzia
    public void zzc(T t) {
        synchronized (this.zznh) {
            if (this.zzrX != 0) {
                throw new UnsupportedOperationException();
            }
            this.zzzM = t;
            this.zzrX = 1;
            Iterator it = this.zzzL.iterator();
            while (it.hasNext()) {
                ((zza) it.next()).zzzN.zza(t);
            }
        }
    }
}
