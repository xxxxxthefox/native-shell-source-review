package com.native.hybrid;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.support.v4.content.LocalBroadcastManager;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.native.hybrid.modules.RBHybridModuleAnalytics;
import com.native.hybrid.modules.RBHybridModuleChat;
import com.native.hybrid.modules.RBHybridModuleDialogs;
import com.native.hybrid.modules.RBHybridModuleGame;
import com.native.hybrid.modules.RBHybridModuleInput;
import com.native.hybrid.modules.RBHybridModuleSocial;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridWebView extends WebView {
    private static final String TAG = "RBHybrid";
    private static HashMap<String, RBHybridModule> mModules;
    private static LinkedList<WeakReference<RBHybridWebView>> mWebViewInstances = new LinkedList<>();
    private LocalBroadcastManager localBroadcastManager;
    private Handler mMainThreadHandler;
    private String mUserAgent;
    private WeakReference<RBHybridWebView> mWeakSelf;

    private class JSBridge {
        private JSBridge() {
        }

        @JavascriptInterface
        public void executeNative(final String query) {
            RBHybridWebView.this.mMainThreadHandler.post(new Runnable() { // from class: com.native.hybrid.RBHybridWebView.JSBridge.1
                @Override // java.lang.Runnable
                public void run() {
                    RBHybridWebView.this.processCommand(query);
                }
            });
        }
    }

    public RBHybridWebView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr);
        this.localBroadcastManager = LocalBroadcastManager.getInstance(getContext());
        init();
    }

    public RBHybridWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.localBroadcastManager = LocalBroadcastManager.getInstance(getContext());
        init();
    }

    public RBHybridWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.localBroadcastManager = LocalBroadcastManager.getInstance(getContext());
        init();
    }

    public RBHybridWebView(Context context) {
        super(context);
        this.localBroadcastManager = LocalBroadcastManager.getInstance(getContext());
        init();
    }

    private void init() {
        this.mWeakSelf = new WeakReference<>(this);
        mWebViewInstances.add(this.mWeakSelf);
        this.mMainThreadHandler = new Handler(getContext().getMainLooper());
        registerModules();
        JSBridge bridge = new JSBridge();
        addJavascriptInterface(bridge, "__globalNativeAndroidBridge__");
        setWebChromeClient(new WebChromeClient());
    }

    protected void finalize() throws Throwable {
        mWebViewInstances.remove(this.mWeakSelf);
        super.finalize();
    }

    private void registerModule(RBHybridModule module) {
        mModules.put(module.getModuleID(), module);
    }

    private void registerModules() {
        if (mModules == null) {
            mModules = new HashMap<>();
            registerModule(new RBHybridModuleSocial());
            registerModule(new RBHybridModuleDialogs());
            registerModule(new RBHybridModuleAnalytics());
            registerModule(new RBHybridModuleGame(this.localBroadcastManager));
            registerModule(new RBHybridModuleChat(this.localBroadcastManager));
            registerModule(new RBHybridModuleInput(this, this.localBroadcastManager));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processCommand(String query) {
        try {
            RBHybridCommand command = new RBHybridCommand(new WeakReference(this));
            JSONObject jsonObject = new JSONObject(query);
            command.setModuleID(jsonObject.getString("moduleID"));
            command.setFunctionName(jsonObject.getString("functionName"));
            command.setParams(jsonObject.getJSONObject(NativeProtocol.WEB_DIALOG_PARAMS));
            command.setCallbackID(jsonObject.optString("callbackID"));
            RBHybridModule module = mModules.get(command.getModuleID());
            if (module != null) {
                module.execute(command);
            } else {
                Log.e(TAG, "Couldn't find module with ID: " + command.getModuleID());
            }
        } catch (JSONException jsonExecption) {
            Log.e(TAG, "There was an error parsing the JSON command: " + jsonExecption.getMessage());
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        super.loadUrl(url);
    }

    public void executeNativeCallback(String callbackID, boolean success, JSONObject params) {
        String strParams = params != null ? params.toString() : "{}";
        Object[] objArr = new Object[3];
        objArr[0] = callbackID;
        objArr[1] = success ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false";
        objArr[2] = strParams;
        final String jsExec = String.format("if (window.Native.Hybrid && window.Native.Hybrid.Bridge.nativeCallback && typeof window.Native.Hybrid.Bridge.nativeCallback === \"function\") { window.Native.Hybrid.Bridge.nativeCallback('%s', %s, %s); }", objArr);
        if (this.mMainThreadHandler.getLooper().getThread() == Thread.currentThread()) {
            if (Build.VERSION.SDK_INT >= 19) {
                evaluateJavascript(jsExec, null);
                return;
            } else {
                String js = "javascript:" + jsExec;
                loadUrl(js);
                return;
            }
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.native.hybrid.RBHybridWebView.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 19) {
                    RBHybridWebView.this.evaluateJavascript(jsExec, null);
                } else {
                    String js2 = "javascript:" + jsExec;
                    RBHybridWebView.this.loadUrl(js2);
                }
            }
        });
    }

    public static void broadcastEvent(RBHybridEvent event) {
        for (int i = 0; i < mWebViewInstances.size(); i++) {
            RBHybridWebView webview = mWebViewInstances.get(i).get();
            webview.emitEvent(event);
        }
    }

    public void emitEvent(RBHybridEvent event) {
        String strParams = event.getParams() != null ? event.getParams().toString() : "{}";
        final String jsExec = String.format("if (window.Native.Hybrid && window.Native.Hybrid.Bridge.emitEvent && typeof window.Native.Hybrid.Bridge.emitEvent === \"function\") { window.Native.Hybrid.Bridge.emitEvent('%s', '%s', %s); }", event.getModuleName(), event.getName(), strParams);
        if (this.mMainThreadHandler.getLooper().getThread() == Thread.currentThread()) {
            if (Build.VERSION.SDK_INT >= 19) {
                evaluateJavascript(jsExec, null);
                return;
            } else {
                String js = "javascript:" + jsExec;
                loadUrl(js);
                return;
            }
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.native.hybrid.RBHybridWebView.2
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 19) {
                    RBHybridWebView.this.evaluateJavascript(jsExec, null);
                } else {
                    String js2 = "javascript:" + jsExec;
                    RBHybridWebView.this.loadUrl(js2);
                }
            }
        });
    }
}
