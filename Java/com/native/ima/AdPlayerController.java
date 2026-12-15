package com.native.ima;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;

/* JADX INFO: loaded from: classes.dex */
public class AdPlayerController {
    private AdDisplayContainer mAdDisplayContainer;
    private AdPlayer mAdPlayer;
    private AdsLoader mAdsLoader;
    private AdsManager mAdsManager;
    private String mCurrentAdTagUrl;
    private ImaSdkFactory mImaSdkFactory;
    private String TAG = "RbxIMA_Controller";
    private boolean mIsAdPlaying = false;

    private class AdsLoadedListener implements AdsLoader.AdsLoadedListener {
        private String TAG;

        private AdsLoadedListener() {
            this.TAG = "AdsLoadedListener";
        }

        @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
        public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
            Log.i(this.TAG, "in loader");
            AdPlayerController.this.mAdsManager = adsManagerLoadedEvent.getAdsManager();
            AdPlayerController.this.mAdsManager.addAdErrorListener(new AdErrorEvent.AdErrorListener() { // from class: com.native.ima.AdPlayerController.AdsLoadedListener.1
                @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
                public void onAdError(AdErrorEvent adErrorEvent) {
                    Log.i(AdsLoadedListener.this.TAG, "Error loading ad: " + adErrorEvent.getError());
                    AdPlayerController.this.resumeContent();
                }
            });
            AdPlayerController.this.mAdsManager.addAdEventListener(new AdEvent.AdEventListener() { // from class: com.native.ima.AdPlayerController.AdsLoadedListener.2
                @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
                public void onAdEvent(AdEvent adEvent) {
                    Log.i(AdsLoadedListener.this.TAG, "Ad event: " + adEvent.getType());
                    switch (adEvent.getType()) {
                        case LOADED:
                            AdPlayerController.this.mAdsManager.start();
                            break;
                        case CONTENT_PAUSE_REQUESTED:
                            AdPlayerController.this.pauseContent();
                            break;
                        case CONTENT_RESUME_REQUESTED:
                            AdPlayerController.this.resumeContent();
                            break;
                        case PAUSED:
                            AdPlayerController.this.mIsAdPlaying = false;
                            break;
                        case RESUMED:
                            AdPlayerController.this.mIsAdPlaying = true;
                            break;
                        case ALL_ADS_COMPLETED:
                            if (AdPlayerController.this.mAdsManager != null) {
                                AdPlayerController.this.mAdsManager.destroy();
                                AdPlayerController.this.mAdsManager = null;
                            }
                            AdPlayerController.this.resumeContent();
                            break;
                    }
                }
            });
            AdPlayerController.this.mAdsManager.init();
        }
    }

    public AdPlayerController(Context context, AdPlayer adPlayer, String language) {
        this.mAdPlayer = adPlayer;
        ImaSdkSettings imaSdkSettings = new ImaSdkSettings();
        imaSdkSettings.setLanguage(language);
        this.mImaSdkFactory = ImaSdkFactory.getInstance();
        this.mAdsLoader = this.mImaSdkFactory.createAdsLoader(context, imaSdkSettings);
        this.mAdsLoader.addAdErrorListener(new AdErrorEvent.AdErrorListener() { // from class: com.native.ima.AdPlayerController.1
            @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
            public void onAdError(AdErrorEvent adErrorEvent) {
                Log.i(AdPlayerController.this.TAG, "Error loading ad: " + adErrorEvent.getError());
                AdPlayerController.this.resumeContent();
            }
        });
        this.mAdsLoader.addAdsLoadedListener(new AdsLoadedListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseContent() {
        this.mAdPlayer.pauseContentForAdPlayback();
        this.mIsAdPlaying = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeContent() {
        this.mAdPlayer.resumeContentAfterAdPlayback();
        this.mIsAdPlaying = false;
    }

    public void requestAndPlayAds() {
        if (this.mCurrentAdTagUrl == null || this.mCurrentAdTagUrl == "") {
            Log.i(this.TAG, "No VAST ad tag URL specified");
            resumeContent();
            return;
        }
        if (this.mAdsManager != null) {
            this.mAdsManager.destroy();
        }
        this.mAdsLoader.contentComplete();
        this.mAdDisplayContainer = this.mImaSdkFactory.createAdDisplayContainer();
        this.mAdDisplayContainer.setPlayer(this.mAdPlayer.getVideoAdPlayer());
        this.mAdDisplayContainer.setAdContainer(this.mAdPlayer.getAdUiContainer());
        AdsRequest request = this.mImaSdkFactory.createAdsRequest();
        request.setAdTagUrl(this.mCurrentAdTagUrl);
        request.setAdDisplayContainer(this.mAdDisplayContainer);
        request.setContentProgressProvider(this.mAdPlayer.getContentProgressProvider());
        this.mAdsLoader.requestAds(request);
    }

    public void setAdTagUrl(String adTagUrl) {
        this.mCurrentAdTagUrl = adTagUrl;
    }
}
