package com.native.client;

import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;

/* JADX INFO: loaded from: classes.dex */
public class RbxAnalytics {
    private static final String TAG = "RbxAnalytics";

    public static void fireAppLaunch(String ctx) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            String url = NativeSettings.evtAppLaunchUrl(ctx);
            RbxHttpGetRequest req = new RbxHttpGetRequest(url, new OnRbxHttpRequestFinished() { // from class: com.native.client.RbxAnalytics.1
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                }
            });
            req.execute();
        }
    }

    public static void fireScreenLoaded(String ctx) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            String url = NativeSettings.evtScreenLoadedUrl(ctx);
            RbxHttpGetRequest req = new RbxHttpGetRequest(url, new OnRbxHttpRequestFinished() { // from class: com.native.client.RbxAnalytics.2
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                }
            });
            req.execute();
        }
    }

    public static void fireButtonClick(String ctx, String btn) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            fireButtonClickCommon(NativeSettings.evtButtonClickUrl(ctx, btn));
        }
    }

    public static void fireButtonClick(String ctx, String btn, String custom) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            fireButtonClickCommon(NativeSettings.evtButtonClickUrl(ctx, btn, custom));
        }
    }

    private static void fireButtonClickCommon(String url) {
        RbxHttpGetRequest req = new RbxHttpGetRequest(url, new OnRbxHttpRequestFinished() { // from class: com.native.client.RbxAnalytics.3
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
            }
        });
        req.execute();
    }

    public static void fireFormFieldValidation(String ctx, String input, boolean vis) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            fireFormFieldCommon(NativeSettings.evtFormFieldUrl(ctx, input, vis));
        }
    }

    public static void fireFormFieldValidation(String ctx, String input, String msg, boolean vis) {
        if (AndroidAppSettings.EnableRbxAnalytics()) {
            fireFormFieldCommon(NativeSettings.evtFormFieldUrl(ctx, input, vis, msg));
        }
    }

    private static void fireFormFieldCommon(String url) {
        RbxHttpGetRequest req = new RbxHttpGetRequest(url, new OnRbxHttpRequestFinished() { // from class: com.native.client.RbxAnalytics.4
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
            }
        });
        req.execute();
    }

    public static void fireClientSideError(String ctx, String error) {
        fireClientSideErrorCommon(NativeSettings.evtClientSideError(ctx, error));
    }

    public static void fireClientSideError(String ctx, String error, String custom) {
        fireClientSideErrorCommon(NativeSettings.evtClientSideError(ctx, error, custom));
    }

    private static void fireClientSideErrorCommon(String url) {
        RbxHttpGetRequest req = new RbxHttpGetRequest(url, new OnRbxHttpRequestFinished() { // from class: com.native.client.RbxAnalytics.5
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
            }
        });
        req.execute();
    }
}
