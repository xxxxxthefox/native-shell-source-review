package com.google.ads.interactivemedia.v3.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f579a;
    private final WebView b;

    /* JADX INFO: compiled from: IMASDK */
    public interface a {
        void a(s sVar);
    }

    public u(Context context, a aVar) {
        this(new WebView(context), aVar);
    }

    public u(WebView webView, a aVar) {
        this.f579a = aVar;
        this.b = webView;
        this.b.setBackgroundColor(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.google.ads.interactivemedia.v3.b.u.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (!url.startsWith("gmsg://")) {
                    return false;
                }
                u.this.b(url);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                String strValueOf = String.valueOf(url);
                u.c(strValueOf.length() != 0 ? "Started ".concat(strValueOf) : new String("Started "));
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                String strValueOf = String.valueOf(url);
                u.c(strValueOf.length() != 0 ? "Finished ".concat(strValueOf) : new String("Finished "));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                String strValueOf = String.valueOf(String.valueOf(description));
                String strValueOf2 = String.valueOf(String.valueOf(failingUrl));
                u.c(new StringBuilder(strValueOf.length() + 20 + strValueOf2.length()).append("Error: ").append(errorCode).append(" ").append(strValueOf).append(" ").append(strValueOf2).toString());
            }
        });
    }

    public WebView a() {
        return this.b;
    }

    public void a(String str) {
        this.b.loadUrl(str);
    }

    @TargetApi(19)
    public void a(s sVar) {
        String strE = sVar.e();
        String strValueOf = String.valueOf(String.valueOf(sVar));
        String strValueOf2 = String.valueOf(String.valueOf(strE));
        c(new StringBuilder(strValueOf.length() + 32 + strValueOf2.length()).append("Sending javascript msg: ").append(strValueOf).append(" as URL ").append(strValueOf2).toString());
        if (Build.VERSION.SDK_INT >= 19) {
            this.b.evaluateJavascript(strE, null);
        } else {
            this.b.loadUrl(strE);
        }
    }

    protected void b(String str) {
        try {
            s sVarA = s.a(str);
            String strValueOf = String.valueOf(String.valueOf(sVarA));
            String strValueOf2 = String.valueOf(String.valueOf(str));
            c(new StringBuilder(strValueOf.length() + 24 + strValueOf2.length()).append("Received msg: ").append(strValueOf).append(" from URL ").append(strValueOf2).toString());
            this.f579a.a(sVarA);
        } catch (IllegalArgumentException e) {
            String strValueOf3 = String.valueOf("Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: ");
            String strValueOf4 = String.valueOf(str);
            Log.w("IMASDK", strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
        } catch (Exception e2) {
            String strValueOf5 = String.valueOf(str);
            Log.e("IMASDK", strValueOf5.length() != 0 ? "An internal error occured parsing message from javascript.  Message to be parsed: ".concat(strValueOf5) : new String("An internal error occured parsing message from javascript.  Message to be parsed: "), e2);
        }
    }

    static final void c(String str) {
    }
}
