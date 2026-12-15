package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public abstract class zzhl {
    private final Runnable zzmG = new Runnable() { // from class: com.google.android.gms.internal.zzhl.1
        @Override // java.lang.Runnable
        public final void run() {
            zzhl.this.zzzi = Thread.currentThread();
            zzhl.this.zzdw();
        }
    };
    private volatile Thread zzzi;

    public final void cancel() {
        onStop();
        if (this.zzzi != null) {
            this.zzzi.interrupt();
        }
    }

    public abstract void onStop();

    public final void start() {
        zzhn.zzb(this.zzmG);
    }

    public abstract void zzdw();

    public final void zzeq() {
        zzhn.zza(1, this.zzmG);
    }
}
