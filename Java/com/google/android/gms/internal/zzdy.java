package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.ads.AdRequest;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationBannerListener;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationInterstitialListener;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdy<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> implements MediationBannerListener, MediationInterstitialListener {
    private final zzdt zzsS;

    public zzdy(zzdt zzdtVar) {
        this.zzsS = zzdtVar;
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onClick(MediationBannerAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onClick.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onClick must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdClicked();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdClicked.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdClicked();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdClicked.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onDismissScreen(MediationBannerAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onDismissScreen.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onDismissScreen must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdClosed();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdClosed.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdClosed();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdClosed.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onDismissScreen(MediationInterstitialAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onDismissScreen.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onDismissScreen must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdClosed();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdClosed.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdClosed();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdClosed.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onFailedToReceiveAd(MediationBannerAdapter<?, ?> adapter, final AdRequest.ErrorCode errorCode) {
        zzhx.zzY("Adapter called onFailedToReceiveAd with error. " + errorCode);
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onFailedToReceiveAd must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdFailedToLoad(zzdz.zza(errorCode));
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdFailedToLoad(zzdz.zza(errorCode));
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onFailedToReceiveAd(MediationInterstitialAdapter<?, ?> adapter, final AdRequest.ErrorCode errorCode) {
        zzhx.zzY("Adapter called onFailedToReceiveAd with error " + errorCode + ".");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onFailedToReceiveAd must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdFailedToLoad(zzdz.zza(errorCode));
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdFailedToLoad(zzdz.zza(errorCode));
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onLeaveApplication(MediationBannerAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onLeaveApplication.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onLeaveApplication must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdLeftApplication();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdLeftApplication.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdLeftApplication();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onLeaveApplication(MediationInterstitialAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onLeaveApplication.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onLeaveApplication must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdLeftApplication();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdLeftApplication.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdLeftApplication();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onPresentScreen(MediationBannerAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onPresentScreen.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onPresentScreen must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdOpened();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdOpened.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdOpened();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdOpened.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onPresentScreen(MediationInterstitialAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onPresentScreen.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onPresentScreen must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdOpened();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdOpened.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdOpened();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdOpened.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onReceivedAd(MediationBannerAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onReceivedAd.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onReceivedAd must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdLoaded();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdLoaded.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdLoaded();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdLoaded.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onReceivedAd(MediationInterstitialAdapter<?, ?> adapter) {
        zzhx.zzY("Adapter called onReceivedAd.");
        if (!zzbe.zzbD().zzeC()) {
            zzhx.zzac("onReceivedAd must be called on the main UI thread.");
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzdy.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzdy.this.zzsS.onAdLoaded();
                    } catch (RemoteException e) {
                        zzhx.zzd("Could not call onAdLoaded.", e);
                    }
                }
            });
        } else {
            try {
                this.zzsS.onAdLoaded();
            } catch (RemoteException e) {
                zzhx.zzd("Could not call onAdLoaded.", e);
            }
        }
    }
}
