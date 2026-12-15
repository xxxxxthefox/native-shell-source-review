.class public Lcom/native/client/managers/SessionManager;
.super Ljava/lang/Object;
.source "SessionManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/managers/SessionManager$Holder;
    }
.end annotation


# static fields
.field protected static final BUILDERS_CLUB_KEY:Ljava/lang/String; = "builders_club"

.field public static final LAST_AUTH_COOKIE_EXPIR_KEY:Ljava/lang/String; = "last_auth_cookie_expir_key"

.field protected static final PASSWORD_CHECKBOX_KEY:Ljava/lang/String; = "password_checkbox"

.field protected static final PASSWORD_KEY:Ljava/lang/String; = "password"

.field protected static final ROBUX_KEY:Ljava/lang/String; = "robux"

.field protected static final TAG:Ljava/lang/String; = "SessionManager"

.field protected static final THUMBNAIL_KEY:Ljava/lang/String; = "thumbnail"

.field protected static final TICKETS_KEY:Ljava/lang/String; = "tickets"

.field public static final USERID_KEY:Ljava/lang/String; = "userid"

.field public static final USERNAME_KEY:Ljava/lang/String; = "username"

.field protected static final USER_LOGGED_IN_TIME_KEY:Ljava/lang/String; = "user_logged_in_time"

.field public static mCurrentActivity:Lcom/native/client/NativeActivity;

.field private static wasRetried:Z


# instance fields
.field private loginReq:Lcom/native/client/http/RbxHttpPostRequest;

.field mIsAnyBuildersClubMember:Z

.field mLoggedIn:Z

.field private mPassword:Ljava/lang/String;

.field private mRememberPassword:Z

.field mRobuxBalance:I

.field mThumbnailUrl:Ljava/lang/String;

.field mTicketsBalance:I

.field private mUserId:I

.field private mUsername:Ljava/lang/String;

.field preLengthOfFirstAuthCookie:I

.field preNumAuthCookiesPresent:I

.field private sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;

.field private wasLoginAutomatic:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 47
    const/4 v0, 0x0

    sput-object v0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 859
    const/4 v0, 0x0

    sput-boolean v0, Lcom/native/client/managers/SessionManager;->wasRetried:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 72
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 49
    iput-object v2, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    .line 50
    iput-object v2, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    .line 51
    const/4 v0, -0x1

    iput v0, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    .line 52
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    .line 53
    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    .line 54
    iput-object v2, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    .line 55
    iput v1, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    .line 56
    iput v1, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    .line 57
    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mIsAnyBuildersClubMember:Z

    .line 58
    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    .line 185
    iput v1, p0, Lcom/native/client/managers/SessionManager;->preNumAuthCookiesPresent:I

    .line 186
    iput v1, p0, Lcom/native/client/managers/SessionManager;->preLengthOfFirstAuthCookie:I

    .line 202
    new-instance v0, Lcom/native/client/managers/SessionManager$4;

    invoke-direct {v0, p0}, Lcom/native/client/managers/SessionManager$4;-><init>(Lcom/native/client/managers/SessionManager;)V

    iput-object v0, p0, Lcom/native/client/managers/SessionManager;->sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;

    .line 551
    iput-object v2, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    .line 73
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->readLoginKeyValues()V

    .line 74
    return-void
.end method

.method static synthetic access$000(Lcom/native/client/managers/SessionManager;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    iget-boolean v0, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    return v0
.end method

.method static synthetic access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$1000(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->onAccountInfoReceived(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$1100(Lcom/native/client/managers/SessionManager;Ljava/lang/String;Z)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Z

    .prologue
    .line 34
    invoke-direct {p0, p1, p2}, Lcom/native/client/managers/SessionManager;->onLoginInvalidUsernamePassword(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$1200(Lcom/native/client/managers/SessionManager;Ljava/lang/String;ZLcom/native/client/http/HttpResponse;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Z
    .param p3, "x3"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 34
    invoke-direct {p0, p1, p2, p3}, Lcom/native/client/managers/SessionManager;->fireLoginFailure(Ljava/lang/String;ZLcom/native/client/http/HttpResponse;)V

    return-void
.end method

.method static synthetic access$1300(Lcom/native/client/managers/SessionManager;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->notifyLoginStopped()V

    return-void
.end method

.method static synthetic access$1400(Lcom/native/client/managers/SessionManager;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    iget-boolean v0, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    return v0
.end method

.method static synthetic access$1402(Lcom/native/client/managers/SessionManager;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Z

    .prologue
    .line 34
    iput-boolean p1, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    return p1
.end method

.method static synthetic access$1500(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->onLoginInvalidUsernamePassword(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$1600(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->onLoginFloodcheck(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$1700(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Lcom/native/client/NativeActivity;
    .param p2, "x2"    # Lorg/json/JSONObject;

    .prologue
    .line 34
    invoke-direct {p0, p1, p2}, Lcom/native/client/managers/SessionManager;->onLoginAccountNotApproved(Lcom/native/client/NativeActivity;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$1800(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->onLoginJsonException()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->startLogin(Lcom/native/client/NativeActivity;)V

    return-void
.end method

.method static synthetic access$400(Lcom/native/client/managers/SessionManager;Lorg/json/JSONObject;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;
    .param p1, "x1"    # Lorg/json/JSONObject;

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->onLogin(Lorg/json/JSONObject;)Z

    move-result v0

    return v0
.end method

.method static synthetic access$500(Lcom/native/client/managers/SessionManager;)Lcom/native/client/http/OnRbxHttpRequestFinished;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/managers/SessionManager;)J
    .locals 2
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->getSavedLoginTime()J

    move-result-wide v0

    return-wide v0
.end method

.method static synthetic access$700(Lcom/native/client/managers/SessionManager;)J
    .locals 2
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->getSavedAuthCookieExpiration()J

    move-result-wide v0

    return-wide v0
.end method

.method static synthetic access$800(Lcom/native/client/managers/SessionManager;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->unsetLoginTime()V

    return-void
.end method

.method static synthetic access$900(Lcom/native/client/managers/SessionManager;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->unsetAuthCookieExpiration()V

    return-void
.end method

.method private callLoginWithApi(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5
    .param p1, "encodedUsername"    # Ljava/lang/String;
    .param p2, "encodedPassword"    # Ljava/lang/String;

    .prologue
    .line 583
    const-string v0, "SessionManager"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "SM.callLoginWithApi() url:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {}, Lcom/native/client/NativeSettings;->loginApiUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 584
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->loginApiUrl()Ljava/lang/String;

    move-result-object v1

    const-string v2, "username=%s&password=%s"

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object p1, v3, v4

    const/4 v4, 0x1

    aput-object p2, v3, v4

    .line 585
    invoke-static {v2, v3}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    new-instance v4, Lcom/native/client/managers/SessionManager$10;

    invoke-direct {v4, p0}, Lcom/native/client/managers/SessionManager$10;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    iput-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    .line 672
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 673
    return-void
.end method

.method private callLoginWithMobileApi(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5
    .param p1, "mActivityRef"    # Lcom/native/client/NativeActivity;
    .param p2, "encodedUsername"    # Ljava/lang/String;
    .param p3, "encodedPassword"    # Ljava/lang/String;

    .prologue
    .line 683
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->loginUrl()Ljava/lang/String;

    move-result-object v1

    const-string v2, "username=%s&password=%s"

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object p2, v3, v4

    const/4 v4, 0x1

    aput-object p3, v3, v4

    .line 684
    invoke-static {v2, v3}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    new-instance v4, Lcom/native/client/managers/SessionManager$11;

    invoke-direct {v4, p0, p1}, Lcom/native/client/managers/SessionManager$11;-><init>(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    iput-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    .line 772
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 773
    return-void
.end method

.method private callLogoutWithApi()V
    .locals 4

    .prologue
    const/4 v3, 0x0

    .line 309
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->logoutApiUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/SessionManager$5;

    invoke-direct {v2, p0}, Lcom/native/client/managers/SessionManager$5;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v3, v3, v2}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 319
    .local v0, "logoutReq":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 320
    return-void
.end method

.method private callLogoutWithMobileApi()V
    .locals 5

    .prologue
    .line 323
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->logoutUrl()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    const/4 v3, 0x0

    new-instance v4, Lcom/native/client/managers/SessionManager$6;

    invoke-direct {v4, p0}, Lcom/native/client/managers/SessionManager$6;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 331
    .local v0, "logoutReq":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 332
    return-void
.end method

.method private fireLoginFailure(Ljava/lang/String;ZLcom/native/client/http/HttpResponse;)V
    .locals 10
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "isSocial"    # Z
    .param p3, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 882
    .line 884
    invoke-virtual {p3}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    iget-boolean v4, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    .line 887
    invoke-virtual {p3}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    .line 888
    invoke-virtual {p3}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    .line 890
    invoke-virtual {p3}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    move-object v1, p1

    move v3, p2

    .line 882
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 891
    return-void
.end method

.method public static getInstance()Lcom/native/client/managers/SessionManager;
    .locals 1

    .prologue
    .line 67
    sget-object v0, Lcom/native/client/managers/SessionManager$Holder;->INSTANCE:Lcom/native/client/managers/SessionManager;

    return-object v0
.end method

.method private getSavedAuthCookieExpiration()J
    .locals 4

    .prologue
    .line 537
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 538
    .local v0, "keyValues":Landroid/content/SharedPreferences;
    const-string v1, "last_auth_cookie_expir_key"

    const-wide/16 v2, -0x1

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    return-wide v2
.end method

.method private getSavedLoginTime()J
    .locals 4

    .prologue
    .line 532
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 533
    .local v0, "keyValues":Landroid/content/SharedPreferences;
    const-string v1, "user_logged_in_time"

    const-wide/16 v2, -0x1

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    return-wide v2
.end method

.method private notifyLoginStopped()V
    .locals 2

    .prologue
    .line 894
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 895
    return-void
.end method

.method private onAccountInfoReceived(Ljava/lang/String;)V
    .locals 8
    .param p1, "responseBody"    # Ljava/lang/String;

    .prologue
    const/4 v7, 0x1

    const/4 v6, 0x0

    .line 248
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    .line 250
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 253
    .local v3, "json":Lorg/json/JSONObject;
    const-string v4, "AgeBracket"

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    .line 254
    .local v0, "ageBracket":I
    if-ne v0, v7, :cond_1

    .line 255
    const/4 v4, 0x1

    sput-boolean v4, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    .line 259
    :goto_0
    const-string v4, "Email"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    .line 260
    .local v2, "emailJson":Lorg/json/JSONObject;
    if-eqz v2, :cond_0

    .line 261
    const-string v4, "Value"

    const/4 v5, 0x0

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/native/client/NativeSettings;->setUserEmail(Ljava/lang/String;)V

    .line 270
    .end local v0    # "ageBracket":I
    .end local v2    # "emailJson":Lorg/json/JSONObject;
    .end local v3    # "json":Lorg/json/JSONObject;
    :cond_0
    :goto_1
    return-void

    .line 257
    .restart local v0    # "ageBracket":I
    .restart local v3    # "json":Lorg/json/JSONObject;
    :cond_1
    const/4 v4, 0x0

    sput-boolean v4, Lcom/native/client/NativeSettings;->isUserUnder13:Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 263
    .end local v0    # "ageBracket":I
    .end local v3    # "json":Lorg/json/JSONObject;
    :catch_0
    move-exception v1

    .line 264
    .local v1, "e":Lorg/json/JSONException;
    invoke-virtual {v1}, Lorg/json/JSONException;->printStackTrace()V

    .line 265
    sput-boolean v6, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    goto :goto_1

    .line 268
    .end local v1    # "e":Lorg/json/JSONException;
    :cond_2
    sput-boolean v6, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    goto :goto_1
.end method

.method private onLogin(Lorg/json/JSONObject;)Z
    .locals 3
    .param p1, "json"    # Lorg/json/JSONObject;

    .prologue
    .line 377
    const/4 v0, 0x0

    .line 380
    .local v0, "result":Z
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 381
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/native/client/SocialManager;->facebookGetUserInfoStart(Lcom/native/client/OnRbxGetUserInfo;)V

    .line 383
    :cond_0
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 384
    invoke-virtual {p0, p1}, Lcom/native/client/managers/SessionManager;->onLoginAfterApiLogin(Lorg/json/JSONObject;)Z

    move-result v0

    .line 390
    :goto_0
    return v0

    .line 387
    :cond_1
    invoke-direct {p0, p1}, Lcom/native/client/managers/SessionManager;->onLoginAfterMobileApiLogin(Lorg/json/JSONObject;)Z

    move-result v0

    goto :goto_0
.end method

.method private onLoginAccountNotApproved(Lcom/native/client/NativeActivity;Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 6
    .param p1, "mActivityRef"    # Lcom/native/client/NativeActivity;
    .param p2, "mJson"    # Lorg/json/JSONObject;

    .prologue
    .line 827
    const-string v3, "AccountNotApproved"

    .line 829
    .local v3, "reportAction":Ljava/lang/String;
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v4

    const/4 v5, 0x5

    invoke-virtual {v4, v5}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 830
    if-eqz p1, :cond_0

    .line 831
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 833
    .local v0, "args":Landroid/os/Bundle;
    :try_start_0
    const-string v4, "PunishmentInfo"

    invoke-virtual {p2, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    .line 834
    .local v2, "punishmentInfo":Lorg/json/JSONObject;
    const-string v4, "PunishmentType"

    const-string v5, "PunishmentType"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 835
    const-string v4, "ModeratorNote"

    const-string v5, "MessageToUser"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 836
    const-string v4, "ReviewDate"

    const-string v5, "BeginDateString"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 837
    const-string v4, "EndDate"

    const-string v5, "EndDateString"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 838
    invoke-virtual {p1, v0}, Lcom/native/client/NativeActivity;->showBannedAccountMessage(Landroid/os/Bundle;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 846
    .end local v0    # "args":Landroid/os/Bundle;
    .end local v2    # "punishmentInfo":Lorg/json/JSONObject;
    :goto_0
    return-object v3

    .line 839
    .restart local v0    # "args":Landroid/os/Bundle;
    :catch_0
    move-exception v1

    .line 840
    .local v1, "e":Lorg/json/JSONException;
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->onLoginJsonException()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    .line 843
    .end local v0    # "args":Landroid/os/Bundle;
    .end local v1    # "e":Lorg/json/JSONException;
    :cond_0
    const v4, 0x7f0800cd

    invoke-static {v4}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    goto :goto_0
.end method

.method private onLoginAfterMobileApiLogin(Lorg/json/JSONObject;)Z
    .locals 13
    .param p1, "json"    # Lorg/json/JSONObject;

    .prologue
    .line 394
    const/4 v11, 0x0

    .line 396
    .local v11, "result":Z
    :try_start_0
    const-string v1, "UserInfo"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v12

    .line 397
    .local v12, "userInfo":Lorg/json/JSONObject;
    if-nez v12, :cond_0

    .line 398
    move-object v12, p1

    .line 401
    :cond_0
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->userAgeBracketUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/SessionManager$7;

    invoke-direct {v2, p0}, Lcom/native/client/managers/SessionManager$7;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 421
    .local v0, "ageRequest":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 423
    const-string v1, "UserName"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    .line 424
    const-string v1, "RobuxBalance"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    .line 425
    const-string v1, "TicketsBalance"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    .line 426
    const-string v1, "IsAnyBuildersClubMember"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mIsAnyBuildersClubMember:Z

    .line 427
    const-string v1, "ThumbnailUrl"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    .line 428
    const-string v1, "UserID"

    invoke-virtual {v12, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    .line 430
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    .line 432
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->writeLoginKeyValues()V

    .line 434
    const/4 v11, 0x1

    .line 436
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 437
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 447
    .end local v0    # "ageRequest":Lcom/native/client/http/RbxHttpGetRequest;
    .end local v12    # "userInfo":Lorg/json/JSONObject;
    :goto_0
    return v11

    .line 439
    :catch_0
    move-exception v10

    .line 440
    .local v10, "e":Lorg/json/JSONException;
    const-string v1, "Missing User Info"

    invoke-static {v1}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 441
    const-string v1, "MissingUserInfo"

    const/16 v2, 0xc8

    const/4 v3, 0x0

    iget-boolean v4, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    const-string v5, "loginUserInfo"

    .line 442
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    const-wide/16 v8, 0x0

    .line 441
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 443
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->notifyLoginStopped()V

    .line 444
    invoke-virtual {p0}, Lcom/native/client/managers/SessionManager;->doLogout()V

    goto :goto_0
.end method

.method private onLoginFloodcheck(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .param p1, "status"    # Ljava/lang/String;

    .prologue
    .line 807
    move-object v0, p1

    .line 809
    .local v0, "reportAction":Ljava/lang/String;
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x7

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 810
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 811
    const-string v1, "captcha"

    invoke-static {v1}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 812
    const/4 v1, -0x1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    :cond_0
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 823
    :goto_1
    return-object v0

    .line 812
    :sswitch_0
    const-string v2, "SuccessfulLoginFloodcheck"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :sswitch_1
    const-string v2, "FailedLoginFloodcheck"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :sswitch_2
    const-string v2, "FailedLoginPerUserFloodcheck"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x2

    goto :goto_0

    .line 814
    :pswitch_0
    const-string v0, "FailureSuccessFloodcheck"

    .line 815
    goto :goto_1

    .line 817
    :pswitch_1
    const-string v0, "FailureFailedFloodcheck"

    .line 818
    goto :goto_1

    .line 820
    :pswitch_2
    const-string v0, "FailurePerUserFloodcheck"

    goto :goto_1

    .line 812
    nop

    :sswitch_data_0
    .sparse-switch
        -0x61741b3a -> :sswitch_2
        0x276bbdf6 -> :sswitch_1
        0x3b0091f9 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method private onLoginInvalidUsernamePassword(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p1, "status"    # Ljava/lang/String;

    .prologue
    .line 776
    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lcom/native/client/managers/SessionManager;->onLoginInvalidUsernamePassword(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private onLoginInvalidUsernamePassword(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 4
    .param p1, "status"    # Ljava/lang/String;
    .param p2, "notify"    # Z

    .prologue
    .line 780
    const v1, 0x7f0800b7

    .line 781
    .local v1, "resId":I
    const-string v0, "FailureInvalidUsernamePassword"

    .line 782
    .local v0, "reportAction":Ljava/lang/String;
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginFailureExactReason()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 783
    const/4 v2, -0x1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    :cond_0
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 798
    :cond_1
    :goto_1
    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 799
    if-eqz p2, :cond_2

    .line 800
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v2

    const/4 v3, 0x5

    invoke-virtual {v2, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 803
    :cond_2
    return-object v0

    .line 783
    :sswitch_0
    const-string v3, "InvalidUsername"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :sswitch_1
    const-string v3, "InvalidPassword"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :sswitch_2
    const-string v3, "MissingRequiredField"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v2, 0x2

    goto :goto_0

    .line 785
    :pswitch_0
    const v1, 0x7f0800c3

    .line 786
    const-string v0, "FailureInvalidUsername"

    .line 787
    goto :goto_1

    .line 789
    :pswitch_1
    const v1, 0x7f0800c2

    .line 790
    const-string v0, "FailureInvalidPassword"

    .line 791
    goto :goto_1

    .line 793
    :pswitch_2
    const v1, 0x7f0800c4

    .line 794
    const-string v0, "FailureMissingField"

    goto :goto_1

    .line 783
    :sswitch_data_0
    .sparse-switch
        -0x3eb31e6e -> :sswitch_1
        -0xd2370b -> :sswitch_2
        0x68ecafcd -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method private onLoginJsonException()Ljava/lang/String;
    .locals 3
    .annotation build Landroid/support/annotation/NonNull;
    .end annotation

    .prologue
    .line 852
    const-string v1, "LoginAsyncTask"

    const-string v2, "IncompleteJSON"

    invoke-static {v1, v2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 853
    const-string v1, "Login incomplete JSON"

    invoke-static {v1}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 854
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 855
    const-string v0, "FailureIncompleteJSON"

    .line 856
    .local v0, "reportAction":Ljava/lang/String;
    return-object v0
.end method

.method private readLoginKeyValues()V
    .locals 5

    .prologue
    const/4 v4, 0x0

    const/4 v3, -0x1

    .line 337
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 339
    .local v0, "keyValues":Landroid/content/SharedPreferences;
    const-string v1, "username"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    .line 340
    const-string v1, "password"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    .line 341
    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    invoke-static {v1}, Lcom/native/client/ConfigEncryption;->decrypt(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    .line 342
    const-string v1, "password_checkbox"

    invoke-interface {v0, v1, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    .line 343
    const-string v1, "thumbnail"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    .line 344
    const-string v1, "robux"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    .line 345
    const-string v1, "tickets"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    .line 346
    const-string v1, "builders_club"

    invoke-interface {v0, v1, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mIsAnyBuildersClubMember:Z

    .line 347
    const-string v1, "userid"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    .line 348
    return-void
.end method

.method private setLoginTime()V
    .locals 4

    .prologue
    .line 522
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 523
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "user_logged_in_time"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 524
    return-void
.end method

.method private startLogin(Lcom/native/client/NativeActivity;)V
    .locals 12
    .param p1, "mActivityRef"    # Lcom/native/client/NativeActivity;

    .prologue
    const/4 v2, 0x0

    .line 553
    const-string v11, ""

    .line 554
    .local v11, "encodedUsername":Ljava/lang/String;
    const-string v10, ""

    .line 556
    .local v10, "encodedPassword":Ljava/lang/String;
    :try_start_0
    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    const-string v3, "UTF-8"

    invoke-static {v1, v3}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 557
    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    const-string v3, "UTF-8"

    invoke-static {v1, v3}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v10

    .line 563
    :goto_0
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 564
    :cond_0
    iput-boolean v2, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    .line 574
    :goto_1
    return-void

    .line 558
    :catch_0
    move-exception v0

    .line 559
    .local v0, "e":Ljava/io/UnsupportedEncodingException;
    const-string v1, "FailureUnsupportedEncoding"

    iget-boolean v4, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    const-string v5, ""

    const-string v6, ""

    iget-object v7, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    const-wide/16 v8, 0x0

    move v3, v2

    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 568
    .end local v0    # "e":Ljava/io/UnsupportedEncodingException;
    :cond_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 569
    invoke-direct {p0, v11, v10}, Lcom/native/client/managers/SessionManager;->callLoginWithApi(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 572
    :cond_2
    invoke-direct {p0, p1, v11, v10}, Lcom/native/client/managers/SessionManager;->callLoginWithMobileApi(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1
.end method

.method private unsetAuthCookieExpiration()V
    .locals 2

    .prologue
    .line 547
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 548
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "last_auth_cookie_expir_key"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 549
    return-void
.end method

.method private unsetLoginTime()V
    .locals 2

    .prologue
    .line 527
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 528
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "user_logged_in_time"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 529
    return-void
.end method

.method private writeLoginKeyValues()V
    .locals 4

    .prologue
    .line 354
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 356
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v2, "username"

    iget-object v3, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 357
    iget-boolean v2, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    if-eqz v2, :cond_0

    .line 358
    iget-object v2, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    invoke-static {v2}, Lcom/native/client/ConfigEncryption;->encrypt(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 359
    .local v1, "pw":Ljava/lang/String;
    const-string v2, "password"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 364
    .end local v1    # "pw":Ljava/lang/String;
    :goto_0
    const-string v2, "password_checkbox"

    iget-boolean v3, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 365
    const-string v2, "thumbnail"

    iget-object v3, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 366
    const-string v2, "robux"

    iget v3, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 367
    const-string v2, "tickets"

    iget v3, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 368
    const-string v2, "builders_club"

    iget-boolean v3, p0, Lcom/native/client/managers/SessionManager;->mIsAnyBuildersClubMember:Z

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 369
    const-string v2, "userid"

    iget v3, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 371
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 372
    return-void

    .line 361
    :cond_0
    const-string v2, "password"

    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_0
.end method


# virtual methods
.method public doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V
    .locals 4
    .param p1, "username"    # Ljava/lang/String;
    .param p2, "password"    # Ljava/lang/String;
    .param p3, "ref"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 136
    iput-object p1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    .line 137
    iput-object p2, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    .line 138
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    .line 139
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginWriteOnSuccessOnly()Z

    move-result v1

    if-nez v1, :cond_0

    .line 140
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->writeLoginKeyValues()V

    .line 143
    :cond_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 144
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 145
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/managers/SessionManager$2;

    invoke-direct {v1, p0, p3}, Lcom/native/client/managers/SessionManager$2;-><init>(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 152
    return-void
.end method

.method public doLogout()V
    .locals 1

    .prologue
    .line 275
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/native/client/managers/SessionManager;->doLogout(Z)V

    .line 276
    return-void
.end method

.method public doLogout(Z)V
    .locals 3
    .param p1, "callServer"    # Z

    .prologue
    const/4 v2, 0x0

    .line 279
    iput v2, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    .line 280
    iput v2, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    .line 281
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    .line 282
    iput-boolean v2, p0, Lcom/native/client/managers/SessionManager;->mIsAnyBuildersClubMember:Z

    .line 284
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    .line 285
    iput-boolean v2, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    .line 286
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->unsetLoginTime()V

    .line 287
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->unsetAuthCookieExpiration()V

    .line 289
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->writeLoginKeyValues()V

    .line 291
    const-string v0, "SessionManager"

    const-string v1, "logout"

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->gigyaLogout()V

    .line 295
    if-eqz p1, :cond_0

    .line 296
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 297
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->callLogoutWithApi()V

    .line 303
    :cond_0
    :goto_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 304
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 305
    iput-boolean v2, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    .line 306
    return-void

    .line 299
    :cond_1
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->callLogoutWithMobileApi()V

    goto :goto_0
.end method

.method public doSessionCheck(Lcom/native/client/http/OnRbxHttpRequestFinished;)V
    .locals 3
    .param p1, "handler"    # Lcom/native/client/http/OnRbxHttpRequestFinished;

    .prologue
    .line 188
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSessionLogin()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 190
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableAuthCookieAnalytics()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 191
    invoke-static {}, Lcom/native/client/Utils;->getNumberAndLengthOfAuthCookies()[I

    move-result-object v1

    .line 192
    .local v1, "result":[I
    const/4 v2, 0x0

    aget v2, v1, v2

    iput v2, p0, Lcom/native/client/managers/SessionManager;->preNumAuthCookiesPresent:I

    .line 193
    const/4 v2, 0x1

    aget v2, v1, v2

    iput v2, p0, Lcom/native/client/managers/SessionManager;->preLengthOfFirstAuthCookie:I

    .line 197
    .end local v1    # "result":[I
    :cond_0
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->accountInfoApiUrl()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, p1}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 198
    .local v0, "infoRequest":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 200
    .end local v0    # "infoRequest":Lcom/native/client/http/RbxHttpGetRequest;
    :cond_1
    return-void
.end method

.method public getIsLoggedIn()Z
    .locals 1

    .prologue
    .line 88
    iget-boolean v0, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    return v0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 1

    .prologue
    .line 81
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    return-object v0
.end method

.method public getRememberPassword()Z
    .locals 1

    .prologue
    .line 84
    iget-boolean v0, p0, Lcom/native/client/managers/SessionManager;->mRememberPassword:Z

    return v0
.end method

.method public getRobuxBalance()I
    .locals 1

    .prologue
    .line 86
    iget v0, p0, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    return v0
.end method

.method public getThumbnailURL()Ljava/lang/String;
    .locals 1

    .prologue
    .line 85
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mThumbnailUrl:Ljava/lang/String;

    return-object v0
.end method

.method public getTicketsBalance()I
    .locals 1

    .prologue
    .line 87
    iget v0, p0, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I

    return v0
.end method

.method public getUserId()I
    .locals 1

    .prologue
    .line 82
    iget v0, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    return v0
.end method

.method public getUsername()Ljava/lang/String;
    .locals 1

    .prologue
    .line 79
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    return-object v0
.end method

.method public onBadCookie(Lcom/native/client/NativeActivity;)Ljava/lang/String;
    .locals 3
    .param p1, "ref"    # Lcom/native/client/NativeActivity;

    .prologue
    const/4 v2, 0x1

    .line 861
    sget-boolean v0, Lcom/native/client/managers/SessionManager;->wasRetried:Z

    if-nez v0, :cond_0

    .line 862
    invoke-virtual {p0, p1}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;)V

    .line 863
    sput-boolean v2, Lcom/native/client/managers/SessionManager;->wasRetried:Z

    .line 868
    :goto_0
    const-string v0, "FailureBadCookie"

    return-object v0

    .line 865
    :cond_0
    sget-object v0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    const-string v1, "An unknown error has occured. Please enter your login credentials again."

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 866
    const/4 v0, 0x0

    sput-boolean v0, Lcom/native/client/managers/SessionManager;->wasRetried:Z

    goto :goto_0
.end method

.method public onLoginAfterApiLogin(Lorg/json/JSONObject;)Z
    .locals 13
    .param p1, "json"    # Lorg/json/JSONObject;

    .prologue
    const/4 v4, 0x1

    .line 451
    const/4 v11, 0x0

    .line 452
    .local v11, "result":Z
    const-string v1, "SessionManager"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SM.onLoginAfterApiLogin() json:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 454
    const/4 v12, 0x0

    .line 455
    .local v12, "userInfo":Lorg/json/JSONObject;
    if-eqz p1, :cond_0

    .line 456
    const-string v1, "UserInfo"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v12

    .line 457
    if-nez v12, :cond_0

    .line 458
    move-object v12, p1

    .line 462
    :cond_0
    new-instance v10, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->accountInfoApiUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/SessionManager$8;

    invoke-direct {v2, p0}, Lcom/native/client/managers/SessionManager$8;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v10, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 469
    .local v10, "infoRequest":Lcom/native/client/http/RbxHttpGetRequest;
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->balanceApiUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/SessionManager$9;

    invoke-direct {v2, p0}, Lcom/native/client/managers/SessionManager$9;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 489
    .local v0, "balanceRequest":Lcom/native/client/http/RbxHttpGetRequest;
    if-eqz v12, :cond_1

    .line 490
    const-string v1, "UserID"

    iget v2, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    invoke-virtual {v12, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    .line 491
    const-string v1, "userId"

    iget v2, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    invoke-virtual {v12, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    .line 493
    :cond_1
    const-string v1, "SessionManager"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SM.onLoginAfterApiLogin() mUsername:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " mUserId:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v3, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 495
    iget v1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_2

    .line 496
    iput-boolean v4, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    .line 497
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->setLoginTime()V

    .line 499
    invoke-virtual {v10}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 500
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 502
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->writeLoginKeyValues()V

    .line 504
    const/4 v11, 0x1

    .line 506
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v4}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 507
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 518
    :goto_0
    return v11

    .line 511
    :cond_2
    const-string v1, "Missing User ID"

    invoke-static {v1}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 512
    const-string v1, "MissingUserInfo"

    const/16 v2, 0xc8

    const/4 v3, 0x0

    iget-boolean v4, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    const-string v5, "loginUserId"

    .line 513
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    const-wide/16 v8, 0x0

    .line 512
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 514
    invoke-direct {p0}, Lcom/native/client/managers/SessionManager;->notifyLoginStopped()V

    .line 515
    invoke-virtual {p0}, Lcom/native/client/managers/SessionManager;->doLogout()V

    goto :goto_0
.end method

.method public requestUserInfoUpdate()V
    .locals 3

    .prologue
    .line 93
    iget-boolean v1, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    if-eqz v1, :cond_0

    .line 94
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->userInfoUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/managers/SessionManager$1;

    invoke-direct {v2, p0}, Lcom/native/client/managers/SessionManager$1;-><init>(Lcom/native/client/managers/SessionManager;)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 127
    .local v0, "userInfoReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 131
    .end local v0    # "userInfoReq":Lcom/native/client/http/RbxHttpGetRequest;
    :goto_0
    return-void

    .line 129
    :cond_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_0
.end method

.method public retryLogin(Lcom/native/client/NativeActivity;)V
    .locals 1
    .param p1, "ref"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 155
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;Z)V

    .line 156
    return-void
.end method

.method public retryLogin(Lcom/native/client/NativeActivity;Z)V
    .locals 4
    .param p1, "ref"    # Lcom/native/client/NativeActivity;
    .param p2, "fromCaptcha"    # Z

    .prologue
    .line 160
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSessionLogin()Z

    move-result v1

    if-eqz v1, :cond_0

    if-nez p2, :cond_0

    .line 162
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 164
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 165
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/managers/SessionManager$3;

    invoke-direct {v1, p0}, Lcom/native/client/managers/SessionManager$3;-><init>(Lcom/native/client/managers/SessionManager;)V

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 178
    .end local v0    # "mUIThreadHandler":Landroid/os/Handler;
    :goto_0
    return-void

    .line 172
    :cond_0
    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    .line 173
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/native/client/managers/SessionManager;->wasLoginAutomatic:Z

    .line 174
    iget-object v1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    iget-object v2, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    invoke-virtual {p0, v1, v2, p1}, Lcom/native/client/managers/SessionManager;->doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V

    goto :goto_0

    .line 177
    :cond_1
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/SocialManager;->facebookLoginHeadless()V

    goto :goto_0
.end method

.method public setAuthCookieExpiration(Ljava/lang/Long;)V
    .locals 4
    .param p1, "timestamp"    # Ljava/lang/Long;

    .prologue
    .line 542
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 543
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "last_auth_cookie_expir_key"

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 544
    return-void
.end method

.method public setIsLoggedIn()V
    .locals 1

    .prologue
    .line 89
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/managers/SessionManager;->mLoggedIn:Z

    return-void
.end method

.method public setUserId(I)V
    .locals 0
    .param p1, "userId"    # I

    .prologue
    .line 83
    iput p1, p0, Lcom/native/client/managers/SessionManager;->mUserId:I

    return-void
.end method

.method public setUsername(Ljava/lang/String;)V
    .locals 0
    .param p1, "username"    # Ljava/lang/String;

    .prologue
    .line 80
    iput-object p1, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    return-void
.end method

.method public stopLoginRequest()V
    .locals 3

    .prologue
    const/4 v2, 0x1

    .line 872
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->getStatus()Landroid/os/AsyncTask$Status;

    move-result-object v0

    sget-object v1, Landroid/os/AsyncTask$Status;->FINISHED:Landroid/os/AsyncTask$Status;

    if-eq v0, v1, :cond_0

    .line 873
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->loginReq:Lcom/native/client/http/RbxHttpPostRequest;

    invoke-virtual {v0, v2}, Lcom/native/client/http/RbxHttpPostRequest;->cancel(Z)Z

    .line 874
    sget-object v0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    const-string v1, "Login took too long - please check your internet connection."

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 876
    :cond_0
    return-void
.end method

.method public willStartLogin()Z
    .locals 1

    .prologue
    .line 181
    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mUsername:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/managers/SessionManager;->mPassword:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    .line 182
    :goto_0
    return v0

    :cond_0
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->willStartLogin()Z

    move-result v0

    goto :goto_0
.end method
