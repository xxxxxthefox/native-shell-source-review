package com.gigya.socialize.android.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.android.GSAPI;

/* JADX INFO: loaded from: classes.dex */
public class WebViewFragment extends DialogFragment {
    private static SparseArray<WebViewFragmentHandler> handlers = new SparseArray<>();
    private int handlerId;
    private boolean isTransparent;
    private ProgressBar progressBar;
    private String resultPrefix;
    private String tag;
    private String title;
    private String url;
    private WebView webview;

    public interface WebViewFragmentHandler {
        void onResult(GSObject gSObject);
    }

    public static WebViewFragment create(FragmentActivity activity, String tag, String title, String url, String resultPrefix, WebViewFragmentHandler handler, Boolean isTransparent) {
        WebViewFragment webview = new WebViewFragment();
        webview.title = title;
        webview.url = url;
        webview.resultPrefix = resultPrefix;
        webview.tag = tag;
        webview.isTransparent = isTransparent.booleanValue();
        int id = handler.hashCode();
        handlers.put(id, handler);
        webview.handlerId = id;
        FragmentTransaction ft = activity.getSupportFragmentManager().beginTransaction();
        ft.add(webview, tag);
        ft.commit();
        return webview;
    }

    public void show(FragmentActivity activity) {
        FragmentTransaction ft = activity.getSupportFragmentManager().beginTransaction();
        ft.add(this, this.tag);
        ft.commitAllowingStateLoss();
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            restoreInstanceState(savedInstanceState);
        }
        setShowsDialog(!this.isTransparent);
        this.webview = new WebView(getActivity());
        this.webview.setVerticalScrollBarEnabled(true);
        this.webview.setHorizontalScrollBarEnabled(true);
        WebSettings webSettings = this.webview.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setUseWideViewPort(true);
        this.webview.setInitialScale(1);
        this.webview.setFocusable(true);
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.gigya.socialize.android.ui.WebViewFragment.1
            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                result.confirm();
                return true;
            }
        });
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.gigya.socialize.android.ui.WebViewFragment.2
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (GSAPI.OPTION_TRACE) {
                    Log.d("GigyaWebViewFragment", "Navigating to " + url);
                }
                WebViewFragment.this.progressBar.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                WebViewFragment.this.progressBar.setVisibility(4);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (!url.startsWith(WebViewFragment.this.resultPrefix)) {
                    return false;
                }
                GSObject resultParams = new GSObject();
                resultParams.parseURL(url.replace("gsapi", "http"));
                WebViewFragment.this.finish(resultParams);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                GSObject resultParams = new GSObject();
                resultParams.put("errorCode", errorCode);
                resultParams.put("description", description);
                resultParams.put("failingUrl", failingUrl);
                WebViewFragment.this.finish(resultParams);
            }
        });
        this.webview.loadUrl(this.url);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Activity activity = getActivity();
        WindowManager wm = (WindowManager) getActivity().getSystemService("window");
        Display display = wm.getDefaultDisplay();
        FrameLayout layout = new FrameLayout(activity);
        layout.setLayoutParams(new FrameLayout.LayoutParams(-1, (display.getHeight() * 8) / 10));
        if (this.webview.getParent() != null) {
            ((FrameLayout) this.webview.getParent()).removeView(this.webview);
        }
        this.webview.setLayoutParams(new FrameLayout.LayoutParams(-1, (display.getHeight() * 8) / 10));
        layout.addView(this.webview);
        FrameLayout.LayoutParams progressLayout = new FrameLayout.LayoutParams(-2, -2);
        progressLayout.gravity = 17;
        this.progressBar = new ProgressBar(activity);
        this.progressBar.setIndeterminate(true);
        this.progressBar.setLayoutParams(progressLayout);
        this.progressBar.setVisibility(4);
        layout.addView(this.progressBar);
        return layout;
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        if (this.title != null && this.title != "") {
            dialog.setTitle(this.title);
        } else {
            dialog.requestWindowFeature(1);
        }
        return dialog;
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        getActivity().onBackPressed();
        super.onCancel(dialog);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("url", this.url);
        outState.putBoolean("isTransparent", this.isTransparent);
        outState.putString("title", this.title);
        outState.putString("tag", this.tag);
        outState.putString("resultPrefix", this.resultPrefix);
        outState.putInt("handlerId", this.handlerId);
    }

    private void restoreInstanceState(Bundle state) {
        this.url = state.getString("url");
        this.isTransparent = state.getBoolean("isTransparent");
        this.title = state.getString("title");
        this.tag = state.getString("tag");
        this.resultPrefix = state.getString("resultPrefix");
        this.handlerId = state.getInt("handlerId");
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        if (this.webview != null) {
            this.webview.setWebChromeClient(null);
            this.webview.stopLoading();
        }
        super.onDestroy();
    }

    public void finish(GSObject resultParams) {
        if (GSAPI.OPTION_TRACE) {
            Log.d("GigyaWebViewFragment", "Finished with result: " + resultParams.toJsonString());
        }
        WebViewFragmentHandler handler = handlers.get(this.handlerId);
        handler.onResult(resultParams);
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.remove(this);
        transaction.commitAllowingStateLoss();
        getActivity().getSupportFragmentManager().executePendingTransactions();
    }
}
