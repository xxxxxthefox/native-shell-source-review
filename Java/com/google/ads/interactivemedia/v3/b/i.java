package com.google.ads.interactivemedia.v3.b;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class i implements w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f559a;
    private t b;
    private v c;
    private AdDisplayContainer d;
    private com.google.ads.interactivemedia.v3.b.b.e e;
    private Context f;
    private com.google.ads.interactivemedia.v3.b.a.a g;
    private a h = new a(this, null);

    public i(String str, v vVar, t tVar, AdDisplayContainer adDisplayContainer, Context context) {
        this.b = tVar;
        this.c = vVar;
        this.f = context;
        this.f559a = str;
        this.d = adDisplayContainer;
    }

    public void a(com.google.ads.interactivemedia.v3.b.a.a aVar) {
        if (this.g != null) {
            a((Ad) this.g);
        }
        if (aVar.isLinear()) {
            this.g = aVar;
            b(aVar);
        }
    }

    public void a(Ad ad) {
        if (this.g != null && !this.g.equals(ad)) {
            Log.e("IMASDK", "Cannot stop non current ad UI");
        } else {
            a();
            this.g = null;
        }
    }

    /* JADX INFO: renamed from: com.google.ads.interactivemedia.v3.b.i$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f560a;

        static {
            try {
                b[s.a.nativeUi.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                b[s.a.webView.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            f560a = new int[com.google.ads.interactivemedia.v3.b.a.c.a.values().length];
            try {
                f560a[com.google.ads.interactivemedia.v3.b.a.c.a.Html.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f560a[com.google.ads.interactivemedia.v3.b.a.c.a.IFrame.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f560a[com.google.ads.interactivemedia.v3.b.a.c.a.Static.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private void b(Ad ad) {
        switch (this.c.b()) {
            case nativeUi:
                this.e = new com.google.ads.interactivemedia.v3.b.b.e(this.f, this.d.getPlayer(), com.google.ads.interactivemedia.v3.b.b.d.a(ad), this.b, this.f559a);
                this.b.a(this.e, this.f559a);
                this.e.a(this.h);
                this.d.getAdContainer().addView(this.e.a());
                this.e.a(ad);
                break;
            case webView:
                this.d.getAdContainer().addView(this.b.a());
                break;
        }
    }

    public void a() {
        switch (this.c.b()) {
            case nativeUi:
                if (this.e != null) {
                    this.e.b();
                    this.d.getAdContainer().removeView(this.e.a());
                    this.e = null;
                    this.b.a(this.f559a);
                }
                break;
            case webView:
                this.d.getAdContainer().removeView(this.b.a());
                break;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.b.w.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (this.e != null) {
            this.e.a(videoProgressUpdate);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    private class a implements com.google.ads.interactivemedia.v3.b.b.e.a {
        private a() {
        }

        /* synthetic */ a(i iVar, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.ads.interactivemedia.v3.b.b.e.a
        public void a() {
            i.this.b.b(new s(s.b.videoDisplay, s.c.skip, i.this.f559a));
        }

        @Override // com.google.ads.interactivemedia.v3.b.b.e.a
        public void b() {
        }

        @Override // com.google.ads.interactivemedia.v3.b.b.a.InterfaceC0017a
        public void c() {
            String clickThruUrl = i.this.g.getClickThruUrl();
            if (!com.google.a.a.d.a(clickThruUrl)) {
                i.this.b.b(new s(s.b.videoDisplay, s.c.click, i.this.f559a));
                i.this.b.b(clickThruUrl);
            }
        }
    }
}
