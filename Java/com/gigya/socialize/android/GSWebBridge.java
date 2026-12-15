package com.gigya.socialize.android;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.facebook.internal.NativeProtocol;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.event.GSAccountsEventListener;
import com.gigya.socialize.android.event.GSSocializeEventListener;
import com.gigya.socialize.android.event.GSWebBridgeListener;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class GSWebBridge {
    private static final String CALLBACK_JS_PATH = "gigya._.apiAdapters.mobile.mobileCallbacks";
    private static final String GLOBAL_EVENTS_JS_PATH = "gigya._.apiAdapter.onSDKEvent";
    protected static final String REDIRECT_URL_SCHEME = "gsapi";
    private static final String WEB_BRIDGE_CONTEXT_PREFIX = "js_";
    private static ArrayList<GSWebBridge> bridges = new ArrayList<>();
    private GSAccountsEventListener accountsListener;
    private String bridgeId = WEB_BRIDGE_CONTEXT_PREFIX + UUID.randomUUID().toString();
    private GSWebBridgeListener listener;
    private GSSocializeEventListener socializeListener;
    private WebView webView;

    private enum GSWebBridgeActions {
        IS_SESSION_VALID,
        SEND_REQUEST,
        SEND_OAUTH_REQUEST,
        GET_IDS,
        ON_PLUGIN_EVENT,
        ON_CUSTOM_EVENT,
        REGISTER_FOR_NAMESPACE_EVENTS,
        ON_JS_EXCEPTION
    }

    public static void attach(WebView webview, GSWebBridgeListener listener) {
        if (findBridgeForWebView(webview) == null) {
            GSWebBridge bridge = new GSWebBridge(webview, listener);
            bridges.add(bridge);
            webview.addJavascriptInterface(new Object() { // from class: com.gigya.socialize.android.GSWebBridge.1
                @JavascriptInterface
                public String getAPIKey() {
                    return GSAPI.getInstance().getAPIKey();
                }

                @JavascriptInterface
                public String getAdapterName() {
                    return "mobile";
                }

                @JavascriptInterface
                public String getFeatures() {
                    JSONArray features = new JSONArray();
                    for (GSWebBridgeActions feature : GSWebBridgeActions.values()) {
                        features.put(feature.toString().toLowerCase());
                    }
                    return features.toString();
                }
            }, "__gigAPIAdapterSettings");
        }
    }

    public static void detach(WebView webview) {
        GSWebBridge bridge = findBridgeForWebView(webview);
        bridges.remove(bridge);
        GSAPI.getInstance().removeAccountsListener(bridge.accountsListener);
        GSAPI.getInstance().removeSocializeListener(bridge.socializeListener);
    }

    public static boolean handleUrl(WebView webView, String url) {
        GSWebBridge bridge;
        if (!url.startsWith("gsapi://") || (bridge = findBridgeForWebView(webView)) == null) {
            return false;
        }
        return bridge.handleUrl(url);
    }

    private static GSWebBridge findBridgeForWebView(WebView webView) {
        for (GSWebBridge bridge : bridges) {
            if (bridge.webView == webView) {
                return bridge;
            }
        }
        return null;
    }

    private GSWebBridge(WebView webView, GSWebBridgeListener listener) {
        this.webView = webView;
        this.listener = listener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean handleUrl(String urlString) {
        Uri url = Uri.parse(urlString);
        GSObject data = new GSObject();
        data.parseQueryString(url.getEncodedQuery());
        try {
            GSWebBridgeActions action = GSWebBridgeActions.valueOf(url.getHost().toUpperCase());
            String method = url.getPath().replace("/", "");
            String callbackId = data.getString("callbackID", null);
            GSObject params = new GSObject();
            params.parseQueryString(data.getString(NativeProtocol.WEB_DIALOG_PARAMS, null));
            GSObject settings = new GSObject();
            settings.parseQueryString(data.getString("settings", null));
            switch (action) {
                case IS_SESSION_VALID:
                    GSSession session = GSAPI.getInstance().getSession();
                    boolean isSessionValid = session != null && session.isValid();
                    invokeCallback(callbackId, Boolean.valueOf(isSessionValid));
                    return true;
                case SEND_REQUEST:
                    sendRequest(method, params, settings, callbackId);
                    return true;
                case SEND_OAUTH_REQUEST:
                    sendOAuthRequest(method, params, settings, callbackId);
                    return true;
                case GET_IDS:
                    getIDs(callbackId);
                    return true;
                case ON_PLUGIN_EVENT:
                    receivePluginEvent(params);
                    return true;
                case REGISTER_FOR_NAMESPACE_EVENTS:
                    registerForNamespaceEvents(params);
                    return true;
                default:
                    return true;
            }
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private void sendRequest(String method, GSObject params, GSObject settings, final String callbackId) {
        boolean forceHttps = settings.getBool("forceHttps", false) || settings.getBool("requiresSession", false);
        params.put("ctag", "webbridge");
        GSAPI.getInstance().sendRequest(method, params, GSAPI.OPTION_HTTPS_ENABLED || forceHttps, new GSResponseListener() { // from class: com.gigya.socialize.android.GSWebBridge.2
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method2, GSResponse response, Object context) {
                GSWebBridge.this.invokeCallback(callbackId, response);
            }
        }, this.bridgeId);
    }

    private void sendOAuthRequest(String method, GSObject params, GSObject settings, final String callbackId) {
        GSLoginRequest.LoginRequestType requestType;
        String[] methodParts = method.split("\\.");
        try {
            requestType = GSLoginRequest.LoginRequestType.valueOf(methodParts[methodParts.length - 1]);
        } catch (Exception e) {
            requestType = GSLoginRequest.LoginRequestType.login;
        }
        if (this.listener != null) {
            this.listener.beforeLogin(this.webView, requestType, params);
        }
        GSLoginRequest request = new GSLoginRequest(requestType, params, new GSResponseListener() { // from class: com.gigya.socialize.android.GSWebBridge.3
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String method2, GSResponse response, Object context) {
                if (response.getErrorCode() != 0) {
                    response.getData().put("errorCode", response.getErrorCode());
                    GSWebBridge.this.invokeCallback(callbackId, response);
                } else {
                    GSObject user = new GSObject();
                    user.put("userInfo", response.getData());
                    user.put("errorCode", response.getErrorCode());
                    GSWebBridge.this.invokeCallback(callbackId, user);
                }
                if (GSWebBridge.this.listener != null) {
                    GSWebBridge.this.listener.onLoginResponse(GSWebBridge.this.webView, response);
                }
            }
        }, this.bridgeId);
        try {
            request.send();
        } catch (Exception ex) {
            GSResponse response = new GSResponse(method, params, 400122, ex.getMessage(), null);
            invokeCallback(callbackId, response);
            if (this.listener != null) {
                this.listener.onLoginResponse(this.webView, response);
            }
        }
    }

    private void getIDs(String callbackId) {
        GSObject ids = new GSObject();
        ids.put("ucid", GSAPI.getInstance().getUCID());
        ids.put("gcid", GSAPI.getInstance().getGMID());
        invokeCallback(callbackId, ids);
    }

    private void receivePluginEvent(GSObject event) {
        String containerId = event.getString("sourceContainerID", null);
        if (this.listener != null && containerId != null) {
            this.listener.onPluginEvent(this.webView, event, containerId);
        }
    }

    private void registerForNamespaceEvents(GSObject params) {
        String namespace = params.getString("namespace", "");
        if ("socialize".equals(namespace) && this.socializeListener == null) {
            this.socializeListener = new GSSocializeEventListener() { // from class: com.gigya.socialize.android.GSWebBridge.4
                @Override // com.gigya.socialize.android.event.GSSocializeEventListener
                public void onLogin(String provider, GSObject user, Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSObject event = new GSObject();
                        event.put("user", user);
                        event.put("provider", provider);
                        GSWebBridge.this.invokeGlobalEvent("socialize.login", event);
                    }
                }

                @Override // com.gigya.socialize.android.event.GSSocializeEventListener
                public void onLogout(Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSWebBridge.this.invokeGlobalEvent("socialize.logout", null);
                        GSWebBridge.this.invokeGlobalEvent("accounts.logout", null);
                    }
                }

                @Override // com.gigya.socialize.android.event.GSSocializeEventListener
                public void onConnectionAdded(String provider, GSObject user, Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSObject event = new GSObject();
                        event.put("user", user);
                        event.put("provider", provider);
                        GSWebBridge.this.invokeGlobalEvent("socialize.connectionAdded", event);
                    }
                }

                @Override // com.gigya.socialize.android.event.GSSocializeEventListener
                public void onConnectionRemoved(String provider, Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSObject event = new GSObject();
                        event.put("provider", provider);
                        GSWebBridge.this.invokeGlobalEvent("socialize.connectionRemoved", event);
                    }
                }
            };
            GSAPI.getInstance().addSocializeListener(this.socializeListener);
        } else if ("accounts".equals(namespace) && this.accountsListener == null) {
            this.accountsListener = new GSAccountsEventListener() { // from class: com.gigya.socialize.android.GSWebBridge.5
                @Override // com.gigya.socialize.android.event.GSAccountsEventListener
                public void onLogin(GSObject account, Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSWebBridge.this.invokeGlobalEvent("accounts.login", account.m5clone());
                    }
                }

                @Override // com.gigya.socialize.android.event.GSAccountsEventListener
                public void onLogout(Object context) {
                    if (context == null || !context.equals(GSWebBridge.this.bridgeId)) {
                        GSWebBridge.this.invokeGlobalEvent("socialize.logout", null);
                        GSWebBridge.this.invokeGlobalEvent("accounts.logout", null);
                    }
                }
            };
            GSAPI.getInstance().addAccountsListener(this.accountsListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeCallback(String callbackId, Object result) {
        String value;
        if (result instanceof GSResponse) {
            value = ((GSResponse) result).getData().toJsonString();
        } else {
            value = result.toString();
        }
        String invocation = String.format("javascript:%s['%s'](%s);", CALLBACK_JS_PATH, callbackId, value);
        this.webView.loadUrl(invocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeGlobalEvent(String eventName, GSObject params) {
        if (params == null) {
            params = new GSObject();
        }
        params.put("eventName", eventName);
        String invocation = String.format("javascript:%s(%s);", GLOBAL_EVENTS_JS_PATH, params);
        this.webView.loadUrl(invocation);
    }
}
