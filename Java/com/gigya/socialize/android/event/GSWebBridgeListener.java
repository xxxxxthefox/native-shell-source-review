package com.gigya.socialize.android.event;

import android.webkit.WebView;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.android.GSLoginRequest;

/* JADX INFO: loaded from: classes.dex */
public abstract class GSWebBridgeListener {
    public abstract void onPluginEvent(WebView webView, GSObject gSObject, String str);

    public void beforeLogin(WebView webView, GSLoginRequest.LoginRequestType requestType, GSObject params) {
    }

    public void onLoginResponse(WebView webView, GSResponse response) {
    }
}
