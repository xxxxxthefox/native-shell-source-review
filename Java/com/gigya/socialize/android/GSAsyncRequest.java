package com.gigya.socialize.android;

import android.os.AsyncTask;
import com.facebook.AccessToken;
import com.gigya.socialize.GSLogger;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSRequest;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.login.providers.LoginProvider;

/* JADX INFO: loaded from: classes.dex */
class GSAsyncRequest extends GSRequest {
    private GSResponseListener responseListener;
    private int timeoutMS;

    public GSAsyncRequest(String apiKey, String secret, String method, GSObject params, boolean useHTTPS, int timeoutMS, GSLogger logger) {
        super(apiKey, secret, (String) null, method, params, useHTTPS);
        setLogger(logger);
        this.timeoutMS = timeoutMS;
        GSRequest.timestampOffsetSec = GSAPI.getInstance().loadTimestampOffset();
    }

    @Override // com.gigya.socialize.GSRequest
    public void send(GSResponseListener listener, Object context) {
        this.responseListener = listener;
        beforeSend();
        new GSRequestTask(new GSResponseListener() { // from class: com.gigya.socialize.android.GSAsyncRequest.1
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method, GSResponse response, Object context2) {
                GSAsyncRequest.this.afterResponse(response, context2);
                if (GSAsyncRequest.this.responseListener != null) {
                    GSAsyncRequest.this.responseListener.onGSResponse(method, response, context2);
                }
            }
        }, context).execute(this);
    }

    private void beforeSend() {
        if (this.apiMethod.contains("accounts.login") || this.apiMethod.contains("notifyLogin")) {
            GSAPI.getInstance().clearSession();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterResponse(GSResponse response, Object context) {
        if (response.hasData()) {
            if (response.getErrorCode() == 0 && this.apiMethod.contains(".logout")) {
                GSAPI.getInstance().clearSession();
                GSAPI.getInstance().invokeSocializeListeners("logout", context);
                GSAPI.getInstance().invokeAccountsListeners("logout", context);
                return;
            }
            if ((response.getErrorCode() == 0 && response.getObject("sessionInfo", null) != null) || response.getString("sessionToken", null) != null) {
                GSObject sessionInfo = response.getObject("sessionInfo", null);
                if (sessionInfo == null) {
                    sessionInfo = response.getData();
                }
                String token = sessionInfo.getString("sessionToken", null);
                String secret = sessionInfo.getString("sessionSecret", null);
                long expiration = sessionInfo.getLong(AccessToken.EXPIRES_IN_KEY, -1L);
                if (expiration == 0) {
                    expiration = -1;
                }
                if (token != null && secret != null) {
                    String provider = getParams().getString("provider", "site");
                    GSSession newSession = new GSSession(token, secret, expiration);
                    GSAPI.getInstance().setSession(newSession, provider, null, null);
                    return;
                }
                return;
            }
            if (response.getErrorCode() == 0 && this.apiMethod.contains(".removeConnection")) {
                String providerName = getParams().getString("provider", "");
                LoginProvider nativeProvider = GSAPI.getInstance().loginProviderFactory.getLoginProvider(providerName);
                nativeProvider.clearSession();
            }
        }
    }

    private class GSRequestTask extends AsyncTask<GSRequest, Void, GSResponse> {
        GSResponseListener asyncListener;
        Object context;

        public GSRequestTask(GSResponseListener listener, Object context) {
            this.asyncListener = listener;
            this.context = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(GSResponse response) {
            GSAPI.getInstance().showProgress(false);
            if (this.asyncListener != null) {
                if (response.getErrorCode() != 0) {
                    GSAPI.err(response.getLog());
                } else {
                    GSAPI.debug(response.getLog());
                }
                if (GSAsyncRequest.this.getParams().getBool("reportError", true)) {
                    GSAPI.getInstance().reportError(GSAsyncRequest.this.apiMethod, response);
                }
                this.asyncListener.onGSResponse(GSAsyncRequest.this.apiMethod, response, this.context);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public GSResponse doInBackground(GSRequest... params) {
            GSRequest req = null;
            try {
                req = params[0];
                GSResponse res = req.send(GSAsyncRequest.this.timeoutMS);
                GSAPI.getInstance().saveTimestampOffset(GSAsyncRequest.timestampOffsetSec);
                return res;
            } catch (Exception ex) {
                if (req != null) {
                    return new GSResponse(req.getMethod(), req.getParams(), 500000, ex.toString(), req.getLogger());
                }
                return new GSResponse("", null, 500000, ex.toString(), null);
            }
        }
    }
}
