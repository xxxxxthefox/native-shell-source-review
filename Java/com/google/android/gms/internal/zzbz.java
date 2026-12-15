package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzbz implements zzdc.zzb {
    private final zzhq<Bundle> zzqh = new zzhq<>();
    private final List<Runnable> zzqi = new ArrayList();
    private final Object zznh = new Object();
    private boolean zzqj = false;
    private boolean zzmE = false;

    public void zza(Runnable runnable) {
        synchronized (this.zznh) {
            if (this.zzqj) {
                runnable.run();
            } else {
                this.zzqi.add(runnable);
            }
        }
    }

    public Future<Bundle> zzcc() {
        return this.zzqh;
    }

    @Override // com.google.android.gms.internal.zzdc.zzb
    public void zze(Bundle bundle) {
        synchronized (this.zznh) {
            if (this.zzqj) {
                return;
            }
            this.zzqj = true;
            this.zzqh.zzb(bundle);
            Iterator<Runnable> it = this.zzqi.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.zzqi.clear();
        }
    }

    public void zzl(Context context) {
        synchronized (this.zznh) {
            if (this.zzmE) {
                return;
            }
            zzdc.zza(context, this);
            this.zzmE = true;
        }
    }
}
