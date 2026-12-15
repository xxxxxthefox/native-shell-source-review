package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzeu extends com.google.android.gms.dynamic.zzg<zzew> {
    private static final zzeu zzuL = new zzeu();

    private static final class zza extends Exception {
        public zza(String str) {
            super(str);
        }
    }

    private zzeu() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    public static zzev zzb(Activity activity) {
        zzev zzevVarZzd;
        try {
            if (zzc(activity)) {
                zzhx.zzY("Using AdOverlay from the client jar.");
                zzevVarZzd = new zzel(activity);
            } else {
                zzevVarZzd = zzuL.zzd(activity);
            }
            return zzevVarZzd;
        } catch (zza e) {
            zzhx.zzac(e.getMessage());
            return null;
        }
    }

    private static boolean zzc(Activity activity) throws zza {
        Intent intent = activity.getIntent();
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            return intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        }
        throw new zza("Ad overlay requires the useClientJar flag in intent extras.");
    }

    private zzev zzd(Activity activity) {
        try {
            return zzev.zza.zzv(zzS(activity).zzb(com.google.android.gms.dynamic.zze.zzn(activity)));
        } catch (RemoteException e) {
            zzhx.zzd("Could not create remote AdOverlay.", e);
            return null;
        } catch (com.google.android.gms.dynamic.zzg.zza e2) {
            zzhx.zzd("Could not create remote AdOverlay.", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public zzew zzd(IBinder iBinder) {
        return zzew.zza.zzw(iBinder);
    }
}
