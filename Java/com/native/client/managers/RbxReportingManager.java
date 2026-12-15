package com.native.client.managers;

import android.util.Log;
import com.native.client.AndroidAppSettings;
import com.native.client.InfluxBuilderV2;
import com.native.client.NativeSettings;
import com.native.client.Utils;
import com.native.client.http.HttpResponse;
import com.native.client.http.OnRbxHttpRequestFinished;
import com.native.client.http.RbxHttpPostRequest;

/* JADX INFO: loaded from: classes.dex */
public class RbxReportingManager {
    public static final String ACTION_ALREADYAUTHED = "AlreadyAuthenticated";
    public static final String ACTION_F_ACCOUNTCREATEFLOOD = "FailureAccountCreateFloodcheck";
    public static final String ACTION_F_ALREADYTAKEN = "FailureAlreadyTaken";
    public static final String ACTION_F_BADCOOKIE = "FailureBadCookie";
    public static final String ACTION_F_CAPTCHA = "FailureCaptcha";
    public static final String ACTION_F_CONTAINSSPACE = "FailureContainsSpaces";
    public static final String ACTION_F_FAILED = "FailureFailed";
    public static final String ACTION_F_FAILEDFLOOD = "FailureFailedFloodcheck";
    public static final String ACTION_F_GIGYAKEYMISSING = "FailureGigyaKeyMissing";
    public static final String ACTION_F_GIGYASTART = "FailureGigyaLogin";
    public static final String ACTION_F_GIGYA_GENERIC = "FailureGigya";
    public static final String ACTION_F_INCOMPLETEJSON = "FailureIncompleteJSON";
    public static final String ACTION_F_INVALIDBIRTHDAY = "FailureInvalidBirthday";
    public static final String ACTION_F_INVALIDCHAR = "FailureInvalidCharacters";
    public static final String ACTION_F_INVALIDGENDER = "FailureInvalidGender";
    public static final String ACTION_F_INVALIDPASS = "FailureInvalidPassword";
    public static final String ACTION_F_INVALIDUSER = "FailureInvalidUsername";
    public static final String ACTION_F_INVALIDUSERPASS = "FailureInvalidUsernamePassword";
    public static final String ACTION_F_INVALIDUSERSESSION = "FailureInvalidUserSession";
    public static final String ACTION_F_JSON = "FailureJSON";
    public static final String ACTION_F_JSONPARSE = "FailureJSONParse";
    public static final String ACTION_F_MISSINGDATA = "FailureMissingData";
    public static final String ACTION_F_MISSINGFIELD = "FailureMissingField";
    public static final String ACTION_F_MISSINGUSERINFO = "MissingUserInfo";
    public static final String ACTION_F_NORESPONSE = "FailureNoResponse";
    public static final String ACTION_F_NOTAPPROVED = "AccountNotApproved";
    public static final String ACTION_F_POSTLOGINUNSPECIFIED = "FailurePostLoginUnspecified";
    public static final String ACTION_F_PRIVILEGED = "FailurePrivileged";
    public static final String ACTION_F_SUCCESSFLOOD = "FailureSuccessFloodcheck";
    public static final String ACTION_F_TWOSTEPVERIFICATION = "FailureTwoStepVerification";
    public static final String ACTION_F_UNEXPECTEDRESPONSECODE = "FailureUnexpectedResponseCode";
    public static final String ACTION_F_UNKNOWNERROR = "FailureUnknownError";
    public static final String ACTION_F_UNSUPPORTEDENCODING = "FailureUnsupportedEncoding";
    public static final String ACTION_F_USERFLOOD = "FailurePerUserFloodcheck";
    public static final String ACTION_SUCCESS = "Success";
    public static final String ACTION_TASKRUNNING = "TaskStillRunning";
    private static final String DIAG_APP_LOGIN_FAILURE = "Android-AppLogin-Failure";
    private static final String DIAG_APP_LOGIN_SUCCESS = "Android-AppLogin-Success";
    private static final String DIAG_APP_SIGNUP_FAILURE = "Android-AppSignup-Failure";
    private static final String DIAG_APP_SIGNUP_SUCCESS = "Android-AppSignup-Success";
    private static final String DIAG_SOCIAL_LOGIN_FAILURE = "Android-SocialLogin-Failure";
    private static final String DIAG_SOCIAL_LOGIN_SUCCESS = "Android-SocialLogin-Success";
    private static final String DIAG_SOCIAL_SIGNUP_FAILURE = "Android-SocialSignup-Failure";
    private static final String DIAG_SOCIAL_SIGNUP_SUCCESS = "Android-SocialSignup-Success";
    private static final String GA_LOGIN = "Login";
    private static final String GA_LOGIN_SOCIAL = "LoginSocial";
    private static final String GA_SIGNUP = "SignupAttempt";
    private static final String GA_SOCIAL_CONNECT = "SocialConnectAttempt";
    private static final String GA_SOCIAL_DISCONNECT = "SocialDisconnectAttempt";
    private static final String GA_SOCIAL_SIGNUP = "SocialSignupAttempt";
    private static final String INFLUX_K_COMPLETIONTIME = "completionTime";
    private static final String INFLUX_K_COOKIEEXPIRTIMESTAMP = "cookieExpirationTimestamp";
    private static final String INFLUX_K_ENDPOINT_ID = "endpointIdentifier";
    private static final String INFLUX_K_EXPECTEDEXPIRTIMESTAMP = "expectedCookieExpirationTimestamp";
    private static final String INFLUX_K_INITIALLOGINTIMESTAMP = "initialLoginTimestamp";
    private static final String INFLUX_K_LENGTHOFAUTH = "lengthOfFirstAuthCookie";
    private static final String INFLUX_K_LOGINTYPE = "loginType";
    private static final String INFLUX_K_NUMCOOKIES = "numAuthCookiesPresent";
    private static final String INFLUX_K_PLATFORM = "platform";
    private static final String INFLUX_K_PROVIDER = "provider";
    private static final String INFLUX_K_REQUESTNAME = "requestName";
    private static final String INFLUX_K_REQUESTTIMESTAMP = "requestTimestamp";
    private static final String INFLUX_K_REQUESTURL = "requestUrl";
    private static final String INFLUX_K_RESPONSEBODY = "responseBody";
    private static final String INFLUX_K_RESPONSECODE = "httpResponseCode";
    private static final String INFLUX_K_RESPONSETIME = "responseTimeMs";
    private static final String INFLUX_K_SIGNUPTYPE = "signupType";
    private static final String INFLUX_K_STATUS = "Status";
    private static final String INFLUX_K_USERNAME = "username";
    private static final String INFLUX_S_APP_STARTUP_TIME = "AppStartupTimeAndroid";
    private static final String INFLUX_S_AUTH_COOKIE_FAILURE = "AndroidAuthCookieFailureData";
    private static final String INFLUX_S_AUTH_COOKIE_FLUSH = "AndroidAuthCookieFlushData";
    private static final String INFLUX_S_AUTO_LOGIN_FAILURE = "AutoLoginFailures";
    private static final String INFLUX_S_LOGIN_FAILURE = "LoginFailure";
    private static final String INFLUX_S_SIGNUP_FAILURE = "SignupFailureAndroid";
    private static final String INFLUX_S_SOCIAL_CONNECT_FAILURE = "SocialConnectFailureAndroid";
    private static final String INFLUX_S_SOCIAL_DISCONNECT_FAILURE = "SocialDisconnectFailureAndroid";
    public static final String INFLUX_V_ENDPOINT_DEVICEINIT_POST = "post_deviceInitialize";
    public static final String INFLUX_V_ENDPOINT_DEVICEINIT_PRE = "pre_deviceInitialize";
    public static final String INFLUX_V_ENDPOINT_GETUSERINFO_POST = "post_getUserInfo";
    public static final String INFLUX_V_ENDPOINT_GETUSERINFO_PRE = "pre_getUserInfo";
    public static final String INFLUX_V_REQNAME_DEVICEINIT = "deviceInitialize";
    public static final String INFLUX_V_REQNAME_FETCHAPPSETTINGS = "fetchAppSettings";
    public static final String INFLUX_V_REQNAME_FETCHEVENTS = "fetchEventsInfo";
    public static final String INFLUX_V_REQNAME_FETCHUSERINFO = "fetchUserInfo";
    public static final String INFLUX_V_REQNAME_STARTUPFINISHED = "startupFinished";

    public static void fireLoginSuccess(int responseCode, boolean isSocial) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            if (!isSocial) {
                Utils.sendAnalytics(GA_LOGIN, ACTION_SUCCESS, Integer.toString(responseCode));
                reportCounter(DIAG_APP_LOGIN_SUCCESS, 1);
            } else {
                Utils.sendAnalytics(GA_LOGIN_SOCIAL, ACTION_SUCCESS);
                reportCounter(DIAG_SOCIAL_LOGIN_SUCCESS, 1);
            }
        }
    }

    public static void fireLoginFailure(String action, int responseCode, boolean isSocial, boolean wasAutomatic, String requestUrl, String responseBody, String username, long responseTime) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            if (action == null) {
                action = "UnknownFailure";
            }
            if (!isSocial) {
                Utils.sendAnalytics(GA_LOGIN, action, Integer.toString(responseCode));
                reportCounter(DIAG_APP_LOGIN_FAILURE, 1);
                reportInfluxLogin(action, responseCode, isSocial, wasAutomatic, requestUrl, responseBody, username, responseTime);
            } else {
                Utils.sendAnalytics(GA_LOGIN_SOCIAL, action, Integer.toString(responseCode));
                reportCounter(DIAG_SOCIAL_LOGIN_FAILURE, 1);
                reportInfluxLogin(action, responseCode, isSocial, wasAutomatic, requestUrl, responseBody, username, responseTime);
            }
        }
    }

    public static void fireSocialSignupSuccess(int responseCode) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_SIGNUP, ACTION_SUCCESS, Integer.toString(responseCode));
            reportCounter(DIAG_SOCIAL_SIGNUP_SUCCESS, 1);
        }
    }

    public static void fireSocialSignupFailure(String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_SIGNUP, action, Integer.toString(responseCode));
            reportCounter(DIAG_SOCIAL_SIGNUP_FAILURE, 1);
            reportInfluxSignupCommon(INFLUX_S_SIGNUP_FAILURE, action, responseCode, requestUrl, responseBody, username, responseTime, "social");
        }
    }

    public static void fireSocialConnectSuccess(int responseCode) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_CONNECT, ACTION_SUCCESS, Integer.toString(responseCode));
        }
    }

    public static void fireSocialConnectFailure(String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime, String provider) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_CONNECT, action, Integer.toString(responseCode));
            reportInfluxSocialCommon(INFLUX_S_SOCIAL_CONNECT_FAILURE, action, responseCode, requestUrl, responseBody, username, responseTime, provider);
        }
    }

    public static void fireSocialDisconnectSuccess(int responseCode) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_DISCONNECT, ACTION_SUCCESS, Integer.toString(responseCode));
        }
    }

    public static void fireSocialDisconnectFailure(String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime, String provider) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SOCIAL_DISCONNECT, action, Integer.toString(responseCode));
            reportInfluxSocialCommon(INFLUX_S_SOCIAL_DISCONNECT_FAILURE, action, responseCode, requestUrl, responseBody, username, responseTime, provider);
        }
    }

    public static void fireSignupSuccess(int responseCode) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SIGNUP, ACTION_SUCCESS, Integer.toString(responseCode));
            reportCounter(DIAG_APP_SIGNUP_SUCCESS, 1);
        }
    }

    public static void fireSignupFailure(String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime) {
        if (AndroidAppSettings.EnableRbxReportingManager()) {
            Utils.sendAnalytics(GA_SIGNUP, action, Integer.toString(responseCode));
            reportCounter(DIAG_APP_SIGNUP_FAILURE, 1);
            reportInfluxSignupCommon(INFLUX_S_SIGNUP_FAILURE, action, responseCode, requestUrl, responseBody, username, responseTime, "regular");
        }
    }

    public static void fireAppStartupEvent(String requestName, long completionTime) {
        new InfluxBuilderV2(INFLUX_S_APP_STARTUP_TIME).addField(INFLUX_K_REQUESTNAME, requestName).addField(INFLUX_K_COMPLETIONTIME, completionTime).fireReport();
    }

    public static void fireAutoLoginFailure(long initialLoginTimestamp, long cookieExpirationTimestamp, long expectedCookieExpirationTimestamp) {
        new InfluxBuilderV2(INFLUX_S_AUTO_LOGIN_FAILURE).addField(INFLUX_K_INITIALLOGINTIMESTAMP, initialLoginTimestamp).addField(INFLUX_K_COOKIEEXPIRTIMESTAMP, cookieExpirationTimestamp).addField(INFLUX_K_EXPECTEDEXPIRTIMESTAMP, expectedCookieExpirationTimestamp).fireReport();
    }

    public static void fireAuthCookieAnalytics(int preNumAuthCookiesPresent, int preLengthOfFirstAuthCookie, String preEndpointIdentifier) {
        new InfluxBuilderV2(INFLUX_S_AUTH_COOKIE_FAILURE).addField(INFLUX_K_NUMCOOKIES, preNumAuthCookiesPresent).addField(INFLUX_K_LENGTHOFAUTH, preLengthOfFirstAuthCookie).addField(INFLUX_K_ENDPOINT_ID, preEndpointIdentifier).fireReport();
    }

    public static void fireAuthCookieFlush(long requestTimestamp, String requestUrl) {
        Log.i("SAMINFLUX", "INSIDE AUTHCOOKIEFLUSH");
        new InfluxBuilderV2(INFLUX_S_AUTH_COOKIE_FLUSH).addField(INFLUX_K_REQUESTURL, requestUrl).setTimestamp(requestTimestamp).setTimestampPrecision(InfluxBuilderV2.TIMESTAMP_PRECISION.MILLISECONDS).fireReport();
    }

    private static void reportInfluxLogin(String reason, int responseCode, boolean isSocial, boolean wasAutomatic, String requestUrl, String responseBody, String username, long responseTime) {
        String loginType;
        if (isSocial && wasAutomatic) {
            loginType = "socialAuto";
        } else if (isSocial && !wasAutomatic) {
            loginType = "social";
        } else if (!isSocial && wasAutomatic) {
            loginType = "auto";
        } else {
            loginType = "manual";
        }
        new InfluxBuilderV2(INFLUX_S_LOGIN_FAILURE).addField(INFLUX_K_STATUS, reason).addField(INFLUX_K_LOGINTYPE, loginType).addField(INFLUX_K_REQUESTURL, requestUrl).addField(INFLUX_K_RESPONSECODE, responseCode).addField(INFLUX_K_RESPONSEBODY, responseBody).addField("username", username).addField(INFLUX_K_RESPONSETIME, responseTime).fireReport();
    }

    private static void reportCounter(String counterName, int amount) {
        RbxHttpPostRequest report = new RbxHttpPostRequest(NativeSettings.ephemeralCounterUrl() + NativeSettings.ephemeralCounterParams(counterName, amount), null, null, new OnRbxHttpRequestFinished() { // from class: com.native.client.managers.RbxReportingManager.1
            @Override // com.native.client.http.OnRbxHttpRequestFinished
            public void onFinished(HttpResponse response) {
            }
        });
        report.execute();
    }

    private static void reportInfluxSocialCommon(String series, String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime, String provider) {
        new InfluxBuilderV2(series).addField(INFLUX_K_STATUS, action).addField(INFLUX_K_REQUESTURL, requestUrl).addField(INFLUX_K_RESPONSEBODY, responseBody).addField("username", username).addField(INFLUX_K_RESPONSETIME, responseTime).addField(INFLUX_K_RESPONSECODE, responseCode).addField(INFLUX_K_PROVIDER, provider).fireReport();
    }

    private static void reportInfluxSignupCommon(String series, String action, int responseCode, String requestUrl, String responseBody, String username, long responseTime, String signupType) {
        new InfluxBuilderV2(series).addField(INFLUX_K_STATUS, action).addField(INFLUX_K_REQUESTURL, requestUrl).addField(INFLUX_K_RESPONSEBODY, responseBody).addField("username", username).addField(INFLUX_K_RESPONSETIME, responseTime).addField(INFLUX_K_RESPONSECODE, responseCode).addField(INFLUX_K_SIGNUPTYPE, signupType).fireReport();
    }
}
