package com.native.client;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.jirbo.adcolony.AdColony;
import com.mobileapptracker.MobileAppTracker;
import com.native.client.components.RbxButton;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.SessionManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ActivityStart extends NativeActivity implements NotificationManager.Observer, View.OnClickListener {
    public static WebView mSiteAlertWebView = null;
    private static ProgressDialog mProgressSpinner = null;
    private static String ctx = "landing";
    MobileAppTracker mobileAppTracker = null;
    private String TAG = "ActivityStart";
    TextView mRobuxBalanceTextView = null;
    TextView mTicketsBalanceTextView = null;
    TextView mFinePrintTextView = null;

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RbxAnalytics.fireScreenLoaded(ctx);
        setContentView(R.layout.activity_start);
        mProgressSpinner = new ProgressDialog(this);
        mProgressSpinner.setMessage(getString(R.string.LoggingInSpinnerText));
        AppEventsLogger.activateApp(this);
        initializeMAT();
        Utils.mDeviceDisplayMetrics = getResources().getDisplayMetrics();
        this.mFinePrintTextView = (TextView) findViewById(R.id.tvStartFinePrint);
        if (this.mFinePrintTextView != null) {
            Utils.makeTextViewHtml(this, this.mFinePrintTextView, getString(R.string.TermsLicensingPrivacy));
        }
        RbxButton gigyaButton = (RbxButton) findViewById(R.id.gigya_facebook_login);
        if (AndroidAppSettings.EnableFacebookAuth()) {
            gigyaButton.setVisibility(0);
            findViewById(R.id.gigya_facebook_icon).setVisibility(0);
            gigyaButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivityStart.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (!Utils.alertIfNetworkNotConnected()) {
                        RbxAnalytics.fireButtonClick(ActivityStart.ctx, "socialSignIn");
                        SocialManager.getInstance().facebookLoginStart();
                    }
                }
            });
            return;
        }
        findViewById(R.id.activity_start_facebook_container).setVisibility(8);
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        initializeMenu();
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        NotificationManager.getInstance().addObserver(this);
        SessionManager sm = SessionManager.getInstance();
        SessionManager.mCurrentActivity = this;
        if (Utils.isNetworkConnected() && (sm.getUsername().isEmpty() || sm.getPassword().isEmpty())) {
            UpgradeCheckHelper.checkForUpdate(this);
        }
        this.mobileAppTracker.setReferralSources(this);
        this.mobileAppTracker.measureSession();
        AdColony.resume(this);
        DoProtocolRegistrationCheck();
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        NotificationManager.getInstance().removerObserver(this);
        AdColony.pause();
    }

    private void initializeMenu() {
        Button loginButton = (Button) findViewById(R.id.login_button);
        loginButton.setOnClickListener(this);
        Button signupButton = (Button) findViewById(R.id.signup_button);
        signupButton.setOnClickListener(this);
        Button playNowButton = (Button) findViewById(R.id.play_now_button);
        playNowButton.setOnClickListener(this);
        Button offlineSampleButton = (Button) findViewById(R.id.offline_sample_button);
        offlineSampleButton.setOnClickListener(this);
        Button diagnosticsButton = (Button) findViewById(R.id.diagnostics_button);
        diagnosticsButton.setOnClickListener(this);
    }

    private void initializeMAT() {
        MobileAppTracker.init(getApplicationContext(), "18714", "4316dbf38e776530b30b954d3786bd41");
        this.mobileAppTracker = MobileAppTracker.getInstance();
        File googleAnalyticsTrace = new File(getApplicationContext().getFilesDir() + "/gaClientId");
        int lastVersionCode = NativeSettings.getKeyValues().getInt("last_version_code", 0);
        boolean isExistingUser = googleAnalyticsTrace.exists() || lastVersionCode != 0;
        if (isExistingUser) {
            this.mobileAppTracker.setExistingUser(true);
        }
        new Thread(new Runnable() { // from class: com.native.client.ActivityStart.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdvertisingIdClient.Info adInfo = AdvertisingIdClient.getAdvertisingIdInfo(ActivityStart.this.getApplicationContext());
                    ActivityStart.this.mobileAppTracker.setGoogleAdvertisingId(adInfo.getId(), adInfo.isLimitAdTrackingEnabled());
                } catch (GooglePlayServicesNotAvailableException e) {
                    ActivityStart.this.mobileAppTracker.setAndroidId(Settings.Secure.getString(ActivityStart.this.getContentResolver(), "android_id"));
                } catch (GooglePlayServicesRepairableException e2) {
                    ActivityStart.this.mobileAppTracker.setAndroidId(Settings.Secure.getString(ActivityStart.this.getContentResolver(), "android_id"));
                } catch (IOException e3) {
                    ActivityStart.this.mobileAppTracker.setAndroidId(Settings.Secure.getString(ActivityStart.this.getContentResolver(), "android_id"));
                } catch (NullPointerException e4) {
                    ActivityStart.this.mobileAppTracker.setAndroidId(Settings.Secure.getString(ActivityStart.this.getContentResolver(), "android_id"));
                }
            }
        }).start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        switch (view.getId()) {
            case R.id.login_button /* 2131689645 */:
                onLoginButtonClicked();
                break;
            case R.id.signup_button /* 2131689646 */:
                onSignUpButtonClicked();
                break;
            case R.id.play_now_button /* 2131689647 */:
                onPlayNowButtonClicked();
                break;
            case R.id.offline_sample_button /* 2131689648 */:
                OfflineSampleLauncher.launch(this);
                break;
            case R.id.diagnostics_button /* 2131689649 */:
                ActivityDiagnostics.launch(this);
                break;
        }
    }

    private void onLoginButtonClicked() {
        if (!Utils.alertIfNetworkNotConnected()) {
            RbxAnalytics.fireButtonClick(ctx, "login");
            FragmentTransaction ft = getFragmentManager().beginTransaction();
            ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
            FragmentLogin fragment = new FragmentLogin();
            ft.add(R.id.activity_start, fragment, FragmentLogin.FRAGMENT_TAG);
            ft.commit();
        }
    }

    private void onSignUpButtonClicked() {
        if (!Utils.alertIfNetworkNotConnected()) {
            RbxAnalytics.fireButtonClick(ctx, "signup");
            FragmentTransaction ft = getFragmentManager().beginTransaction();
            ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
            FragmentSignUp fragment = new FragmentSignUp();
            ft.add(R.id.activity_start, fragment, FragmentSignUp.FRAGMENT_TAG);
            ft.commit();
        }
    }

    private void onPlayNowButtonClicked() {
        if (!Utils.alertIfNetworkNotConnected()) {
            RbxAnalytics.fireButtonClick(ctx, "playNow");
            WelcomeAnimation.fadeInBackground(this, new WelcomeAnimationListener() { // from class: com.native.client.ActivityStart.3
                @Override // com.native.client.WelcomeAnimationListener
                public void onAnimationFinished() {
                    Intent intent = new Intent(this, (Class<?>) ActivityNativeMain.class);
                    intent.setFlags(65536);
                    ActivityStart.this.startActivity(intent);
                }
            });
        }
    }

    private void onCreateUsernameRequested(Bundle args) {
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        FragmentCreateUsername fragment = new FragmentCreateUsername();
        fragment.setArguments(args);
        ft.add(R.id.activity_start, fragment, FragmentCreateUsername.FRAGMENT_TAG);
        ft.commit();
    }

    public void onAbout(View view) {
        RbxAnalytics.fireButtonClick(ctx, "about");
        FragmentTransaction ft = getFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.animator.slide_in_from_bottom, R.animator.slide_out_to_bottom);
        FragmentAbout fragment = new FragmentAbout();
        ft.add(R.id.activity_start, fragment, FragmentAbout.FRAGMENT_TAG);
        ft.commit();
        Utils.sendAnalytics("ActivityNativeMain", "about");
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParam) {
        switch (notificationId) {
            case 1:
                onPlayNowButtonClicked();
                break;
            case 4:
                if (mProgressSpinner != null) {
                    Fragment f = getFragmentManager().findFragmentByTag(FragmentLogin.FRAGMENT_TAG);
                    if (f == null) {
                        mProgressSpinner.show();
                    }
                }
                break;
            case 5:
                closeSpinner();
                break;
            case 6:
                closeSpinner();
                hideCaptcha();
                break;
            case 7:
                closeSpinner();
                showCaptcha(false);
                break;
            case 8:
                onCreateUsernameRequested(userParam);
                break;
            case 9:
                onUsernameCreated();
                break;
            case 17:
                closeSpinner();
                hideSocialCaptcha();
                break;
            case 18:
                closeSpinner();
                showCaptcha(true);
                break;
            case NotificationManager.EVENT_TEST /* 999 */:
                testActivityChange();
                break;
        }
    }

    public void closeSpinner() {
        if (mProgressSpinner != null) {
            mProgressSpinner.hide();
        }
    }

    private void onUsernameCreated() {
        Fragment fragCreateUsername = getFragmentManager().findFragmentByTag(FragmentCreateUsername.FRAGMENT_TAG);
        if (fragCreateUsername != null && fragCreateUsername.isVisible()) {
            ((FragmentCreateUsername) fragCreateUsername).onCreateSuccess();
        }
    }

    private void testActivityChange() {
        Intent intent = new Intent(this, (Class<?>) ActivityNativeMain.class);
        intent.addFlags(65536);
        startActivity(intent);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragSignup = getFragmentManager().findFragmentByTag(FragmentSignUp.FRAGMENT_TAG);
        Fragment fragLogin = getFragmentManager().findFragmentByTag(FragmentLogin.FRAGMENT_TAG);
        getFragmentManager().beginTransaction();
        if (fragSignup != null && fragSignup.isVisible()) {
            ((FragmentSignUp) fragSignup).closeDialog();
            return;
        }
        if (fragLogin != null && fragLogin.isVisible()) {
            ((FragmentLogin) fragLogin).closeDialog();
            return;
        }
        Fragment fragCreateUsername = getFragmentManager().findFragmentByTag(FragmentCreateUsername.FRAGMENT_TAG);
        if (fragCreateUsername != null && fragCreateUsername.isVisible()) {
            ((FragmentCreateUsername) fragCreateUsername).closeDialog();
        }
    }

    void DoProtocolRegistrationCheck() {
        Log.i(this.TAG, "in DoProtocolRegistrationCheck");
        Intent incomingIntent = getIntent();
        if (incomingIntent == null) {
            Log.e(this.TAG, "Launching Web View Activity without Intent.");
            return;
        }
        if (incomingIntent.getAction() == "android.intent.action.VIEW") {
            RbxAnalytics.fireAppLaunch("protocolLaunch");
            String str = incomingIntent.getDataString();
            String placeID = str.replace("nativemobile://", "").replace("placeID=", "");
            Log.i(this.TAG, "Launching from Protocol, Place ID: " + placeID);
            if (str.matches("nativemobile://\\??(placeID=)?(\\d+)")) {
                Intent intent = new Intent(this, (Class<?>) ActivityNativeMain.class);
                intent.putExtra("native_placeid", placeID);
                intent.putExtra("launchWithProtocol", true);
                startActivity(intent);
                finish();
            }
        }
    }
}
