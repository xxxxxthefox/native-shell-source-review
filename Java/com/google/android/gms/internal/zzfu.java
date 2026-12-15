package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzfu extends com.google.android.gms.dynamic.zzg<zzfq> {
    private static final zzfu zzvw = new zzfu();

    private static final class zza extends Exception {
        public zza(String str) {
            super(str);
        }
    }

    private zzfu() {
        super("com.google.android.gms.ads.InAppPurchaseManagerCreatorImpl");
    }

    private static boolean zzc(Activity activity) throws zza {
        Intent intent = activity.getIntent();
        if (intent.hasExtra("com.google.android.gms.ads.internal.purchase.useClientJar")) {
            return intent.getBooleanExtra("com.google.android.gms.ads.internal.purchase.useClientJar", false);
        }
        throw new zza("InAppPurchaseManager requires the useClientJar flag in intent extras.");
    }

    public static zzfp zze(Activity activity) {
        zzfp zzfpVarZzf;
        try {
            if (zzc(activity)) {
                zzhx.zzY("Using AdOverlay from the client jar.");
                zzfpVarZzf = new zzff(activity);
            } else {
                zzfpVarZzf = zzvw.zzf(activity);
            }
            return zzfpVarZzf;
        } catch (zza e) {
            zzhx.zzac(e.getMessage());
            return null;
        }
    }

    private zzfp zzf(Activity activity) {
        try {
            return zzfp.zza.zzA(zzS(activity).zzc(com.google.android.gms.dynamic.zze.zzn(activity)));
        } catch (RemoteException e) {
            zzhx.zzd("Could not create remote InAppPurchaseManager.", e);
            return null;
        } catch (com.google.android.gms.dynamic.zzg.zza e2) {
            zzhx.zzd("Could not create remote InAppPurchaseManager.", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzE, reason: merged with bridge method [inline-methods] */
    public zzfq zzd(IBinder iBinder) {
        return zzfq.zza.zzB(iBinder);
    }
}
