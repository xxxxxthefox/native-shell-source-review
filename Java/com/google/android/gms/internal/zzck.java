package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzck extends zzcj.zza {
    private final OnCustomRenderedAdLoadedListener zzpL;

    public zzck(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.zzpL = onCustomRenderedAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.zzcj
    public void zza(zzci zzciVar) {
        this.zzpL.onCustomRenderedAdLoaded(new zzch(zzciVar));
    }
}
