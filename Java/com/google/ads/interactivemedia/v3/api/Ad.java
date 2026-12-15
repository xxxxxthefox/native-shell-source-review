package com.google.ads.interactivemedia.v3.api;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public interface Ad {
    String getAdId();

    AdPodInfo getAdPodInfo();

    String getAdSystem();

    String[] getAdWrapperIds();

    String[] getAdWrapperSystems();

    String getContentType();

    String getDescription();

    double getDuration();

    int getHeight();

    String getTitle();

    String getTraffickingParameters();

    int getWidth();

    boolean isLinear();

    boolean isSkippable();
}
