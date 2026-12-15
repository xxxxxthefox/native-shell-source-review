package com.google.ads.interactivemedia.v3.b.a;

import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.b.k;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private String adTagUrl;
    private String adsResponse;
    private Map<String, String> companionSlots;
    private String env;
    private Map<String, String> extraParameters;
    private String network;
    private ImaSdkSettings settings;
    private k.a videoPlayActivation;

    public d(AdsRequest adsRequest, String str, String str2, ImaSdkSettings imaSdkSettings) {
        this.adTagUrl = adsRequest.getAdTagUrl();
        this.adsResponse = adsRequest.getAdsResponse();
        this.env = str;
        this.network = str2;
        this.extraParameters = adsRequest.getExtraParameters();
        this.settings = imaSdkSettings;
        this.videoPlayActivation = ((k) adsRequest).a();
        Map<String, CompanionAdSlot> mapA = ((com.google.ads.interactivemedia.v3.b.a) adsRequest.getAdDisplayContainer()).a();
        if (mapA != null && !mapA.isEmpty()) {
            this.companionSlots = new HashMap();
            for (String str3 : mapA.keySet()) {
                CompanionAdSlot companionAdSlot = mapA.get(str3);
                Map<String, String> map = this.companionSlots;
                int width = companionAdSlot.getWidth();
                map.put(str3, new StringBuilder(23).append(width).append("x").append(companionAdSlot.getHeight()).toString());
            }
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(String.valueOf(this.adTagUrl));
        String strValueOf2 = String.valueOf(String.valueOf(this.env));
        String strValueOf3 = String.valueOf(String.valueOf(this.network));
        String strValueOf4 = String.valueOf(String.valueOf(this.companionSlots));
        String strValueOf5 = String.valueOf(String.valueOf(this.extraParameters));
        String strValueOf6 = String.valueOf(String.valueOf(this.settings));
        String strValueOf7 = String.valueOf(String.valueOf(this.videoPlayActivation));
        String string = new StringBuilder(strValueOf.length() + 93 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length() + strValueOf5.length() + strValueOf6.length() + strValueOf7.length()).append("adTagUrl=").append(strValueOf).append(", env=").append(strValueOf2).append(", network=").append(strValueOf3).append(", companionSlots=").append(strValueOf4).append(", extraParameters=").append(strValueOf5).append(", settings=").append(strValueOf6).append(", videoPlayActivation=").append(strValueOf7).toString();
        if (this.adsResponse != null) {
            String strValueOf8 = String.valueOf(string);
            String strValueOf9 = String.valueOf(String.valueOf(this.adsResponse));
            string = new StringBuilder(strValueOf8.length() + 14 + strValueOf9.length()).append(strValueOf8).append(", adsResponse=").append(strValueOf9).toString();
        }
        String strValueOf10 = String.valueOf(String.valueOf(string));
        return new StringBuilder(strValueOf10.length() + 17).append("GsonAdsRequest [").append(strValueOf10).append("]").toString();
    }
}
