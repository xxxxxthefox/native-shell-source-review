package com.google.ads.interactivemedia.v3.b.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.b.s;
import com.google.ads.interactivemedia.v3.b.t;
import com.google.ads.interactivemedia.v3.b.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class e extends RelativeLayout implements View.OnClickListener, t.c, w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FrameLayout f545a;
    private List<a> b;
    private final float c;
    private final String d;
    private t e;
    private boolean f;
    private float g;
    private String h;
    private b i;
    private com.google.ads.interactivemedia.v3.b.b.b j;
    private d k;
    private com.google.ads.interactivemedia.v3.b.b.a l;
    private int m;
    private int n;

    /* JADX INFO: compiled from: IMASDK */
    public interface a extends com.google.ads.interactivemedia.v3.b.b.a.InterfaceC0017a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: IMASDK */
    private enum b {
        NOT_SKIPPABLE,
        WAITING_TO_SKIP,
        SKIPPABLE
    }

    public e(Context context, VideoAdPlayer videoAdPlayer, d dVar, t tVar, String str) {
        this(context, videoAdPlayer, dVar, tVar, str, null, null);
    }

    e(Context context, VideoAdPlayer videoAdPlayer, d dVar, t tVar, String str, com.google.ads.interactivemedia.v3.b.b.a aVar, com.google.ads.interactivemedia.v3.b.b.b bVar) {
        super(context);
        this.b = new ArrayList();
        this.f = false;
        this.e = tVar;
        this.d = str;
        this.k = dVar;
        this.l = aVar;
        this.j = bVar;
        this.c = getResources().getDisplayMetrics().density;
        d(context);
        if (dVar.b) {
            c(context);
        }
        a(this.f);
    }

    public View a() {
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.b.t.c
    public void a(s.c cVar, String str) {
        switch (cVar) {
            case adRemainingTime:
                a(str);
                break;
            case learnMore:
                b(str);
                break;
            case preSkipButton:
            case skipButton:
                this.j.a(str);
                break;
        }
    }

    private void c(Context context) {
        a(context);
        this.f545a = new FrameLayout(context);
        this.f545a.addView(this.j, new RelativeLayout.LayoutParams(-2, -2));
        int iA = c.a(15, this.c);
        this.f545a.setPadding(iA, iA, 0, iA);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        this.f545a.setLayoutParams(layoutParams);
        this.f545a.setOnClickListener(this);
        addView(this.f545a);
    }

    private void d(Context context) {
        b(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        addView(this.l, layoutParams);
        this.l.a(new com.google.ads.interactivemedia.v3.b.b.a.InterfaceC0017a() { // from class: com.google.ads.interactivemedia.v3.b.b.e.1
            @Override // com.google.ads.interactivemedia.v3.b.b.a.InterfaceC0017a
            public void c() {
                Iterator it = e.this.b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).c();
                }
            }
        });
    }

    private void a(String str) {
        if (!this.f) {
            this.l.a(str);
            return;
        }
        if (!TextUtils.isEmpty(this.h)) {
            com.google.ads.interactivemedia.v3.b.b.a aVar = this.l;
            String strValueOf = String.valueOf(String.valueOf(str));
            String strValueOf2 = String.valueOf(String.valueOf(this.h));
            aVar.a(new StringBuilder(strValueOf.length() + 3 + strValueOf2.length()).append(strValueOf).append(": ").append(strValueOf2).append("»").toString());
            return;
        }
        this.l.a(str);
    }

    private void b(String str) {
        this.l.b(str);
    }

    public void a(a aVar) {
        this.b.add(aVar);
    }

    public void a(Ad ad) {
        this.m = ad.getAdPodInfo().getAdPosition();
        this.n = ad.getAdPodInfo().getTotalAds();
        a("");
        if (this.k.m) {
            b(this.k.n);
            this.e.b(new s(s.b.i18n, s.c.learnMore, this.d));
        }
        if (ad.isSkippable()) {
            this.i = b.WAITING_TO_SKIP;
            this.f545a.setVisibility(0);
            HashMap map = new HashMap(1);
            map.put("seconds", 5);
            this.e.b(new s(s.b.i18n, s.c.preSkipButton, this.d, map));
        } else {
            this.i = b.NOT_SKIPPABLE;
            if (this.f545a != null) {
                this.f545a.setVisibility(4);
            }
        }
        setVisibility(0);
    }

    @Override // com.google.ads.interactivemedia.v3.b.w.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && videoProgressUpdate.getDuration() >= 0.0f) {
            float duration = videoProgressUpdate.getDuration() - videoProgressUpdate.getCurrentTime();
            boolean z = Math.floor((double) duration) != Math.floor((double) this.g);
            if (z) {
                HashMap map = new HashMap(4);
                map.put("minutes", Integer.valueOf(((int) duration) / 60));
                map.put("seconds", Integer.valueOf(((int) duration) % 60));
                map.put("adPosition", Integer.valueOf(this.m));
                map.put("totalAds", Integer.valueOf(this.n));
                this.e.b(new s(s.b.i18n, s.c.adRemainingTime, this.d, map));
            }
            this.g = duration;
            if (this.i == b.WAITING_TO_SKIP) {
                float currentTime = 5.0f - videoProgressUpdate.getCurrentTime();
                if (currentTime <= 0.0f) {
                    this.i = b.SKIPPABLE;
                    this.e.b(new s(s.b.i18n, s.c.skipButton, this.d));
                    Iterator<a> it = this.b.iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                    return;
                }
                if (z) {
                    HashMap map2 = new HashMap(1);
                    map2.put("seconds", Float.valueOf(currentTime));
                    this.e.b(new s(s.b.i18n, s.c.preSkipButton, this.d, map2));
                }
            }
        }
    }

    public void a(boolean z) {
        this.f = z;
        c();
    }

    public void b() {
        setVisibility(4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f545a && this.i == b.SKIPPABLE) {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    protected void a(Context context) {
        this.j = new com.google.ads.interactivemedia.v3.b.b.b(context);
    }

    protected void b(Context context) {
        this.l = new com.google.ads.interactivemedia.v3.b.b.a(context, this.k);
    }

    protected void c() {
        if (this.k.b) {
            ((RelativeLayout.LayoutParams) this.f545a.getLayoutParams()).setMargins(0, 0, 0, c.a(25, this.c));
        }
    }
}
