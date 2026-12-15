package com.google.ads.interactivemedia.v3.b;

import android.content.Context;
import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class m extends WebView {
    public m(final Context context, final t tVar, com.google.ads.interactivemedia.v3.b.a.c cVar) {
        super(context);
        getSettings().setSupportMultipleWindows(true);
        setWebChromeClient(new WebChromeClient() { // from class: com.google.ads.interactivemedia.v3.b.m.1
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) resultMsg.obj;
                webViewTransport.setWebView(new WebView(context));
                webViewTransport.getWebView().setWebViewClient(new WebViewClient() { // from class: com.google.ads.interactivemedia.v3.b.m.1.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView view2, String url) {
                        tVar.b(url);
                        return true;
                    }
                });
                resultMsg.sendToTarget();
                return true;
            }
        });
        if (cVar.type == com.google.ads.interactivemedia.v3.b.a.c.a.Html) {
            loadData(cVar.src, "text/html", null);
        } else if (cVar.type == com.google.ads.interactivemedia.v3.b.a.c.a.IFrame) {
            loadUrl(cVar.src);
        } else {
            String strValueOf = String.valueOf(String.valueOf(cVar.type));
            throw new IllegalArgumentException(new StringBuilder(strValueOf.length() + 51).append("Companion type ").append(strValueOf).append(" is not valid for a CompanionWebView").toString());
        }
    }
}
