package com.gigya.socialize.android.login.providers;

import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.ui.HostActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class LoginProvider {

    public interface ProviderCallback {
        void onResponse(GSObject gSObject);
    }

    protected abstract void finish();

    public abstract void login(GSObject gSObject, Boolean bool, ProviderCallback providerCallback);

    public void clearSession() {
    }

    protected void createActivity(HostActivity.HostActivityHandler handler) {
        HostActivity.create(GSAPI.getInstance().getContext(), handler);
    }

    protected static boolean isClassExist(String className) {
        try {
            return Class.forName(className) != null;
        } catch (Exception e) {
            return false;
        }
    }

    protected void success(ProviderCallback callback, String token, long expiration) {
        finish();
        GSObject response = new GSObject();
        response.put("providerToken", token);
        if (expiration != -1) {
            response.put("providerTokenExpiration", expiration);
        }
        callback.onResponse(response);
    }

    protected void fail(ProviderCallback callback, String errorMessage) {
        GSObject response = new GSObject();
        response.put("errorCode", 500023);
        response.put("errorMessage", errorMessage);
        fail(callback, response);
    }

    protected void fail(ProviderCallback callback, GSObject response) {
        finish();
        callback.onResponse(response);
    }

    protected void cancel(ProviderCallback callback) {
        finish();
        GSObject response = new GSObject();
        response.put("errorCode", 200001);
        response.put("errorMessage", "Operation canceled");
        callback.onResponse(response);
    }
}
