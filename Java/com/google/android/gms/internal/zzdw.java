package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdw implements MediationBannerListener, MediationInterstitialListener {
    private final zzdt zzsS;

    public zzdw(zzdt zzdtVar) {
        this.zzsS = zzdtVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdClicked(MediationBannerAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdClicked must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdClicked.");
        try {
            this.zzsS.onAdClicked();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdClicked.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdClicked(MediationInterstitialAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdClicked must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdClicked.");
        try {
            this.zzsS.onAdClicked();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdClicked.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdClosed(MediationBannerAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdClosed must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdClosed.");
        try {
            this.zzsS.onAdClosed();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdClosed.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdClosed(MediationInterstitialAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdClosed must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdClosed.");
        try {
            this.zzsS.onAdClosed();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdClosed.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdFailedToLoad(MediationBannerAdapter adapter, int errorCode) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdFailedToLoad must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdFailedToLoad with error. " + errorCode);
        try {
            this.zzsS.onAdFailedToLoad(errorCode);
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdFailedToLoad(MediationInterstitialAdapter adapter, int errorCode) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdFailedToLoad must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdFailedToLoad with error " + errorCode + ".");
        try {
            this.zzsS.onAdFailedToLoad(errorCode);
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdLeftApplication(MediationBannerAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdLeftApplication must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdLeftApplication.");
        try {
            this.zzsS.onAdLeftApplication();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdLeftApplication.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdLeftApplication(MediationInterstitialAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdLeftApplication must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdLeftApplication.");
        try {
            this.zzsS.onAdLeftApplication();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdLeftApplication.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdLoaded(MediationBannerAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdLoaded must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdLoaded.");
        try {
            this.zzsS.onAdLoaded();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdLoaded.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdLoaded(MediationInterstitialAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdLoaded must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdLoaded.");
        try {
            this.zzsS.onAdLoaded();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdLoaded.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdOpened(MediationBannerAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdOpened must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdOpened.");
        try {
            this.zzsS.onAdOpened();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdOpened.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdOpened(MediationInterstitialAdapter adapter) {
        com.google.android.gms.common.internal.zzx.zzbd("onAdOpened must be called on the main UI thread.");
        zzhx.zzY("Adapter called onAdOpened.");
        try {
            this.zzsS.onAdOpened();
        } catch (RemoteException e) {
            zzhx.zzd("Could not call onAdOpened.", e);
        }
    }
}
