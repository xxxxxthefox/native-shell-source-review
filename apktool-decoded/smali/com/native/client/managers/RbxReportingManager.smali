.class public Lcom/native/client/managers/RbxReportingManager;
.super Ljava/lang/Object;
.source "RbxReportingManager.java"


# static fields
.field public static final ACTION_ALREADYAUTHED:Ljava/lang/String; = "AlreadyAuthenticated"

.field public static final ACTION_F_ACCOUNTCREATEFLOOD:Ljava/lang/String; = "FailureAccountCreateFloodcheck"

.field public static final ACTION_F_ALREADYTAKEN:Ljava/lang/String; = "FailureAlreadyTaken"

.field public static final ACTION_F_BADCOOKIE:Ljava/lang/String; = "FailureBadCookie"

.field public static final ACTION_F_CAPTCHA:Ljava/lang/String; = "FailureCaptcha"

.field public static final ACTION_F_CONTAINSSPACE:Ljava/lang/String; = "FailureContainsSpaces"

.field public static final ACTION_F_FAILED:Ljava/lang/String; = "FailureFailed"

.field public static final ACTION_F_FAILEDFLOOD:Ljava/lang/String; = "FailureFailedFloodcheck"

.field public static final ACTION_F_GIGYAKEYMISSING:Ljava/lang/String; = "FailureGigyaKeyMissing"

.field public static final ACTION_F_GIGYASTART:Ljava/lang/String; = "FailureGigyaLogin"

.field public static final ACTION_F_GIGYA_GENERIC:Ljava/lang/String; = "FailureGigya"

.field public static final ACTION_F_INCOMPLETEJSON:Ljava/lang/String; = "FailureIncompleteJSON"

.field public static final ACTION_F_INVALIDBIRTHDAY:Ljava/lang/String; = "FailureInvalidBirthday"

.field public static final ACTION_F_INVALIDCHAR:Ljava/lang/String; = "FailureInvalidCharacters"

.field public static final ACTION_F_INVALIDGENDER:Ljava/lang/String; = "FailureInvalidGender"

.field public static final ACTION_F_INVALIDPASS:Ljava/lang/String; = "FailureInvalidPassword"

.field public static final ACTION_F_INVALIDUSER:Ljava/lang/String; = "FailureInvalidUsername"

.field public static final ACTION_F_INVALIDUSERPASS:Ljava/lang/String; = "FailureInvalidUsernamePassword"

.field public static final ACTION_F_INVALIDUSERSESSION:Ljava/lang/String; = "FailureInvalidUserSession"

.field public static final ACTION_F_JSON:Ljava/lang/String; = "FailureJSON"

.field public static final ACTION_F_JSONPARSE:Ljava/lang/String; = "FailureJSONParse"

.field public static final ACTION_F_MISSINGDATA:Ljava/lang/String; = "FailureMissingData"

.field public static final ACTION_F_MISSINGFIELD:Ljava/lang/String; = "FailureMissingField"

.field public static final ACTION_F_MISSINGUSERINFO:Ljava/lang/String; = "MissingUserInfo"

.field public static final ACTION_F_NORESPONSE:Ljava/lang/String; = "FailureNoResponse"

.field public static final ACTION_F_NOTAPPROVED:Ljava/lang/String; = "AccountNotApproved"

.field public static final ACTION_F_POSTLOGINUNSPECIFIED:Ljava/lang/String; = "FailurePostLoginUnspecified"

.field public static final ACTION_F_PRIVILEGED:Ljava/lang/String; = "FailurePrivileged"

.field public static final ACTION_F_SUCCESSFLOOD:Ljava/lang/String; = "FailureSuccessFloodcheck"

.field public static final ACTION_F_TWOSTEPVERIFICATION:Ljava/lang/String; = "FailureTwoStepVerification"

.field public static final ACTION_F_UNEXPECTEDRESPONSECODE:Ljava/lang/String; = "FailureUnexpectedResponseCode"

.field public static final ACTION_F_UNKNOWNERROR:Ljava/lang/String; = "FailureUnknownError"

.field public static final ACTION_F_UNSUPPORTEDENCODING:Ljava/lang/String; = "FailureUnsupportedEncoding"

.field public static final ACTION_F_USERFLOOD:Ljava/lang/String; = "FailurePerUserFloodcheck"

.field public static final ACTION_SUCCESS:Ljava/lang/String; = "Success"

.field public static final ACTION_TASKRUNNING:Ljava/lang/String; = "TaskStillRunning"

.field private static final DIAG_APP_LOGIN_FAILURE:Ljava/lang/String; = "Android-AppLogin-Failure"

.field private static final DIAG_APP_LOGIN_SUCCESS:Ljava/lang/String; = "Android-AppLogin-Success"

.field private static final DIAG_APP_SIGNUP_FAILURE:Ljava/lang/String; = "Android-AppSignup-Failure"

.field private static final DIAG_APP_SIGNUP_SUCCESS:Ljava/lang/String; = "Android-AppSignup-Success"

.field private static final DIAG_SOCIAL_LOGIN_FAILURE:Ljava/lang/String; = "Android-SocialLogin-Failure"

.field private static final DIAG_SOCIAL_LOGIN_SUCCESS:Ljava/lang/String; = "Android-SocialLogin-Success"

.field private static final DIAG_SOCIAL_SIGNUP_FAILURE:Ljava/lang/String; = "Android-SocialSignup-Failure"

.field private static final DIAG_SOCIAL_SIGNUP_SUCCESS:Ljava/lang/String; = "Android-SocialSignup-Success"

.field private static final GA_LOGIN:Ljava/lang/String; = "Login"

.field private static final GA_LOGIN_SOCIAL:Ljava/lang/String; = "LoginSocial"

.field private static final GA_SIGNUP:Ljava/lang/String; = "SignupAttempt"

.field private static final GA_SOCIAL_CONNECT:Ljava/lang/String; = "SocialConnectAttempt"

.field private static final GA_SOCIAL_DISCONNECT:Ljava/lang/String; = "SocialDisconnectAttempt"

.field private static final GA_SOCIAL_SIGNUP:Ljava/lang/String; = "SocialSignupAttempt"

.field private static final INFLUX_K_COMPLETIONTIME:Ljava/lang/String; = "completionTime"

.field private static final INFLUX_K_COOKIEEXPIRTIMESTAMP:Ljava/lang/String; = "cookieExpirationTimestamp"

.field private static final INFLUX_K_ENDPOINT_ID:Ljava/lang/String; = "endpointIdentifier"

.field private static final INFLUX_K_EXPECTEDEXPIRTIMESTAMP:Ljava/lang/String; = "expectedCookieExpirationTimestamp"

.field private static final INFLUX_K_INITIALLOGINTIMESTAMP:Ljava/lang/String; = "initialLoginTimestamp"

.field private static final INFLUX_K_LENGTHOFAUTH:Ljava/lang/String; = "lengthOfFirstAuthCookie"

.field private static final INFLUX_K_LOGINTYPE:Ljava/lang/String; = "loginType"

.field private static final INFLUX_K_NUMCOOKIES:Ljava/lang/String; = "numAuthCookiesPresent"

.field private static final INFLUX_K_PLATFORM:Ljava/lang/String; = "platform"

.field private static final INFLUX_K_PROVIDER:Ljava/lang/String; = "provider"

.field private static final INFLUX_K_REQUESTNAME:Ljava/lang/String; = "requestName"

.field private static final INFLUX_K_REQUESTTIMESTAMP:Ljava/lang/String; = "requestTimestamp"

.field private static final INFLUX_K_REQUESTURL:Ljava/lang/String; = "requestUrl"

.field private static final INFLUX_K_RESPONSEBODY:Ljava/lang/String; = "responseBody"

.field private static final INFLUX_K_RESPONSECODE:Ljava/lang/String; = "httpResponseCode"

.field private static final INFLUX_K_RESPONSETIME:Ljava/lang/String; = "responseTimeMs"

.field private static final INFLUX_K_SIGNUPTYPE:Ljava/lang/String; = "signupType"

.field private static final INFLUX_K_STATUS:Ljava/lang/String; = "Status"

.field private static final INFLUX_K_USERNAME:Ljava/lang/String; = "username"

.field private static final INFLUX_S_APP_STARTUP_TIME:Ljava/lang/String; = "AppStartupTimeAndroid"

.field private static final INFLUX_S_AUTH_COOKIE_FAILURE:Ljava/lang/String; = "AndroidAuthCookieFailureData"

.field private static final INFLUX_S_AUTH_COOKIE_FLUSH:Ljava/lang/String; = "AndroidAuthCookieFlushData"

.field private static final INFLUX_S_AUTO_LOGIN_FAILURE:Ljava/lang/String; = "AutoLoginFailures"

.field private static final INFLUX_S_LOGIN_FAILURE:Ljava/lang/String; = "LoginFailure"

.field private static final INFLUX_S_SIGNUP_FAILURE:Ljava/lang/String; = "SignupFailureAndroid"

.field private static final INFLUX_S_SOCIAL_CONNECT_FAILURE:Ljava/lang/String; = "SocialConnectFailureAndroid"

.field private static final INFLUX_S_SOCIAL_DISCONNECT_FAILURE:Ljava/lang/String; = "SocialDisconnectFailureAndroid"

.field public static final INFLUX_V_ENDPOINT_DEVICEINIT_POST:Ljava/lang/String; = "post_deviceInitialize"

.field public static final INFLUX_V_ENDPOINT_DEVICEINIT_PRE:Ljava/lang/String; = "pre_deviceInitialize"

.field public static final INFLUX_V_ENDPOINT_GETUSERINFO_POST:Ljava/lang/String; = "post_getUserInfo"

.field public static final INFLUX_V_ENDPOINT_GETUSERINFO_PRE:Ljava/lang/String; = "pre_getUserInfo"

.field public static final INFLUX_V_REQNAME_DEVICEINIT:Ljava/lang/String; = "deviceInitialize"

.field public static final INFLUX_V_REQNAME_FETCHAPPSETTINGS:Ljava/lang/String; = "fetchAppSettings"

.field public static final INFLUX_V_REQNAME_FETCHEVENTS:Ljava/lang/String; = "fetchEventsInfo"

.field public static final INFLUX_V_REQNAME_FETCHUSERINFO:Ljava/lang/String; = "fetchUserInfo"

.field public static final INFLUX_V_REQNAME_STARTUPFINISHED:Ljava/lang/String; = "startupFinished"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static fireAppStartupEvent(Ljava/lang/String;J)V
    .locals 3
    .param p0, "requestName"    # Ljava/lang/String;
    .param p1, "completionTime"    # J

    .prologue
    .line 230
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    const-string v1, "AppStartupTimeAndroid"

    invoke-direct {v0, v1}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "requestName"

    .line 231
    invoke-virtual {v0, v1, p0}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "completionTime"

    .line 232
    invoke-virtual {v0, v1, p1, p2}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 233
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 234
    return-void
.end method

.method public static fireAuthCookieAnalytics(IILjava/lang/String;)V
    .locals 2
    .param p0, "preNumAuthCookiesPresent"    # I
    .param p1, "preLengthOfFirstAuthCookie"    # I
    .param p2, "preEndpointIdentifier"    # Ljava/lang/String;

    .prologue
    .line 245
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    const-string v1, "AndroidAuthCookieFailureData"

    invoke-direct {v0, v1}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "numAuthCookiesPresent"

    .line 246
    invoke-virtual {v0, v1, p0}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "lengthOfFirstAuthCookie"

    .line 247
    invoke-virtual {v0, v1, p1}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "endpointIdentifier"

    .line 248
    invoke-virtual {v0, v1, p2}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 249
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 250
    return-void
.end method

.method public static fireAuthCookieFlush(JLjava/lang/String;)V
    .locals 2
    .param p0, "requestTimestamp"    # J
    .param p2, "requestUrl"    # Ljava/lang/String;

    .prologue
    .line 253
    const-string v0, "SAMINFLUX"

    const-string v1, "INSIDE AUTHCOOKIEFLUSH"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 254
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    const-string v1, "AndroidAuthCookieFlushData"

    invoke-direct {v0, v1}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "requestUrl"

    .line 255
    invoke-virtual {v0, v1, p2}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 256
    invoke-virtual {v0, p0, p1}, Lcom/native/client/InfluxBuilderV2;->setTimestamp(J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    .line 257
    invoke-virtual {v0, v1}, Lcom/native/client/InfluxBuilderV2;->setTimestampPrecision(Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 258
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 259
    return-void
.end method

.method public static fireAutoLoginFailure(JJJ)V
    .locals 2
    .param p0, "initialLoginTimestamp"    # J
    .param p2, "cookieExpirationTimestamp"    # J
    .param p4, "expectedCookieExpirationTimestamp"    # J

    .prologue
    .line 237
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    const-string v1, "AutoLoginFailures"

    invoke-direct {v0, v1}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "initialLoginTimestamp"

    .line 238
    invoke-virtual {v0, v1, p0, p1}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "cookieExpirationTimestamp"

    .line 239
    invoke-virtual {v0, v1, p2, p3}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "expectedCookieExpirationTimestamp"

    .line 240
    invoke-virtual {v0, v1, p4, p5}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 241
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 242
    return-void
.end method

.method public static fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 3
    .param p0, "action"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "isSocial"    # Z
    .param p3, "wasAutomatic"    # Z
    .param p4, "requestUrl"    # Ljava/lang/String;
    .param p5, "responseBody"    # Ljava/lang/String;
    .param p6, "username"    # Ljava/lang/String;
    .param p7, "responseTime"    # J

    .prologue
    const/4 v2, 0x1

    .line 143
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 155
    :goto_0
    return-void

    .line 145
    :cond_0
    if-nez p0, :cond_1

    const-string p0, "UnknownFailure"

    .line 146
    :cond_1
    if-nez p2, :cond_2

    .line 147
    const-string v0, "Login"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    const-string v0, "Android-AppLogin-Failure"

    invoke-static {v0, v2}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    .line 149
    invoke-static/range {p0 .. p8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxLogin(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 151
    :cond_2
    const-string v0, "LoginSocial"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    const-string v0, "Android-SocialLogin-Failure"

    invoke-static {v0, v2}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    .line 153
    invoke-static/range {p0 .. p8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxLogin(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0
.end method

.method public static fireLoginSuccess(IZ)V
    .locals 4
    .param p0, "responseCode"    # I
    .param p1, "isSocial"    # Z

    .prologue
    const/4 v3, 0x1

    .line 131
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 140
    :goto_0
    return-void

    .line 133
    :cond_0
    if-nez p1, :cond_1

    .line 134
    const-string v0, "Login"

    const-string v1, "Success"

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    const-string v0, "Android-AppLogin-Success"

    invoke-static {v0, v3}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    goto :goto_0

    .line 137
    :cond_1
    const-string v0, "LoginSocial"

    const-string v1, "Success"

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    const-string v0, "Android-SocialLogin-Success"

    invoke-static {v0, v3}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    goto :goto_0
.end method

.method public static fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 9
    .param p0, "action"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "requestUrl"    # Ljava/lang/String;
    .param p3, "responseBody"    # Ljava/lang/String;
    .param p4, "username"    # Ljava/lang/String;
    .param p5, "responseTime"    # J

    .prologue
    .line 219
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 227
    :goto_0
    return-void

    .line 222
    :cond_0
    const-string v0, "SignupAttempt"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 224
    const-string v0, "Android-AppSignup-Failure"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    .line 226
    const-string v0, "SignupFailureAndroid"

    const-string v8, "regular"

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    invoke-static/range {v0 .. v8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxSignupCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSignupSuccess(I)V
    .locals 3
    .param p0, "responseCode"    # I

    .prologue
    .line 210
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 216
    :goto_0
    return-void

    .line 213
    :cond_0
    const-string v0, "SignupAttempt"

    const-string v1, "Success"

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 215
    const-string v0, "Android-AppSignup-Success"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    goto :goto_0
.end method

.method public static fireSocialConnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 9
    .param p0, "action"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "requestUrl"    # Ljava/lang/String;
    .param p3, "responseBody"    # Ljava/lang/String;
    .param p4, "username"    # Ljava/lang/String;
    .param p5, "responseTime"    # J
    .param p7, "provider"    # Ljava/lang/String;

    .prologue
    .line 185
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 191
    :goto_0
    return-void

    .line 188
    :cond_0
    const-string v0, "SocialConnectAttempt"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    const-string v0, "SocialConnectFailureAndroid"

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    move-object/from16 v8, p7

    invoke-static/range {v0 .. v8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxSocialCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSocialConnectSuccess(I)V
    .locals 3
    .param p0, "responseCode"    # I

    .prologue
    .line 178
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 182
    :goto_0
    return-void

    .line 181
    :cond_0
    const-string v0, "SocialConnectAttempt"

    const-string v1, "Success"

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSocialDisconnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 9
    .param p0, "action"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "requestUrl"    # Ljava/lang/String;
    .param p3, "responseBody"    # Ljava/lang/String;
    .param p4, "username"    # Ljava/lang/String;
    .param p5, "responseTime"    # J
    .param p7, "provider"    # Ljava/lang/String;

    .prologue
    .line 201
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 207
    :goto_0
    return-void

    .line 204
    :cond_0
    const-string v0, "SocialDisconnectAttempt"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    const-string v0, "SocialDisconnectFailureAndroid"

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    move-object/from16 v8, p7

    invoke-static/range {v0 .. v8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxSocialCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSocialDisconnectSuccess(I)V
    .locals 3
    .param p0, "responseCode"    # I

    .prologue
    .line 194
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 198
    :goto_0
    return-void

    .line 197
    :cond_0
    const-string v0, "SocialDisconnectAttempt"

    const-string v1, "Success"

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 9
    .param p0, "action"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "requestUrl"    # Ljava/lang/String;
    .param p3, "responseBody"    # Ljava/lang/String;
    .param p4, "username"    # Ljava/lang/String;
    .param p5, "responseTime"    # J

    .prologue
    .line 167
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 175
    :goto_0
    return-void

    .line 170
    :cond_0
    const-string v0, "SocialSignupAttempt"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    const-string v0, "Android-SocialSignup-Failure"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    .line 174
    const-string v0, "SignupFailureAndroid"

    const-string v8, "social"

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    invoke-static/range {v0 .. v8}, Lcom/native/client/managers/RbxReportingManager;->reportInfluxSignupCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_0
.end method

.method public static fireSocialSignupSuccess(I)V
    .locals 3
    .param p0, "responseCode"    # I

    .prologue
    .line 158
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v0

    if-nez v0, :cond_0

    .line 164
    :goto_0
    return-void

    .line 161
    :cond_0
    const-string v0, "SocialSignupAttempt"

    const-string v1, "Success"

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    const-string v0, "Android-SocialSignup-Success"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V

    goto :goto_0
.end method

.method private static reportCounter(Ljava/lang/String;I)V
    .locals 4
    .param p0, "counterName"    # Ljava/lang/String;
    .param p1, "amount"    # I

    .prologue
    const/4 v3, 0x0

    .line 288
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/native/client/NativeSettings;->ephemeralCounterUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {p0, p1}, Lcom/native/client/NativeSettings;->ephemeralCounterParams(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/RbxReportingManager$1;

    invoke-direct {v2}, Lcom/native/client/managers/RbxReportingManager$1;-><init>()V

    invoke-direct {v0, v1, v3, v3, v2}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 295
    .local v0, "report":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 296
    return-void
.end method

.method private static reportInfluxLogin(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 3
    .param p0, "reason"    # Ljava/lang/String;
    .param p1, "responseCode"    # I
    .param p2, "isSocial"    # Z
    .param p3, "wasAutomatic"    # Z
    .param p4, "requestUrl"    # Ljava/lang/String;
    .param p5, "responseBody"    # Ljava/lang/String;
    .param p6, "username"    # Ljava/lang/String;
    .param p7, "responseTime"    # J

    .prologue
    .line 265
    const-string v0, ""

    .line 266
    .local v0, "loginType":Ljava/lang/String;
    if-eqz p2, :cond_0

    if-eqz p3, :cond_0

    .line 267
    const-string v0, "socialAuto"

    .line 275
    :goto_0
    new-instance v1, Lcom/native/client/InfluxBuilderV2;

    const-string v2, "LoginFailure"

    invoke-direct {v1, v2}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v2, "Status"

    .line 276
    invoke-virtual {v1, v2, p0}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "loginType"

    .line 277
    invoke-virtual {v1, v2, v0}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "requestUrl"

    .line 278
    invoke-virtual {v1, v2, p4}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "httpResponseCode"

    .line 279
    invoke-virtual {v1, v2, p1}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "responseBody"

    .line 280
    invoke-virtual {v1, v2, p5}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "username"

    .line 281
    invoke-virtual {v1, v2, p6}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    const-string v2, "responseTimeMs"

    .line 282
    invoke-virtual {v1, v2, p7, p8}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v1

    .line 283
    invoke-virtual {v1}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 284
    return-void

    .line 268
    :cond_0
    if-eqz p2, :cond_1

    if-nez p3, :cond_1

    .line 269
    const-string v0, "social"

    goto :goto_0

    .line 270
    :cond_1
    if-nez p2, :cond_2

    if-eqz p3, :cond_2

    .line 271
    const-string v0, "auto"

    goto :goto_0

    .line 273
    :cond_2
    const-string v0, "manual"

    goto :goto_0
.end method

.method private static reportInfluxSignupCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 2
    .param p0, "series"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "responseCode"    # I
    .param p3, "requestUrl"    # Ljava/lang/String;
    .param p4, "responseBody"    # Ljava/lang/String;
    .param p5, "username"    # Ljava/lang/String;
    .param p6, "responseTime"    # J
    .param p8, "signupType"    # Ljava/lang/String;

    .prologue
    .line 311
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    invoke-direct {v0, p0}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "Status"

    .line 312
    invoke-virtual {v0, v1, p1}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "requestUrl"

    .line 313
    invoke-virtual {v0, v1, p3}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "responseBody"

    .line 314
    invoke-virtual {v0, v1, p4}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "username"

    .line 315
    invoke-virtual {v0, v1, p5}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "responseTimeMs"

    .line 316
    invoke-virtual {v0, v1, p6, p7}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "httpResponseCode"

    .line 317
    invoke-virtual {v0, v1, p2}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "signupType"

    .line 318
    invoke-virtual {v0, v1, p8}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 319
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 320
    return-void
.end method

.method private static reportInfluxSocialCommon(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 2
    .param p0, "series"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "responseCode"    # I
    .param p3, "requestUrl"    # Ljava/lang/String;
    .param p4, "responseBody"    # Ljava/lang/String;
    .param p5, "username"    # Ljava/lang/String;
    .param p6, "responseTime"    # J
    .param p8, "provider"    # Ljava/lang/String;

    .prologue
    .line 299
    new-instance v0, Lcom/native/client/InfluxBuilderV2;

    invoke-direct {v0, p0}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v1, "Status"

    .line 300
    invoke-virtual {v0, v1, p1}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "requestUrl"

    .line 301
    invoke-virtual {v0, v1, p3}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "responseBody"

    .line 302
    invoke-virtual {v0, v1, p4}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "username"

    .line 303
    invoke-virtual {v0, v1, p5}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "responseTimeMs"

    .line 304
    invoke-virtual {v0, v1, p6, p7}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;J)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "httpResponseCode"

    .line 305
    invoke-virtual {v0, v1, p2}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;I)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    const-string v1, "provider"

    .line 306
    invoke-virtual {v0, v1, p8}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v0

    .line 307
    invoke-virtual {v0}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 308
    return-void
.end method
