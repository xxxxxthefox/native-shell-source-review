package com.google.android.gms.internal;

import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzij extends WebViewClient {
    private final String zzAp;
    private boolean zzAq = false;
    private final zzfz zzAr;
    private final zzic zzmu;

    public zzij(zzfz zzfzVar, zzic zzicVar, String str) {
        this.zzAp = zzag(str);
        this.zzmu = zzicVar;
        this.zzAr = zzfzVar;
    }

    private String zzag(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.endsWith("/") ? str.substring(0, str.length() - 1) : str;
        } catch (IndexOutOfBoundsException e) {
            zzhx.zzZ(e.getMessage());
            return str;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        zzhx.zzY("JavascriptAdWebViewClient::onLoadResource: " + url);
        if (zzaf(url)) {
            return;
        }
        this.zzmu.zzeG().onLoadResource(this.zzmu.getWebView(), url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        zzhx.zzY("JavascriptAdWebViewClient::onPageFinished: " + url);
        if (this.zzAq) {
            return;
        }
        this.zzAr.zzdC();
        this.zzAq = true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        zzhx.zzY("JavascriptAdWebViewClient::shouldOverrideUrlLoading: " + url);
        if (!zzaf(url)) {
            return this.zzmu.zzeG().shouldOverrideUrlLoading(this.zzmu.getWebView(), url);
        }
        zzhx.zzY("shouldOverrideUrlLoading: received passback url");
        return true;
    }

    protected boolean zzaf(String str) {
        boolean z = false;
        String strZzag = zzag(str);
        if (!TextUtils.isEmpty(strZzag)) {
            try {
                URI uri = new URI(strZzag);
                if ("passback".equals(uri.getScheme())) {
                    zzhx.zzY("Passback received");
                    this.zzAr.zzdD();
                    z = true;
                } else if (!TextUtils.isEmpty(this.zzAp)) {
                    URI uri2 = new URI(this.zzAp);
                    String host = uri2.getHost();
                    String host2 = uri.getHost();
                    String path = uri2.getPath();
                    String path2 = uri.getPath();
                    if (com.google.android.gms.common.internal.zzw.equal(host, host2) && com.google.android.gms.common.internal.zzw.equal(path, path2)) {
                        zzhx.zzY("Passback received");
                        this.zzAr.zzdD();
                        z = true;
                    }
                }
            } catch (URISyntaxException e) {
                zzhx.zzZ(e.getMessage());
            }
        }
        return z;
    }
}
