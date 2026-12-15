package com.google.ads.interactivemedia.v3.b.a;

import android.support.v7.widget.helper.ItemTouchHelper;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class a implements Ad {
    private String adId;
    private b adPodInfo = new b();
    private String adSystem;
    private String[] adWrapperIds;
    private String[] adWrapperSystems;
    private String clickThroughUrl;
    private String contentType;
    private String description;
    private double duration;
    private int height;
    private boolean linear;
    private boolean skippable;
    private String title;
    private String traffickingParameters;
    private int width;

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getAdId() {
        return this.adId;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getAdSystem() {
        return this.adSystem;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String[] getAdWrapperIds() {
        return this.adWrapperIds;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String[] getAdWrapperSystems() {
        return this.adWrapperSystems;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public boolean isLinear() {
        return this.linear;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public boolean isSkippable() {
        return this.skippable;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getTitle() {
        return this.title;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getDescription() {
        return this.description;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getContentType() {
        return this.contentType;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public int getWidth() {
        return this.width;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public int getHeight() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getTraffickingParameters() {
        return this.traffickingParameters;
    }

    public String getClickThruUrl() {
        return this.clickThroughUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public double getDuration() {
        return this.duration;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public AdPodInfo getAdPodInfo() {
        return this.adPodInfo;
    }

    public int hashCode() {
        return a.a.a.a.a.c.a(this, new String[0]);
    }

    public boolean equals(Object obj) {
        return a.a.a.a.a.b.a(this, obj, new String[0]);
    }

    public String toString() {
        String strValueOf = String.valueOf(String.valueOf(this.adId));
        String strValueOf2 = String.valueOf(String.valueOf(this.title));
        String strValueOf3 = String.valueOf(String.valueOf(this.description));
        String strValueOf4 = String.valueOf(String.valueOf(this.contentType));
        String strValueOf5 = String.valueOf(String.valueOf(Arrays.toString(this.adWrapperIds)));
        String strValueOf6 = String.valueOf(String.valueOf(Arrays.toString(this.adWrapperSystems)));
        String strValueOf7 = String.valueOf(String.valueOf(this.adSystem));
        boolean z = this.linear;
        boolean z2 = this.skippable;
        int i = this.width;
        int i2 = this.height;
        String strValueOf8 = String.valueOf(String.valueOf(this.traffickingParameters));
        String strValueOf9 = String.valueOf(String.valueOf(this.clickThroughUrl));
        double d = this.duration;
        String strValueOf10 = String.valueOf(String.valueOf(this.adPodInfo));
        return new StringBuilder(strValueOf.length() + ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION + strValueOf2.length() + strValueOf3.length() + strValueOf4.length() + strValueOf5.length() + strValueOf6.length() + strValueOf7.length() + strValueOf8.length() + strValueOf9.length() + strValueOf10.length()).append("Ad [adId=").append(strValueOf).append(", title=").append(strValueOf2).append(", description=").append(strValueOf3).append(", contentType=").append(strValueOf4).append(", adWrapperIds=").append(strValueOf5).append(", adWrapperSystems=").append(strValueOf6).append(", adSystem=").append(strValueOf7).append(", linear=").append(z).append(", skippable=").append(z2).append(", width=").append(i).append(", height=").append(i2).append(", traffickingParameters=").append(strValueOf8).append(", clickThroughUrl=").append(strValueOf9).append(", duration=").append(d).append(", adPodInfo=").append(strValueOf10).append("]").toString();
    }
}
