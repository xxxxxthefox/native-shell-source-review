package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class zzvv {
    private boolean mClosed;
    private final ScheduledExecutorService zzasc;
    private String zzaya;
    private ScheduledFuture<?> zzazR;

    public zzvv() {
        this(Executors.newSingleThreadScheduledExecutor());
    }

    public zzvv(String str) {
        this(Executors.newSingleThreadScheduledExecutor());
        this.zzaya = str;
    }

    zzvv(ScheduledExecutorService scheduledExecutorService) {
        this.zzazR = null;
        this.zzaya = null;
        this.zzasc = scheduledExecutorService;
        this.mClosed = false;
    }

    public void zza(Context context, zzvj zzvjVar, long j, zzvt zzvtVar) {
        synchronized (this) {
            com.google.android.gms.tagmanager.zzbf.zzab("ResourceLoaderScheduler: Loading new resource.");
            if (this.zzazR != null) {
                return;
            }
            this.zzazR = this.zzasc.schedule(this.zzaya != null ? new zzvu(context, zzvjVar, zzvtVar, this.zzaya) : new zzvu(context, zzvjVar, zzvtVar), j, TimeUnit.MILLISECONDS);
        }
    }
}
