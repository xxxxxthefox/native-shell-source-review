package com.gigya.socialize.android.login.providers;

import com.facebook.internal.ServerProtocol;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSRequest;
import com.gigya.socialize.android.GSAPI;

/* JADX INFO: loaded from: classes.dex */
public abstract class GigyaProvider extends LoginProvider {
    public abstract void login(GSObject gSObject, LoginProvider.ProviderCallback providerCallback);

    public String getUrl(boolean secure, String redirectUri, String endpoint, String apiDomain, GSObject params) {
        String provider = params.getString("provider", "").toLowerCase();
        GSObject serverParams = new GSObject();
        GSObject originalParams = params.m5clone();
        String xperm = originalParams.getString(provider + "ExtraPermissions", null);
        if (xperm != null) {
            originalParams.remove(provider + "ExtraPermissions");
            serverParams.put("x_extraPermissions", xperm);
        }
        serverParams.put(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, redirectUri);
        serverParams.put(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, "token");
        serverParams.put("client_id", GSAPI.getInstance().getAPIKey());
        serverParams.put("gmidTicket", originalParams.getString("gmidTicket", null));
        serverParams.put("gmid", originalParams.getString("gmid", null));
        serverParams.put("ucid", originalParams.getString("ucid", null));
        originalParams.remove("gmidTicket");
        originalParams.remove("gmid");
        originalParams.remove("ucid");
        originalParams.remove("sessionExpiration");
        if (endpoint.equals("socialize.addConnection")) {
            serverParams.put("oauth_token", GSAPI.getInstance().getSession().getToken());
            serverParams.put("getPerms", originalParams.getInt("getPerms", 0));
            originalParams.remove("getPerms");
        } else {
            serverParams.put("x_secret_type", "oauth1");
        }
        for (String paramName : originalParams.getKeys()) {
            Object value = originalParams.get(paramName, null);
            if (paramName.startsWith("x_")) {
                serverParams.put(paramName, value);
            } else {
                serverParams.put("x_" + paramName, value);
            }
        }
        String protocol = "http";
        if (secure) {
            protocol = "https";
        }
        return String.format("%s://%s.%s/%s?%s", protocol, "socialize", apiDomain, endpoint, GSRequest.buildQS(serverParams));
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    public void login(GSObject params, Boolean silent, LoginProvider.ProviderCallback callback) {
        if (silent.booleanValue()) {
            fail(callback, "Silent login is not supported for this provider.");
        } else {
            login(params, callback);
        }
    }

    @Override // com.gigya.socialize.android.login.providers.LoginProvider
    protected void finish() {
    }
}
