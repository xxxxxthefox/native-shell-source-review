package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class n implements w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SortedSet<Float> f567a;
    private t b;
    private String c;
    private float d = 0.0f;

    public n(t tVar, SortedSet<Float> sortedSet, String str) {
        this.b = tVar;
        this.c = str;
        this.f567a = sortedSet;
    }

    @Override // com.google.ads.interactivemedia.v3.b.w.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && videoProgressUpdate.getDuration() >= 0.0f) {
            boolean z = !a(videoProgressUpdate.getCurrentTime()).isEmpty();
            this.d = videoProgressUpdate.getCurrentTime();
            if (z) {
                this.b.b(new s(s.b.contentTimeUpdate, s.c.contentTimeUpdate, this.c, videoProgressUpdate));
            }
        }
    }

    private SortedSet<Float> a(float f) {
        return this.d < f ? this.f567a.subSet(Float.valueOf(this.d), Float.valueOf(f)) : this.f567a.subSet(Float.valueOf(f), Float.valueOf(this.d));
    }
}
