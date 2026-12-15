package com.mobileapptracker;

import android.content.Context;
import android.webkit.WebView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class bt implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Parameters f812a;
    private final WeakReference b;

    public bt(Parameters parameters, Context context) {
        this.f812a = parameters;
        this.b = new WeakReference(context);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WebView webView = new WebView((Context) this.b.get());
            String userAgentString = webView.getSettings().getUserAgentString();
            webView.destroy();
            this.f812a.an = userAgentString;
        } catch (Exception e) {
        }
    }
}
