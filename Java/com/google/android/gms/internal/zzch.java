package com.google.android.gms.internal;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.doubleclick.CustomRenderedAd;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzch implements CustomRenderedAd {
    private final zzci zzrj;

    public zzch(zzci zzciVar) {
        this.zzrj = zzciVar;
    }

    @Override // com.google.android.gms.ads.doubleclick.CustomRenderedAd
    public String getBaseUrl() {
        try {
            return this.zzrj.zzcv();
        } catch (RemoteException e) {
            zzhx.zzd("Could not delegate getBaseURL to CustomRenderedAd", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.doubleclick.CustomRenderedAd
    public String getContent() {
        try {
            return this.zzrj.getContent();
        } catch (RemoteException e) {
            zzhx.zzd("Could not delegate getContent to CustomRenderedAd", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.doubleclick.CustomRenderedAd
    public void onAdRendered(View view) {
        try {
            this.zzrj.zza(view != null ? com.google.android.gms.dynamic.zze.zzn(view) : null);
        } catch (RemoteException e) {
            zzhx.zzd("Could not delegate onAdRendered to CustomRenderedAd", e);
        }
    }

    @Override // com.google.android.gms.ads.doubleclick.CustomRenderedAd
    public void recordClick() {
        try {
            this.zzrj.recordClick();
        } catch (RemoteException e) {
            zzhx.zzd("Could not delegate recordClick to CustomRenderedAd", e);
        }
    }

    @Override // com.google.android.gms.ads.doubleclick.CustomRenderedAd
    public void recordImpression() {
        try {
            this.zzrj.recordImpression();
        } catch (RemoteException e) {
            zzhx.zzd("Could not delegate recordImpression to CustomRenderedAd", e);
        }
    }
}
