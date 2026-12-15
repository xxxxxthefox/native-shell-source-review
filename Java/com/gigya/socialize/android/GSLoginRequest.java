package com.gigya.socialize.android;

import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import com.gigya.socialize.GSArray;
import com.gigya.socialize.GSLogger;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.login.providers.GigyaWebViewProvider;
import com.gigya.socialize.android.login.providers.LoginProvider;
import com.google.android.gms.common.Scopes;

/* JADX INFO: loaded from: classes.dex */
public class GSLoginRequest {
    protected boolean canceled;
    protected Object context;
    protected int id;
    public GSLogger logger;
    protected GSObject params;
    protected String provider;
    private String providerToken;
    protected GSResponseListener responseListener;
    protected Boolean silent;
    protected LoginRequestType type;

    public enum LoginRequestType {
        login,
        addConnection,
        socialLogin
    }

    protected GSLoginRequest(LoginRequestType type, GSObject params, GSResponseListener responseListener, Object context) {
        this(type, params, responseListener, false, context);
    }

    protected GSLoginRequest(LoginRequestType type, GSObject params, GSResponseListener responseListener, Boolean silent, Object context) {
        this.canceled = true;
        this.logger = new GSLogger();
        this.type = type;
        this.responseListener = responseListener;
        this.context = context;
        this.params = params;
        this.silent = silent;
        if (params != null) {
            this.provider = params.getString("provider", null);
        }
        this.id = hashCode();
        this.logger.writeFormat("GSLoginRequest:\n\ttype=%s\\nprovider=%sn\tparams=%s", type, this.provider, params);
    }

    protected void send() throws IllegalArgumentException {
        if (this.provider == null || this.provider.equals("")) {
            throw new IllegalArgumentException("Missing \"provider\" parameter");
        }
        checkLoginProviderCompatibility();
        preProcessParameters();
        String sProvider = this.params.getString("provider", "");
        String endPoint = null;
        if (this.type == LoginRequestType.login) {
            endPoint = "socialize.login";
        } else if (this.type == LoginRequestType.addConnection) {
            endPoint = "socialize.addConnection";
        } else if (this.type == LoginRequestType.socialLogin) {
            endPoint = "accounts.socialLogin";
        }
        this.params.put("endPoint", endPoint);
        this.params.put("gmid", GSAPI.getInstance().getGMID());
        LoginProvider provider = GSAPI.getInstance().loginProviderFactory.getLoginProvider(sProvider);
        provider.login(this.params, this.silent, new LoginProvider.ProviderCallback() { // from class: com.gigya.socialize.android.GSLoginRequest.1
            @Override // com.gigya.socialize.android.login.providers.LoginProvider.ProviderCallback
            public void onResponse(GSObject response) {
                String providerToken = response.getString("providerToken", null);
                if (providerToken != null) {
                    GSLoginRequest.this.ssoLogin(providerToken, response.getLong("providerExpiration", -1L));
                } else {
                    GSLoginRequest.this.onLoginResponse(response);
                }
            }
        });
    }

    private void checkLoginProviderCompatibility() throws IllegalArgumentException {
        if (this.provider.equals("facebook") && !GSAPI.getInstance().loginProviderFactory.hasLoginProvider("facebook")) {
            throw new IllegalArgumentException("Login with Facebook is supported only using Facebook SDK native login.");
        }
    }

    private void preProcessParameters() {
        GSArray providerPerms;
        if (GSAPI.getInstance().getConfig() != null) {
            this.params.put("sdk", GSAPI.VERSION);
            this.params.put("ucid", GSAPI.getInstance().getUCID());
            GSObject permissions = GSAPI.getInstance().getConfig().getObject(NativeProtocol.RESULT_ARGS_PERMISSIONS, null);
            if (permissions != null && (providerPerms = permissions.getArray(this.provider, null)) != null && providerPerms.length() != 0) {
                this.params.put("defaultPermissions", TextUtils.join(",", providerPerms));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ssoLogin(String providerToken, long providerExpiration) {
        GSObject params = this.params.m5clone();
        params.put("endPoint", this.params.getString("endPoint", "socialize.login"));
        params.put("provider", this.provider);
        params.put("providerToken", providerToken);
        this.providerToken = providerToken;
        if (providerExpiration != -1) {
            params.put("providerExpiration", providerExpiration);
        }
        GigyaWebViewProvider webProvider = new GigyaWebViewProvider();
        webProvider.isTransparent = true;
        webProvider.login(params, new LoginProvider.ProviderCallback() { // from class: com.gigya.socialize.android.GSLoginRequest.2
            @Override // com.gigya.socialize.android.login.providers.LoginProvider.ProviderCallback
            public void onResponse(GSObject response) {
                GSLoginRequest.this.onLoginResponse(response);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginResponse(GSObject response) {
        int errorCode = response.getInt("errorCode", 0);
        String errorMessage = response.getString("errorMessage", GSResponse.getErrorMessage(errorCode));
        String regToken = response.getString("x_regToken", null);
        if (regToken != null) {
            response.remove("x_regToken");
            response.put("regToken", regToken);
        }
        String errorAndDesc = response.getString(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION, null);
        if (errorAndDesc != null) {
            response.remove(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION);
            response.remove("error");
            String[] parts = errorAndDesc.replace("+", "").split("-");
            errorCode = Integer.parseInt(parts[0].trim());
            errorMessage = parts[1];
        }
        if (errorCode == 0) {
            onSuccessResponse(response);
        } else {
            onFailResponse(response, errorCode, errorMessage);
        }
    }

    private void onFailResponse(GSObject response, int errorCode, String errorMessage) {
        if (this.responseListener != null) {
            final GSResponse finalResponse = new GSResponse(this.type.toString().toLowerCase(), response, errorCode, errorMessage, this.logger);
            String regToken = response.getString("regToken", null);
            if (errorCode == 206001 && regToken != null) {
                GSObject params = new GSObject();
                params.put("regToken", regToken);
                GSAPI.getInstance().sendRequest("accounts.getAccountInfo", params, true, new GSResponseListener() { // from class: com.gigya.socialize.android.GSLoginRequest.3
                    @Override // com.gigya.socialize.GSResponseListener
                    public void onGSResponse(String method, GSResponse response2, Object context) {
                        finalResponse.getData().put(ShareConstants.WEB_DIALOG_PARAM_DATA, response2.getObject(ShareConstants.WEB_DIALOG_PARAM_DATA, null));
                        finalResponse.getData().put(Scopes.PROFILE, response2.getObject(Scopes.PROFILE, null));
                        GSLoginRequest.this.responseListener.onGSResponse(GSLoginRequest.this.type.toString().toLowerCase(), finalResponse, context);
                    }
                }, (Object) null);
                return;
            }
            this.responseListener.onGSResponse(this.type.toString().toLowerCase(), finalResponse, this.context);
        }
    }

    private void onSuccessResponse(GSObject response) {
        final GSAPI api = GSAPI.getInstance();
        GSSession newSession = api.getSession();
        if (response.containsKey("access_token")) {
            newSession = new GSSession(response);
        }
        api.setSession(newSession, this.provider, new GSResponseListener() { // from class: com.gigya.socialize.android.GSLoginRequest.4
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method, GSResponse userInfoResponse, Object context) {
                if (GSLoginRequest.this.responseListener != null) {
                    GSLoginRequest.this.responseListener.onGSResponse(GSLoginRequest.this.type.toString().toLowerCase(), userInfoResponse, context);
                }
                if (userInfoResponse.getErrorCode() == 0) {
                    if (GSLoginRequest.this.type.equals(LoginRequestType.login)) {
                        api.setLastLoginProvider(GSLoginRequest.this.provider);
                    } else if (GSLoginRequest.this.type.equals(LoginRequestType.addConnection)) {
                        api.invokeSocializeListeners("connectionAdded", GSLoginRequest.this.provider, userInfoResponse.getData(), context);
                    }
                }
            }
        }, this.context);
    }
}
