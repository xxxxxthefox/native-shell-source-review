package com.native.client;

import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.facebook.GraphResponse;
import com.facebook.share.internal.ShareConstants;
import com.gigya.socialize.GSObject;
import com.gigya.socialize.GSResponse;
import com.gigya.socialize.GSResponseListener;
import com.gigya.socialize.android.GSAPI;
import com.gigya.socialize.android.GSSession;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpGetRequest;
import com.native.client.http.RbxHttpPostRequest;
import com.native.client.managers.NotificationManager;
import com.native.client.managers.RbxReportingManager;
import com.native.client.managers.SessionManager;
import com.native.models.FacebookSignupData;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SocialManager {
    public static final String FACEBOOK_DATA_KEY = "facebookData";
    private static final String LOGINPROVUID_KEY = "loginProviderUID";
    private static final String LOGINPROV_KEY = "loginProvider";
    private static final int MAX_LOGIN_RETRY = 1;
    private static final String PROVIDER_FACEBOOK = "facebook";
    private static final String PROV_KEY = "provider";
    private static final String SIGTIME_KEY = "signatureTimestamp";
    private static final String UIDSIG_KEY = "UIDSignature";
    private static final String UID_KEY = "UID";
    private static final String WASLOGGEDOUT_KEY = "wasLoggedOut";
    private static SocialManager mInstance;
    private static String TAG = "SocialManager";
    private static String mUidSignature = "";
    private static String mSignatureTimestamp = "";
    private static String mUid = "";
    private static String mProvider = "";
    private static String mLoginProvider = "";
    private static String mLoginProviderUid = "";
    public static boolean isConnectedFacebook = false;
    public static boolean wasLoggedOut = false;
    private static FacebookSignupData mLastAttemptedFBSignup = null;
    private static int retryCount = 0;
    private boolean wasLoginAutomatic = false;
    private RbxHttpPostRequest loginReq = null;

    public SocialManager() {
        if (NativeApplication.getInstance() != null) {
            GSAPI.getInstance().initialize(NativeApplication.getInstance(), NativeApplication.getInstance().getResources().getString(R.string.GigyaApiKey));
        } else {
            GSAPI.getInstance().initialize(SessionManager.mCurrentActivity, "3_OsvmtBbTg6S_EUbwTPtbbmoihFY5ON6v6hbVrTbuqpBs7SyF_LQaJwtwKJ60sY1p");
            new InfluxBuilderV2("AndroidNullContext").fireReport();
        }
        readKeyValues();
    }

    private void readKeyValues() {
        SharedPreferences data = NativeSettings.getKeyValues();
        mUidSignature = data.getString(UIDSIG_KEY, "");
        mSignatureTimestamp = data.getString(SIGTIME_KEY, "");
        mUid = data.getString(UID_KEY, "");
        mLoginProvider = data.getString(LOGINPROV_KEY, "");
        mLoginProviderUid = data.getString(LOGINPROVUID_KEY, "");
        mProvider = data.getString(PROV_KEY, "");
        wasLoggedOut = data.getBoolean(WASLOGGEDOUT_KEY, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeKeyValues() {
        SharedPreferences.Editor editor = NativeSettings.getKeyValues().edit();
        editor.putString(UIDSIG_KEY, mUidSignature);
        editor.putString(SIGTIME_KEY, mSignatureTimestamp);
        editor.putString(UID_KEY, mUid);
        editor.putString(LOGINPROV_KEY, mLoginProvider);
        editor.putString(LOGINPROVUID_KEY, mLoginProviderUid);
        editor.putString(PROV_KEY, mProvider);
        editor.putBoolean(WASLOGGEDOUT_KEY, wasLoggedOut);
        editor.apply();
    }

    public static SocialManager getInstance() {
        if (mInstance != null) {
            return mInstance;
        }
        SocialManager socialManager = new SocialManager();
        mInstance = socialManager;
        return socialManager;
    }

    public void facebookLoginStart() {
        NotificationManager.getInstance().postNotification(4);
        GSObject params = new GSObject();
        params.put(PROV_KEY, PROVIDER_FACEBOOK);
        try {
            final long startTime = System.currentTimeMillis();
            GSAPI.getInstance().login(params, new GSResponseListener() { // from class: com.native.client.SocialManager.1
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                    if (gsResponse == null || gsResponse.getInt("errorCode", 1) != 0) {
                        SocialManager.this.closeLandingSpinner();
                        RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_GIGYASTART, gsResponse.getInt("errorCode", 1), true, SocialManager.this.wasLoginAutomatic, "GSAPI.login", gsResponse.getData().toString(), "", System.currentTimeMillis() - startTime);
                    } else {
                        SocialManager.this.facebookLoginStartPostLogin(gsResponse.getData());
                    }
                }
            }, false, new Object());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookLoginStartPostLogin(GSObject data) {
        long startTime = System.currentTimeMillis();
        try {
            mUidSignature = data.getString(UIDSIG_KEY);
            mSignatureTimestamp = data.getString(SIGTIME_KEY);
            mUid = data.getString(UID_KEY);
            mLoginProvider = data.getString(LOGINPROV_KEY);
            mLoginProviderUid = data.getString(LOGINPROVUID_KEY);
            String realName = data.getString("firstName", "Welcome");
            String profileUrl = data.getString("photoURL", "");
            GSObject temp = new GSObject(data.getArray("identities").getString(0));
            mProvider = temp.getString(PROV_KEY);
            String email = temp.getString("email", "");
            String gender = temp.getString("gender", "");
            String birthDay = temp.getString("birthDay", "");
            String birthMonth = temp.getString("birthMonth", "");
            String birthYear = temp.getString("birthYear", "");
            writeKeyValues();
            final FacebookSignupData fbd = new FacebookSignupData();
            fbd.profileUrl = profileUrl;
            fbd.realName = realName;
            fbd.email = email;
            fbd.gender = gender.equals("f") ? "Female" : "Male";
            Log.i(TAG, "UID = " + mUid + ", UIDSignature = " + mUidSignature);
            Log.i(TAG, "EncodedUID = " + URLEncoder.encode(mUid, "UTF-8") + ", EncodedUIDSignature = " + URLEncoder.encode(mUidSignature, "UTF-8"));
            String params = NativeSettings.socialLoginParams(URLEncoder.encode(mUidSignature, "UTF-8"), mSignatureTimestamp, URLEncoder.encode(mUid, "UTF-8"), mProvider, mLoginProvider, mLoginProviderUid, birthDay, birthMonth, birthYear);
            this.loginReq = new RbxHttpPostRequest(NativeSettings.socialLoginUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.SocialManager.2
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    SocialManager.this.facebookLoginHandlePostLoginResponse(response, fbd);
                }
            });
            this.loginReq.execute();
        } catch (Exception e) {
            e.printStackTrace();
            closeLandingSpinner();
            RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_GIGYAKEYMISSING, 0, true, this.wasLoginAutomatic, "GSAPI.postLogin", data.toString(), "", System.currentTimeMillis() - startTime);
            this.wasLoginAutomatic = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeLandingSpinner() {
        if (SessionManager.mCurrentActivity instanceof ActivityStart) {
            ((ActivityStart) SessionManager.mCurrentActivity).closeSpinner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookLoginHandlePostLoginResponse(HttpResponse response, FacebookSignupData fbd) {
        int responseCode = response.responseCode();
        String status = "";
        Log.i(TAG, "response: " + response.toString());
        try {
            status = new JSONObject(response.responseBodyAsString()).getString("status");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (responseCode == 200) {
            if (status.equals("currentUser")) {
                onLoginSuccess(responseCode);
            } else if (status.equals("newUser")) {
                NotificationManager.getInstance().postNotification(5);
                Bundle args = new Bundle();
                try {
                    JSONObject data = new JSONObject(response.responseBodyAsString());
                    if (fbd == null) {
                        fbd = new FacebookSignupData();
                    }
                    fbd.birthday = data.optString("birthday", "");
                    fbd.gigyaUid = data.optString("gigyaUid", "");
                    args.putParcelable(FACEBOOK_DATA_KEY, fbd);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                if (!args.isEmpty()) {
                    NotificationManager.getInstance().postNotification(8, args);
                }
            }
        } else if (responseCode == 403) {
            if (status.equals("alreadyAuthenticated")) {
                onLoginSuccess(responseCode);
            } else if (status.equals("moderatedUser")) {
                NotificationManager.getInstance().postNotification(5);
                if (SessionManager.mCurrentActivity != null) {
                    Bundle args2 = new Bundle();
                    try {
                        JSONObject punishmentInfo = new JSONObject(response.responseBodyAsString()).getJSONObject("PunishmentInfo");
                        args2.putString("PunishmentType", punishmentInfo.getString("PunishmentType"));
                        args2.putString("ModeratorNote", punishmentInfo.getString("MessageToUser"));
                        args2.putString("ReviewDate", punishmentInfo.getString("BeginDateString"));
                        args2.putString("EndDate", punishmentInfo.getString("EndDateString"));
                        SessionManager.mCurrentActivity.showBannedAccountMessage(args2);
                    } catch (JSONException e3) {
                        Utils.alertExclusively(R.string.NeedsExternalLogin);
                    }
                } else {
                    Utils.alertExclusively(R.string.NeedsExternalLogin);
                }
                RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_NOTAPPROVED, responseCode, true, this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), mUid, response.responseTime());
            } else {
                RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_POSTLOGINUNSPECIFIED, responseCode, true, this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), mUid, response.responseTime());
                NotificationManager.getInstance().postNotification(5);
            }
        } else {
            NotificationManager.getInstance().postNotification(5);
            RbxReportingManager.fireLoginFailure(RbxReportingManager.ACTION_F_POSTLOGINUNSPECIFIED, responseCode, true, this.wasLoginAutomatic, response.url(), response.responseBodyAsString(), mUid, response.responseTime());
            Utils.alert(R.string.FailedContactCS);
        }
        this.wasLoginAutomatic = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginSuccess(int responseCode) {
        SessionManager.getInstance().setIsLoggedIn();
        NotificationManager.getInstance().postNotification(1);
        facebookGetUserInfoFinalStage(null, null);
        SessionManager.getInstance().requestUserInfoUpdate();
        RbxReportingManager.fireLoginSuccess(responseCode, true);
        wasLoggedOut = false;
        writeKeyValues();
    }

    public void facebookLoginHeadless() {
        if (AndroidAppSettings.EnableFacebookAuth() && GSAPI.getInstance().getSession() != null && GSAPI.getInstance().getSession().isValid() && !wasLoggedOut) {
            this.wasLoginAutomatic = true;
            Bundle b = new Bundle();
            b.putString("socialNetwork", "Facebook");
            NotificationManager.getInstance().postNotification(4, b);
            GSObject params = new GSObject();
            params.put(UID_KEY, getGigyaUID());
            params.put("enabledProviders", PROVIDER_FACEBOOK);
            params.put("format", "json");
            GSAPI.getInstance().sendRequest("socialize.getUserInfo", params, new GSResponseListener() { // from class: com.native.client.SocialManager.3
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                    try {
                        if (gsResponse.getInt("errorCode", 1) == 0) {
                            GSObject temp = new GSObject(gsResponse.getArray("identities", null).getString(0));
                            if (temp.getString(SocialManager.PROV_KEY, "").equals(SocialManager.PROVIDER_FACEBOOK)) {
                                SocialManager.isConnectedFacebook = true;
                                NotificationManager.getInstance().postNotification(12);
                                SocialManager.this.facebookLoginStartPostLogin(gsResponse.getData());
                            }
                            return;
                        }
                        GSAPI.getInstance().setSession(null);
                        NotificationManager.getInstance().postNotification(5);
                        Toast.makeText(SessionManager.mCurrentActivity, "Problem contacting Facebook - please login again.", 1).show();
                        SocialManager.this.wasLoginAutomatic = false;
                    } catch (Exception e) {
                        SocialManager.isConnectedFacebook = false;
                    } finally {
                        Log.i("facebookGetUserInfo", "isConnectedFacebook=" + SocialManager.isConnectedFacebook);
                        SocialManager.this.wasLoginAutomatic = false;
                    }
                }
            }, null);
        }
    }

    public void facebookSignupStart(final Bundle data) {
        FacebookSignupData fbd;
        if (data != null) {
            fbd = (FacebookSignupData) data.getParcelable(FACEBOOK_DATA_KEY);
            mLastAttemptedFBSignup = fbd;
        } else if (mLastAttemptedFBSignup != null) {
            fbd = mLastAttemptedFBSignup;
            mLastAttemptedFBSignup = null;
        } else {
            RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_F_MISSINGDATA, 0, "", "", "", 0L);
            return;
        }
        String params = NativeSettings.socialSignupParams(fbd.rbxUsername, fbd.gigyaUid, fbd.birthday, fbd.gender, fbd.email);
        final String username = fbd.rbxUsername;
        Log.i(TAG, "Signup params = " + params);
        RbxHttpPostRequest signupReq = new RbxHttpPostRequest(NativeSettings.socialSignupUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.SocialManager.4
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                int responseCode = response.responseCode();
                try {
                    String status = new JSONObject(response.responseBodyAsString()).getString("status");
                    if (responseCode == 200 && status.equals(GraphResponse.SUCCESS_KEY)) {
                        try {
                            int uId = new JSONObject(response.responseBodyAsString()).getInt("userId");
                            SessionManager.getInstance().setUserId(uId);
                            SessionManager.getInstance().requestUserInfoUpdate();
                            SessionManager.getInstance().setIsLoggedIn();
                            NotificationManager.getInstance().postNotification(9);
                            SocialManager.wasLoggedOut = false;
                            SocialManager.this.writeKeyValues();
                            SocialManager.this.facebookGetUserInfoFinalStage(null, null);
                            RbxReportingManager.fireSocialSignupSuccess(responseCode);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_F_INCOMPLETEJSON, responseCode, response.url(), response.responseBodyAsString(), username, response.responseTime());
                        }
                    } else if (responseCode == 403 && status.equals("alreadyAuthenticated")) {
                        SocialManager.this.onLoginSuccess(responseCode);
                        RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_ALREADYAUTHED, responseCode, response.url(), response.responseBodyAsString(), username, response.responseTime());
                    } else if (responseCode == 403 && status.equals("captcha")) {
                        NotificationManager.getInstance().postNotification(18, data);
                        RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_F_CAPTCHA, responseCode, response.url(), response.responseBodyAsString(), username, response.responseTime());
                    } else {
                        Utils.alert(R.string.FailedContactCS);
                        SocialManager.this.clearKeyValues();
                        RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_F_UNKNOWNERROR, responseCode, response.url(), response.responseBodyAsString(), username, response.responseTime());
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    RbxReportingManager.fireSocialSignupFailure(RbxReportingManager.ACTION_F_JSONPARSE, responseCode, response.url(), response.responseBodyAsString(), username, response.responseTime());
                }
            }
        });
        signupReq.execute();
    }

    public void facebookConnectStart() {
        NotificationManager.getInstance().postNotification(13);
        GSObject params = new GSObject();
        params.put(PROV_KEY, PROVIDER_FACEBOOK);
        final long startTime = System.currentTimeMillis();
        GSAPI.getInstance().addConnection(params, new GSResponseListener() { // from class: com.native.client.SocialManager.5
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                if (gsResponse != null && gsResponse.getInt("errorCode", 1) == 0) {
                    Log.i(SocialManager.TAG, gsResponse.toString());
                    SocialManager.this.facebookConnectUpdateInfo();
                    return;
                }
                NotificationManager.getInstance().postNotification(15);
                Utils.alert(R.string.GigyaConnectFailedGeneric);
                RbxAnalytics.fireClientSideError("settings", "GigyaReturnedError", "connectFacebook");
                String tempBody = "";
                if (gsResponse != null) {
                    tempBody = gsResponse.getResponseText();
                }
                RbxReportingManager.fireSocialConnectFailure(RbxReportingManager.ACTION_F_GIGYA_GENERIC, 0, "GSAPI.addConnection", tempBody, SessionManager.getInstance().getUsername(), System.currentTimeMillis() - startTime, SocialManager.PROVIDER_FACEBOOK);
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookConnectUpdateInfo() {
        RbxHttpPostRequest connectReq = new RbxHttpPostRequest(NativeSettings.socialConnectUrl(), "", null, new OnRbxHttpRequestFinished() { // from class: com.native.client.SocialManager.6
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                int responseCode = response.responseCode();
                if (responseCode == 200) {
                    Utils.alert(R.string.FacebookConnectSuccess);
                    SocialManager.isConnectedFacebook = true;
                    NotificationManager.getInstance().postNotification(10);
                    RbxReportingManager.fireSocialConnectSuccess(responseCode);
                    return;
                }
                if (responseCode == 403) {
                    try {
                        JSONObject json = new JSONObject(response.responseBodyAsString());
                        if (json.optString("status", "").equals("failed")) {
                            NotificationManager.getInstance().postNotification(15);
                            Utils.alertExclusively(json.optString(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, SessionManager.mCurrentActivity.getResources().getString(R.string.FailedContactCS)));
                            RbxReportingManager.fireSocialConnectFailure(RbxReportingManager.ACTION_F_FAILED, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
                        }
                    } catch (Exception e) {
                        Log.i(SocialManager.TAG, e.toString());
                        NotificationManager.getInstance().postNotification(15);
                        Utils.alertExclusively(SessionManager.mCurrentActivity.getResources().getString(R.string.FailedContactCS));
                        RbxAnalytics.fireClientSideError("settings", "EndpointReturnedError", "connectFacebook");
                        RbxReportingManager.fireSocialConnectFailure(RbxReportingManager.ACTION_F_UNKNOWNERROR, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
                    }
                    SocialManager.this.facebookDisconnectStart(true);
                    return;
                }
                NotificationManager.getInstance().postNotification(15);
                Utils.alertExclusively(SessionManager.mCurrentActivity.getResources().getString(R.string.FailedContactCS));
                RbxAnalytics.fireClientSideError("settings", "EndpointReturnedError", "connectFacebookUnknown403");
                RbxReportingManager.fireSocialConnectFailure(RbxReportingManager.ACTION_F_UNEXPECTEDRESPONSECODE, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
                SocialManager.this.facebookDisconnectStart(true);
            }
        });
        connectReq.execute();
    }

    public void facebookDisconnectStart(final boolean silentDisconnect) {
        if (!silentDisconnect) {
            NotificationManager.getInstance().postNotification(14);
        }
        GSObject params = new GSObject();
        params.put(PROV_KEY, PROVIDER_FACEBOOK);
        final long startTime = System.currentTimeMillis();
        GSAPI.getInstance().removeConnection(params, new GSResponseListener() { // from class: com.native.client.SocialManager.7
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                Log.i(SocialManager.TAG, gsResponse.toString());
                if (!silentDisconnect) {
                    if (gsResponse != null && gsResponse.getInt("errorCode", 1) == 0) {
                        SocialManager.this.facebookDisconnectSecondStage();
                        return;
                    }
                    NotificationManager.getInstance().postNotification(16);
                    Utils.alertExclusively(R.string.GigyaDisconnectFailedGeneric);
                    RbxAnalytics.fireClientSideError("settings", "GigyaReturnedError", "disconnectFacebook");
                    String tempBody = "";
                    if (gsResponse != null) {
                        tempBody = gsResponse.getResponseText();
                    }
                    RbxReportingManager.fireSocialDisconnectFailure(RbxReportingManager.ACTION_F_GIGYA_GENERIC, 0, "GSAPI.removeConnection", tempBody, SessionManager.getInstance().getUsername(), System.currentTimeMillis() - startTime, SocialManager.PROVIDER_FACEBOOK);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookDisconnectSecondStage() {
        String params = NativeSettings.socialDisconnectParams(PROVIDER_FACEBOOK);
        RbxHttpPostRequest disconnectReq = new RbxHttpPostRequest(NativeSettings.socialDisconnectUrl(), params, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.SocialManager.8
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
                int responseCode = response.responseCode();
                if (responseCode == 200) {
                    Utils.alert(R.string.FacebookDisconnectSuccess);
                    SocialManager.isConnectedFacebook = false;
                    NotificationManager.getInstance().postNotification(11);
                    RbxReportingManager.fireSocialDisconnectSuccess(responseCode);
                    return;
                }
                if (responseCode == 403) {
                    try {
                        JSONObject json = new JSONObject(response.responseBodyAsString());
                        if (json.getString("status").equals("failed")) {
                            NotificationManager.getInstance().postNotification(16);
                            Utils.alertExclusively(json.optString(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, SessionManager.mCurrentActivity.getString(R.string.GigyaDisconnectFailedGeneric)));
                            RbxReportingManager.fireSocialDisconnectFailure(RbxReportingManager.ACTION_F_FAILED, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        NotificationManager.getInstance().postNotification(16);
                        Utils.alert(R.string.FacebookDisconnectFailedNoPassword);
                        RbxAnalytics.fireClientSideError("settings", "EndpointReturnedError", "disconnectFacebook");
                        RbxReportingManager.fireSocialDisconnectFailure(RbxReportingManager.ACTION_F_UNKNOWNERROR, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
                        return;
                    }
                }
                NotificationManager.getInstance().postNotification(16);
                Utils.alertExclusively(R.string.GigyaDisconnectFailedGeneric);
                RbxAnalytics.fireClientSideError("settings", "EndpointReturnedError", "disconnectFacebookUnkown403");
                RbxReportingManager.fireSocialDisconnectFailure(RbxReportingManager.ACTION_F_UNEXPECTEDRESPONSECODE, responseCode, response.url(), response.responseBodyAsString(), SessionManager.getInstance().getUsername(), response.responseTime(), SocialManager.PROVIDER_FACEBOOK);
            }
        });
        disconnectReq.execute();
    }

    public void facebookGetUserInfoStart(final OnRbxGetUserInfo listener) {
        if (GSAPI.getInstance().getSession() == null || !GSAPI.getInstance().getSession().isValid()) {
            RbxHttpGetRequest getAuthDataReq = new RbxHttpGetRequest(NativeSettings.socialAuthDataUrl(), new OnRbxHttpRequestFinished() { // from class: com.native.client.SocialManager.9
                @Override // com.native.client.http.OnRbxHttpRequestFinished
                public void onFinished(HttpResponse response) {
                    try {
                        JSONObject json = new JSONObject(response.responseBodyAsString());
                        if (json.getString("status").equals(GraphResponse.SUCCESS_KEY)) {
                            long timestamp = json.getLong("timestamp");
                            String signature = json.getString("uidSignature");
                            if (timestamp != 0 && !signature.isEmpty()) {
                                SocialManager.this.facebookGetUserInfoSecondStage(timestamp, signature, listener);
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
            getAuthDataReq.execute();
        } else {
            facebookGetUserInfoFinalStage(null, listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookGetUserInfoSecondStage(long timestamp, String signature, final OnRbxGetUserInfo listener) {
        GSObject loginParams = new GSObject();
        loginParams.put("UIDTimestamp", timestamp);
        loginParams.put("siteUID", getGigyaUID());
        loginParams.put("UIDSig", signature);
        GSAPI.getInstance().sendRequest("socialize.notifyLogin", loginParams, new GSResponseListener() { // from class: com.native.client.SocialManager.10
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                if (gsResponse.getInt("errorCode", 1) == 0) {
                    String sessionToken = gsResponse.getString("sessionToken", "");
                    String sessionSecret = gsResponse.getString("sessionSecret", "");
                    if (!sessionSecret.isEmpty() && !sessionToken.isEmpty()) {
                        GSAPI.getInstance().setSession(new GSSession(sessionToken, sessionSecret));
                    }
                    GSObject params = new GSObject();
                    params.put(SocialManager.UID_KEY, gsResponse.getString(SocialManager.UID_KEY, ""));
                    params.put("enabledProviders", SocialManager.PROVIDER_FACEBOOK);
                    params.put("format", "json");
                    SocialManager.this.facebookGetUserInfoFinalStage(params, listener);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void facebookGetUserInfoFinalStage(GSObject params, final OnRbxGetUserInfo listener) {
        if (params == null) {
            params = new GSObject();
            params.put(UID_KEY, getGigyaUID());
            params.put("enabledProviders", PROVIDER_FACEBOOK);
            params.put("format", "json");
        }
        GSAPI.getInstance().sendRequest("socialize.getUserInfo", params, new GSResponseListener() { // from class: com.native.client.SocialManager.11
            @Override // com.gigya.socialize.GSResponseListener
            public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                OnRbxGetUserInfo onRbxGetUserInfo;
                try {
                    if (gsResponse.getInt("errorCode", 1) == 0) {
                        GSObject temp = new GSObject(gsResponse.getArray("identities", null).getString(0));
                        if (temp.getString(SocialManager.PROV_KEY, "").equals(SocialManager.PROVIDER_FACEBOOK)) {
                            SocialManager.isConnectedFacebook = true;
                        }
                        NotificationManager.getInstance().postNotification(12);
                        if (onRbxGetUserInfo != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (gsResponse.getInt("errorCode", 1) == 403005) {
                        GSAPI.getInstance().setSession(null);
                        SocialManager.this.facebookGetUserInfoStart(listener);
                    }
                } catch (Exception e) {
                    SocialManager.isConnectedFacebook = false;
                } finally {
                    Log.i("facebookGetUserInfo", "isConnectedFacebook=" + SocialManager.isConnectedFacebook);
                    if (listener != null) {
                        listener.onResponse();
                    }
                }
            }
        }, null);
    }

    public void facebookConnectOrDisconnectStart(final String ctx) {
        facebookGetUserInfoStart(new OnRbxGetUserInfo(isConnectedFacebook) { // from class: com.native.client.SocialManager.12
            @Override // com.native.client.OnRbxGetUserInfo
            public void onResponse() {
                if (this.wasFbConnected == SocialManager.isConnectedFacebook) {
                    if (SocialManager.isConnectedFacebook) {
                        if (NativeSettings.userHasPassword) {
                            RbxAnalytics.fireButtonClick(ctx, "disconnect");
                            SocialManager.getInstance().facebookDisconnectStart(false);
                            return;
                        } else {
                            Utils.alert("Your account needs a password before you can disconnect from Facebook!");
                            return;
                        }
                    }
                    RbxAnalytics.fireButtonClick(ctx, "connect");
                    SocialManager.getInstance().facebookConnectStart();
                    return;
                }
                if (SocialManager.isConnectedFacebook) {
                    Utils.alert(R.string.GigyaConnectDuplicateGeneric);
                    NotificationManager.getInstance().postNotification(10);
                } else {
                    Utils.alert(R.string.GigyaDisconnectedDuplicateGeneric);
                    NotificationManager.getInstance().postNotification(11);
                }
            }
        });
    }

    private String getGigyaUID() {
        return (mUid == null || mUid.isEmpty()) ? AndroidAppSettings.GigyaPrefix() + SessionManager.getInstance().getUserId() : mUid;
    }

    public void gigyaLogout() {
        if (AndroidAppSettings.EnableFacebookAuth()) {
            clearKeyValues();
            GSAPI.getInstance().setSession(null);
            GSObject params = new GSObject();
            params.put(UID_KEY, getGigyaUID());
            params.put("format", "json");
            GSAPI.getInstance().sendRequest("socialize.logout", params, new GSResponseListener() { // from class: com.native.client.SocialManager.13
                @Override // com.gigya.socialize.GSResponseListener
                public void onGSResponse(String s, GSResponse gsResponse, Object o) {
                    if (gsResponse.getInt("errorCode", 1) == 0) {
                        Log.i(SocialManager.TAG, gsResponse.getData().toString());
                    }
                }
            }, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeyValues() {
        mUidSignature = "";
        mSignatureTimestamp = "";
        mUid = "";
        mProvider = "";
        mLoginProvider = "";
        mLoginProviderUid = "";
        wasLoggedOut = true;
        writeKeyValues();
    }

    public boolean willStartLogin() {
        return AndroidAppSettings.EnableFacebookAuth() && GSAPI.getInstance().getSession() != null && GSAPI.getInstance().getSession().isValid();
    }

    public void stopLoginRequest() {
        if (this.loginReq != null && this.loginReq.getStatus() != AsyncTask.Status.FINISHED) {
            this.loginReq.cancel(true);
            Toast.makeText(SessionManager.mCurrentActivity, "Login took too long - please check your internet connection.", 1).show();
        }
    }
}
