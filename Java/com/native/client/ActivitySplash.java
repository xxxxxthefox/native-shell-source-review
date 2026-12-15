package com.native.client;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.jirbo.adcolony.AdColony;
import com.native.client.components.RbxAnimHelper;
import com.native.client.components.RbxButton;
import com.native.client.components.RbxTextView;
import com.native.client.http.CookieConsistencyChecker;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import com.native.client.http.RbxHttpPostRequest;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.RbxReportingManager;
import com.native.client.managers.SessionManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ActivitySplash extends NativeActivity implements NotificationManager.Observer {
    private RbxTextView mProgressText = null;
    final Activity mActivityRef = this;
    private ProgressBar mProgressSpinner = null;
    private View mBackground = null;
    private boolean enableTransitionAnimation = true;
    private Handler mUIThreadHandler = null;
    private RbxHttpGetRequest settingsReq = null;
    private long startTime = 0;
    private long retryLoginStartTime = 0;
    private long deviceInitResponseTime = 0;
    private long eventsRequestResponseTime = 0;
    int preNumAuthCookiesPresent = 0;
    int preLengthOfFirstAuthCookie = 0;
    int postNumAuthCookiesPresent = 0;
    int postLengthOfFirstAuthCookie = 0;
    private final int ANIMATION_DURATION = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
    private boolean mLoginInProgress = false;
    private final Runnable timeoutToLanding = new Runnable() { // from class: com.native.client.ActivitySplash.11
        @Override // java.lang.Runnable
        public void run() {
            if (ActivitySplash.this.settingsReq != null && ActivitySplash.this.settingsReq.getStatus() != AsyncTask.Status.FINISHED) {
                ActivitySplash.this.settingsReq.cancel(true);
            }
            SessionManager.getInstance().stopLoginRequest();
            SocialManager.getInstance().stopLoginRequest();
            ActivitySplash.this.hideOrShowGigya();
            if (ActivitySplash.this.enableTransitionAnimation) {
                ActivitySplash.this.startAnimationToLandingScreen();
            } else {
                ActivitySplash.this.launchStartActivity();
            }
        }
    };

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int[] result = Utils.getNumberAndLengthOfAuthCookies();
        this.preNumAuthCookiesPresent = result[0];
        this.preLengthOfFirstAuthCookie = result[1];
        this.startTime = System.currentTimeMillis();
        if (AndroidAppSettings.EnableInferredCrashReporting()) {
            SharedPreferences preferences = NativeSettings.getKeyValues();
            boolean crash = preferences.getBoolean("NATIVECrash", false);
            new InfluxBuilderV2("Android-NativePlayer-SessionReport-Inferred").addField("Session", crash ? "Crash" : RbxReportingManager.ACTION_SUCCESS).fireReport();
            RbxHttpPostRequest report = new RbxHttpPostRequest(NativeSettings.ephemeralCounterUrl() + NativeSettings.ephemeralCounterParams(crash ? "Android-NATIVEPlayer-Session-Inferred-Crash" : "Android-NATIVEPlayer-Session-Inferred-Success", 1), null, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivitySplash.1
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                }
            });
            report.execute();
        }
        Log.i("ActivitySplash", "ActivitySplash onCreate");
        setContentView(R.layout.activity_splash);
        this.mUIThreadHandler = new Handler(Looper.getMainLooper());
        LayoutInflater inflater = LayoutInflater.from(this);
        LinearLayout container = (LinearLayout) findViewById(R.id.splash_start_container);
        if (container != null) {
            inflater.inflate(R.layout.activity_start, container);
        }
        View startLogo = findViewById(R.id.activity_start_logo);
        if (startLogo != null) {
            startLogo.setVisibility(4);
        }
        this.mProgressText = (RbxTextView) findViewById(R.id.splash_progress_text);
        this.mProgressSpinner = (ProgressBar) findViewById(R.id.splash_progress_bar);
        this.mBackground = findViewById(R.id.splash_background);
        NativeSettings.finishedFirstLaunch();
        if (!Utils.isNetworkConnected()) {
            launchStartActivity();
            return;
        }
        this.mUIThreadHandler.postDelayed(this.timeoutToLanding, 15000L);
        CookieConsistencyChecker.firstStageCheck();
        NativeSettings.mDeviceId = Settings.Secure.getString(getContentResolver(), "android_id");
        RbxHttpPostRequest deviceIdReq = new RbxHttpPostRequest(NativeSettings.deviceIDUrl(), "mobileDeviceId=" + NativeSettings.mDeviceId, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivitySplash.2
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                try {
                    int[] result2 = Utils.getNumberAndLengthOfAuthCookies();
                    ActivitySplash.this.postNumAuthCookiesPresent = result2[0];
                    ActivitySplash.this.postLengthOfFirstAuthCookie = result2[1];
                    NativeSettings.mBrowserTrackerId = new JSONObject(response.responseBodyAsString()).optString("browserTrackerId", "");
                    CookieConsistencyChecker.secondStageCheck();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                RbxAnalytics.fireAppLaunch("appLaunch");
                ActivitySplash.this.deviceInitResponseTime = response.responseTime();
                ActivitySplash.this.launchSecondStep(response.responseTime());
            }
        });
        deviceIdReq.execute();
        if (NativeSettings.eventsData == null) {
            RbxHttpGetRequest eventsReq = new RbxHttpGetRequest(NativeSettings.eventsUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.ActivitySplash.3
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    ActivitySplash.this.eventsRequestResponseTime = response.responseTime();
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            String nResponse = "{\"Data\":" + response.responseBodyAsString() + "}";
                            JSONObject j = new JSONObject(nResponse);
                            if (j != null) {
                                NativeSettings.eventsData = j.toString();
                            }
                        } catch (Exception e) {
                            Log.i("EventsRequest", e.toString());
                            NativeSettings.eventsData = null;
                        }
                    }
                }
            });
            eventsReq.execute();
        }
        SessionManager.mCurrentActivity = this;
        NotificationManager.getInstance().addObserver(this);
        TextView mFinePrintTextView = (TextView) findViewById(R.id.tvStartFinePrint);
        if (mFinePrintTextView != null) {
            Utils.makeTextViewHtml(this, mFinePrintTextView, getString(R.string.TermsLicensingPrivacy));
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        NotificationManager.getInstance().removerObserver(this);
        super.onDestroy();
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchSecondStep(long firstStepTime) {
        this.settingsReq = AndroidAppSettings.fetchFromServer(new AndroidAppSettings.FetchSettingsCallback() { // from class: com.native.client.ActivitySplash.4
            @Override // com.native.client.AndroidAppSettings.FetchSettingsCallback
            public void onFinished(boolean success, HttpResponse responseData) {
                if (success) {
                    ActivitySplash.this.hideOrShowGigya();
                    ActivitySplash.this.doAfterFetchAppSettings(responseData.responseTime());
                } else {
                    ActivitySplash.this.doAfterFetchAppSettings(responseData.responseTime());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideOrShowGigya() {
        RbxButton gigyaButton = (RbxButton) findViewById(R.id.gigya_facebook_login);
        if (AndroidAppSettings.EnableFacebookAuth()) {
            gigyaButton.setVisibility(0);
            findViewById(R.id.gigya_facebook_icon).setVisibility(0);
            gigyaButton.setOnClickListener(new View.OnClickListener() { // from class: com.native.client.ActivitySplash.5
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SocialManager.getInstance().facebookLoginStart();
                }
            });
            return;
        }
        findViewById(R.id.activity_start_facebook_container).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAfterFetchAppSettings(long settingsResponseTime) {
        RbxReportingManager.fireAppStartupEvent(RbxReportingManager.INFLUX_V_REQNAME_FETCHEVENTS, this.eventsRequestResponseTime);
        RbxReportingManager.fireAppStartupEvent(RbxReportingManager.INFLUX_V_REQNAME_DEVICEINIT, this.deviceInitResponseTime);
        RbxReportingManager.fireAppStartupEvent(RbxReportingManager.INFLUX_V_REQNAME_FETCHAPPSETTINGS, settingsResponseTime);
        if (AndroidAppSettings.EnableAuthCookieAnalytics() && (this.preNumAuthCookiesPresent != this.postNumAuthCookiesPresent || this.preLengthOfFirstAuthCookie != this.postLengthOfFirstAuthCookie)) {
            RbxReportingManager.fireAuthCookieAnalytics(this.preNumAuthCookiesPresent, this.preLengthOfFirstAuthCookie, RbxReportingManager.INFLUX_V_ENDPOINT_DEVICEINIT_PRE);
            RbxReportingManager.fireAuthCookieAnalytics(this.postNumAuthCookiesPresent, this.postLengthOfFirstAuthCookie, RbxReportingManager.INFLUX_V_ENDPOINT_DEVICEINIT_POST);
        }
        this.mUIThreadHandler.removeCallbacks(this.timeoutToLanding);
        String versionName = "";
        try {
            versionName = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
        }
        String adColonyZoneId = AndroidAppSettings.AdColonyZoneId() == null ? getResources().getString(R.string.AdColonyZoneId) : AndroidAppSettings.AdColonyZoneId();
        String adColonyAppId = AndroidAppSettings.AdColonyAppId() == null ? getResources().getString(R.string.AdColonyAppId) : AndroidAppSettings.AdColonyAppId();
        String options = "version:" + versionName + ",store:google";
        AdColony.configure(this, options, adColonyAppId, adColonyZoneId);
        SessionManager.getInstance().retryLogin(this);
        this.mUIThreadHandler.postDelayed(this.timeoutToLanding, 15000L);
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.native.client.ActivitySplash.6
            @Override // java.lang.Runnable
            public void run() {
                if (!SessionManager.getInstance().willStartLogin() && !ActivitySplash.this.mLoginInProgress) {
                    ActivitySplash.this.mUIThreadHandler.removeCallbacks(ActivitySplash.this.timeoutToLanding);
                    if (ActivitySplash.this.enableTransitionAnimation) {
                        ActivitySplash.this.startAnimationToLandingScreen();
                    } else {
                        ActivitySplash.this.launchStartActivity();
                    }
                }
            }
        }, 1500L);
    }

    @Override // com.native.client.managers.NotificationManager.Observer
    public void handleNotification(int notificationId, Bundle userParams) {
        String socialNetwork = userParams != null ? userParams.getString("socialNetwork") : "";
        switch (notificationId) {
            case 1:
                influxRetryLoginHelper();
                this.mUIThreadHandler.removeCallbacks(this.timeoutToLanding);
                if (this.enableTransitionAnimation) {
                    startAnimationToLandingScreen();
                } else {
                    launchMainActivity();
                }
                break;
            case 4:
                this.retryLoginStartTime = System.currentTimeMillis();
                this.mLoginInProgress = true;
                onLoginStarted(socialNetwork);
                break;
            case 5:
                influxRetryLoginHelper();
                if (this.enableTransitionAnimation) {
                    startAnimationToLandingScreen();
                } else {
                    launchStartActivity();
                }
                break;
        }
    }

    private void onLoginStarted(String socialNetwork) {
        final String newText;
        if (socialNetwork.isEmpty()) {
            newText = getString(R.string.LoggingInSpinnerText);
        } else {
            newText = getString(R.string.LoggingIn) + " with " + socialNetwork;
        }
        if (this.mProgressText != null) {
            AlphaAnimation fadeOut = new AlphaAnimation(1.0f, 0.0f);
            fadeOut.setDuration(200L);
            fadeOut.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.ActivitySplash.7
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
                    fadeIn.setDuration(200L);
                    ActivitySplash.this.mProgressText.setText(newText);
                    ActivitySplash.this.mProgressText.setTextSize(Utils.pixelToDp(ActivitySplash.this.getResources().getDimensionPixelSize(R.dimen.splashFacebookTextSize)));
                    ActivitySplash.this.mProgressText.startAnimation(fadeIn);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            this.mProgressText.startAnimation(fadeOut);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAnimationToLandingScreen() {
        AlphaAnimation alpha = RbxAnimHelper.fadeOut(this.mProgressText, 400);
        alpha.setAnimationListener(new Animation.AnimationListener() { // from class: com.native.client.ActivitySplash.8
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ActivitySplash.this.mProgressText.setAlpha(0.0f);
                ActivitySplash.this.mProgressSpinner.setAlpha(0.0f);
                Utils.DoProtocolRegistrationCheck(ActivitySplash.this.getIntent(), new ProtocolLaunchCheckHandler() { // from class: com.native.client.ActivitySplash.8.1
                    @Override // com.native.client.ProtocolLaunchCheckHandler
                    public void onParseFinished(String placeId) {
                        if (!placeId.isEmpty()) {
                            Intent intent = new Intent(ActivitySplash.this, (Class<?>) ActivityNativeMain.class);
                            intent.putExtra("native_placeid", placeId);
                            intent.putExtra("launchWithProtocol", true);
                            ActivitySplash.this.startActivity(intent);
                            ActivitySplash.this.finish();
                            return;
                        }
                        if (SessionManager.getInstance().getIsLoggedIn()) {
                            ActivitySplash.this.launchMainActivity();
                        } else {
                            ActivitySplash.this.animateBackgroundOut();
                        }
                    }
                });
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        this.mProgressText.startAnimation(alpha);
        this.mProgressSpinner.startAnimation(alpha);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateBackgroundOut() {
        ValueAnimator animator = ValueAnimator.ofFloat(0.0f, -this.mBackground.getHeight());
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.native.client.ActivitySplash.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                ActivitySplash.this.mBackground.setY(((Float) animation.getAnimatedValue()).floatValue());
            }
        });
        animator.addListener(new Animator.AnimatorListener() { // from class: com.native.client.ActivitySplash.10
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (!SessionManager.getInstance().getIsLoggedIn()) {
                    ActivitySplash.this.launchStartActivity();
                } else {
                    ActivitySplash.this.launchMainActivity();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
            }
        });
        animator.setDuration(500L);
        animator.setInterpolator(new AccelerateInterpolator());
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchStartActivity() {
        influxStartupFinishedHelper();
        Intent intent = new Intent(this.mActivityRef, (Class<?>) ActivityStart.class);
        intent.setFlags(65536);
        startActivity(intent);
        finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchMainActivity() {
        influxStartupFinishedHelper();
        Intent intent = new Intent(this.mActivityRef, (Class<?>) ActivityNativeMain.class);
        startActivity(intent);
        finish();
    }

    private void influxStartupFinishedHelper() {
        RbxReportingManager.fireAppStartupEvent(RbxReportingManager.INFLUX_V_REQNAME_STARTUPFINISHED, System.currentTimeMillis() - this.startTime);
    }

    private void influxRetryLoginHelper() {
        RbxReportingManager.fireAppStartupEvent(RbxReportingManager.INFLUX_V_REQNAME_FETCHUSERINFO, System.currentTimeMillis() - this.retryLoginStartTime);
    }
}
