package com.google.ads.interactivemedia.v3.b;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.ads.interactivemedia.v3.a.f f573a = new com.google.ads.interactivemedia.v3.a.g().a(CompanionAdSlot.class, new com.google.ads.interactivemedia.v3.a.s<CompanionAdSlot>() { // from class: com.google.ads.interactivemedia.v3.b.s.1
        @Override // com.google.ads.interactivemedia.v3.a.s
        public com.google.ads.interactivemedia.v3.a.l a(CompanionAdSlot companionAdSlot, Type type, com.google.ads.interactivemedia.v3.a.r rVar) {
            int width = companionAdSlot.getWidth();
            return new com.google.ads.interactivemedia.v3.a.q(new StringBuilder(23).append(width).append("x").append(companionAdSlot.getHeight()).toString());
        }
    }).a();
    private final b b;
    private final Object c;
    private final String d;
    private final c e;

    /* JADX INFO: compiled from: IMASDK */
    public enum a {
        webView,
        nativeUi,
        none
    }

    /* JADX INFO: compiled from: IMASDK */
    public enum b {
        adsManager,
        adsLoader,
        contentTimeUpdate,
        displayContainer,
        i18n,
        log,
        videoDisplay,
        webViewLoaded
    }

    /* JADX INFO: compiled from: IMASDK */
    public enum c {
        adMetadata,
        adsLoaded,
        allAdsCompleted,
        click,
        complete,
        companionView,
        contentComplete,
        contentPauseRequested,
        contentResumeRequested,
        contentTimeUpdate,
        csi,
        displayCompanions,
        destroy,
        end,
        error,
        firstquartile,
        fullscreen,
        hide,
        init,
        initialized,
        load,
        loaded,
        log,
        midpoint,
        mute,
        pause,
        play,
        resume,
        requestAds,
        setPlaybackOptions,
        showVideo,
        skip,
        start,
        startTracking,
        stop,
        stopTracking,
        thirdquartile,
        timeupdate,
        unmute,
        adRemainingTime,
        learnMore,
        preSkipButton,
        skipButton
    }

    public static s a(String str) throws MalformedURLException, com.google.ads.interactivemedia.v3.a.t {
        Uri uri = Uri.parse(str);
        String strSubstring = uri.getPath().substring(1);
        if (uri.getQueryParameter("sid") == null) {
            throw new MalformedURLException("Session id must be provided in message.");
        }
        return new s(b.valueOf(strSubstring), c.valueOf(uri.getQueryParameter("type")), uri.getQueryParameter("sid"), f573a.a(uri.getQueryParameter(ShareConstants.WEB_DIALOG_PARAM_DATA), com.google.ads.interactivemedia.v3.b.a.e.class));
    }

    public s(b bVar, c cVar, String str, Object obj) {
        this.b = bVar;
        this.e = cVar;
        this.d = str;
        this.c = obj;
    }

    public s(b bVar, c cVar, String str) {
        this(bVar, cVar, str, null);
    }

    public b a() {
        return this.b;
    }

    public c b() {
        return this.e;
    }

    public Object c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        HashMap map = new HashMap(3);
        map.put("type", this.e);
        map.put("sid", this.d);
        map.put(ShareConstants.WEB_DIALOG_PARAM_DATA, this.c);
        return String.format("%s('%s', %s);", "javascript:adsense.mobileads.afmanotify.receiveMessage", this.b, f573a.a(map));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof s)) {
            s sVar = (s) obj;
            return this.b == sVar.b && Objects.equals(this.c, sVar.c) && Objects.equals(this.d, sVar.d) && this.e == sVar.e;
        }
        return false;
    }

    public String toString() {
        return String.format("JavaScriptMessage [command=%s, type=%s, sid=%s, data=%s]", this.b, this.e, this.d, this.c);
    }
}
