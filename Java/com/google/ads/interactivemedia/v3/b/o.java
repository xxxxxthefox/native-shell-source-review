package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class o extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ContentProgressProvider f568a;

    public o(ContentProgressProvider contentProgressProvider, long j) {
        super(j);
        this.f568a = contentProgressProvider;
    }

    @Override // com.google.ads.interactivemedia.v3.b.w
    public VideoProgressUpdate a() {
        return this.f568a.getContentProgress();
    }
}
