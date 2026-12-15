package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.ads.purchase.InAppPurchase;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzfw implements InAppPurchase {
    private final zzfn zzvi;

    public zzfw(zzfn zzfnVar) {
        this.zzvi = zzfnVar;
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchase
    public String getProductId() {
        try {
            return this.zzvi.getProductId();
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward getProductId to InAppPurchase", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchase
    public void recordPlayBillingResolution(int billingResponseCode) {
        try {
            this.zzvi.recordPlayBillingResolution(billingResponseCode);
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward recordPlayBillingResolution to InAppPurchase", e);
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchase
    public void recordResolution(int resolution) {
        try {
            this.zzvi.recordResolution(resolution);
        } catch (RemoteException e) {
            zzhx.zzd("Could not forward recordResolution to InAppPurchase", e);
        }
    }
}
