package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.native.iab.IabHelper;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzfc {
    private final Context mContext;
    Object zzuV;

    public zzfc(Context context) {
        this.mContext = context;
    }

    public void destroy() {
        this.zzuV = null;
    }

    public Bundle zzb(String str, String str2, String str3) {
        try {
            Class<?> clsLoadClass = this.mContext.getClassLoader().loadClass("com.android.vending.billing.IInAppBillingService");
            return (Bundle) clsLoadClass.getDeclaredMethod("getBuyIntent", Integer.TYPE, String.class, String.class, String.class, String.class).invoke(clsLoadClass.cast(this.zzuV), 3, str, str2, IabHelper.ITEM_TYPE_INAPP, str3);
        } catch (Exception e) {
            zzhx.zzd("IInAppBillingService is not available, please add com.android.vending.billing.IInAppBillingService to project.", e);
            return null;
        }
    }

    public int zzg(String str, String str2) {
        try {
            Class<?> clsLoadClass = this.mContext.getClassLoader().loadClass("com.android.vending.billing.IInAppBillingService");
            return ((Integer) clsLoadClass.getDeclaredMethod("consumePurchase", Integer.TYPE, String.class, String.class).invoke(clsLoadClass.cast(this.zzuV), 3, str, str2)).intValue();
        } catch (Exception e) {
            zzhx.zzd("IInAppBillingService is not available, please add com.android.vending.billing.IInAppBillingService to project.", e);
            return 5;
        }
    }

    public Bundle zzh(String str, String str2) {
        try {
            Class<?> clsLoadClass = this.mContext.getClassLoader().loadClass("com.android.vending.billing.IInAppBillingService");
            return (Bundle) clsLoadClass.getDeclaredMethod("getPurchases", Integer.TYPE, String.class, String.class, String.class).invoke(clsLoadClass.cast(this.zzuV), 3, str, IabHelper.ITEM_TYPE_INAPP, str2);
        } catch (Exception e) {
            zzhx.zzd("IInAppBillingService is not available, please add com.android.vending.billing.IInAppBillingService to project.", e);
            return null;
        }
    }

    public void zzx(IBinder iBinder) {
        try {
            this.zzuV = this.mContext.getClassLoader().loadClass("com.android.vending.billing.IInAppBillingService$Stub").getDeclaredMethod("asInterface", IBinder.class).invoke(null, iBinder);
        } catch (Exception e) {
            zzhx.zzac("IInAppBillingService is not available, please add com.android.vending.billing.IInAppBillingService to project.");
        }
    }
}
