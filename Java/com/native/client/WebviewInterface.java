package com.native.client;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeWebFragment.java */
/* JADX INFO: loaded from: classes.dex */
class WebviewInterface {
    ActivityNativeMain mActivityRef;
    private WebView mWebViewRef;
    private boolean useCompat;
    boolean isFirstLaunch = true;
    private String TAG = "WebviewInterface";

    WebviewInterface(Activity act, boolean compat, WebView webview) {
        this.mActivityRef = null;
        this.useCompat = false;
        this.mWebViewRef = null;
        this.mWebViewRef = webview;
        this.useCompat = compat;
        try {
            this.mActivityRef = (ActivityNativeMain) act;
        } catch (ClassCastException e) {
            Log.e(this.TAG, "Tried to cast activity to wrong type.");
        }
        if (NativeSettings.eventsData == null) {
            RbxHttpGetRequest eventsReq = new RbxHttpGetRequest(NativeSettings.eventsUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.WebviewInterface.1
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            String nResponse = "{\"Data\":" + response.responseBodyAsString() + "}";
                            JSONObject j = new JSONObject(nResponse);
                            if (j != null) {
                                NativeSettings.eventsData = j.toString();
                                WebviewInterface.this.mWebViewRef.loadUrl("javascript:parseEvents('" + NativeSettings.baseUrlWWW() + "', " + WebviewInterface.this.stripPadding(NativeSettings.eventsData) + ", " + NativeSettings.isPhone() + ", " + WebviewInterface.this.useCompat + ");");
                            }
                        } catch (Exception e2) {
                            Log.i("EventsRequest", e2.toString());
                            NativeSettings.eventsData = null;
                        }
                    }
                }
            });
            eventsReq.execute();
        }
    }

    @JavascriptInterface
    public void LogMessage(String msg) {
    }

    @JavascriptInterface
    public String getInitSettings() {
        JSONObject json = new JSONObject();
        try {
            json.put("baseUrl", NativeSettings.baseUrlWWW());
            json.put("isFirstLaunch", this.isFirstLaunch);
            json.put("isMobile", NativeSettings.isPhone());
            json.put("profileUrl", NativeSettings.profileUrl());
            json.put("characterUrl", NativeSettings.characterUrl());
            json.put("inventoryUrl", NativeSettings.inventoryUrl());
            json.put("tradeUrl", NativeSettings.tradeUrl());
            json.put("groupsUrl", NativeSettings.groupsUrl());
            json.put("forumUrl", NativeSettings.forumUrl());
            json.put("blogUrl", NativeSettings.blogUrl());
            json.put("helpUrl", NativeSettings.helpUrl());
            json.put("settingsUrl", NativeSettings.settingsUrl());
            json.put("catalogUrl", NativeSettings.catalogUrl());
            json.put("reloadMore", NativeSettings.dontReloadMorePage);
            json.put("isEmailNotificationEnabled", (NativeSettings.isEmailNotificationEnabled() && NativeSettings.getUserEmail().isEmpty()) || (NativeSettings.isPasswordNotificationEnabled() && !NativeSettings.userHasPassword));
            json.put("useCompatibility", this.useCompat);
            if (NativeSettings.eventsData != null) {
                json.put("eventsData", stripPadding(NativeSettings.eventsData));
            }
        } catch (Exception e) {
        }
        if (this.isFirstLaunch) {
            this.isFirstLaunch = false;
        }
        if (NativeSettings.dontReloadMorePage) {
            NativeSettings.dontReloadMorePage = false;
        }
        return json.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String stripPadding(String json) {
        String stripped = json.substring(8, json.length());
        return stripped.substring(0, stripped.length() - 1);
    }

    @JavascriptInterface
    public void transitionToColor(final String newHeader, String c) {
        Handler mainThread = new Handler(Looper.getMainLooper());
        Integer color = Integer.valueOf(this.mActivityRef.getResources().getColor(R.color.black));
        if (c.equals("blue")) {
            color = Integer.valueOf(this.mActivityRef.getResources().getColor(R.color.RbxBlue1));
        } else if (c.equals("orange")) {
            color = Integer.valueOf(this.mActivityRef.getResources().getColor(R.color.RbxOrange));
        } else if (c.equals("green")) {
            color = Integer.valueOf(this.mActivityRef.getResources().getColor(R.color.RbxGreen1));
        } else if (c.equals("purple")) {
            color = Integer.valueOf(this.mActivityRef.getResources().getColor(android.R.color.holo_purple));
        }
        final Integer finalColor = new Integer(color.intValue());
        mainThread.postDelayed(new Runnable() { // from class: com.native.client.WebviewInterface.2
            @Override // java.lang.Runnable
            public void run() {
                WebviewInterface.this.mActivityRef.startNewTransition(finalColor);
                WebviewInterface.this.mActivityRef.updateMoreProperties(newHeader, finalColor);
                ActivityNativeMain activityNativeMain = WebviewInterface.this.mActivityRef;
                ActivityNativeMain.latestMorePage = "tab" + newHeader;
                RbxAnalytics.fireButtonClick("tabMore", newHeader.toLowerCase());
            }
        }, 400L);
    }

    @JavascriptInterface
    public void showSettingsDialog() {
        Handler mainThread = new Handler(Looper.getMainLooper());
        mainThread.post(new Runnable() { // from class: com.native.client.WebviewInterface.3
            @Override // java.lang.Runnable
            public void run() {
                WebviewInterface.this.mActivityRef.showSettingsDialog();
            }
        });
    }

    @JavascriptInterface
    public void fireScreenLoaded() {
        Handler mainThread = new Handler(Looper.getMainLooper());
        mainThread.post(new Runnable() { // from class: com.native.client.WebviewInterface.4
            @Override // java.lang.Runnable
            public void run() {
                ActivityNativeMain activityNativeMain = WebviewInterface.this.mActivityRef;
                ActivityNativeMain.latestMorePage = "tabMore";
                RbxAnalytics.fireScreenLoaded("more");
            }
        });
    }

    @JavascriptInterface
    public void openGameHub() {
        Handler mainThread = new Handler(Looper.getMainLooper());
        mainThread.post(new Runnable() { // from class: com.native.client.WebviewInterface.5
            @Override // java.lang.Runnable
            public void run() {
                ActivityGameHub.launch(WebviewInterface.this.mActivityRef);
            }
        });
    }

    public void clearSettingsNotification() {
        this.mWebViewRef.loadUrl("javascript:clearSettingsNotification();");
    }
}
