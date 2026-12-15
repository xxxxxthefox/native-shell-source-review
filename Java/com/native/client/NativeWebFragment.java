package com.native.client;

import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.widget.SwipeRefreshLayout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.share.internal.ShareConstants;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.SessionManager;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes.dex */
public class NativeWebFragment extends DialogFragment implements NotificationManager.Observer, SwipeRefreshLayout.OnRefreshListener {
    public static final String FRAGMENT_TAG_CAPTCHA = "captcha_window";
    private static final String TAG = "NativeWebFragment";
    private boolean isBCDialog;
    private boolean isCaptchaDialog;
    private boolean isRobuxDialog;
    float m_downX;
    private TextView mUrlBar = null;
    private WebView mWebView = null;
    private String mPlaceId = null;
    private WebViewClientEmbedded mWebViewClientEmbedded = null;
    private SwipeRefreshLayout mRefreshLayout = null;
    private String mURLToLoad = null;
    float m_downY = 0.0f;
    private int mDialogHeight = 0;
    private boolean isSocialCaptcha = false;
    private String mDefaultUrl = null;
    private WebviewInterface mWebviewInterface = null;

    private class WebViewClientEmbedded extends WebViewClient {
        private WebViewClientEmbedded() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            NativeWebFragment.this.mRefreshLayout.setRefreshing(true);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            NativeWebFragment.this.mRefreshLayout.setRefreshing(false);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String urlString) {
            Log.i(NativeWebFragment.TAG, "-> " + urlString);
            if (Utils.alertIfNetworkNotConnected()) {
                return true;
            }
            if (urlString != null && (urlString.contains("more.html") || urlString.contains("more_phone.html"))) {
                NativeWebFragment.this.mWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.native.client.NativeWebFragment.WebViewClientEmbedded.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View v, MotionEvent event) {
                        switch (event.getAction()) {
                            case 0:
                                NativeWebFragment.this.m_downX = event.getX();
                                NativeWebFragment.this.m_downY = event.getY();
                                break;
                            case 1:
                                event.setLocation(NativeWebFragment.this.m_downX, NativeWebFragment.this.m_downY);
                                break;
                        }
                        return event.getAction() == 2;
                    }
                });
            } else {
                if (urlString.equals(NativeSettings.captchaSolvedUrl())) {
                    if (NativeWebFragment.this.isSocialCaptcha) {
                        NotificationManager.getInstance().postNotification(17);
                    } else {
                        NotificationManager.getInstance().postNotification(6);
                    }
                    return true;
                }
                if (!AndroidAppSettings.EnableShellLogoutOnWebViewLogout() || !NativeSettings.isLoginRequiredWebUrl(urlString)) {
                    NativeWebFragment.this.mWebView.setOnTouchListener(null);
                } else {
                    Context context = NativeWebFragment.this.getActivity();
                    if (context != null) {
                        Toast toast = Toast.makeText(context, R.string.sessionExpiredLoginAgain, 0);
                        toast.show();
                    }
                    SessionManager.getInstance().doLogout();
                    return true;
                }
            }
            NativeWebFragment.this.shouldEnableZoom(urlString, true);
            NativeApplication app = NativeApplication.getInstance();
            if (app.checkShowCriticalError()) {
                Log.i(NativeWebFragment.TAG, "Trying to use WebView after critical error.");
                return true;
            }
            Utils.sendAnalytics("WebView", urlString);
            if (urlString.indexOf("/games/start?") > -1) {
                String reason = NativeSettings.deviceNotSupportedString();
                if (reason != null && AndroidAppSettings.EnableNeonBlocker() && !NativeSettings.deviceNotSupportedSkippable()) {
                    Utils.alertExclusivelyFormatted(R.string.UnsupportedDevice, reason);
                    return true;
                }
                String accessId = null;
                String gameInstanceId = null;
                String userId = null;
                int requestType = -1;
                Uri uriObject = Uri.parse(urlString);
                NativeWebFragment.this.mPlaceId = uriObject.getQueryParameter("placeid");
                if (NativeWebFragment.this.mPlaceId != null) {
                    if (NativeWebFragment.this.mPlaceId != null && 0 == 0) {
                        accessId = uriObject.getQueryParameter("accessCode");
                        if (accessId == null) {
                            gameInstanceId = uriObject.getQueryParameter("gameInstanceId");
                            requestType = gameInstanceId == null ? 0 : 3;
                        } else {
                            requestType = 2;
                        }
                    }
                } else {
                    userId = uriObject.getQueryParameter("userID");
                    if (NativeWebFragment.this.mPlaceId == null && userId == null) {
                        Utils.alertUnexpectedError("Missing placeid and userID.");
                        return true;
                    }
                    requestType = 1;
                }
                if (requestType == -1) {
                    Log.e(NativeWebFragment.TAG, "Game join request type not set.");
                    Utils.alert("Error joining game - could not determine join type.");
                    return false;
                }
                Log.i(NativeWebFragment.TAG, Utils.format("Signalling Service PlaceId:%s", NativeWebFragment.this.mPlaceId));
                NativeActivity nativeActivity = (NativeActivity) NativeWebFragment.this.getActivity();
                UpgradeCheckHelper.UpgradeStatus status = UpgradeCheckHelper.showUpdateDialogIfRequired(nativeActivity);
                if (status != UpgradeCheckHelper.UpgradeStatus.Recommended && status != UpgradeCheckHelper.UpgradeStatus.Required) {
                    Bundle userParams = new Bundle();
                    if (NativeWebFragment.this.mPlaceId != null) {
                        userParams.putInt("placeId", Integer.parseInt(NativeWebFragment.this.mPlaceId));
                    } else {
                        userParams.putInt("placeId", 0);
                        if (userId != null) {
                            userParams.putInt("userId", Integer.parseInt(userId));
                        } else {
                            userParams.putInt("userId", 0);
                        }
                    }
                    userParams.putString("accessCode", accessId);
                    userParams.putString("gameId", gameInstanceId);
                    userParams.putInt("requestType", requestType);
                    NotificationManager.getInstance().postNotification(101, userParams);
                }
                return true;
            }
            if (urlString.indexOf("mobile-app-upgrades/buy?") <= -1) {
                NativeWebFragment.this.mUrlBar.setText(urlString);
                view.loadUrl(urlString);
                return true;
            }
            NativeActivity activity = (NativeActivity) NativeWebFragment.this.getActivity();
            StoreManager storeManager = activity.getStoreManager();
            if (storeManager == null) {
                Utils.alertExclusively("Please upgrade your Android Version to allow Purchasing");
                Utils.sendAnalytics("WebView", urlString + "/PurchaseFailedDueToOldAndroidVersion");
            } else {
                String productId = Uri.parse(urlString).getQueryParameter(ShareConstants.WEB_DIALOG_PARAM_ID);
                RbxAnalytics.fireButtonClick(NativeWebFragment.this.getDialogContext(), "purchaseStart" + productId);
                NativeSettings.getKeyValues().edit().putBoolean("isReturningFromPurchase", true).apply();
                String username = SessionManager.getInstance().getUsername();
                if (!storeManager.doInAppPurchaseForUrl(activity, urlString, username)) {
                    Utils.alertExclusively("Please setup Google Play Store to make purchases.");
                    Utils.sendAnalytics("StoreManager", "PurchaseFailedDueToGooglePlayStoreNotSetup");
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shouldEnableZoom(String urlString, boolean enableOrDisable) {
        if (AndroidAppSettings.EnableSponsoredZoom()) {
            if (urlString.contains("sponsored")) {
                this.mWebView.getSettings().setBuiltInZoomControls(enableOrDisable);
            } else {
                this.mWebView.getSettings().setBuiltInZoomControls(!enableOrDisable);
            }
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_webview, container, false);
        this.mUrlBar = (TextView) view.findViewById(R.id.webview_urlbar);
        this.mWebViewClientEmbedded = new WebViewClientEmbedded();
        this.mWebView = (WebView) view.findViewById(R.id.web_view);
        this.mWebView.setWebViewClient(this.mWebViewClientEmbedded);
        this.mWebView.getSettings().setJavaScriptEnabled(true);
        this.mWebView.getSettings().setUserAgentString(NativeSettings.userAgent());
        this.mWebView.getSettings().setCacheMode(-1);
        this.mWebView.setHorizontalScrollBarEnabled(false);
        this.mWebView.setVerticalScrollBarEnabled(false);
        String tempUA = this.mWebView.getSettings().getUserAgentString();
        this.mWebView.getSettings().setUserAgentString(null);
        String defaultUA = this.mWebView.getSettings().getUserAgentString();
        this.mWebView.getSettings().setUserAgentString(tempUA);
        boolean useCompat = false;
        if (!defaultUA.contains("Chrome/")) {
            useCompat = true;
        }
        if (this.mURLToLoad != null) {
            this.mWebView.loadUrl(this.mURLToLoad);
            if (this.mURLToLoad.contains("more_phone.html") || this.mURLToLoad.contains("more.html")) {
                this.mWebviewInterface = new WebviewInterface(getActivity(), useCompat, this.mWebView);
                this.mWebView.addJavascriptInterface(this.mWebviewInterface, "interface");
            }
            this.mURLToLoad = null;
        }
        this.mRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_container);
        this.mRefreshLayout.setOnRefreshListener(this);
        this.mRefreshLayout.setColorSchemeResources(R.color.RbxRed1, R.color.RbxRed1, R.color.white, R.color.white);
        Bundle args = getArguments();
        if (args != null) {
            if (args.getBoolean("showRobux", false)) {
                SessionManager sm = SessionManager.getInstance();
                getDialog().setTitle("Current Balance: R$ " + NumberFormat.getIntegerInstance().format(sm.getRobuxBalance()));
                this.isRobuxDialog = true;
            } else if (args.getBoolean("showBC", false)) {
                this.isBCDialog = true;
            } else if (args.getBoolean("showCaptcha", false)) {
                this.isCaptchaDialog = true;
                if (args.getBoolean("isSocial", false)) {
                    this.isSocialCaptcha = true;
                }
            }
            this.mDialogHeight = args.getInt("dialogHeight", 0);
            if (!args.getBoolean("enablePullToRefresh", true)) {
                this.mRefreshLayout.setEnabled(false);
            }
        }
        this.mUrlBar.setVisibility(NativeSettings.isInternalBuild() ? 0 : 8);
        Utils.alertIfNetworkNotConnected();
        NativeSettings.baseUrl();
        if (Build.VERSION.SDK_INT >= 19) {
            WebView webView = this.mWebView;
            WebView.setWebContentsDebuggingEnabled(true);
        }
        return view;
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        NotificationManager.getInstance().addObserver(this);
        if (getDialog() != null && this.mDialogHeight != 0) {
            Window window = getDialog().getWindow();
            window.setLayout(-2, this.mDialogHeight);
        }
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        NotificationManager.getInstance().removerObserver(this);
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParams) {
        switch (notificationId) {
            case 1:
                this.mWebView.reload();
                break;
            case 2:
                if (AndroidAppSettings.EnableSetWebViewBlankOnLogout()) {
                    this.mWebView.loadUrl("about:blank");
                }
                break;
        }
    }

    @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        this.mWebView.reload();
    }

    public void loadURL(String url) {
        if (this.mWebView == null) {
            this.mURLToLoad = url;
        } else {
            this.mWebView.loadUrl(url);
        }
    }

    public boolean goBack() {
        if (this.mWebView == null || !this.mWebView.canGoBack()) {
            return false;
        }
        shouldEnableZoom(this.mWebView.getUrl(), false);
        this.mWebView.goBack();
        return true;
    }

    public void launchGameFromIntent(String placeID) {
        String str = NativeSettings.baseUrl() + "--place?id=" + placeID;
        String placeLaunchUrl = NativeSettings.baseUrl() + "games/start?placeid=" + placeID;
        if (this.mWebView != null) {
            this.mWebViewClientEmbedded.shouldOverrideUrlLoading(this.mWebView, placeLaunchUrl);
        }
    }

    public void setDefaultUrl(String def) {
        this.mDefaultUrl = def;
    }

    public void loadDefaultUrl() {
        if (this.mWebView != null && this.mDefaultUrl != null) {
            this.mWebView.loadUrl(this.mDefaultUrl);
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (!SessionManager.getInstance().getIsLoggedIn()) {
            if (this.isBCDialog || this.isRobuxDialog || this.isCaptchaDialog) {
                RbxAnalytics.fireButtonClick(getDialogContext(), "close");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDialogContext() {
        if (this.isBCDialog) {
            return "buildersClub";
        }
        if (this.isRobuxDialog) {
            return "robux";
        }
        if (this.isCaptchaDialog) {
            return "captcha";
        }
        return "undefinedWebContext";
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
    }

    public WebviewInterface getJavascriptInterface() {
        return this.mWebviewInterface;
    }
}
