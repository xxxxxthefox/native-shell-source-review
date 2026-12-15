package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.PlayStorePurchaseListener;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzfx extends zzfs.zza {
    private final PlayStorePurchaseListener zzpK;

    public zzfx(PlayStorePurchaseListener playStorePurchaseListener) {
        this.zzpK = playStorePurchaseListener;
    }

    @Override // com.google.android.gms.internal.zzfs
    public boolean isValidPurchase(String productId) {
        return this.zzpK.isValidPurchase(productId);
    }

    @Override // com.google.android.gms.internal.zzfs
    public void zza(zzfr zzfrVar) {
        this.zzpK.onInAppPurchaseFinished(new zzfv(zzfrVar));
    }
}
