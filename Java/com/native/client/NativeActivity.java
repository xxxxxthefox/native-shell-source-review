package com.native.client;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import com.flurry.android.FlurryAgent;
import com.native.client.http.HttpAgent;
import com.native.client.managers.SessionManager;

/* JADX INFO: loaded from: classes.dex */
public class NativeActivity extends AppCompatActivity {
    protected static final String LAST_APP_VERSION_KEY = "last_version_code";
    protected static final String TAG = "NativeActivity";
    protected static final String WEBVIEW_URL_KEY = "webview_url";
    protected static int referenceCount = 0;
    private boolean mOfflineDemo = false;
    protected StoreManager mStoreMgr = null;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        boolean z = false;
        super.onCreate(savedInstanceState);
        Intent launchIntent = getIntent();
        if (launchIntent != null && launchIntent.getBooleanExtra("native_offline_demo", false)) {
            z = true;
        }
        this.mOfflineDemo = z;
        if (NativeSettings.isPhone()) {
            setRequestedOrientation(7);
        } else {
            setRequestedOrientation(6);
        }
        if (!this.mOfflineDemo) {
            HttpAgent.onCreate(this);
        }
        if (AndroidAppSettings.EnableUtilsAlertFix()) {
            NativeApplication.getInstance().setCurrentActivity(this);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (!this.mOfflineDemo) {
            int i = referenceCount;
            referenceCount = i + 1;
            if (i == 0) {
                SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
                editor.putBoolean("NATIVECrash", true);
                editor.apply();
            }
            this.mStoreMgr = StoreManager.getStoreManager(this);
            try {
                FlurryAgent.init(this, "3QYHHVKPXQPP3BJV7CTP");
                FlurryAgent.onStartSession(this);
            } catch (NullPointerException e) {
            }
            writeLastVersionCode();
            Intent intent = new Intent(this, (Class<?>) NativeService.class);
            startService(intent);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        if (!this.mOfflineDemo) {
            try {
                FlurryAgent.onEndSession(this);
            } catch (NullPointerException e) {
            }
            HttpAgent.onStop();
            SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
            int i = referenceCount - 1;
            referenceCount = i;
            if (i == 0) {
                editor.remove("NATIVECrash");
                editor.apply();
            }
        }
        super.onStop();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        if (!this.mOfflineDemo) {
            String url = NativeSettings.mKeyValues.getString(WEBVIEW_URL_KEY, "");
            HttpAgent.onPause(getCacheDir(), url);
            setIntent(null);
        }
        super.onPause();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!AndroidAppSettings.EnableUtilsAlertFix()) {
            NativeApplication.getInstance().setCurrentActivity(this);
        }
        if (!this.mOfflineDemo) {
            HttpAgent.onResume();
            this.mStoreMgr.handleActivityResume();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent n) {
        setIntent(n);
        super.onNewIntent(n);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        NativeApplication.logTrimMemory(TAG, level);
    }

    protected void writeLastVersionCode() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        int versionCode = -1;
        try {
            versionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
        }
        editor.putInt(LAST_APP_VERSION_KEY, versionCode);
        editor.apply();
    }

    public void onLoginCaptchaSolved() {
        Fragment fragWeb = getFragmentManager().findFragmentByTag(NativeWebFragment.FRAGMENT_TAG_CAPTCHA);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        if (fragWeb != null && fragWeb.isVisible()) {
            ft.remove(fragWeb);
            ft.commit();
            SessionManager.getInstance().retryLogin(this, true);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.mOfflineDemo) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        if (!this.mStoreMgr.handleActivityResult(requestCode, resultCode, data)) {
            if (requestCode == 989) {
                if (resultCode == -1) {
                    hideCaptcha();
                } else {
                    FragmentLogin login = (FragmentLogin) getFragmentManager().findFragmentByTag(FragmentLogin.FRAGMENT_TAG);
                    if (login != null) {
                        login.stopLoginActivity();
                    }
                }
            } else {
                super.onActivityResult(requestCode, resultCode, data);
            }
        } else {
            Log.d(TAG, "onActivityResult handled by Store Manager");
        }
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() { // from class: com.native.client.NativeActivity.1
            @Override // java.lang.Runnable
            public void run() {
                SessionManager.getInstance().requestUserInfoUpdate();
            }
        }, 4000L);
    }

    public void showBannedAccountMessage(Bundle args) {
        FragmentBannedAccount fragment = new FragmentBannedAccount();
        fragment.setArguments(args);
        fragment.show(getFragmentManager(), FragmentBannedAccount.FRAGMENT_TAG);
    }

    public StoreManager getStoreManager() {
        return this.mStoreMgr;
    }

    public void showWebCaptcha(boolean isSocial) {
        NativeWebFragment fragment = new NativeWebFragment();
        Bundle args = new Bundle();
        args.putBoolean("showCaptcha", true);
        args.putBoolean("isSocial", isSocial);
        fragment.setArguments(args);
        fragment.loadURL(NativeSettings.captchaUrl());
        fragment.setStyle(1, fragment.getTheme());
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.add(fragment, NativeWebFragment.FRAGMENT_TAG_CAPTCHA);
        ft.commitAllowingStateLoss();
    }

    public void showCaptcha(boolean isSocial) {
        if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
            Intent intent = new Intent(this, (Class<?>) ReCaptchaActivity.class);
            intent.putExtra(ReCaptchaActivity.USERNAME, SessionManager.getInstance().getUsername());
            intent.putExtra(ReCaptchaActivity.ACTION, 1);
            startActivityForResult(intent, ReCaptchaActivity.ACTIVITY_REQUEST_CODE);
            return;
        }
        showWebCaptcha(isSocial);
    }

    private void hideCaptchaCommon() {
        Fragment fragWeb = getFragmentManager().findFragmentByTag(NativeWebFragment.FRAGMENT_TAG_CAPTCHA);
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        if (fragWeb != null && fragWeb.isVisible()) {
            ft.remove(fragWeb);
            ft.commitAllowingStateLoss();
        }
    }

    public void hideCaptcha() {
        hideCaptchaCommon();
        SessionManager.getInstance().retryLogin(this, true);
    }

    public void hideSocialCaptcha() {
        hideCaptchaCommon();
        SocialManager.getInstance().facebookSignupStart(null);
    }
}
