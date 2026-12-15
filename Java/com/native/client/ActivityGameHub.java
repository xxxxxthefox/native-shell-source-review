package com.native.client;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public class ActivityGameHub extends Activity {
    private static final String PREFS_NAME = "python_game_hub";
    private static final String PREF_SERVER_URL = "server_url";
    private static final int REQUEST_PICK_FILE = 4314;
    private String mConnectedServer;
    private ValueCallback<Uri[]> mFilePathCallback;
    private ValueCallback<Uri> mLegacyFilePathCallback;
    private ProgressBar mProgress;
    private EditText mServerAddress;
    private TextView mStatus;
    private WebView mWebView;

    public static void launch(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent(activity, (Class<?>) ActivityGameHub.class));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gamehub);
        this.mServerAddress = (EditText) findViewById(R.id.gamehub_server_address);
        this.mStatus = (TextView) findViewById(R.id.gamehub_status);
        this.mProgress = (ProgressBar) findViewById(R.id.gamehub_progress);
        this.mWebView = (WebView) findViewById(R.id.gamehub_webview);
        findViewById(R.id.gamehub_back).setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityGameHub.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityGameHub.this.finish();
            }
        });
        Button connectButton = (Button) findViewById(R.id.gamehub_connect);
        connectButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityGameHub.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityGameHub.this.connectToServer();
            }
        });
        this.mServerAddress.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.ActivityGameHub.3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int actionId, KeyEvent event) {
                if (actionId != 2 && (event == null || event.getKeyCode() != 66 || event.getAction() != 1)) {
                    return false;
                }
                ActivityGameHub.this.connectToServer();
                return true;
            }
        });
        configureWebView();
        String savedAddress = getSharedPreferences(PREFS_NAME, 0).getString(PREF_SERVER_URL, "");
        this.mServerAddress.setText(savedAddress);
        if (savedAddress.length() > 0) {
            connectToServer();
        } else {
            this.mStatus.setText(R.string.gamehub_status_idle);
        }
    }

    private void configureWebView() {
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccess(false);
        settings.setLoadsImagesAutomatically(true);
        this.mWebView.setVerticalScrollBarEnabled(true);
        this.mWebView.setHorizontalScrollBarEnabled(false);
        CookieManager.getInstance().setAcceptCookie(true);
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.native.client.ActivityGameHub.4
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                ActivityGameHub.this.mStatus.setText(R.string.gamehub_status_connecting);
                ActivityGameHub.this.mProgress.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                ActivityGameHub.this.mProgress.setVisibility(8);
                if (ActivityGameHub.this.sameServer(url, ActivityGameHub.this.mConnectedServer)) {
                    ActivityGameHub.this.mStatus.setText(R.string.gamehub_status_connected);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                ActivityGameHub.this.mProgress.setVisibility(8);
                ActivityGameHub.this.mStatus.setText(R.string.gamehub_status_error);
            }
        });
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.native.client.ActivityGameHub.5
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                ActivityGameHub.this.mProgress.setProgress(newProgress);
                ActivityGameHub.this.mProgress.setVisibility(newProgress >= 100 ? 8 : 0);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                if (ActivityGameHub.this.mFilePathCallback != null) {
                    ActivityGameHub.this.mFilePathCallback.onReceiveValue(null);
                }
                ActivityGameHub.this.mFilePathCallback = filePathCallback;
                ActivityGameHub.this.launchFilePicker();
                return true;
            }

            public void openFileChooser(ValueCallback<Uri> uploadMessage) {
                ActivityGameHub.this.openLegacyFileChooser(uploadMessage);
            }

            public void openFileChooser(ValueCallback<Uri> uploadMessage, String acceptType) {
                ActivityGameHub.this.openLegacyFileChooser(uploadMessage);
            }

            public void openFileChooser(ValueCallback<Uri> uploadMessage, String acceptType, String capture) {
                ActivityGameHub.this.openLegacyFileChooser(uploadMessage);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
                new AlertDialog.Builder(ActivityGameHub.this).setMessage(message).setPositiveButton(R.string.OkWord, new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityGameHub.5.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        result.confirm();
                    }
                }).setNegativeButton(R.string.CancelWord, new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityGameHub.5.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        result.cancel();
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.native.client.ActivityGameHub.5.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog) {
                        result.cancel();
                    }
                }).show();
                return true;
            }
        });
        this.mWebView.setDownloadListener(new DownloadListener() { // from class: com.native.client.ActivityGameHub.6
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {
                ActivityGameHub.this.startDownload(url, userAgent, contentDisposition, mimeType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToServer() {
        try {
            String address = normalizeServerAddress(this.mServerAddress.getText().toString());
            if (address.length() == 0) {
                this.mStatus.setText(R.string.gamehub_invalid_url);
                return;
            }
            this.mConnectedServer = address;
            this.mServerAddress.setText(address);
            getSharedPreferences(PREFS_NAME, 0).edit().putString(PREF_SERVER_URL, address).apply();
            this.mStatus.setText(R.string.gamehub_status_connecting);
            this.mWebView.loadUrl(address);
        } catch (IllegalArgumentException e) {
            this.mStatus.setText(R.string.gamehub_invalid_url);
        }
    }

    private String normalizeServerAddress(String value) {
        String address = value == null ? "" : value.trim();
        if (address.length() == 0) {
            return "";
        }
        if (!address.matches("(?i)^https?://.*")) {
            address = "http://" + address;
        }
        Uri uri = Uri.parse(address);
        String scheme = uri.getScheme();
        if (scheme == null || ((!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) || uri.getHost() == null || uri.getHost().length() == 0 || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null)) {
            throw new IllegalArgumentException("Invalid server URL");
        }
        if (!address.endsWith("/")) {
            address = address + "/";
        }
        return address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchFilePicker() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        try {
            startActivityForResult(Intent.createChooser(intent, getString(R.string.gamehub_pick_file)), REQUEST_PICK_FILE);
        } catch (ActivityNotFoundException e) {
            if (this.mFilePathCallback != null) {
                this.mFilePathCallback.onReceiveValue(null);
                this.mFilePathCallback = null;
            }
            if (this.mLegacyFilePathCallback != null) {
                this.mLegacyFilePathCallback.onReceiveValue(null);
                this.mLegacyFilePathCallback = null;
            }
            Toast.makeText(this, R.string.gamehub_picker_unavailable, 1).show();
        }
    }

    public void openFileChooser(ValueCallback<Uri> uploadMessage) {
        openLegacyFileChooser(uploadMessage);
    }

    public void openFileChooser(ValueCallback<Uri> uploadMessage, String acceptType) {
        openLegacyFileChooser(uploadMessage);
    }

    public void openFileChooser(ValueCallback<Uri> uploadMessage, String acceptType, String capture) {
        openLegacyFileChooser(uploadMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLegacyFileChooser(ValueCallback<Uri> uploadMessage) {
        if (this.mLegacyFilePathCallback != null) {
            this.mLegacyFilePathCallback.onReceiveValue(null);
        }
        this.mLegacyFilePathCallback = uploadMessage;
        launchFilePicker();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == REQUEST_PICK_FILE) {
            Uri result = (resultCode != -1 || data == null) ? null : data.getData();
            if (this.mFilePathCallback != null) {
                this.mFilePathCallback.onReceiveValue(result == null ? null : new Uri[]{result});
                this.mFilePathCallback = null;
            }
            if (this.mLegacyFilePathCallback != null) {
                this.mLegacyFilePathCallback.onReceiveValue(result);
                this.mLegacyFilePathCallback = null;
                return;
            }
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startDownload(String url, String userAgent, String contentDisposition, String mimeType) {
        if (!sameServer(url, this.mConnectedServer)) {
            Toast.makeText(this, R.string.gamehub_download_wrong_server, 1).show();
            return;
        }
        try {
            DownloadManager manager = (DownloadManager) getSystemService("download");
            if (manager == null) {
                throw new IllegalStateException("Download service unavailable");
            }
            String filename = URLUtil.guessFileName(url, contentDisposition, mimeType);
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            request.setTitle(filename);
            request.setDescription(getString(R.string.gamehub_download_description));
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, filename);
            String cookie = CookieManager.getInstance().getCookie(url);
            if (cookie != null && cookie.length() > 0) {
                request.addRequestHeader("Cookie", cookie);
            }
            if (userAgent != null && userAgent.length() > 0) {
                request.addRequestHeader("User-Agent", userAgent);
            }
            manager.enqueue(request);
            Toast.makeText(this, R.string.gamehub_download_started, 1).show();
        } catch (Exception e) {
            Toast.makeText(this, R.string.gamehub_download_failed, 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sameServer(String url, String baseAddress) {
        if (url == null || baseAddress == null) {
            return false;
        }
        Uri target = Uri.parse(url);
        Uri base = Uri.parse(baseAddress);
        String targetScheme = target.getScheme();
        String baseScheme = base.getScheme();
        String targetHost = target.getHost();
        String baseHost = base.getHost();
        return (targetScheme == null || baseScheme == null || targetHost == null || baseHost == null || !targetScheme.equalsIgnoreCase(baseScheme) || !targetHost.equalsIgnoreCase(baseHost) || target.getPort() != base.getPort()) ? false : true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.mWebView != null && this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (this.mFilePathCallback != null) {
            this.mFilePathCallback.onReceiveValue(null);
            this.mFilePathCallback = null;
        }
        if (this.mLegacyFilePathCallback != null) {
            this.mLegacyFilePathCallback.onReceiveValue(null);
            this.mLegacyFilePathCallback = null;
        }
        if (this.mWebView != null) {
            this.mWebView.stopLoading();
            this.mWebView.destroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }
}
