package com.native.client.managers;

import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.util.Log;
import android.webkit.CookieManager;
import android.widget.Toast;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.wallet.WalletConstants;
import com.native.client.AndroidAppSettings;
import com.native.client.ConfigEncryption;
import com.native.client.R;
import com.native.client.RbxAnalytics;
import com.native.client.NativeActivity;
import com.native.client.NativeSettings;
import com.native.client.SocialManager;
import com.native.client.Utils;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import com.native.client.http.RbxHttpPostRequest;
import com.native.client.signup.SignUpResult;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SessionManager {
    protected static final String BUILDERS_CLUB_KEY = "builders_club";
    public static final String LAST_AUTH_COOKIE_EXPIR_KEY = "last_auth_cookie_expir_key";
    protected static final String PASSWORD_CHECKBOX_KEY = "password_checkbox";
    protected static final String PASSWORD_KEY = "password";
    protected static final String ROBUX_KEY = "robux";
    protected static final String TAG = "SessionManager";
    protected static final String THUMBNAIL_KEY = "thumbnail";
    protected static final String TICKETS_KEY = "tickets";
    public static final String USERID_KEY = "userid";
    public static final String USERNAME_KEY = "username";
    protected static final String USER_LOGGED_IN_TIME_KEY = "user_logged_in_time";
    public static NativeActivity mCurrentActivity = null;
    private static boolean wasRetried = false;
    private String mUsername = null;
    private String mPassword = null;
    private int mUserId = -1;
    private boolean mRememberPassword = true;
    boolean mLoggedIn = false;
    String mThumbnailUrl = null;
    int mRobuxBalance = 0;
    int mTicketsBalance = 0;
    boolean mIsAnyBuildersClubMember = false;
    private boolean wasLoginAutomatic = false;
    int preNumAuthCookiesPresent = 0;
    int preLengthOfFirstAuthCookie = 0;
    private OnRbxHttpRequestFinished sessionCheckHandler = new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.4
        @Override // com.native.client.http.OnRbxHttpRequestFinished
        public void onFinished(HttpResponse response) {
            if (response.responseCode() != 200) {
                long savedLoginTime = SessionManager.this.getSavedLoginTime();
                NotificationManager.getInstance().postNotification(5);
                if (savedLoginTime > 0) {
                    RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_INVALIDUSERSESSION, response.responseCode(), false, true, response.url(), Long.toString(System.currentTimeMillis() - savedLoginTime), SessionManager.this.mUsername, response.responseTime());
                    RbxReportingManager.fireAutoLoginFailure(SessionManager.this.getSavedLoginTime(), System.currentTimeMillis(), SessionManager.this.getSavedAuthCookieExpiration());
                    if (AndroidAppSettings.EnableAuthCookieAnalytics()) {
                        int[] result = Utils.getNumberAndLengthOfAuthCookies();
                        RbxReportingManager.fireAuthCookieAnalytics(SessionManager.this.preNumAuthCookiesPresent, SessionManager.this.preLengthOfFirstAuthCookie, RbxReportingManager.INFLUX_V_ENDPOINT_GETUSERINFO_PRE);
                        RbxReportingManager.fireAuthCookieAnalytics(result[0], result[1], RbxReportingManager.INFLUX_V_ENDPOINT_GETUSERINFO_POST);
                    }
                    SessionManager.this.unsetLoginTime();
                    SessionManager.this.unsetAuthCookieExpiration();
                    return;
                }
                return;
            }
            SessionManager.getInstance().setIsLoggedIn();
            SessionManager.getInstance().requestUserInfoUpdate();
            SessionManager.this.onAccountInfoReceived(response.responseBodyAsString());
            NotificationManager.getInstance().postNotification(1);
        }
    };
    private RbxHttpPostRequest loginReq = null;

    private static class Holder {
        static final SessionManager INSTANCE = new SessionManager();

        private Holder() {
        }
    }

    public static SessionManager getInstance() {
        return Holder.INSTANCE;
    }

    public SessionManager() {
        readLoginKeyValues();
    }

    public String getUsername() {
        return this.mUsername;
    }

    public void setUsername(String username) {
        this.mUsername = username;
    }

    public String getPassword() {
        return this.mPassword;
    }

    public int getUserId() {
        return this.mUserId;
    }

    public void setUserId(int userId) {
        this.mUserId = userId;
    }

    public boolean getRememberPassword() {
        return this.mRememberPassword;
    }

    public String getThumbnailURL() {
        return this.mThumbnailUrl;
    }

    public int getRobuxBalance() {
        return this.mRobuxBalance;
    }

    public int getTicketsBalance() {
        return this.mTicketsBalance;
    }

    public boolean getIsLoggedIn() {
        return this.mLoggedIn;
    }

    public void setIsLoggedIn() {
        this.mLoggedIn = true;
    }

    public void requestUserInfoUpdate() {
        if (this.mLoggedIn) {
            RbxHttpGetRequest userInfoReq = new RbxHttpGetRequest(NativeSettings.userInfoUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.1
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    JSONObject mJson = null;
                    try {
                        JSONObject mJson2 = new JSONObject(response.responseBodyAsString());
                        mJson = mJson2;
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (mJson != null) {
                        if (SessionManager.this.onLogin(mJson)) {
                            Utils.sendAnalytics("UserInfoAsyncTask", SignUpResult.StatusOK);
                            NotificationManager.getInstance().postNotification(3);
                            return;
                        } else {
                            Utils.sendAnalytics("LoginAsyncTask", response.responseBodyAsString());
                            return;
                        }
                    }
                    Utils.sendAnalytics("LoginAsyncTask", "NullJSON");
                    if (SessionManager.this.mRememberPassword && !SessionManager.this.mUsername.isEmpty() && !SessionManager.this.mPassword.isEmpty()) {
                        SessionManager.this.startLogin(SessionManager.mCurrentActivity);
                    } else {
                        SessionManager.this.doLogout();
                        Utils.alertExclusively(R.string.LoggedOut);
                    }
                }
            });
            userInfoReq.execute();
        } else {
            NotificationManager.getInstance().postNotification(3);
        }
    }

    public void doLoginFromStart(String username, String password, final NativeActivity ref) {
        this.mUsername = username;
        this.mPassword = password;
        this.mRememberPassword = true;
        if (!AndroidAppSettings.EnableLoginWriteOnSuccessOnly()) {
            writeLoginKeyValues();
        }
        NotificationManager.getInstance().postNotification(4);
        Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
        mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.managers.SessionManager.2
            @Override // java.lang.Runnable
            public void run() {
                SessionManager.this.startLogin(ref);
            }
        }, 1000L);
    }

    public void retryLogin(NativeActivity ref) {
        retryLogin(ref, false);
    }

    public void retryLogin(NativeActivity ref, boolean fromCaptcha) {
        if (AndroidAppSettings.EnableSessionLogin() && !fromCaptcha) {
            NotificationManager.getInstance().postNotification(4);
            Handler mUIThreadHandler = new Handler(Looper.getMainLooper());
            mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.managers.SessionManager.3
                @Override // java.lang.Runnable
                public void run() {
                    SessionManager.this.doSessionCheck(SessionManager.this.sessionCheckHandler);
                }
            }, 0L);
        } else if (this.mUsername != null && !this.mUsername.isEmpty() && this.mPassword != null && !this.mPassword.isEmpty()) {
            this.wasLoginAutomatic = true;
            doLoginFromStart(this.mUsername, this.mPassword, ref);
        } else {
            SocialManager.getInstance().facebookLoginHeadless();
        }
    }

    public boolean willStartLogin() {
        if (this.mUsername == null || this.mUsername.isEmpty() || this.mPassword == null || this.mPassword.isEmpty()) {
            return SocialManager.getInstance().willStartLogin();
        }
        return true;
    }

    public void doSessionCheck(OnRbxHttpRequestFinished handler) {
        if (AndroidAppSettings.EnableSessionLogin()) {
            if (AndroidAppSettings.EnableAuthCookieAnalytics()) {
                int[] result = Utils.getNumberAndLengthOfAuthCookies();
                this.preNumAuthCookiesPresent = result[0];
                this.preLengthOfFirstAuthCookie = result[1];
            }
            RbxHttpGetRequest infoRequest = new RbxHttpGetRequest(NativeSettings.accountInfoApiUrl(), handler);
            infoRequest.execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAccountInfoReceived(String responseBody) {
        if (responseBody != null && !responseBody.isEmpty()) {
            try {
                JSONObject json = new JSONObject(responseBody);
                int ageBracket = json.optInt("AgeBracket", 1);
                if (ageBracket == 1) {
                    NativeSettings.isUserUnder13 = true;
                } else {
                    NativeSettings.isUserUnder13 = false;
                }
                JSONObject emailJson = json.optJSONObject("Email");
                if (emailJson != null) {
                    NativeSettings.setUserEmail(emailJson.optString("Value", null));
                    return;
                }
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                NativeSettings.isUserUnder13 = false;
                return;
            }
        }
        NativeSettings.isUserUnder13 = false;
    }

    public void doLogout() {
        doLogout(true);
    }

    public void doLogout(boolean callServer) {
        this.mRobuxBalance = 0;
        this.mTicketsBalance = 0;
        this.mThumbnailUrl = null;
        this.mIsAnyBuildersClubMember = false;
        this.mPassword = "";
        this.mLoggedIn = false;
        unsetLoginTime();
        unsetAuthCookieExpiration();
        writeLoginKeyValues();
        Utils.sendAnalytics(TAG, "logout");
        SocialManager.getInstance().gigyaLogout();
        if (callServer) {
            if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
                callLogoutWithApi();
            } else {
                callLogoutWithMobileApi();
            }
        }
        NotificationManager.getInstance().postNotification(2);
        NotificationManager.getInstance().postNotification(3);
        this.wasLoginAutomatic = false;
    }

    private void callLogoutWithApi() {
        RbxHttpPostRequest logoutReq = new RbxHttpPostRequest(NativeSettings.logoutApiUrl(), null, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.5
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                Log.i(SessionManager.TAG, "Logout: " + response);
                if (response.responseCode() != 200) {
                    CookieManager.getInstance().removeAllCookie();
                }
            }
        });
        logoutReq.execute();
    }

    private void callLogoutWithMobileApi() {
        RbxHttpPostRequest logoutReq = new RbxHttpPostRequest(NativeSettings.logoutUrl(), "", null, new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.6
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                Log.i(SessionManager.TAG, "Logout: " + response);
                if (response.responseCode() != 200) {
                    CookieManager.getInstance().removeAllCookie();
                }
            }
        });
        logoutReq.execute();
    }

    private void readLoginKeyValues() {
        SharedPreferences keyValues = NativeSettings.getKeyValues();
        this.mUsername = keyValues.getString(USERNAME_KEY, "");
        this.mPassword = keyValues.getString(PASSWORD_KEY, "");
        this.mPassword = ConfigEncryption.decrypt(this.mPassword);
        this.mRememberPassword = keyValues.getBoolean(PASSWORD_CHECKBOX_KEY, false);
        this.mThumbnailUrl = keyValues.getString(THUMBNAIL_KEY, "");
        this.mRobuxBalance = keyValues.getInt(ROBUX_KEY, -1);
        this.mTicketsBalance = keyValues.getInt(TICKETS_KEY, -1);
        this.mIsAnyBuildersClubMember = keyValues.getBoolean(BUILDERS_CLUB_KEY, false);
        this.mUserId = keyValues.getInt(USERID_KEY, -1);
    }

    private void writeLoginKeyValues() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.putString(USERNAME_KEY, this.mUsername);
        if (this.mRememberPassword) {
            String pw = ConfigEncryption.encrypt(this.mPassword);
            editor.putString(PASSWORD_KEY, pw);
        } else {
            editor.remove(PASSWORD_KEY);
        }
        editor.putBoolean(PASSWORD_CHECKBOX_KEY, this.mRememberPassword);
        editor.putString(THUMBNAIL_KEY, this.mThumbnailUrl);
        editor.putInt(ROBUX_KEY, this.mRobuxBalance);
        editor.putInt(TICKETS_KEY, this.mTicketsBalance);
        editor.putBoolean(BUILDERS_CLUB_KEY, this.mIsAnyBuildersClubMember);
        editor.putInt(USERID_KEY, this.mUserId);
        editor.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onLogin(JSONObject json) {
        if (AndroidAppSettings.EnableFacebookAuth()) {
            SocialManager.getInstance().facebookGetUserInfoStart(null);
        }
        if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
            boolean result = onLoginAfterApiLogin(json);
            return result;
        }
        boolean result2 = onLoginAfterMobileApiLogin(json);
        return result2;
    }

    private boolean onLoginAfterMobileApiLogin(JSONObject json) {
        boolean result = false;
        try {
            JSONObject userInfo = json.optJSONObject("UserInfo");
            if (userInfo == null) {
                userInfo = json;
            }
            RbxHttpGetRequest ageRequest = new RbxHttpGetRequest(NativeSettings.userAgeBracketUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.7
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    if (!response.responseBodyAsString().isEmpty()) {
                        try {
                            JSONObject mJson = new JSONObject(response.responseBodyAsString());
                            int ageBracket = mJson.optInt("AgeBracket", 1);
                            if (ageBracket == 1) {
                                NativeSettings.isUserUnder13 = true;
                            } else if (ageBracket == 2) {
                                NativeSettings.isUserUnder13 = false;
                            }
                            NativeSettings.setUserEmail(mJson.optString("UserEmail", null));
                            return;
                        } catch (JSONException e) {
                            e.printStackTrace();
                            NativeSettings.isUserUnder13 = false;
                            return;
                        }
                    }
                    NativeSettings.isUserUnder13 = false;
                }
            });
            ageRequest.execute();
            this.mUsername = userInfo.getString("UserName");
            this.mRobuxBalance = userInfo.getInt("RobuxBalance");
            this.mTicketsBalance = userInfo.getInt("TicketsBalance");
            this.mIsAnyBuildersClubMember = userInfo.getBoolean("IsAnyBuildersClubMember");
            this.mThumbnailUrl = userInfo.getString("ThumbnailUrl");
            this.mUserId = userInfo.getInt("UserID");
            this.mLoggedIn = true;
            writeLoginKeyValues();
            result = true;
            NotificationManager.getInstance().postNotification(1);
            NotificationManager.getInstance().postNotification(3);
            return true;
        } catch (JSONException e) {
            Utils.alertUnexpectedError("Missing User Info");
            RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_MISSINGUSERINFO, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, false, this.wasLoginAutomatic, "loginUserInfo", json.toString(), this.mUsername, 0L);
            notifyLoginStopped();
            doLogout();
            return result;
        }
    }

    public boolean onLoginAfterApiLogin(JSONObject json) {
        Log.i(TAG, "SM.onLoginAfterApiLogin() json:" + json);
        JSONObject userInfo = null;
        if (json != null && (userInfo = json.optJSONObject("UserInfo")) == null) {
            userInfo = json;
        }
        RbxHttpGetRequest infoRequest = new RbxHttpGetRequest(NativeSettings.accountInfoApiUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.8
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                SessionManager.this.onAccountInfoReceived(response.responseBodyAsString());
            }
        });
        RbxHttpGetRequest balanceRequest = new RbxHttpGetRequest(NativeSettings.balanceApiUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.9
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                if (!response.responseBodyAsString().isEmpty()) {
                    try {
                        JSONObject json2 = new JSONObject(response.responseBodyAsString());
                        SessionManager.this.mRobuxBalance = json2.optInt(SessionManager.ROBUX_KEY);
                        SessionManager.this.mTicketsBalance = json2.optInt(SessionManager.TICKETS_KEY);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        if (userInfo != null) {
            this.mUserId = userInfo.optInt("UserID", this.mUserId);
            this.mUserId = userInfo.optInt("userId", this.mUserId);
        }
        Log.i(TAG, "SM.onLoginAfterApiLogin() mUsername:" + this.mUsername + " mUserId:" + this.mUserId);
        if (this.mUserId != -1) {
            this.mLoggedIn = true;
            setLoginTime();
            infoRequest.execute();
            balanceRequest.execute();
            writeLoginKeyValues();
            NotificationManager.getInstance().postNotification(1);
            NotificationManager.getInstance().postNotification(3);
            return true;
        }
        Utils.alertUnexpectedError("Missing User ID");
        RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_MISSINGUSERINFO, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, false, this.wasLoginAutomatic, "loginUserId", json.toString(), this.mUsername, 0L);
        notifyLoginStopped();
        doLogout();
        return false;
    }

    private void setLoginTime() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.putLong(USER_LOGGED_IN_TIME_KEY, System.currentTimeMillis()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsetLoginTime() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.remove(USER_LOGGED_IN_TIME_KEY).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getSavedLoginTime() {
        SharedPreferences keyValues = NativeSettings.getKeyValues();
        return keyValues.getLong(USER_LOGGED_IN_TIME_KEY, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getSavedAuthCookieExpiration() {
        SharedPreferences keyValues = NativeSettings.getKeyValues();
        return keyValues.getLong(LAST_AUTH_COOKIE_EXPIR_KEY, -1L);
    }

    public void setAuthCookieExpiration(Long timestamp) {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.putLong(LAST_AUTH_COOKIE_EXPIR_KEY, timestamp.longValue()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsetAuthCookieExpiration() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.remove(LAST_AUTH_COOKIE_EXPIR_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLogin(NativeActivity mActivityRef) {
        String encodedUsername = "";
        String encodedPassword = "";
        try {
            encodedUsername = URLEncoder.encode(this.mUsername, "UTF-8");
            encodedPassword = URLEncoder.encode(this.mPassword, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_UNSUPPORTEDENCODING, 0, false, this.wasLoginAutomatic, "", "", this.mUsername, 0L);
        }
        if (encodedPassword.isEmpty() || encodedUsername.isEmpty()) {
            this.wasLoginAutomatic = false;
        } else if (AndroidAppSettings.EnableLoginLogoutSignupWithApi()) {
            callLoginWithApi(encodedUsername, encodedPassword);
        } else {
            callLoginWithMobileApi(mActivityRef, encodedUsername, encodedPassword);
        }
    }

    private void callLoginWithApi(String encodedUsername, String encodedPassword) {
        Log.i(TAG, "SM.callLoginWithApi() url:" + NativeSettings.loginApiUrl());
        this.loginReq = new RbxHttpPostRequest(NativeSettings.loginApiUrl(), Utils.format("username=%s&password=%s", encodedUsername, encodedPassword), null, new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.10
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                String reportAction = null;
                boolean floodchecked = false;
                int code = response.responseCode();
                switch (code) {
                    case ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION /* 200 */:
                        Log.i(SessionManager.TAG, "SM.callLoginWithApi() 200");
                        RbxReportingManager.fireLoginSuccess(response.responseCode(), false);
                        SessionManager.this.setIsLoggedIn();
                        JSONObject jsonResponse = null;
                        try {
                            JSONObject jsonResponse2 = new JSONObject(response.responseBodyAsString());
                            jsonResponse = jsonResponse2;
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        SessionManager.this.onLogin(jsonResponse);
                        break;
                    case 400:
                        reportAction = SessionManager.this.onLoginInvalidUsernamePassword(RbxReportingManager.ACTION_F_INVALIDUSERPASS, false);
                        break;
                    case 403:
                        reportAction = RbxReportingManager.ACTION_F_UNKNOWNERROR;
                        String responseString = response.responseBodyAsString();
                        String reason = "";
                        try {
                            JSONObject responseJson = new JSONObject(responseString);
                            reason = responseJson.getString(ShareConstants.WEB_DIALOG_PARAM_MESSAGE);
                        } catch (JSONException e2) {
                            Utils.alertExclusively("Unable to log in.");
                            reportAction = RbxReportingManager.ACTION_F_JSON;
                        }
                        if (reason.equalsIgnoreCase(SignUpResult.StatusCaptcha)) {
                            NotificationManager.getInstance().postNotification(7);
                            RbxAnalytics.fireScreenLoaded("captcha");
                            reportAction = reason;
                            floodchecked = true;
                        } else if (reason.equalsIgnoreCase("Credentials")) {
                            reportAction = SessionManager.this.onLoginInvalidUsernamePassword(RbxReportingManager.ACTION_F_INVALIDUSERPASS, false);
                        } else if (reason.equalsIgnoreCase("Privileged")) {
                            Utils.alertExclusively("Unable to log in.");
                            reportAction = RbxReportingManager.ACTION_F_PRIVILEGED;
                        } else if (reason.equalsIgnoreCase("TwoStepVerification")) {
                            Utils.alertExclusively("Unable to log in.");
                            reportAction = RbxReportingManager.ACTION_F_TWOSTEPVERIFICATION;
                        }
                        break;
                    case WalletConstants.ERROR_CODE_INVALID_PARAMETERS /* 404 */:
                    case 500:
                    case 503:
                        Utils.alertExclusively("Unable to log in.");
                        reportAction = RbxReportingManager.ACTION_F_UNKNOWNERROR;
                        break;
                }
                if (reportAction != null) {
                    Log.i(SessionManager.TAG, "SM.callLoginWithApi() code:" + response.responseCode() + " error:" + reportAction);
                    SessionManager.this.fireLoginFailure(reportAction, false, response);
                    if (!floodchecked) {
                        SessionManager.this.notifyLoginStopped();
                        SessionManager.this.doLogout(false);
                    }
                }
            }
        });
        this.loginReq.execute();
    }

    private void callLoginWithMobileApi(final NativeActivity mActivityRef, String encodedUsername, String encodedPassword) {
        this.loginReq = new RbxHttpPostRequest(NativeSettings.loginUrl(), Utils.format("username=%s&password=%s", encodedUsername, encodedPassword), null, new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.SessionManager.11
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                if (response.responseBodyAsString().isEmpty()) {
                    RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_NORESPONSE, response.responseCode(), false, SessionManager.this.wasLoginAutomatic, response.url(), "", SessionManager.this.mUsername, response.responseTime());
                    SessionManager.this.wasLoginAutomatic = false;
                    if (Utils.alertIfNetworkNotConnected()) {
                        return;
                    }
                    Utils.alertUnexpectedError("Login cannot get response");
                    NotificationManager.getInstance().postNotification(5);
                    return;
                }
                String reportAction = NativeProtocol.ERROR_UNKNOWN_ERROR;
                try {
                    JSONObject mJson = new JSONObject(response.responseBodyAsString());
                    boolean isOk = false;
                    boolean floodchecked = false;
                    try {
                        try {
                            String status = mJson.getString("Status");
                            Utils.sendAnalytics("LoginAsyncTask", status);
                            switch (status) {
                                case "OK":
                                    RbxReportingManager.fireLoginSuccess(response.responseCode(), false);
                                    if (SessionManager.this.onLogin(mJson)) {
                                        isOk = true;
                                        break;
                                    }
                                    break;
                                case "InvalidUsername":
                                    reportAction = SessionManager.this.onLoginInvalidUsernamePassword(status);
                                    break;
                                case "InvalidPassword":
                                    reportAction = SessionManager.this.onLoginInvalidUsernamePassword(status);
                                    break;
                                case "MissingRequiredField":
                                    reportAction = SessionManager.this.onLoginInvalidUsernamePassword(status);
                                    break;
                                case "SuccessfulLoginFloodcheck":
                                    reportAction = SessionManager.this.onLoginFloodcheck(status);
                                    floodchecked = true;
                                    break;
                                case "FailedLoginFloodcheck":
                                    reportAction = SessionManager.this.onLoginFloodcheck(status);
                                    floodchecked = true;
                                    break;
                                case "FailedLoginPerUserFloodcheck":
                                    reportAction = SessionManager.this.onLoginFloodcheck(status);
                                    floodchecked = true;
                                    break;
                                case "AccountNotApproved":
                                    reportAction = SessionManager.this.onLoginAccountNotApproved(mActivityRef, mJson);
                                    break;
                                case "BadCookieTryAgain":
                                    reportAction = SessionManager.this.onBadCookie(mActivityRef);
                                    isOk = true;
                                    break;
                                default:
                                    Utils.alertUnexpectedError(status);
                                    break;
                            }
                            if (!isOk) {
                                RbxReportingManager.fireLoginFailure(reportAction, response.responseCode(), false, SessionManager.this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), SessionManager.this.mUsername, response.responseTime());
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                throw th;
                            }
                            RbxReportingManager.fireLoginFailure(NativeProtocol.ERROR_UNKNOWN_ERROR, response.responseCode(), false, SessionManager.this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), SessionManager.this.mUsername, response.responseTime());
                            throw th;
                        }
                    } catch (JSONException e) {
                        String reportAction2 = SessionManager.this.onLoginJsonException();
                        if (0 == 0) {
                            RbxReportingManager.fireLoginFailure(reportAction2, response.responseCode(), false, SessionManager.this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), SessionManager.this.mUsername, response.responseTime());
                        }
                    }
                    if (isOk || floodchecked) {
                        return;
                    }
                    SessionManager.this.doLogout();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    SessionManager.this.wasLoginAutomatic = false;
                    RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_JSON, response.responseCode(), false, SessionManager.this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), SessionManager.this.mUsername, response.responseTime());
                    NotificationManager.getInstance().postNotification(5);
                }
            }
        });
        this.loginReq.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onLoginInvalidUsernamePassword(String status) {
        return onLoginInvalidUsernamePassword(status, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onLoginInvalidUsernamePassword(String status, boolean notify) {
        int resId = R.string.InvalidUsernameOrPw;
        String reportAction = RbxReportingManager.ACTION_F_INVALIDUSERPASS;
        if (AndroidAppSettings.EnableLoginFailureExactReason()) {
            switch (status) {
                case "InvalidUsername":
                    resId = R.string.LoginInvalidUsername;
                    reportAction = RbxReportingManager.ACTION_F_INVALIDUSER;
                    break;
                case "InvalidPassword":
                    resId = R.string.LoginInvalidPassword;
                    reportAction = RbxReportingManager.ACTION_F_INVALIDPASS;
                    break;
                case "MissingRequiredField":
                    resId = R.string.LoginMissingField;
                    reportAction = RbxReportingManager.ACTION_F_MISSINGFIELD;
                    break;
            }
        }
        Utils.alertExclusively(resId);
        if (notify) {
            NotificationManager.getInstance().postNotification(5);
        }
        return reportAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onLoginFloodcheck(String status) {
        NotificationManager.getInstance().postNotification(7);
        NotificationManager.getInstance().postNotification(5);
        RbxAnalytics.fireScreenLoaded("captcha");
        switch (status) {
            case "SuccessfulLoginFloodcheck":
                return RbxReportingManager.ACTION_F_SUCCESSFLOOD;
            case "FailedLoginFloodcheck":
                return RbxReportingManager.ACTION_F_FAILEDFLOOD;
            case "FailedLoginPerUserFloodcheck":
                return RbxReportingManager.ACTION_F_USERFLOOD;
            default:
                return status;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onLoginAccountNotApproved(NativeActivity mActivityRef, JSONObject mJson) {
        NotificationManager.getInstance().postNotification(5);
        if (mActivityRef != null) {
            Bundle args = new Bundle();
            try {
                JSONObject punishmentInfo = mJson.getJSONObject("PunishmentInfo");
                args.putString("PunishmentType", punishmentInfo.getString("PunishmentType"));
                args.putString("ModeratorNote", punishmentInfo.getString("MessageToUser"));
                args.putString("ReviewDate", punishmentInfo.getString("BeginDateString"));
                args.putString("EndDate", punishmentInfo.getString("EndDateString"));
                mActivityRef.showBannedAccountMessage(args);
                return RbxReportingManager.ACTION_F_NOTAPPROVED;
            } catch (JSONException e) {
                String reportAction = onLoginJsonException();
                return reportAction;
            }
        }
        Utils.alertExclusively(R.string.NeedsExternalLogin);
        return RbxReportingManager.ACTION_F_NOTAPPROVED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public String onLoginJsonException() {
        Utils.sendAnalytics("LoginAsyncTask", "IncompleteJSON");
        Utils.alertUnexpectedError("Login incomplete JSON");
        NotificationManager.getInstance().postNotification(5);
        return RbxReportingManager.ACTION_F_INCOMPLETEJSON;
    }

    public String onBadCookie(NativeActivity ref) {
        if (!wasRetried) {
            retryLogin(ref);
            wasRetried = true;
            return RbxReportingManager.ACTION_F_BADCOOKIE;
        }
        Toast.makeText(mCurrentActivity, "An unknown error has occured. Please enter your login credentials again.", 1).show();
        wasRetried = false;
        return RbxReportingManager.ACTION_F_BADCOOKIE;
    }

    public void stopLoginRequest() {
        if (this.loginReq != null && this.loginReq.getStatus() != AsyncTask.Status.FINISHED) {
            this.loginReq.cancel(true);
            Toast.makeText(mCurrentActivity, "Login took too long - please check your internet connection.", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireLoginFailure(String action, boolean isSocial, HttpResponse response) {
        RbxReportingManager.fireLoginFailure(action, response.responseCode(), isSocial, this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), this.mUsername, response.responseTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyLoginStopped() {
        NotificationManager.getInstance().postNotification(5);
    }
}
