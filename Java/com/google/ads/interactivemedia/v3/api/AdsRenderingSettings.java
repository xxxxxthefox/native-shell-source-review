package com.google.ads.interactivemedia.v3.api;

import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public interface AdsRenderingSettings {
    int getBitrateKbps();

    List<String> getMimeTypes();

    void setBitrateKbps(int i);

    void setMimeTypes(List<String> list);
}
