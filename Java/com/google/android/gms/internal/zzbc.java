package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.AppEventListener;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzbc extends zzbk.zza {
    private final AppEventListener zzpd;

    public zzbc(AppEventListener appEventListener) {
        this.zzpd = appEventListener;
    }

    @Override // com.google.android.gms.internal.zzbk
    public void onAppEvent(String name, String info) {
        this.zzpd.onAppEvent(name, info);
    }
}
