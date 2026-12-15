package com.google.ads.interactivemedia.v3.api;

import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public interface AdEvent {

    /* JADX INFO: compiled from: IMASDK */
    public interface AdEventListener {
        void onAdEvent(AdEvent adEvent);
    }

    /* JADX INFO: compiled from: IMASDK */
    public enum AdEventType {
        ALL_ADS_COMPLETED,
        CLICKED,
        COMPLETED,
        CONTENT_PAUSE_REQUESTED,
        CONTENT_RESUME_REQUESTED,
        FIRST_QUARTILE,
        LOG,
        MIDPOINT,
        PAUSED,
        RESUMED,
        SKIPPED,
        STARTED,
        THIRD_QUARTILE,
        LOADED
    }

    Ad getAd();

    Map<String, String> getAdData();

    AdEventType getType();
}
