package com.google.android.gms.common.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public final class zze<L> {
    private volatile L mListener;
    private final zze<L>.zza zzNk;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            zzx.zzO(msg.what == 1);
            zze.this.zzb((zzb) msg.obj);
        }
    }

    public interface zzb<L> {
        void zze(L l);

        void zzhX();
    }

    zze(Looper looper, L l) {
        this.zzNk = new zza(looper);
        this.mListener = (L) zzx.zzb(l, "Listener must not be null");
    }

    public void clear() {
        this.mListener = null;
    }

    public void zza(zzb<? super L> zzbVar) {
        zzx.zzb(zzbVar, "Notifier must not be null");
        this.zzNk.sendMessage(this.zzNk.obtainMessage(1, zzbVar));
    }

    void zzb(zzb<? super L> zzbVar) {
        L l = this.mListener;
        if (l == null) {
            zzbVar.zzhX();
            return;
        }
        try {
            zzbVar.zze(l);
        } catch (RuntimeException e) {
            zzbVar.zzhX();
            throw e;
        }
    }
}
