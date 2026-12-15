.class public Lcom/native/client/AndroidAppSettings;
.super Ljava/lang/Object;
.source "AndroidAppSettings.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AndroidAppSettings"

.field private static adColonyAppId:Ljava/lang/String;

.field private static adColonyZoneId:Ljava/lang/String;

.field private static disableCookieDomainTrimming:Z

.field private static enableAuthCookieAnalytics:Z

.field private static enableCookieConsistencyChecks:Z

.field private static enableFacebookAuth:Z

.field private static enableGameStartFix:Z

.field private static enableGoogleAnalyticsChange:Z

.field private static enableInferredCrashReporting:Z

.field private static enableInfluxV2:Z

.field private static enableInputListenerActivePointerNullFix:Z

.field private static enableLoginFailureExactReason:Z

.field private static enableLoginLogoutSignupWithApi:Z

.field private static enableLoginWriteOnSuccessOnly:Z

.field private static enableNeonBlocker:Z

.field private static enableRbxAnalytics:Z

.field private static enableRbxReportingManager:Z

.field private static enableRotationGestureFix:Z

.field private static enableSessionLogin:Z

.field private static enableSetWebViewBlankOnLogout:Z

.field private static enableShellLogoutOnWebViewLogout:Z

.field private static enableSponsoredZoom:Z

.field private static enableUtilsAlertFix:Z

.field private static enableValuePages:Z

.field private static enableWelcomeAnimation:Z

.field private static enableXBOXSignupRules:Z

.field private static gigyaPrefix:Ljava/lang/String;

.field private static googleAdTagUrl:Ljava/lang/String;

.field private static influxDatabase:Ljava/lang/String;

.field private static influxPassword:Ljava/lang/String;

.field private static influxThrottleRate:I

.field private static influxUrl:Ljava/lang/String;

.field private static influxUser:Ljava/lang/String;

.field private static mAppSettingsJson:Lorg/json/JSONObject;

.field private static settingsLoaded:Z

.field private static useNewWebGamesPage:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const/4 v3, 0x0

    const/4 v2, 0x0

    const/4 v1, 0x1

    .line 13
    sput-object v3, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    .line 14
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->settingsLoaded:Z

    .line 91
    sput-object v3, Lcom/native/client/AndroidAppSettings;->googleAdTagUrl:Ljava/lang/String;

    .line 92
    sput-object v3, Lcom/native/client/AndroidAppSettings;->adColonyZoneId:Ljava/lang/String;

    .line 93
    sput-object v3, Lcom/native/client/AndroidAppSettings;->adColonyAppId:Ljava/lang/String;

    .line 94
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->disableCookieDomainTrimming:Z

    .line 95
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRotationGestureFix:Z

    .line 96
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->useNewWebGamesPage:Z

    .line 97
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableValuePages:Z

    .line 98
    const-string v0, "PROD_"

    sput-object v0, Lcom/native/client/AndroidAppSettings;->gigyaPrefix:Ljava/lang/String;

    .line 99
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSponsoredZoom:Z

    .line 100
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableUtilsAlertFix:Z

    .line 101
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRbxAnalytics:Z

    .line 102
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableFacebookAuth:Z

    .line 103
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableGameStartFix:Z

    .line 104
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableGoogleAnalyticsChange:Z

    .line 105
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableCookieConsistencyChecks:Z

    .line 106
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRbxReportingManager:Z

    .line 107
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableInfluxV2:Z

    .line 108
    sput-object v3, Lcom/native/client/AndroidAppSettings;->influxUrl:Ljava/lang/String;

    .line 109
    sput-object v3, Lcom/native/client/AndroidAppSettings;->influxDatabase:Ljava/lang/String;

    .line 110
    sput-object v3, Lcom/native/client/AndroidAppSettings;->influxUser:Ljava/lang/String;

    .line 111
    sput-object v3, Lcom/native/client/AndroidAppSettings;->influxPassword:Ljava/lang/String;

    .line 112
    const/16 v0, 0xa

    sput v0, Lcom/native/client/AndroidAppSettings;->influxThrottleRate:I

    .line 113
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableNeonBlocker:Z

    .line 114
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableLoginFailureExactReason:Z

    .line 115
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableLoginWriteOnSuccessOnly:Z

    .line 116
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableXBOXSignupRules:Z

    .line 117
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableInputListenerActivePointerNullFix:Z

    .line 118
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableWelcomeAnimation:Z

    .line 119
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableShellLogoutOnWebViewLogout:Z

    .line 120
    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSetWebViewBlankOnLogout:Z

    .line 121
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableLoginLogoutSignupWithApi:Z

    .line 122
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableSessionLogin:Z

    .line 123
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableInferredCrashReporting:Z

    .line 124
    sput-boolean v2, Lcom/native/client/AndroidAppSettings;->enableAuthCookieAnalytics:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static AdColonyAppId()Ljava/lang/String;
    .locals 1

    .prologue
    .line 135
    sget-object v0, Lcom/native/client/AndroidAppSettings;->adColonyAppId:Ljava/lang/String;

    return-object v0
.end method

.method public static AdColonyZoneId()Ljava/lang/String;
    .locals 1

    .prologue
    .line 131
    sget-object v0, Lcom/native/client/AndroidAppSettings;->adColonyZoneId:Ljava/lang/String;

    return-object v0
.end method

.method public static DisableCookieDomainTrimming()Z
    .locals 1

    .prologue
    .line 147
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->disableCookieDomainTrimming:Z

    return v0
.end method

.method public static EnableAuthCookieAnalytics()Z
    .locals 1

    .prologue
    .line 240
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableAuthCookieAnalytics:Z

    return v0
.end method

.method public static EnableCookieConsistencyChecks()Z
    .locals 1

    .prologue
    .line 187
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableCookieConsistencyChecks:Z

    return v0
.end method

.method public static EnableFacebookAuth()Z
    .locals 1

    .prologue
    .line 175
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableFacebookAuth:Z

    return v0
.end method

.method public static EnableGameStartFix()Z
    .locals 1

    .prologue
    .line 179
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableGameStartFix:Z

    return v0
.end method

.method public static EnableGoogleAnalyticsChange()Z
    .locals 1

    .prologue
    .line 183
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableGoogleAnalyticsChange:Z

    return v0
.end method

.method public static EnableInferredCrashReporting()Z
    .locals 1

    .prologue
    .line 238
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableInferredCrashReporting:Z

    return v0
.end method

.method public static EnableInfluxV2()Z
    .locals 1

    .prologue
    .line 143
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableInfluxV2:Z

    return v0
.end method

.method public static EnableInputListenerActivePointerNullFix()Z
    .locals 1

    .prologue
    .line 226
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableInputListenerActivePointerNullFix:Z

    return v0
.end method

.method public static EnableLoginFailureExactReason()Z
    .locals 1

    .prologue
    .line 217
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableLoginFailureExactReason:Z

    return v0
.end method

.method public static EnableLoginLogoutSignupWithApi()Z
    .locals 1

    .prologue
    .line 234
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableLoginLogoutSignupWithApi:Z

    return v0
.end method

.method public static EnableLoginWriteOnSuccessOnly()Z
    .locals 1

    .prologue
    .line 221
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableLoginWriteOnSuccessOnly:Z

    return v0
.end method

.method public static EnableNeonBlocker()Z
    .locals 1

    .prologue
    .line 213
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableNeonBlocker:Z

    return v0
.end method

.method public static EnableRbxAnalytics()Z
    .locals 1

    .prologue
    .line 171
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableRbxAnalytics:Z

    return v0
.end method

.method public static EnableRbxReportingManager()Z
    .locals 1

    .prologue
    .line 190
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableRbxReportingManager:Z

    return v0
.end method

.method public static EnableRotationGestureFix()Z
    .locals 1

    .prologue
    .line 151
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableRotationGestureFix:Z

    return v0
.end method

.method public static EnableSessionLogin()Z
    .locals 1

    .prologue
    .line 236
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableSessionLogin:Z

    return v0
.end method

.method public static EnableSetWebViewBlankOnLogout()Z
    .locals 1

    .prologue
    .line 232
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableSetWebViewBlankOnLogout:Z

    return v0
.end method

.method public static EnableShellLogoutOnWebViewLogout()Z
    .locals 1

    .prologue
    .line 230
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableShellLogoutOnWebViewLogout:Z

    return v0
.end method

.method public static EnableSponsoredZoom()Z
    .locals 1

    .prologue
    .line 163
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableSponsoredZoom:Z

    return v0
.end method

.method public static EnableUtilsAlertFix()Z
    .locals 1

    .prologue
    .line 167
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableUtilsAlertFix:Z

    return v0
.end method

.method public static EnableValuePages()Z
    .locals 1

    .prologue
    .line 159
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableValuePages:Z

    return v0
.end method

.method public static EnableWelcomeAnimation()Z
    .locals 1

    .prologue
    .line 228
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableWelcomeAnimation:Z

    return v0
.end method

.method public static EnableXBOXSignupRules()Z
    .locals 1

    .prologue
    .line 224
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->enableXBOXSignupRules:Z

    return v0
.end method

.method public static GigyaPrefix()Ljava/lang/String;
    .locals 1

    .prologue
    .line 139
    sget-object v0, Lcom/native/client/AndroidAppSettings;->gigyaPrefix:Ljava/lang/String;

    return-object v0
.end method

.method public static GoogleAdTagUrl()Ljava/lang/String;
    .locals 1

    .prologue
    .line 127
    sget-object v0, Lcom/native/client/AndroidAppSettings;->googleAdTagUrl:Ljava/lang/String;

    return-object v0
.end method

.method public static InfluxDatabase()Ljava/lang/String;
    .locals 1

    .prologue
    .line 197
    sget-object v0, Lcom/native/client/AndroidAppSettings;->influxDatabase:Ljava/lang/String;

    return-object v0
.end method

.method public static InfluxPassword()Ljava/lang/String;
    .locals 1

    .prologue
    .line 205
    sget-object v0, Lcom/native/client/AndroidAppSettings;->influxPassword:Ljava/lang/String;

    return-object v0
.end method

.method public static InfluxThrottleRate()I
    .locals 1

    .prologue
    .line 209
    sget v0, Lcom/native/client/AndroidAppSettings;->influxThrottleRate:I

    return v0
.end method

.method public static InfluxUrl()Ljava/lang/String;
    .locals 1

    .prologue
    .line 193
    sget-object v0, Lcom/native/client/AndroidAppSettings;->influxUrl:Ljava/lang/String;

    return-object v0
.end method

.method public static InfluxUser()Ljava/lang/String;
    .locals 1

    .prologue
    .line 201
    sget-object v0, Lcom/native/client/AndroidAppSettings;->influxUser:Ljava/lang/String;

    return-object v0
.end method

.method public static UseNewWebGamesPage()Z
    .locals 1

    .prologue
    .line 155
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->useNewWebGamesPage:Z

    return v0
.end method

.method static synthetic access$000(Lorg/json/JSONObject;)V
    .locals 0
    .param p0, "x0"    # Lorg/json/JSONObject;

    .prologue
    .line 11
    invoke-static {p0}, Lcom/native/client/AndroidAppSettings;->setAppSettingsJson(Lorg/json/JSONObject;)V

    return-void
.end method

.method static synthetic access$102(Z)Z
    .locals 0
    .param p0, "x0"    # Z

    .prologue
    .line 11
    sput-boolean p0, Lcom/native/client/AndroidAppSettings;->settingsLoaded:Z

    return p0
.end method

.method public static fetchFromServer(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)Lcom/native/client/http/RbxHttpGetRequest;
    .locals 3
    .param p0, "callback"    # Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    .prologue
    .line 22
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->appSettingsUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/AndroidAppSettings$1;

    invoke-direct {v2, p0}, Lcom/native/client/AndroidAppSettings$1;-><init>(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 44
    .local v0, "settingsReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 46
    return-object v0
.end method

.method private static setAppSettingsJson(Lorg/json/JSONObject;)V
    .locals 4
    .param p0, "j"    # Lorg/json/JSONObject;

    .prologue
    .line 51
    :try_start_0
    sput-object p0, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    .line 52
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "GoogleVideoAdUrl"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->GoogleAdTagUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->googleAdTagUrl:Ljava/lang/String;

    .line 53
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "AdColonyZoneId"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyZoneId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->adColonyZoneId:Ljava/lang/String;

    .line 54
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "AdColonyAppId"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyAppId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->adColonyAppId:Ljava/lang/String;

    .line 55
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableRbxAnalytics"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxAnalytics()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRbxAnalytics:Z

    .line 56
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "UseNewWebGamesPage"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->UseNewWebGamesPage()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->useNewWebGamesPage:Z

    .line 57
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableSponsoredZoom"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSponsoredZoom()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSponsoredZoom:Z

    .line 58
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "DisableCookieDomainTrimming"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->DisableCookieDomainTrimming()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->disableCookieDomainTrimming:Z

    .line 59
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableRotationGestureFix"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRotationGestureFix()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRotationGestureFix:Z

    .line 60
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "GigyaPrefix"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->GigyaPrefix()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->gigyaPrefix:Ljava/lang/String;

    .line 61
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableSponsoredZoom"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSponsoredZoom()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSponsoredZoom:Z

    .line 62
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableUtilsAlertFix"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableUtilsAlertFix()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableUtilsAlertFix:Z

    .line 63
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableFacebookAuth"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableFacebookAuth:Z

    .line 64
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableGameStartFix"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableGameStartFix()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableGameStartFix:Z

    .line 65
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableGoogleAnalyticsChange"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableGoogleAnalyticsChange()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableGoogleAnalyticsChange:Z

    .line 66
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableCookieConsistencyChecks"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableCookieConsistencyChecks()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableCookieConsistencyChecks:Z

    .line 67
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableRbxReportingManager"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableRbxReportingManager()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableRbxReportingManager:Z

    .line 68
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableInfluxV2"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableInfluxV2()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableInfluxV2:Z

    .line 69
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "InfluxUrl"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->influxUrl:Ljava/lang/String;

    .line 70
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "InfluxDatabase"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->influxDatabase:Ljava/lang/String;

    .line 71
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "InfluxUser"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->influxUser:Ljava/lang/String;

    .line 72
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "InfluxPassword"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/native/client/AndroidAppSettings;->influxPassword:Ljava/lang/String;

    .line 73
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "InfluxThrottleRate"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxThrottleRate()I

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    sput v1, Lcom/native/client/AndroidAppSettings;->influxThrottleRate:I

    .line 74
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableNeonBlocker"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableNeonBlocker()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableNeonBlocker:Z

    .line 75
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableLoginFailureExactReason"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginFailureExactReason()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableLoginFailureExactReason:Z

    .line 76
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableLoginWriteOnSuccessOnly"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginWriteOnSuccessOnly()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableLoginWriteOnSuccessOnly:Z

    .line 77
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableXBOXSignupRules"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableXBOXSignupRules:Z

    .line 78
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableInputListenerActivePointerNullFix"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableInputListenerActivePointerNullFix()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableInputListenerActivePointerNullFix:Z

    .line 79
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableWelcomeAnimation"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableWelcomeAnimation()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableWelcomeAnimation:Z

    .line 80
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableShellLogoutOnWebViewLogout"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableShellLogoutOnWebViewLogout()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableShellLogoutOnWebViewLogout:Z

    .line 81
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableSetWebViewBlankOnLogout"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSetWebViewBlankOnLogout()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSetWebViewBlankOnLogout:Z

    .line 82
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableLoginLogoutSignupWithApi"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableLoginLogoutSignupWithApi:Z

    .line 83
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableSessionLogin"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSessionLogin()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableSessionLogin:Z

    .line 84
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "AndroidInferredCrashReporting"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableInferredCrashReporting()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableInferredCrashReporting:Z

    .line 85
    sget-object v1, Lcom/native/client/AndroidAppSettings;->mAppSettingsJson:Lorg/json/JSONObject;

    const-string v2, "EnableAuthCookieAnalytics"

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableAuthCookieAnalytics()Z

    move-result v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Lcom/native/client/AndroidAppSettings;->enableAuthCookieAnalytics:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    :goto_0
    return-void

    .line 86
    :catch_0
    move-exception v0

    .line 87
    .local v0, "e":Ljava/lang/Exception;
    const-string v1, "AndroidAppSettings"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Error retrieving values from AndroidAppSettings: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method public static wereSettingsLoaded()Z
    .locals 1

    .prologue
    .line 15
    sget-boolean v0, Lcom/native/client/AndroidAppSettings;->settingsLoaded:Z

    return v0
.end method
