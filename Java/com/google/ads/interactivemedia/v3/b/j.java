package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class j implements AdsRenderingSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.ads.interactivemedia.v3.a.a.b(a = "bitrate")
    private int f562a = -1;

    @com.google.ads.interactivemedia.v3.a.a.b(a = "mimeTypes")
    private List<String> b = null;

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public int getBitrateKbps() {
        return this.f562a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setBitrateKbps(int bitrate) {
        this.f562a = bitrate;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public List<String> getMimeTypes() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setMimeTypes(List<String> mimeTypes) {
        this.b = mimeTypes;
    }

    public String toString() {
        int i = this.f562a;
        String strValueOf = String.valueOf(String.valueOf(this.b));
        return new StringBuilder(strValueOf.length() + 54).append("AdsRenderingSettings [bitrate=").append(i).append(", mimeTypes=").append(strValueOf).append("]").toString();
    }
}
