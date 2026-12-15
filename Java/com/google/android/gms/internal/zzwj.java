package com.google.android.gms.internal;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.wallet.fragment.WalletFragmentOptions;

/* JADX INFO: loaded from: classes.dex */
public class zzwj extends com.google.android.gms.dynamic.zzg<zzwe> {
    private static zzwj zzaFa;

    protected zzwj() {
        super("com.google.android.gms.wallet.dynamite.WalletDynamiteCreatorImpl");
    }

    public static zzwb zza(Activity activity, com.google.android.gms.dynamic.zzc zzcVar, WalletFragmentOptions walletFragmentOptions, zzwc zzwcVar) throws GooglePlayServicesNotAvailableException {
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(activity);
        if (iIsGooglePlayServicesAvailable != 0) {
            throw new GooglePlayServicesNotAvailableException(iIsGooglePlayServicesAvailable);
        }
        try {
            return zzuU().zzS(activity).zza(com.google.android.gms.dynamic.zze.zzn(activity), zzcVar, walletFragmentOptions, zzwcVar);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        } catch (com.google.android.gms.dynamic.zzg.zza e2) {
            throw new RuntimeException(e2);
        }
    }

    private static zzwj zzuU() {
        if (zzaFa == null) {
            zzaFa = new zzwj();
        }
        return zzaFa;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzcO, reason: merged with bridge method [inline-methods] */
    public zzwe zzd(IBinder iBinder) {
        return zzwe.zza.zzcK(iBinder);
    }
}
