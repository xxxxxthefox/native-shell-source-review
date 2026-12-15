package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class h implements AdsManagerLoadedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdsManager f558a;
    private final Object b;

    h(AdsManager adsManager, Object obj) {
        this.f558a = adsManager;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent
    public AdsManager getAdsManager() {
        return this.f558a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent
    public Object getUserRequestContext() {
        return this.b;
    }
}
