package com.google.android.gms.internal;

import android.app.Activity;
import android.os.RemoteException;
import com.google.ads.mediation.MediationAdapter;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdx<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> extends zzds.zza {
    private final MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> zzsT;
    private final NETWORK_EXTRAS zzsU;

    public zzdx(MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter, NETWORK_EXTRAS network_extras) {
        this.zzsT = mediationAdapter;
        this.zzsU = network_extras;
    }

    private SERVER_PARAMETERS zzb(String str, int i, String str2) throws RemoteException {
        HashMap map;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                map = new HashMap(jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } else {
                map = new HashMap(0);
            }
            Class<SERVER_PARAMETERS> serverParametersType = this.zzsT.getServerParametersType();
            if (serverParametersType == null) {
                return null;
            }
            SERVER_PARAMETERS server_parametersNewInstance = serverParametersType.newInstance();
            server_parametersNewInstance.load(map);
            return server_parametersNewInstance;
        } catch (Throwable th) {
            zzhx.zzd("Could not get MediationServerParameters.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void destroy() throws RemoteException {
        try {
            this.zzsT.destroy();
        } catch (Throwable th) {
            zzhx.zzd("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public com.google.android.gms.dynamic.zzd getView() throws RemoteException {
        if (!(this.zzsT instanceof MediationBannerAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationBannerAdapter: " + this.zzsT.getClass().getCanonicalName());
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zze.zzn(((MediationBannerAdapter) this.zzsT).getBannerView());
        } catch (Throwable th) {
            zzhx.zzd("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void pause() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzds
    public void resume() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzds
    public void showInterstitial() throws RemoteException {
        if (!(this.zzsT instanceof MediationInterstitialAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationInterstitialAdapter: " + this.zzsT.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzsT).showInterstitial();
        } catch (Throwable th) {
            zzhx.zzd("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzax zzaxVar, String str, zzdt zzdtVar) throws RemoteException {
        zza(zzdVar, zzaxVar, str, (String) null, zzdtVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzax zzaxVar, String str, String str2, zzdt zzdtVar) throws RemoteException {
        if (!(this.zzsT instanceof MediationInterstitialAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationInterstitialAdapter: " + this.zzsT.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Requesting interstitial ad from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzsT).requestInterstitialAd(new zzdy(zzdtVar), (Activity) com.google.android.gms.dynamic.zze.zzf(zzdVar), zzb(str, zzaxVar.zzoP, str2), zzdz.zzd(zzaxVar), this.zzsU);
        } catch (Throwable th) {
            zzhx.zzd("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzba zzbaVar, zzax zzaxVar, String str, zzdt zzdtVar) throws RemoteException {
        zza(zzdVar, zzbaVar, zzaxVar, str, null, zzdtVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzds
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzba zzbaVar, zzax zzaxVar, String str, String str2, zzdt zzdtVar) throws RemoteException {
        if (!(this.zzsT instanceof MediationBannerAdapter)) {
            zzhx.zzac("MediationAdapter is not a MediationBannerAdapter: " + this.zzsT.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzhx.zzY("Requesting banner ad from adapter.");
        try {
            ((MediationBannerAdapter) this.zzsT).requestBannerAd(new zzdy(zzdtVar), (Activity) com.google.android.gms.dynamic.zze.zzf(zzdVar), zzb(str, zzaxVar.zzoP, str2), zzdz.zzb(zzbaVar), zzdz.zzd(zzaxVar), this.zzsU);
        } catch (Throwable th) {
            zzhx.zzd("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }
}
