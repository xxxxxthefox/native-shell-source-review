package com.google.ads.interactivemedia.v3.b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class f implements AdsLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f552a;
    private final Context b;
    private final p c;
    private final List<AdsLoader.AdsLoadedListener> d;
    private final Map<String, AdsRequest> e;
    private com.google.android.a.g f;
    private ImaSdkSettings g;

    /* JADX INFO: compiled from: IMASDK */
    private class a extends AsyncTask<String, Void, String> {
        private AdsRequest b;
        private String c;

        public a(AdsRequest adsRequest, String str) {
            this.b = adsRequest;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            String str = strArr[0];
            try {
                if (f.this.f != null && str != null) {
                    Uri uri = Uri.parse(str);
                    if (f.this.f.b(uri)) {
                        return f.this.f.a(uri, f.this.b).toString();
                    }
                    return str;
                }
                return str;
            } catch (com.google.android.a.h e) {
                return str;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            this.b.setAdTagUrl(str);
            f.this.f552a.b(new s(s.b.adsLoader, s.c.requestAds, this.c, new com.google.ads.interactivemedia.v3.b.a.d(this.b, f.this.a(), f.this.b(), f.this.g)));
        }
    }

    public f(Context context, Uri uri, ImaSdkSettings imaSdkSettings) {
        this(new t(context, uri, imaSdkSettings), context);
        this.g = imaSdkSettings;
    }

    public f(t tVar, Context context) {
        this.c = new p();
        this.d = new ArrayList(1);
        this.e = new HashMap();
        this.g = new ImaSdkSettings();
        this.f552a = tVar;
        this.b = context;
        this.f = new com.google.android.a.g(com.google.android.a.f.a("a.3.0b9", context));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void contentComplete() {
        this.f552a.b(new s(s.b.adsLoader, s.c.contentComplete, "*"));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void requestAds(AdsRequest adsRequest) {
        String strValueOf = String.valueOf("ima_sid_");
        String strValueOf2 = String.valueOf(Integer.valueOf(new Random().nextInt(1000000000)).toString());
        a(adsRequest, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    void a(AdsRequest adsRequest, String str) {
        if (a(adsRequest)) {
            this.e.put(str, adsRequest);
            this.f552a.a(new t.a() { // from class: com.google.ads.interactivemedia.v3.b.f.1
                @Override // com.google.ads.interactivemedia.v3.b.t.a
                public void a(String str2, v vVar, List<Float> list, SortedSet<Float> sortedSet) {
                    AdsRequest adsRequest2 = (AdsRequest) f.this.e.get(str2);
                    try {
                        f.this.a(new h(new g(str2, f.this.f552a, vVar, adsRequest2.getAdDisplayContainer(), adsRequest2.getContentProgressProvider(), list, sortedSet, f.this.b), adsRequest2.getUserRequestContext()));
                    } catch (AdError e) {
                        f.this.c.a(new b(e, adsRequest2.getUserRequestContext()));
                    }
                }

                @Override // com.google.ads.interactivemedia.v3.b.t.a
                public void a(String str2, AdError.AdErrorType adErrorType, int i, String str3) {
                    f.this.c.a(new b(new AdError(adErrorType, i, str3), ((AdsRequest) f.this.e.get(str2)).getUserRequestContext()));
                }

                @Override // com.google.ads.interactivemedia.v3.b.t.a
                public void a(String str2, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str3) {
                    f.this.c.a(new b(new AdError(adErrorType, adErrorCode, str3), ((AdsRequest) f.this.e.get(str2)).getUserRequestContext()));
                }
            }, str);
            this.f552a.a(adsRequest.getAdDisplayContainer(), str);
            new a(adsRequest, str).execute(adsRequest.getAdTagUrl());
        }
    }

    private boolean a(AdsRequest adsRequest) {
        if (adsRequest == null) {
            this.c.a(new b(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "AdsRequest cannot be null.")));
            return false;
        }
        AdDisplayContainer adDisplayContainer = adsRequest.getAdDisplayContainer();
        if (adDisplayContainer == null) {
            this.c.a(new b(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad display container must be provided in the AdsRequest.")));
            return false;
        }
        if (adDisplayContainer.getAdContainer() == null) {
            this.c.a(new b(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad display container must have a UI container.")));
            return false;
        }
        if (com.google.a.a.e.a(adsRequest.getAdTagUrl()) && com.google.a.a.e.a(adsRequest.getAdsResponse())) {
            this.c.a(new b(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad tag url must non-null and non empty.")));
            return false;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public ImaSdkSettings getSettings() {
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdsLoadedListener(AdsLoader.AdsLoadedListener loadedListener) {
        this.d.add(loadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdsLoadedListener(AdsLoader.AdsLoadedListener loadedListener) {
        this.d.remove(loadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdErrorListener(AdErrorEvent.AdErrorListener errorListener) {
        this.c.a(errorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdErrorListener(AdErrorEvent.AdErrorListener errorListener) {
        this.c.b(errorListener);
    }

    void a(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        Iterator<AdsLoader.AdsLoadedListener> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onAdsManagerLoaded(adsManagerLoadedEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a() {
        return String.format("android%s:%s:%s", Build.VERSION.RELEASE, "3.0b9", this.b.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        if (this.b.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            Log.w("IMASDK", "Host application doesn't have ACCESS_NETWORK_STATE permission");
            return "android:0";
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.b.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "android:0";
        }
        return String.format("android:%d:%d", Integer.valueOf(activeNetworkInfo.getType()), Integer.valueOf(activeNetworkInfo.getSubtype()));
    }
}
