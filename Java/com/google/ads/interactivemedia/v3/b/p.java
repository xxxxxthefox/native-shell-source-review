package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<AdErrorEvent.AdErrorListener> f569a = new ArrayList(1);

    public void a(AdErrorEvent.AdErrorListener adErrorListener) {
        this.f569a.add(adErrorListener);
    }

    public void b(AdErrorEvent.AdErrorListener adErrorListener) {
        this.f569a.remove(adErrorListener);
    }

    public void a(AdErrorEvent adErrorEvent) {
        Iterator<AdErrorEvent.AdErrorListener> it = this.f569a.iterator();
        while (it.hasNext()) {
            it.next().onAdError(adErrorEvent);
        }
    }
}
