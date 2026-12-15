package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzjs extends zzjt {
    protected final Handler mHandler;
    protected final long zzKa;
    protected final Runnable zzKb;
    protected boolean zzKc;

    private class zza implements Runnable {
        private zza() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zzjs.this.zzKc = false;
            zzjs.this.zzK(zzjs.this.zzo(SystemClock.elapsedRealtime()));
        }
    }

    public zzjs(String str, String str2, String str3, long j) {
        super(str, str2, str3);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.zzKb = new zza();
        this.zzKa = j;
        zzK(false);
    }

    protected final void zzK(boolean z) {
        if (this.zzKc != z) {
            this.zzKc = z;
            if (z) {
                this.mHandler.postDelayed(this.zzKb, this.zzKa);
            } else {
                this.mHandler.removeCallbacks(this.zzKb);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zzhm() {
        zzK(false);
    }

    protected abstract boolean zzo(long j);
}
