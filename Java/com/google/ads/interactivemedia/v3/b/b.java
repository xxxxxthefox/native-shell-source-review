package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class b implements AdErrorEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdError f536a;
    private final Object b;

    b(AdError adError) {
        this.f536a = adError;
        this.b = null;
    }

    b(AdError adError, Object obj) {
        this.f536a = adError;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public AdError getError() {
        return this.f536a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public Object getUserRequestContext() {
        return this.b;
    }
}
