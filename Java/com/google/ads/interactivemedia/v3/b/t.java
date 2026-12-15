package com.google.ads.interactivemedia.v3.b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class t implements u.a {
    private final Context f;
    private final u g;
    private v h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, b> f577a = new HashMap();
    private Map<String, a> b = new HashMap();
    private Map<String, c> c = new HashMap();
    private Map<String, VideoAdPlayer> d = new HashMap();
    private Map<String, AdDisplayContainer> e = new HashMap();
    private boolean i = false;
    private Queue<s> j = new LinkedList();
    private long k = SystemClock.elapsedRealtime();

    /* JADX INFO: compiled from: IMASDK */
    public interface a {
        void a(String str, AdError.AdErrorType adErrorType, int i, String str2);

        void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2);

        void a(String str, v vVar, List<Float> list, SortedSet<Float> sortedSet);
    }

    /* JADX INFO: compiled from: IMASDK */
    public interface b {
        void a(AdError.AdErrorType adErrorType, int i, String str);

        void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str);

        void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.b.a.a aVar);

        void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.b.a.a aVar, Map<String, String> map);
    }

    /* JADX INFO: compiled from: IMASDK */
    public interface c {
        void a(s.c cVar, String str);
    }

    static Uri a(Uri uri, ImaSdkSettings imaSdkSettings) {
        return uri.buildUpon().appendQueryParameter("sdk_version", "a.3.0b9").appendQueryParameter("hl", imaSdkSettings.getLanguage()).build();
    }

    public t(Context context, Uri uri, ImaSdkSettings imaSdkSettings) {
        this.f = context;
        this.g = new u(context, this);
        this.g.a(a(uri, imaSdkSettings).toString());
    }

    public WebView a() {
        return this.g.a();
    }

    @Override // com.google.ads.interactivemedia.v3.b.u.a
    public void a(s sVar) {
        com.google.ads.interactivemedia.v3.b.a.e eVar = (com.google.ads.interactivemedia.v3.b.a.e) sVar.c();
        String strD = sVar.d();
        s.c cVarB = sVar.b();
        switch (sVar.a()) {
            case adsManager:
                f(cVarB, strD, eVar);
                break;
            case videoDisplay:
                e(cVarB, strD, eVar);
                break;
            case adsLoader:
                d(cVarB, strD, eVar);
                break;
            case displayContainer:
                b(cVarB, strD, eVar);
                break;
            case i18n:
                c(cVarB, strD, eVar);
                break;
            case webViewLoaded:
            case log:
                a(cVarB, strD, eVar);
                break;
            default:
                String strValueOf = String.valueOf(String.valueOf(sVar.a()));
                Log.e("IMASDK", new StringBuilder(strValueOf.length() + 25).append("Unknown message channel: ").append(strValueOf).toString());
                break;
        }
    }

    private void a(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        switch (cVar) {
            case initialized:
                s.a aVarValueOf = s.a.nativeUi;
                try {
                    if (eVar.adUiStyle != null) {
                        aVarValueOf = s.a.valueOf(eVar.adUiStyle);
                    }
                    break;
                } catch (IllegalArgumentException e) {
                }
                this.h = new v(eVar.adTimeUpdateMs, aVarValueOf);
                this.i = true;
                a(SystemClock.elapsedRealtime() - this.k, str);
                b();
                break;
            case log:
                if (eVar.ln == null || eVar.n == null || eVar.m == null) {
                    String strValueOf = String.valueOf(String.valueOf(eVar));
                    Log.e("IMASDK", new StringBuilder(strValueOf.length() + 30).append("Invalid logging message data: ").append(strValueOf).toString());
                    break;
                } else {
                    String strValueOf2 = String.valueOf(eVar.n);
                    String strConcat = strValueOf2.length() != 0 ? "SDK_LOG:".concat(strValueOf2) : new String("SDK_LOG:");
                    switch (eVar.ln.charAt(0)) {
                        case 'D':
                            Log.d(strConcat, eVar.m);
                            break;
                        case 'E':
                        case 'S':
                            Log.e(strConcat, eVar.m);
                            break;
                        case 'I':
                            Log.i(strConcat, eVar.m);
                            break;
                        case 'V':
                            Log.v(strConcat, eVar.m);
                            break;
                        case 'W':
                            Log.w(strConcat, eVar.m);
                            break;
                        default:
                            String strValueOf3 = String.valueOf(eVar.ln);
                            Log.w("IMASDK", strValueOf3.length() != 0 ? "Unrecognized log level: ".concat(strValueOf3) : new String("Unrecognized log level: "));
                            Log.w(strConcat, eVar.m);
                            break;
                    }
                }
                break;
            default:
                a("other", cVar);
                break;
        }
    }

    private void a(long j, String str) {
        HashMap map = new HashMap();
        map.put("webViewLoadingTime", Long.valueOf(j));
        b(new s(s.b.webViewLoaded, s.c.csi, str, map));
    }

    private void b(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        com.google.ads.interactivemedia.v3.b.a aVar = (com.google.ads.interactivemedia.v3.b.a) this.e.get(str);
        b bVar = this.f577a.get(str);
        if (aVar == null || bVar == null) {
            String strValueOf = String.valueOf(String.valueOf(cVar));
            String strValueOf2 = String.valueOf(String.valueOf(str));
            Log.e("IMASDK", new StringBuilder(strValueOf.length() + 60 + strValueOf2.length()).append("Received displayContainer message: ").append(strValueOf).append(" for invalid session id: ").append(strValueOf2).toString());
        }
        switch (cVar) {
            case displayCompanions:
                if (eVar == null || eVar.companions == null) {
                    bVar.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Display companions message requires companions in data.");
                } else {
                    Map<String, ViewGroup> mapA = a(aVar, eVar.companions.keySet());
                    if (mapA == null) {
                        bVar.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Display requested for invalid companion slot.");
                    } else {
                        for (String str2 : mapA.keySet()) {
                            a(mapA.get(str2), eVar.companions.get(str2), str);
                        }
                    }
                }
                break;
            case showVideo:
            case hide:
                break;
            default:
                a(s.b.displayContainer.toString(), cVar);
                break;
        }
    }

    private void c(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        c cVar2 = this.c.get(str);
        if (cVar2 != null) {
            cVar2.a(cVar, eVar.translation);
        }
    }

    private Map<String, ViewGroup> a(com.google.ads.interactivemedia.v3.b.a aVar, Set<String> set) {
        HashMap map = new HashMap(set.size());
        for (String str : set) {
            CompanionAdSlot companionAdSlot = aVar.a().get(str);
            if (companionAdSlot.getContainer() == null) {
                return null;
            }
            map.put(str, companionAdSlot.getContainer());
        }
        return map;
    }

    private void d(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            String strValueOf = String.valueOf(String.valueOf(cVar));
            String strValueOf2 = String.valueOf(String.valueOf(str));
            Log.e("IMASDK", new StringBuilder(strValueOf.length() + 51 + strValueOf2.length()).append("Received request message: ").append(strValueOf).append(" for invalid session id: ").append(strValueOf2).toString());
        }
        switch (cVar) {
            case adsLoaded:
                if (eVar == null) {
                    aVar.a(str, AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "adsLoaded message did not contain cue points.");
                } else {
                    aVar.a(str, this.h, eVar.adCuePoints, eVar.internalCuePoints);
                }
                break;
            case error:
                aVar.a(str, AdError.AdErrorType.LOAD, eVar.errorCode, a(eVar.errorMessage, eVar.innerError));
                break;
            default:
                a(s.b.adsLoader.toString(), cVar);
                break;
        }
    }

    private void e(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        VideoAdPlayer videoAdPlayer = this.d.get(str);
        if (videoAdPlayer == null) {
            String strValueOf = String.valueOf(String.valueOf(cVar));
            String strValueOf2 = String.valueOf(String.valueOf(str));
            Log.e("IMASDK", new StringBuilder(strValueOf.length() + 50 + strValueOf2.length()).append("Received player message: ").append(strValueOf).append(" for invalid session id: ").append(strValueOf2).toString());
        }
        switch (cVar) {
            case play:
                if (eVar != null && eVar.videoUrl != null) {
                    videoAdPlayer.loadAd(eVar.videoUrl);
                }
                videoAdPlayer.playAd();
                break;
            case pause:
                videoAdPlayer.pauseAd();
                break;
            case resume:
                videoAdPlayer.resumeAd();
                break;
            case load:
                if (eVar != null && eVar.videoUrl != null) {
                    videoAdPlayer.loadAd(eVar.videoUrl);
                } else {
                    Log.e("IMASDK", "Load message must contain video url");
                    b bVar = this.f577a.get(str);
                    if (bVar != null) {
                        bVar.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Loading message did not contain a video url.");
                    }
                }
                break;
            case startTracking:
            case stopTracking:
                break;
            default:
                a(s.b.videoDisplay.toString(), cVar);
                break;
        }
    }

    private void f(s.c cVar, String str, com.google.ads.interactivemedia.v3.b.a.e eVar) {
        b bVar = this.f577a.get(str);
        if (bVar == null) {
            String strValueOf = String.valueOf(String.valueOf(cVar));
            String strValueOf2 = String.valueOf(String.valueOf(str));
            Log.e("IMASDK", new StringBuilder(strValueOf.length() + 51 + strValueOf2.length()).append("Received manager message: ").append(strValueOf).append(" for invalid session id: ").append(strValueOf2).toString());
        }
        com.google.ads.interactivemedia.v3.b.a.a aVar = (eVar == null || eVar.adData == null) ? null : eVar.adData;
        switch (cVar) {
            case log:
                bVar.a(AdEvent.AdEventType.LOG, aVar, eVar.logData.constructMap());
                break;
            case displayCompanions:
            case showVideo:
            case hide:
            case adsLoaded:
            case play:
            case load:
            case startTracking:
            case stopTracking:
            default:
                a(s.b.adsManager.toString(), cVar);
                break;
            case error:
                bVar.a(AdError.AdErrorType.PLAY, eVar.errorCode, a(eVar.errorMessage, eVar.innerError));
                break;
            case pause:
                bVar.a(AdEvent.AdEventType.PAUSED, aVar);
                break;
            case resume:
                bVar.a(AdEvent.AdEventType.RESUMED, aVar);
                break;
            case adMetadata:
                break;
            case loaded:
                if (aVar != null) {
                    bVar.a(AdEvent.AdEventType.LOADED, aVar);
                } else {
                    Log.e("IMASDK", "Ad loaded message requires adData");
                    bVar.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Ad loaded message did not contain adData.");
                }
                break;
            case contentPauseRequested:
                bVar.a(AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED, null);
                break;
            case contentResumeRequested:
                bVar.a(AdEvent.AdEventType.CONTENT_RESUME_REQUESTED, null);
                break;
            case complete:
                bVar.a(AdEvent.AdEventType.COMPLETED, aVar);
                break;
            case allAdsCompleted:
                bVar.a(AdEvent.AdEventType.ALL_ADS_COMPLETED, null);
                break;
            case skip:
                this.d.get(str).stopAd();
                bVar.a(AdEvent.AdEventType.SKIPPED, aVar);
                break;
            case start:
                bVar.a(AdEvent.AdEventType.STARTED, aVar);
                break;
            case firstquartile:
                bVar.a(AdEvent.AdEventType.FIRST_QUARTILE, aVar);
                break;
            case midpoint:
                bVar.a(AdEvent.AdEventType.MIDPOINT, aVar);
                break;
            case thirdquartile:
                bVar.a(AdEvent.AdEventType.THIRD_QUARTILE, aVar);
                break;
            case click:
                bVar.a(AdEvent.AdEventType.CLICKED, aVar);
                break;
        }
    }

    private void a(String str, s.c cVar) {
        String strValueOf = String.valueOf(String.valueOf(cVar));
        String strValueOf2 = String.valueOf(String.valueOf(str));
        Log.i("IMASDK", new StringBuilder(strValueOf.length() + 43 + strValueOf2.length()).append("Illegal message type ").append(strValueOf).append(" received for ").append(strValueOf2).append(" channel").toString());
    }

    private String a(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        String strValueOf = String.valueOf(String.valueOf(str));
        String strValueOf2 = String.valueOf(String.valueOf(str2));
        return new StringBuilder(strValueOf.length() + 12 + strValueOf2.length()).append(strValueOf).append(" Caused by: ").append(strValueOf2).toString();
    }

    public void a(a aVar, String str) {
        this.b.put(str, aVar);
    }

    public void a(b bVar, String str) {
        this.f577a.put(str, bVar);
    }

    public void a(c cVar, String str) {
        this.c.put(str, cVar);
    }

    public void a(String str) {
        this.c.remove(str);
    }

    public void a(VideoAdPlayer videoAdPlayer, String str) {
        this.d.put(str, videoAdPlayer);
    }

    public void a(AdDisplayContainer adDisplayContainer, String str) {
        this.e.put(str, adDisplayContainer);
    }

    public void b(s sVar) {
        this.j.add(sVar);
        b();
    }

    private void b() {
        while (this.i && !this.j.isEmpty()) {
            this.g.a(this.j.remove());
        }
    }

    public void b(String str) {
        this.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    private void a(ViewGroup viewGroup, com.google.ads.interactivemedia.v3.b.a.c cVar, String str) {
        viewGroup.removeAllViews();
        View viewA = null;
        switch (cVar.type) {
            case Html:
            case IFrame:
                viewA = a(viewGroup.getContext(), cVar);
                break;
            case Static:
                viewA = a(viewGroup.getContext(), cVar, str);
                break;
        }
        viewGroup.addView(viewA);
    }

    protected View a(Context context, com.google.ads.interactivemedia.v3.b.a.c cVar) {
        return new m(context, this, cVar);
    }

    protected View a(Context context, com.google.ads.interactivemedia.v3.b.a.c cVar, String str) {
        return new r(context, this, cVar, str);
    }
}
