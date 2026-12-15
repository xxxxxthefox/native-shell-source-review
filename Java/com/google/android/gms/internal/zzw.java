package com.google.android.gms.internal;

import android.content.Context;
import android.view.MotionEvent;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@zzgi
class zzw implements zzg, Runnable {
    private zzt.zzb zzlE;
    private final List<Object[]> zzmv = new Vector();
    private final AtomicReference<zzg> zzmw = new AtomicReference<>();
    CountDownLatch zzmx = new CountDownLatch(1);

    public zzw(zzt.zzb zzbVar) {
        this.zzlE = zzbVar;
        if (zzbe.zzbD().zzeC()) {
            zzhn.zzb(this);
        } else {
            run();
        }
    }

    private void zzaD() {
        if (this.zzmv.isEmpty()) {
            return;
        }
        for (Object[] objArr : this.zzmv) {
            if (objArr.length == 1) {
                this.zzmw.get().zza((MotionEvent) objArr[0]);
            } else if (objArr.length == 3) {
                this.zzmw.get().zza(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.zzmv.clear();
    }

    private Context zzi(Context context) {
        Context applicationContext;
        return (zzca.zzqu.get().booleanValue() && (applicationContext = context.getApplicationContext()) != null) ? applicationContext : context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            zza(zzj.zza(this.zzlE.zzlP.zzzH, zzi(this.zzlE.zzlN)));
        } finally {
            this.zzmx.countDown();
            this.zzlE = null;
        }
    }

    @Override // com.google.android.gms.internal.zzg
    public String zza(Context context) {
        zzg zzgVar;
        if (!zzaC() || (zzgVar = this.zzmw.get()) == null) {
            return "";
        }
        zzaD();
        return zzgVar.zza(zzi(context));
    }

    @Override // com.google.android.gms.internal.zzg
    public String zza(Context context, String str) {
        zzg zzgVar;
        if (!zzaC() || (zzgVar = this.zzmw.get()) == null) {
            return "";
        }
        zzaD();
        return zzgVar.zza(zzi(context), str);
    }

    @Override // com.google.android.gms.internal.zzg
    public void zza(int i, int i2, int i3) {
        zzg zzgVar = this.zzmw.get();
        if (zzgVar == null) {
            this.zzmv.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            zzaD();
            zzgVar.zza(i, i2, i3);
        }
    }

    @Override // com.google.android.gms.internal.zzg
    public void zza(MotionEvent motionEvent) {
        zzg zzgVar = this.zzmw.get();
        if (zzgVar == null) {
            this.zzmv.add(new Object[]{motionEvent});
        } else {
            zzaD();
            zzgVar.zza(motionEvent);
        }
    }

    protected void zza(zzg zzgVar) {
        this.zzmw.set(zzgVar);
    }

    protected boolean zzaC() {
        try {
            this.zzmx.await();
            return true;
        } catch (InterruptedException e) {
            zzhx.zzd("Interrupted during GADSignals creation.", e);
            return false;
        }
    }
}
