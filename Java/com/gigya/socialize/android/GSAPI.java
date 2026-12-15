package com.gigya.socialize.android;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.Settings;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.internal.NativeProtocol;
import com.gigya.socialize.GSArray;
import com.gigya.socialize.GSLogger;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSRequest;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.event.GSAccountsEventListener;
import com.gigya.socialize.android.event.GSConnectUIListener;
import com.gigya.socialize.android.event.GSDialogListener;
import com.gigya.socialize.android.event.GSEventListener;
import com.gigya.socialize.android.event.GSLoginUIListener;
import com.gigya.socialize.android.event.GSPluginListener;
import com.gigya.socialize.android.event.GSSocializeEventListener;
import com.gigya.socialize.android.event.GSUIListener;
import com.gigya.socialize.android.login.LoginProviderFactory;
import com.gigya.socialize.android.login.ProviderSelection;
import com.gigya.socialize.android.login.providers.FacebookProvider;
import com.gigya.socialize.android.login.providers.LoginProvider;
import com.gigya.socialize.android.ui.HostActivity;
import com.gigya.socialize.android.ui.PluginPresentor;
import com.gigya.socialize.android.utils.SimpleRunnableQueue;
import com.google.android.gms.fitness.FitnessStatusCodes;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class GSAPI {
    private static final String DEFAULT_API_DOMAIN = "us1.gigya.com";
    public static final String VERSION = "android_3.2.1";
    private GSAccountsEventListener accountsEventListener;
    private String apiDomain;
    private String apiKey;
    private Context appContext;
    private GSObject config;
    private GSEventListener eventListener;
    private String gmid;
    protected LoginProviderFactory loginProviderFactory;
    private ProgressDialog progress;
    private FragmentActivity progressActivity;
    private GSSession session;
    private SharedPreferences settings;
    private GSSocializeEventListener socializeEventListener;
    private String ucid;
    protected static String LOGTAG = "GSAPI";
    public static boolean OPTION_TRACE = false;
    public static boolean OPTION_CHECK_CONNECTIVITY = true;
    public static boolean OPTION_SHOW_PROGRESS_ON_REQUEST = false;
    public static int OPTION_REQUEST_TIMEOUT_MS = 20000;
    public static boolean OPTION_HTTPS_ENABLED = true;
    private static GSAPI instance = null;
    private LoginBehavior loginBehavior = LoginBehavior.BROWSER;
    private ArrayList<GSSocializeEventListener> socializeEventListenersArray = new ArrayList<>();
    private ArrayList<GSAccountsEventListener> accountsEventListenersArray = new ArrayList<>();
    private SimpleRunnableQueue requestsQueue = new SimpleRunnableQueue();

    public enum LoginBehavior {
        BROWSER,
        WEBVIEW_DIALOG
    }

    private GSAPI() {
    }

    public static GSAPI getInstance() {
        if (instance == null) {
            instance = new GSAPI();
        }
        return instance;
    }

    public GSSession getSession() {
        return this.session;
    }

    protected void setSession(GSSession session, final String loginProvider, final GSResponseListener userInfoListener, Object context) {
        final boolean didLogin = this.session == null || !this.session.isValid();
        this.session = session;
        saveSession();
        if (userInfoListener != null || this.eventListener != null || !this.socializeEventListenersArray.isEmpty()) {
            sendRequest("socialize.getUserInfo", new GSObject(), new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.1
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String method, GSResponse response, Object context2) {
                    if (userInfoListener != null) {
                        userInfoListener.onGSResponse(method, response, context2);
                    }
                    if (response.getErrorCode() == 0 && didLogin) {
                        GSAPI.this.invokeSocializeListeners("login", loginProvider, response.getData(), context2);
                    }
                }
            }, context);
        }
        if (!this.accountsEventListenersArray.isEmpty()) {
            sendRequest("accounts.getAccountInfo", new GSObject(), new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.2
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String method, GSResponse response, Object context2) {
                    if (response.getErrorCode() == 0 && didLogin) {
                        GSAPI.this.invokeAccountsListeners("login", response.getData(), context2);
                    }
                }
            }, context);
        }
    }

    public void setSession(GSSession session) {
        setSession(session, null, null, null);
    }

    protected String getUCID() {
        if (this.ucid == null) {
            this.ucid = this.settings.getString("ucid", null);
        }
        if (this.ucid == null) {
            this.ucid = Settings.Secure.getString(this.appContext.getContentResolver(), "android_id");
        }
        return this.ucid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUCID(String ucid) {
        this.ucid = ucid;
        SharedPreferences.Editor editor = this.settings.edit();
        editor.putString("ucid", ucid);
        editor.commit();
    }

    protected String getGMID() {
        if (this.gmid == null) {
            this.gmid = this.settings.getString("gmid", null);
        }
        return this.gmid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGMID(String gmid) {
        this.gmid = gmid;
        SharedPreferences.Editor editor = this.settings.edit();
        editor.putString("gmid", gmid);
        editor.commit();
    }

    public Context getContext() {
        return this.appContext;
    }

    public String getAPIDomain() {
        return this.apiDomain;
    }

    public String getAPIKey() {
        return this.apiKey;
    }

    public LoginBehavior getLoginBehavior() {
        return this.loginBehavior;
    }

    public void setLoginBehavior(LoginBehavior loginBehavior) {
        this.loginBehavior = loginBehavior;
        this.loginProviderFactory.updateWebProvider();
    }

    protected GSObject getConfig() {
        return this.config;
    }

    public void setEventListener(GSEventListener listener) {
        this.eventListener = listener;
    }

    public GSSocializeEventListener getSocializeEventListener() {
        return this.socializeEventListener;
    }

    public void setSocializeEventListener(GSSocializeEventListener listener) {
        removeSocializeListener(this.socializeEventListener);
        if (listener != null) {
            addSocializeListener(listener);
            this.socializeEventListener = listener;
        }
    }

    public GSAccountsEventListener getAccountsEventListener() {
        return this.accountsEventListener;
    }

    public void setAccountsEventListener(GSAccountsEventListener listener) {
        removeAccountsListener(this.accountsEventListener);
        if (listener != null) {
            addAccountsListener(listener);
            this.accountsEventListener = listener;
        }
    }

    protected void addSocializeListener(GSSocializeEventListener listener) {
        if (!this.socializeEventListenersArray.contains(listener)) {
            this.socializeEventListenersArray.add(listener);
        }
    }

    protected void removeSocializeListener(GSSocializeEventListener listener) {
        this.socializeEventListenersArray.remove(listener);
    }

    protected void addAccountsListener(GSAccountsEventListener listener) {
        if (!this.accountsEventListenersArray.contains(listener)) {
            this.accountsEventListenersArray.add(listener);
        }
    }

    protected void removeAccountsListener(GSAccountsEventListener listener) {
        this.accountsEventListenersArray.remove(listener);
    }

    public void initialize(Context context, String apiKey) {
        initialize(context, apiKey, DEFAULT_API_DOMAIN);
    }

    public void initialize(Context context, String apiKey, String apiDomain) {
        try {
            ((Activity) context).getWindow().requestFeature(2);
        } catch (Exception e) {
        }
        if (apiKey == null) {
            throw new IllegalArgumentException("Gigya API key must be specified.");
        }
        this.apiKey = apiKey;
        this.apiDomain = apiDomain;
        this.appContext = context.getApplicationContext();
        this.settings = context.getSharedPreferences("GSLIB", 0);
        this.loginProviderFactory = new LoginProviderFactory();
        loadSession();
        loadConfig();
    }

    public GSLoginRequest login(GSObject params, GSResponseListener listener, Object context) throws Exception {
        return login(params, listener, false, context);
    }

    public GSLoginRequest login(final GSObject params, final GSResponseListener listener, boolean silent, final Object context) throws Exception {
        if (OPTION_CHECK_CONNECTIVITY && !isInetConnected()) {
            notifyResponse(listener, "login", new GSResponse("login", params, 500026, null), context);
            return null;
        }
        final GSLoginRequest req = new GSLoginRequest(GSLoginRequest.LoginRequestType.login, params, listener, Boolean.valueOf(silent), context);
        this.requestsQueue.enqueue(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.3
            @Override // java.lang.Runnable
            public void run() {
                GSAPI.this.clearSession();
                try {
                    req.send();
                } catch (IllegalArgumentException ex) {
                    GSAPI.this.notifyResponse(listener, "login", new GSResponse("login", params, 400006, ex.getMessage(), null), context);
                }
            }
        });
        return req;
    }

    public void showLoginUI(GSObject params, GSLoginUIListener uiListener, Object context) {
        showUI("showLoginUI", GSLoginRequest.LoginRequestType.login, params, uiListener, context);
    }

    private void checkDisabledProviders(GSObject params) {
        if (!this.loginProviderFactory.hasLoginProvider("facebook")) {
            String disabledProviders = params.getString("disabledProviders", "");
            String newDisabledProviders = disabledProviders.length() > 0 ? "facebook," + disabledProviders : "facebook";
            params.put("disabledProviders", newDisabledProviders);
        }
    }

    private void showUI(final String method, final GSLoginRequest.LoginRequestType mode, GSObject uiParams, final GSUIListener uiListener, final Object context) {
        if (OPTION_CHECK_CONNECTIVITY && !isInetConnected()) {
            if (uiListener != null) {
                uiListener.onError(new GSResponse("showLoginUI", new GSObject(), 500026, GSResponse.getErrorMessage(500026), null), context);
            }
        } else {
            final GSObject params = uiParams != null ? uiParams : new GSObject();
            checkDisabledProviders(params);
            ProviderSelection.ProviderSelectionHandler selectionHandler = new ProviderSelection.ProviderSelectionHandler() { // from class: com.gigya.socialize.android.GSAPI.4
                @Override // com.gigya.socialize.android.login.ProviderSelection.ProviderSelectionHandler
                public void onSelect(final ProviderSelection selector, FragmentActivity selectorActivity, final String provider, String providerDisplayName) {
                    if (provider != null && provider.length() != 0) {
                        selector.showProgressDialog("Logging In");
                        selector.setDisableSelection(true);
                        try {
                            params.put("provider", provider);
                            params.put("captionText", providerDisplayName);
                            GSResponseListener responseListener = new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.4.1
                                @Override // com.gigya.socialize.GSResponseListener
                                public void onGSResponse(String method2, GSResponse response, Object context2) {
                                    selector.dismissProgressDialog();
                                    boolean cancel = response.getErrorCode() == 200001;
                                    if (cancel) {
                                        selector.show();
                                    } else {
                                        selector.finish();
                                        if (uiListener != null) {
                                            uiListener.onClose(false, context2);
                                        }
                                    }
                                    if (uiListener != null) {
                                        if (response.getErrorCode() == 0) {
                                            if (mode == GSLoginRequest.LoginRequestType.login) {
                                                ((GSLoginUIListener) uiListener).onLogin(provider, response.getData(), context2);
                                            } else if (mode == GSLoginRequest.LoginRequestType.addConnection) {
                                                ((GSConnectUIListener) uiListener).onConnectionAdded(provider, response.getData(), context2);
                                            }
                                        } else if (!cancel) {
                                            uiListener.onError(response, context2);
                                        }
                                    }
                                    selector.setDisableSelection(false);
                                }
                            };
                            if (mode == GSLoginRequest.LoginRequestType.addConnection) {
                                GSAPI.this.addConnection(params, responseListener, context);
                            } else {
                                GSAPI.this.login(params, responseListener, context);
                            }
                        } catch (Exception e) {
                            if (uiListener != null) {
                                uiListener.onError(new GSResponse(method, new GSObject(), 500001, GSResponse.getErrorMessage(500001), null), context);
                            }
                            selector.setDisableSelection(false);
                        }
                    }
                }

                @Override // com.gigya.socialize.android.login.ProviderSelection.ProviderSelectionHandler
                public void onCancel(ProviderSelection selector, FragmentActivity selectorActivity) {
                    selectorActivity.finish();
                    if (uiListener != null) {
                        uiListener.onClose(true, context);
                    }
                }

                @Override // com.gigya.socialize.android.login.ProviderSelection.ProviderSelectionHandler
                public void onError(ProviderSelection selector, FragmentActivity selectorActivity, GSObject error) {
                    selectorActivity.finish();
                    if (uiListener != null) {
                        uiListener.onClose(false, context);
                    }
                }

                @Override // com.gigya.socialize.android.login.ProviderSelection.ProviderSelectionHandler
                public void onShow(ProviderSelection selector, FragmentActivity selectorActivity) {
                    if (uiListener != null) {
                        uiListener.onLoad(context);
                    }
                }
            };
            new ProviderSelection().show(mode, params, selectionHandler);
        }
    }

    public void showPluginDialog(String pluginName, GSObject params, GSPluginListener pluginListener, GSDialogListener dialogListener) {
        new PluginPresentor().show(pluginName, params, pluginListener, dialogListener);
    }

    public void reportDeepLink(final Intent intent) {
        this.requestsQueue.enqueue(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.5
            @Override // java.lang.Runnable
            public void run() {
                LoginProvider provider = GSAPI.this.loginProviderFactory.getLoginProvider("facebook");
                if (provider.getClass() == FacebookProvider.class) {
                    ((FacebookProvider) provider).reportDeepLink(intent);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.gigya.socialize.android.GSAPI$6] */
    public void reportURIReferral(Uri uri, String provider) {
        GSObject params = new GSObject();
        params.put("f", "re");
        params.put("e", "linkback");
        params.put("url", uri.toString());
        params.put("sn", provider);
        params.put("sdk", VERSION);
        params.put("ak", getAPIKey());
        String reportURL = String.format("http://gscounters.%s/gs/api.ashx?%s", getAPIDomain(), GSRequest.buildQS(params));
        new AsyncTask<String, Void, Void>() { // from class: com.gigya.socialize.android.GSAPI.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(String[] urls) {
                HttpClient client = new DefaultHttpClient();
                HttpGet httpGet = new HttpGet(urls[0]);
                try {
                    client.execute(httpGet);
                    return null;
                } catch (Exception e) {
                    Log.e(GSAPI.LOGTAG, "Error reporting deeplink referral");
                    return null;
                }
            }
        }.execute(reportURL);
    }

    public void logout() {
        CookieSyncManager.createInstance(this.appContext);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.removeAllCookie();
        if (gotValidSession()) {
            sendRequest("socialize.logout", null, null, null);
        }
    }

    public GSLoginRequest addConnection(final GSObject params, final GSResponseListener listener, final Object context) throws IllegalArgumentException {
        if (OPTION_CHECK_CONNECTIVITY && !isInetConnected()) {
            notifyResponse(listener, "addConnection", new GSResponse("addConnection", params, 500026, null), context);
            return null;
        }
        if (!gotValidSession()) {
            notifyResponse(listener, "addConnection", new GSResponse("addConnection", params, 403000, null), context);
            return null;
        }
        final GSLoginRequest req = new GSLoginRequest(GSLoginRequest.LoginRequestType.addConnection, params, listener, context);
        this.requestsQueue.enqueue(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    req.send();
                } catch (IllegalArgumentException ex) {
                    GSAPI.this.notifyResponse(listener, "login", new GSResponse("login", params, 400006, ex.getMessage(), null), context);
                }
            }
        });
        return req;
    }

    public void removeConnection(GSObject params, final GSResponseListener listener, final Object context) {
        if (OPTION_CHECK_CONNECTIVITY && !isInetConnected()) {
            notifyResponse(listener, "removeConnection", new GSResponse("removeConnection", params, 500026, null), context);
            return;
        }
        if (!gotValidSession()) {
            notifyResponse(listener, "removeConnection", new GSResponse("removeConnection", params, 403000, null), context);
        } else {
            if (!params.containsKey("provider")) {
                notifyResponse(listener, "removeConnection", new GSResponse("removeConnection", params, 400002, null), context);
                return;
            }
            final String provider = params.getString("provider", null);
            GSResponseListener onDisconnect = new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.8
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String method, GSResponse response, Object context2) {
                    if (response.getErrorCode() == 0) {
                        GSAPI.this.invokeSocializeListeners("connectionRemoved", provider, context);
                    }
                    GSAPI.this.notifyResponse(listener, "removeConnection", response, context2);
                }
            };
            sendRequest("socialize.removeConnection", params, onDisconnect, null);
        }
    }

    public void showAddConnectionsUI(GSObject params, GSConnectUIListener uiListener, Object context) {
        if (!gotValidSession()) {
            GSResponse errorRes = new GSResponse("showAddConnectionsUI", new GSObject(), 403000, GSResponse.getErrorMessage(403000), null);
            uiListener.onError(errorRes, context);
        } else {
            showUI("showAddConnectionsUI", GSLoginRequest.LoginRequestType.addConnection, params, uiListener, context);
        }
    }

    public void sendRequest(String method, GSObject params, GSResponseListener listener, Object context) {
        sendRequest(method, params, OPTION_HTTPS_ENABLED, listener, context, OPTION_REQUEST_TIMEOUT_MS);
    }

    public void sendRequest(String method, GSObject params, GSResponseListener listener, Object context, int timeoutMS) {
        sendRequest(method, params, OPTION_HTTPS_ENABLED, listener, context, timeoutMS);
    }

    public void sendRequest(String method, GSObject params, boolean useHTTPS, GSResponseListener listener, Object context) {
        sendRequest(method, params, useHTTPS, OPTION_REQUEST_TIMEOUT_MS, listener, context, null);
    }

    public void sendRequest(String method, GSObject params, boolean useHTTPS, GSResponseListener listener, Object context, int timeoutMS) {
        sendRequest(method, params, useHTTPS, timeoutMS, listener, context, null);
    }

    protected void sendRequest(final String method, final GSObject params, final boolean useHTTPS, final int timeoutMS, final GSResponseListener listener, final Object context, final GSLogger trace) {
        if (listener != null && OPTION_CHECK_CONNECTIVITY && !isInetConnected()) {
            notifyResponse(listener, method, new GSResponse(method, params, 500026, null), context);
            return;
        }
        if (method == null || method.length() == 0) {
            notifyResponse(listener, method, new GSResponse(method, params, 400002, null), context);
            return;
        }
        if (OPTION_SHOW_PROGRESS_ON_REQUEST && !method.toLowerCase().equals("reportsdkerror") && !method.toLowerCase().equals("getsdkconfig")) {
            showProgress(true);
        }
        Runnable reqTask = new Runnable() { // from class: com.gigya.socialize.android.GSAPI.9
            @Override // java.lang.Runnable
            public void run() {
                final GSObject params2 = params == null ? new GSObject() : params;
                GSAPI.this.requestPermissionsIfNeeded(method, params2, new GSPermissionResultHandler() { // from class: com.gigya.socialize.android.GSAPI.9.1
                    @Override // com.gigya.socialize.android.GSPermissionResultHandler
                    public void onResult(boolean granted, Exception exception, List<String> declinedPermissions) {
                        GSAsyncRequest req;
                        boolean z = true;
                        params2.put("sdk", GSAPI.VERSION);
                        params2.put("targetEnv", "mobile");
                        params2.put("ucid", GSAPI.this.getUCID());
                        boolean noAuth = params2.getBool("noAuth", false);
                        if (noAuth) {
                            params2.remove("noAuth");
                            req = new GSAsyncRequest(GSAPI.getInstance().apiKey, null, method, params2, Boolean.valueOf(params2.getString("include", "").contains(",ids")).booleanValue(), timeoutMS, trace);
                        } else {
                            boolean forceHttps = params2.getString("regToken", null) != null;
                            if (useHTTPS || forceHttps) {
                                params2.put("gmid", GSAPI.this.getGMID());
                            }
                            if (GSAPI.this.session == null || !GSAPI.this.session.isValid()) {
                                String str = GSAPI.getInstance().apiKey;
                                String str2 = method;
                                GSObject gSObject = params2;
                                if (!useHTTPS && !forceHttps) {
                                    z = false;
                                }
                                req = new GSAsyncRequest(str, null, str2, gSObject, z, timeoutMS, trace);
                            } else {
                                String token = GSAPI.this.session.getToken();
                                String secret = GSAPI.this.session.getSecret();
                                String str3 = method;
                                GSObject gSObject2 = params2;
                                if (!useHTTPS && !forceHttps) {
                                    z = false;
                                }
                                req = new GSAsyncRequest(token, secret, str3, gSObject2, z, timeoutMS, trace);
                            }
                        }
                        req.setAPIDomain(GSAPI.this.apiDomain);
                        req.send(listener, context);
                    }
                });
            }
        };
        if (!method.toLowerCase().equals("getsdkconfig")) {
            this.requestsQueue.enqueue(reqTask);
        } else {
            reqTask.run();
        }
    }

    protected void loadConfig() {
        String include = NativeProtocol.RESULT_ARGS_PERMISSIONS;
        if (getGMID() == null || getUCID() == null) {
            include = NativeProtocol.RESULT_ARGS_PERMISSIONS + ",ids";
        }
        GSObject params = new GSObject();
        params.put("include", include);
        params.put("apiKey", this.apiKey);
        params.put("noAuth", true);
        params.put("enabledProviders", "");
        sendRequest("getSDKConfig", params, false, FitnessStatusCodes.NEEDS_OAUTH_PERMISSIONS, new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.10
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method, GSResponse response, Object context) {
                if (response.getErrorCode() != 0 || response.getData() == null) {
                    GSAPI.this.config = new GSObject();
                    Log.e(GSAPI.LOGTAG, "Unable to load config from server:" + response.getLog());
                } else {
                    GSAPI.this.config = response.getData();
                    GSObject ids = GSAPI.this.config.getObject("ids", null);
                    if (ids != null) {
                        GSAPI.this.setUCID(ids.getString("ucid", null));
                        GSAPI.this.setGMID(ids.getString("gmid", null));
                    }
                }
                GSAPI.this.loginProviderFactory.validatePermissions(GSAPI.this.config);
                GSAPI.this.requestsQueue.release();
            }
        }, null, null);
    }

    protected void reportError(String apiCall, GSResponse res) {
        try {
            if (this.config != null) {
                boolean shouldReport = false;
                String apiCall2 = apiCall.toLowerCase();
                GSArray rules = this.config.getArray("errorReportRules");
                if (rules != null) {
                    String resError = Integer.toString(res.getErrorCode());
                    for (int index = 0; index < rules.length(); index++) {
                        GSObject rule = rules.getObject(index);
                        String ruleMethod = rule.getString("method");
                        String ruleError = rule.getString("error");
                        if ((ruleMethod.toLowerCase().equals(apiCall2) || ruleMethod.equals("*")) && (ruleError.equals(resError) || ruleError.equals("*"))) {
                            shouldReport = true;
                            break;
                        }
                    }
                    if (shouldReport) {
                        GSObject params = new GSObject();
                        params.put("apiKey", this.apiKey);
                        params.put("log", res.getLog());
                        params.put("info", res.getErrorCode());
                        params.put("reportError", false);
                        sendRequest("reportSDKError", params, new GSResponseListener() { // from class: com.gigya.socialize.android.GSAPI.11
                            @Override // com.gigya.socialize.GSResponseListener
                            public void onGSResponse(String method, GSResponse response, Object context) {
                                if (response.getErrorCode() != 0) {
                                    Log.e(GSAPI.LOGTAG, "Unable to report SDK error." + response.getLog());
                                }
                            }
                        }, null);
                    }
                }
            }
        } catch (Exception ex) {
            Log.e(LOGTAG, ex.getMessage());
            showProgress(false);
        }
    }

    protected HashMap<String, String> getCookies(String url) {
        HashMap<String, String> map = new HashMap<>();
        String cookie = CookieManager.getInstance().getCookie(url);
        if (cookie != null) {
            String[] keyValueSets = cookie.split(";");
            for (String cstr : keyValueSets) {
                String[] keyValue = cstr.split("=");
                String key = keyValue[0];
                String value = "";
                if (keyValue.length > 1) {
                    value = keyValue[1];
                }
                map.put(key, value);
            }
        }
        return map;
    }

    protected void notifyResponse(final GSResponseListener listener, final String method, final GSResponse response, final Object context) {
        if (listener != null) {
            new Thread(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.12
                @Override // java.lang.Runnable
                public void run() {
                    if (response.getErrorCode() != 0) {
                        Log.e(GSAPI.LOGTAG, "Error Response: \n" + response.getLog());
                    }
                    listener.onGSResponse(method, response, context);
                }
            }).run();
        }
    }

    public String getLastLoginProvider() {
        return this.settings.getString("lastLoginProvider", null);
    }

    protected void setLastLoginProvider(String provider) {
        SharedPreferences.Editor editor = this.settings.edit();
        editor.putString("lastLoginProvider", provider);
        editor.commit();
    }

    protected boolean isInetConnected() {
        try {
            ConnectivityManager con = (ConnectivityManager) this.appContext.getApplicationContext().getSystemService("connectivity");
            NetworkInfo netInfo = con.getActiveNetworkInfo();
            return netInfo != null && netInfo.isConnected();
        } catch (Exception ex) {
            err("Unable to detect inet connection status", ex);
            return true;
        }
    }

    protected void saveTimestampOffset(long offset) {
        SharedPreferences.Editor editor = this.settings.edit();
        editor.putLong("tsOffset", offset);
        editor.commit();
    }

    protected long loadTimestampOffset() {
        return this.settings.getLong("tsOffset", 0L);
    }

    protected void saveSession() {
        if (this.session != null) {
            SharedPreferences.Editor editor = this.settings.edit();
            editor.putString("session.Token", this.session.getToken());
            editor.putString("session.Secret", this.session.getSecret());
            editor.putLong("session.ExpirationTime", this.session.getExpirationTime());
            editor.commit();
        }
    }

    protected void loadSession() {
        GSSession s = new GSSession();
        s.setToken(this.settings.getString("session.Token", null));
        s.setSecret(this.settings.getString("session.Secret", null));
        s.setExpirationTime(this.settings.getLong("session.ExpirationTime", -1L));
        if (s.isValid()) {
            this.session = s;
        }
    }

    protected void clearSession() {
        this.session = null;
        SharedPreferences.Editor editor = this.settings.edit();
        editor.remove("session.Token");
        editor.remove("session.Secret");
        editor.remove("session.ExpirationTime");
        editor.commit();
        for (LoginProvider provider : this.loginProviderFactory.getLoginProviders().values()) {
            provider.clearSession();
        }
    }

    protected boolean gotValidSession() {
        return this.session != null && this.session.isValid();
    }

    public void requestNewFacebookPublishPermissions(final List<String> permissions, final GSPermissionResultHandler callback) throws Exception {
        this.requestsQueue.enqueue(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.13
            @Override // java.lang.Runnable
            public void run() {
                LoginProvider fbProvider = GSAPI.this.loginProviderFactory.getLoginProvider("facebook");
                if (GSAPI.this.loginProviderFactory.getLoginProvider("facebook").getClass() == FacebookProvider.class) {
                    ((FacebookProvider) fbProvider).requestPermissions("publish", permissions, callback);
                } else if (callback != null) {
                    callback.onResult(false, new Exception("App isn't configured for Facebook native login."), null);
                }
            }
        });
    }

    public void requestNewFacebookReadPermissions(final List<String> permissions, final GSPermissionResultHandler callback) throws Exception {
        this.requestsQueue.enqueue(new Runnable() { // from class: com.gigya.socialize.android.GSAPI.14
            @Override // java.lang.Runnable
            public void run() {
                LoginProvider fbProvider = GSAPI.this.loginProviderFactory.getLoginProvider("facebook");
                if (GSAPI.this.loginProviderFactory.getLoginProvider("facebook").getClass() == FacebookProvider.class) {
                    ((FacebookProvider) fbProvider).requestPermissions("read", permissions, callback);
                } else if (callback != null) {
                    callback.onResult(false, new Exception("App isn't configured for Facebook native login."), null);
                }
            }
        });
    }

    protected void requestPermissionsIfNeeded(String method, GSObject params, GSPermissionResultHandler callback) {
        List<String> permissions = new ArrayList<>();
        String enabledProviders = params.getString("enabledProviders", "*");
        if (enabledProviders.indexOf("facebook") != -1 || enabledProviders.indexOf("*") != -1) {
            LoginProvider fbProvider = this.loginProviderFactory.getLoginProvider("facebook");
            if (fbProvider.getClass() == FacebookProvider.class && FacebookProvider.isLoggedIn()) {
                if (method.contains("publishUserAction") || method.contains("setStatus") || method.contains("checkin")) {
                    permissions.add("publish_actions");
                }
                ((FacebookProvider) fbProvider).requestPermissions("publish", permissions, callback);
                return;
            }
        }
        callback.onResult(true, null, new ArrayList());
    }

    protected void showProgress(Boolean show) {
        showProgress(show.booleanValue(), null);
    }

    protected void showProgress(boolean show, final String text) {
        if (show) {
            if (this.progressActivity == null) {
                HostActivity.create(this.appContext, new HostActivity.HostActivityHandler() { // from class: com.gigya.socialize.android.GSAPI.15
                    @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                    public void onStart(FragmentActivity activity) {
                    }

                    @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                    public void onCreate(FragmentActivity activity, Bundle savedInstanceState) {
                        if (GSAPI.this.progressActivity != null) {
                            GSAPI.this.showProgress(false);
                        }
                        GSAPI.this.progressActivity = activity;
                        try {
                            GSAPI.this.progress = ProgressDialog.show(GSAPI.this.progressActivity, "", (text == null || text.equals("")) ? "Please wait..." : text, true);
                            GSAPI.this.progress.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.gigya.socialize.android.GSAPI.15.1
                                @Override // android.content.DialogInterface.OnKeyListener
                                public boolean onKey(DialogInterface d, int keyCode, KeyEvent event) {
                                    if (keyCode != 4 || event.getRepeatCount() != 0) {
                                        return false;
                                    }
                                    if (GSAPI.this.progress != null) {
                                        GSAPI.this.progress.dismiss();
                                    }
                                    if (GSAPI.this.progressActivity != null) {
                                        GSAPI.this.progressActivity.finish();
                                    }
                                    return true;
                                }
                            });
                        } catch (Exception e) {
                        }
                    }

                    @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                    public void onCancel(FragmentActivity activity) {
                        GSAPI.this.progress.dismiss();
                        GSAPI.this.progressActivity = null;
                    }

                    @Override // com.gigya.socialize.android.ui.HostActivity.HostActivityHandler
                    public void onActivityResult(FragmentActivity activity, int requestCode, int resultCode, Intent data) {
                    }
                });
            }
        } else {
            if (this.progress != null) {
                this.progress.dismiss();
            }
            if (this.progressActivity != null) {
                this.progressActivity.finish();
            }
            this.progressActivity = null;
        }
    }

    protected void invokeSocializeListeners(String event, Object... params) {
        String methodName = "on" + event.substring(0, 1).toUpperCase() + event.substring(1);
        Method method = findMethodInClass(GSSocializeEventListener.class, methodName);
        if (this.eventListener != null) {
            try {
                method.invoke(this.eventListener, params);
            } catch (Exception e) {
            }
        }
        for (GSSocializeEventListener listener : this.socializeEventListenersArray) {
            try {
                method.invoke(listener, params);
            } catch (Exception e2) {
            }
        }
    }

    protected void invokeAccountsListeners(String event, Object... params) {
        String methodName = "on" + event.substring(0, 1).toUpperCase() + event.substring(1);
        Method method = findMethodInClass(GSAccountsEventListener.class, methodName);
        for (GSAccountsEventListener listener : this.accountsEventListenersArray) {
            try {
                method.invoke(listener, params);
            } catch (Exception e) {
            }
        }
    }

    private Method findMethodInClass(Class classObj, String methodName) {
        Method[] methods = classObj.getMethods();
        for (Method curr : methods) {
            if (curr.getName().equals(methodName)) {
                return curr;
            }
        }
        return null;
    }

    protected static void err(String msg) {
        err(msg, null);
    }

    protected static void err(Throwable t) {
        err("", t);
    }

    protected static void err(String msg, Throwable t) {
        if (OPTION_TRACE) {
            Log.e(LOGTAG, msg, t);
        }
    }

    protected static void debug(String format, Object... args) {
        debug(String.format(format, args));
    }

    protected static void debug(String msg) {
        if (OPTION_TRACE) {
            Log.d(LOGTAG, msg);
        }
    }
}
