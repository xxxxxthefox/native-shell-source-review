package com.google.ads.interactivemedia.v3.b;

import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class d implements VideoAdPlayer.VideoAdPlayerCallback, w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f550a;
    private String b;
    private boolean c = false;
    private boolean d = false;
    private e e;

    public d(t tVar, String str, e eVar) {
        this.f550a = tVar;
        this.b = str;
        this.e = eVar;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onPlay() {
        this.e.b();
        this.d = false;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onPause() {
        this.e.c();
        a(s.c.pause);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onResume() {
        this.e.b();
        a(s.c.play);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onEnded() {
        this.e.c();
        a(s.c.end);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onError() {
        this.e.c();
        a(s.c.error);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onVolumeChanged(int percentage) {
        if (percentage == 0 && !this.c) {
            a(s.c.mute);
            this.c = true;
        }
        if (percentage != 0 && this.c) {
            a(s.c.unmute);
            this.c = false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.b.w.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && videoProgressUpdate.getDuration() > 0.0f) {
            if (!this.d && videoProgressUpdate.getCurrentTime() > 0.0f) {
                a(s.c.start);
                this.d = true;
            }
            a(s.c.timeupdate, videoProgressUpdate);
        }
    }

    void a(s.c cVar) {
        a(cVar, null);
    }

    void a(s.c cVar, VideoProgressUpdate videoProgressUpdate) {
        this.f550a.b(new s(s.b.videoDisplay, cVar, this.b, videoProgressUpdate));
    }
}
