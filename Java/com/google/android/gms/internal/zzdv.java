package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdv extends zzds.zza {
    private final MediationAdapter zzsR;

    public zzdv(MediationAdapter mediationAdapter) {
        this.zzsR = mediationAdapter;
    }

    private Bundle zza(String str, int i, String str2) throws RemoteException {
        zzhx.zzac("Server parameters: " + str);
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.zzsR instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                bundle.putInt("tagForChildDirectedTreatment", i);
            }
            return bundle;
        } catch (Throwable th) {
            zzhx.zzd("Could not get Server Parameters Bundle.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void destroy() throws RemoteException {
        try {
            this.zzsR.onDestroy();
        } catch (Throwable th) {
            zzhx.zzd("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public com.google.android.gms.dynamic.zzd getView() throws RemoteException {
        if (!(this.zzsR instanceof MediationBannerAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationBannerAdapter: " + this.zzsR.getClass().getCanonicalName());
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zze.zzn(((MediationBannerAdapter) this.zzsR).getBannerView());
        } catch (Throwable th) {
            zzhx.zzd("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void pause() throws RemoteException {
        try {
            this.zzsR.onPause();
        } catch (Throwable th) {
            zzhx.zzd("Could not pause adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void resume() throws RemoteException {
        try {
            this.zzsR.onResume();
        } catch (Throwable th) {
            zzhx.zzd("Could not resume adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void showInterstitial() throws RemoteException {
        if (!(this.zzsR instanceof MediationInterstitialAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationInterstitialAdapter: " + this.zzsR.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzsR).showInterstitial();
        } catch (Throwable th) {
            zzhx.zzd("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzax zzaxVar, String str, zzdt zzdtVar) throws RemoteException {
        zza(zzdVar, zzaxVar, str, (String) null, zzdtVar);
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzax zzaxVar, String str, String str2, zzdt zzdtVar) throws RemoteException {
        if (!(this.zzsR instanceof MediationInterstitialAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationInterstitialAdapter: " + this.zzsR.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Requesting interstitial ad from adapter.");
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) this.zzsR;
            mediationInterstitialAdapter.requestInterstitialAd((Context) com.google.android.gms.dynamic.zze.zzf(zzdVar), new zzdw(zzdtVar), zza(str, zzaxVar.zzoP, str2), new zzdu(new Date(zzaxVar.zzoL), zzaxVar.zzoM, zzaxVar.zzoN != null ? new HashSet(zzaxVar.zzoN) : null, zzaxVar.zzoT, zzaxVar.zzoO, zzaxVar.zzoP), zzaxVar.zzoV != null ? zzaxVar.zzoV.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzhx.zzd("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzba zzbaVar, zzax zzaxVar, String str, zzdt zzdtVar) throws RemoteException {
        zza(zzdVar, zzbaVar, zzaxVar, str, null, zzdtVar);
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzba zzbaVar, zzax zzaxVar, String str, String str2, zzdt zzdtVar) throws RemoteException {
        if (!(this.zzsR instanceof MediationBannerAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationBannerAdapter: " + this.zzsR.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Requesting banner ad from adapter.");
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.zzsR;
            mediationBannerAdapter.requestBannerAd((Context) com.google.android.gms.dynamic.zze.zzf(zzdVar), new zzdw(zzdtVar), zza(str, zzaxVar.zzoP, str2), com.google.android.gms.ads.zza.zza(zzbaVar.width, zzbaVar.height, zzbaVar.zzpa), new zzdu(new Date(zzaxVar.zzoL), zzaxVar.zzoM, zzaxVar.zzoN != null ? new HashSet(zzaxVar.zzoN) : null, zzaxVar.zzoT, zzaxVar.zzoO, zzaxVar.zzoP), zzaxVar.zzoV != null ? zzaxVar.zzoV.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzhx.zzd("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }
}
