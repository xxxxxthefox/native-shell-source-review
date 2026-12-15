package com.gigya.socialize.android;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.internal.ServerProtocol;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.android.event.GSDialogListener;
import com.gigya.socialize.android.event.GSPluginListener;
import com.gigya.socialize.android.event.GSWebBridgeListener;
import com.immersion.hapticmediasdk.HapticContentSDK;

/* JADX INFO: loaded from: classes.dex */
public class GSPluginFragment extends DialogFragment {
    private static final String CONTAINER_ID = "pluginContainer";
    private static final String ON_JS_EXCEPTION = "on_js_exception";
    private static final String ON_JS_LOAD_ERROR = "on_js_load_error";
    private static final String PARAMS_BUNDLE_KEY = "pluginParams";
    private static final String PLUGIN_BUNDLE_KEY = "pluginName";
    private static final String SHOW_DIALOG_BUNDLE_KEY = "showAsDialog";
    private GSDialogListener dismissListener;
    private GSPluginListener listener;
    private GSObject params;
    private String plugin;
    private ProgressBar progressBar;
    private WebView webView;
    private boolean startedLoadingPlugin = false;
    private boolean showLoadingProgress = true;
    private boolean showLoginProgress = true;
    private int jsLoadingTimeout = HapticContentSDK.f15b04440444044404440444;

    public static GSPluginFragment newInstance(String plugin, GSObject params) {
        return newInstance(plugin, params, false);
    }

    public static GSPluginFragment newInstance(String plugin, GSObject params, boolean showAsDialog) {
        GSPluginFragment fragment = new GSPluginFragment();
        Bundle args = fragment.getArguments();
        if (args == null) {
            args = new Bundle();
        }
        if (params == null) {
            params = new GSObject();
        }
        args.putString(PLUGIN_BUNDLE_KEY, plugin);
        args.putString(PARAMS_BUNDLE_KEY, params.toJsonString());
        args.putBoolean(SHOW_DIALOG_BUNDLE_KEY, showAsDialog);
        fragment.setArguments(args);
        return fragment;
    }

    public GSPluginFragment() {
    }

    public GSPluginFragment(Bundle args) {
        setArguments(args);
    }

    public GSPluginListener getPluginListener() {
        return this.listener;
    }

    public void setPluginListener(GSPluginListener listener) {
        this.listener = listener;
    }

    public GSDialogListener getOnDismissListener() {
        return this.dismissListener;
    }

    public void setOnDismissListener(GSDialogListener dismissListener) {
        this.dismissListener = dismissListener;
    }

    public boolean getShowLoadingProgress() {
        return this.showLoadingProgress;
    }

    public void setShowLoadingProgress(boolean showLoadingProgress) {
        this.showLoadingProgress = showLoadingProgress;
    }

    public boolean getShowLoginProgress() {
        return this.showLoginProgress;
    }

    public void setShowLoginProgress(boolean showLoginProgress) {
        this.showLoginProgress = showLoginProgress;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setShowsDialog(getArguments().getBoolean(SHOW_DIALOG_BUNDLE_KEY));
        this.webView = new WebView(getActivity());
        this.webView.getSettings().setJavaScriptEnabled(true);
        GSWebBridge.attach(this.webView, new GSWebBridgeListener() { // from class: com.gigya.socialize.android.GSPluginFragment.1
            @Override // com.gigya.socialize.android.event.GSWebBridgeListener
            public void beforeLogin(WebView webView, GSLoginRequest.LoginRequestType requestType, GSObject params) {
                if (GSPluginFragment.this.showLoginProgress) {
                    GSPluginFragment.this.progressBar.setVisibility(0);
                }
            }

            @Override // com.gigya.socialize.android.event.GSWebBridgeListener
            public void onLoginResponse(WebView webView, GSResponse response) {
                GSPluginFragment.this.progressBar.setVisibility(4);
            }

            @Override // com.gigya.socialize.android.event.GSWebBridgeListener
            public void onPluginEvent(WebView webView, GSObject event, String containerID) {
                if (containerID.equals(GSPluginFragment.CONTAINER_ID)) {
                    String eventName = event.getString("eventName", "");
                    if (eventName.equals("load")) {
                        GSPluginFragment.this.progressBar.setVisibility(4);
                    }
                    if (GSPluginFragment.this.listener != null) {
                        if (eventName.equals("load")) {
                            GSPluginFragment.this.listener.onLoad(GSPluginFragment.this, event);
                        } else if (eventName.equals("error")) {
                            GSPluginFragment.this.listener.onError(GSPluginFragment.this, event);
                        } else {
                            GSPluginFragment.this.listener.onEvent(GSPluginFragment.this, event);
                        }
                    }
                    if ((eventName.equals("hide") || eventName.equals("close")) && GSPluginFragment.this.getShowsDialog()) {
                        GSPluginFragment.this.dismiss();
                        if (GSPluginFragment.this.dismissListener != null) {
                            GSPluginFragment.this.dismissListener.onDismiss(false, event);
                        }
                    }
                }
            }
        });
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.gigya.socialize.android.GSPluginFragment.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String urlString) {
                Uri url = Uri.parse(urlString);
                if (url.getScheme().equals("gsapi") && url.getHost().equals(GSPluginFragment.ON_JS_LOAD_ERROR)) {
                    GSObject error = new GSObject();
                    error.put("errorCode", 500032);
                    error.put("description", "Failed loading socialize.js");
                    GSPluginFragment.this.onError(error);
                    return true;
                }
                if (url.getScheme().equals("gsapi") && url.getHost().equals(GSPluginFragment.ON_JS_EXCEPTION)) {
                    GSObject data = new GSObject();
                    data.parseQueryString(url.getQuery());
                    String exceptionString = data.getString("ex", "");
                    GSObject error2 = new GSObject();
                    error2.put("errorCode", 405001);
                    error2.put("description", "Javascript error while loading plugin. Please make sure the plugin name is correct.");
                    error2.put("jsError", exceptionString);
                    GSPluginFragment.this.onError(error2);
                    return true;
                }
                if (!GSWebBridge.handleUrl(view, urlString)) {
                    Intent browserIntent = new Intent("android.intent.action.VIEW", url);
                    GSPluginFragment.this.startActivity(browserIntent);
                    return true;
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (GSPluginFragment.this.showLoadingProgress) {
                    GSPluginFragment.this.progressBar.setVisibility(0);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                GSObject error = new GSObject();
                error.put("errorCode", 500032);
                error.put("description", "Failed loading " + failingUrl);
                GSPluginFragment.this.onError(error);
            }
        });
        loadFromBundle(getArguments());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        String title = this.params.getString("captionText", null);
        if (title == null) {
            dialog.requestWindowFeature(1);
        } else {
            dialog.setTitle(title);
        }
        return dialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Activity activity = getActivity();
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        Display display = windowManager.getDefaultDisplay();
        if (getShowsDialog()) {
            this.webView.setLayoutParams(new FrameLayout.LayoutParams(-1, (display.getHeight() * 8) / 10));
        } else {
            this.webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        FrameLayout layout = new FrameLayout(activity);
        layout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (this.webView.getParent() != null) {
            ((FrameLayout) this.webView.getParent()).removeView(this.webView);
        }
        layout.addView(this.webView);
        FrameLayout.LayoutParams progressLayout = new FrameLayout.LayoutParams(-2, -2);
        progressLayout.gravity = 17;
        this.progressBar = new ProgressBar(activity);
        this.progressBar.setIndeterminate(true);
        this.progressBar.setLayoutParams(progressLayout);
        this.progressBar.setVisibility(4);
        layout.addView(this.progressBar);
        return layout;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!this.startedLoadingPlugin) {
            getView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gigya.socialize.android.GSPluginFragment.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int fragmentWidth = GSPluginFragment.this.getView().getWidth();
                    if (fragmentWidth > 0 && !GSPluginFragment.this.startedLoadingPlugin) {
                        String html = GSPluginFragment.this.buildPluginHTML();
                        GSPluginFragment.this.webView.loadDataWithBaseURL("http://www.gigya.com", html, "text/html", "utf-8", null);
                        GSPluginFragment.this.startedLoadingPlugin = true;
                        GSPluginFragment.this.getView().getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                }
            });
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        if (this.dismissListener != null) {
            this.dismissListener.onDismiss(true, null);
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (getRetainInstance() && dialog != null) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        if (this.webView != null) {
            this.webView.loadUrl("about:blank");
            this.webView.setWebViewClient(null);
            this.webView.setWebChromeClient(null);
            GSWebBridge.detach(this.webView);
        }
        super.onDestroy();
    }

    private void loadFromBundle(Bundle args) {
        if (args != null) {
            this.webView.restoreState(args);
            this.plugin = args.getString(PLUGIN_BUNDLE_KEY);
            try {
                this.params = new GSObject(args.getString(PARAMS_BUNDLE_KEY));
            } catch (Exception e) {
                this.params = new GSObject();
            }
        }
    }

    private void prepareParams() {
        this.params.put("containerID", CONTAINER_ID);
        if (this.params.getString("deviceType", null) == null) {
            this.params.put("deviceType", "mobile");
        }
        if (this.plugin.contains("commentsUI") && this.params.getInt(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, -1) == -1) {
            this.params.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, 2);
        }
        if (this.plugin.contains("commentsUI")) {
            this.params.put("hideShareButtons", true);
        }
        if (this.plugin.contains("RatingUI") && this.params.getString("showCommentButton", null) == null) {
            this.params.put("showCommentButton", false);
        }
        float density = getActivity().getResources().getDisplayMetrics().density;
        this.params.put("width", (getView().getWidth() / density) - 16.0f);
        if (!GSAPI.getInstance().loginProviderFactory.hasLoginProvider("facebook")) {
            String disabledProviders = this.params.getString("disabledProviders", "");
            this.params.put("disabledProviders", "facebook," + disabledProviders);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String buildPluginHTML() {
        prepareParams();
        return String.format("<head><meta name='viewport' content='initial-scale=1,maximum-scale=1,user-scalable=no' /><script>function onJSException(ex) {document.location.href = '%s://%s?ex=' + encodeURIComponent(ex);}function onJSLoad() {if (gigya && gigya.isGigya)window.__wasSocializeLoaded = true;}setTimeout(function() {if (!window.__wasSocializeLoaded)document.location.href = '%s://%s';}, %s);</script><script src='http://cdn.gigya.com/JS/socialize.js?apikey=%s' type='text/javascript' onLoad='onJSLoad();'></script></head><body><div id='%s'></div><script>try {gigya._.apiAdapters.mobile.showPlugin('%s', %s);} catch (ex) { onJSException(ex); }</script></body>", "gsapi", ON_JS_EXCEPTION, "gsapi", ON_JS_LOAD_ERROR, Integer.valueOf(this.jsLoadingTimeout), GSAPI.getInstance().getAPIKey(), CONTAINER_ID, this.plugin, this.params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(GSObject error) {
        if (this.listener != null) {
            this.listener.onError(this, error);
        }
    }
}
