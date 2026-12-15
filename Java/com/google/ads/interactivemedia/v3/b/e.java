package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.player.AdProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class e extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AdProgressProvider f551a;

    public e(AdProgressProvider adProgressProvider, long j) {
        super(j);
        this.f551a = adProgressProvider;
    }

    @Override // com.google.ads.interactivemedia.v3.b.w
    public VideoProgressUpdate a() {
        return this.f551a.getAdProgress();
    }
}
