.class public Lcom/native/client/ActivitySplash;
.super Lcom/native/client/NativeActivity;
.source "ActivitySplash.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;


# instance fields
.field private final ANIMATION_DURATION:I

.field private deviceInitResponseTime:J

.field private enableTransitionAnimation:Z

.field private eventsRequestResponseTime:J

.field final mActivityRef:Landroid/app/Activity;

.field private mBackground:Landroid/view/View;

.field private mLoginInProgress:Z

.field private mProgressSpinner:Landroid/widget/ProgressBar;

.field private mProgressText:Lcom/native/client/components/RbxTextView;

.field private mUIThreadHandler:Landroid/os/Handler;

.field postLengthOfFirstAuthCookie:I

.field postNumAuthCookiesPresent:I

.field preLengthOfFirstAuthCookie:I

.field preNumAuthCookiesPresent:I

.field private retryLoginStartTime:J

.field private settingsReq:Lcom/native/client/http/RbxHttpGetRequest;

.field private startTime:J

.field private final timeoutToLanding:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 6

    .prologue
    const-wide/16 v4, 0x0

    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 42
    invoke-direct {p0}, Lcom/native/client/NativeActivity;-><init>()V

    .line 43
    iput-object v2, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    .line 44
    iput-object p0, p0, Lcom/native/client/ActivitySplash;->mActivityRef:Landroid/app/Activity;

    .line 45
    iput-object v2, p0, Lcom/native/client/ActivitySplash;->mProgressSpinner:Landroid/widget/ProgressBar;

    .line 46
    iput-object v2, p0, Lcom/native/client/ActivitySplash;->mBackground:Landroid/view/View;

    .line 47
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/ActivitySplash;->enableTransitionAnimation:Z

    .line 48
    iput-object v2, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    .line 49
    iput-object v2, p0, Lcom/native/client/ActivitySplash;->settingsReq:Lcom/native/client/http/RbxHttpGetRequest;

    .line 51
    iput-wide v4, p0, Lcom/native/client/ActivitySplash;->startTime:J

    .line 52
    iput-wide v4, p0, Lcom/native/client/ActivitySplash;->retryLoginStartTime:J

    .line 53
    iput-wide v4, p0, Lcom/native/client/ActivitySplash;->deviceInitResponseTime:J

    .line 54
    iput-wide v4, p0, Lcom/native/client/ActivitySplash;->eventsRequestResponseTime:J

    .line 56
    iput v1, p0, Lcom/native/client/ActivitySplash;->preNumAuthCookiesPresent:I

    .line 57
    iput v1, p0, Lcom/native/client/ActivitySplash;->preLengthOfFirstAuthCookie:I

    .line 58
    iput v1, p0, Lcom/native/client/ActivitySplash;->postNumAuthCookiesPresent:I

    .line 59
    iput v1, p0, Lcom/native/client/ActivitySplash;->postLengthOfFirstAuthCookie:I

    .line 320
    const/16 v0, 0xc8

    iput v0, p0, Lcom/native/client/ActivitySplash;->ANIMATION_DURATION:I

    .line 321
    iput-boolean v1, p0, Lcom/native/client/ActivitySplash;->mLoginInProgress:Z

    .line 465
    new-instance v0, Lcom/native/client/ActivitySplash$11;

    invoke-direct {v0, p0}, Lcom/native/client/ActivitySplash$11;-><init>(Lcom/native/client/ActivitySplash;)V

    iput-object v0, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(Lcom/native/client/ActivitySplash;J)J
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;
    .param p1, "x1"    # J

    .prologue
    .line 42
    iput-wide p1, p0, Lcom/native/client/ActivitySplash;->deviceInitResponseTime:J

    return-wide p1
.end method

.method static synthetic access$100(Lcom/native/client/ActivitySplash;J)V
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;
    .param p1, "x1"    # J

    .prologue
    .line 42
    invoke-direct {p0, p1, p2}, Lcom/native/client/ActivitySplash;->launchSecondStep(J)V

    return-void
.end method

.method static synthetic access$1000(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->launchStartActivity()V

    return-void
.end method

.method static synthetic access$1100(Lcom/native/client/ActivitySplash;)Lcom/native/client/components/RbxTextView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    return-object v0
.end method

.method static synthetic access$1200(Lcom/native/client/ActivitySplash;)Landroid/widget/ProgressBar;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->mProgressSpinner:Landroid/widget/ProgressBar;

    return-object v0
.end method

.method static synthetic access$1300(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->launchMainActivity()V

    return-void
.end method

.method static synthetic access$1400(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->animateBackgroundOut()V

    return-void
.end method

.method static synthetic access$1500(Lcom/native/client/ActivitySplash;)Landroid/view/View;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->mBackground:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$1600(Lcom/native/client/ActivitySplash;)Lcom/native/client/http/RbxHttpGetRequest;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->settingsReq:Lcom/native/client/http/RbxHttpGetRequest;

    return-object v0
.end method

.method static synthetic access$202(Lcom/native/client/ActivitySplash;J)J
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;
    .param p1, "x1"    # J

    .prologue
    .line 42
    iput-wide p1, p0, Lcom/native/client/ActivitySplash;->eventsRequestResponseTime:J

    return-wide p1
.end method

.method static synthetic access$300(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->hideOrShowGigya()V

    return-void
.end method

.method static synthetic access$400(Lcom/native/client/ActivitySplash;J)V
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;
    .param p1, "x1"    # J

    .prologue
    .line 42
    invoke-direct {p0, p1, p2}, Lcom/native/client/ActivitySplash;->doAfterFetchAppSettings(J)V

    return-void
.end method

.method static synthetic access$500(Lcom/native/client/ActivitySplash;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-boolean v0, p0, Lcom/native/client/ActivitySplash;->mLoginInProgress:Z

    return v0
.end method

.method static synthetic access$600(Lcom/native/client/ActivitySplash;)Ljava/lang/Runnable;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    return-object v0
.end method

.method static synthetic access$700(Lcom/native/client/ActivitySplash;)Landroid/os/Handler;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$800(Lcom/native/client/ActivitySplash;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    iget-boolean v0, p0, Lcom/native/client/ActivitySplash;->enableTransitionAnimation:Z

    return v0
.end method

.method static synthetic access$900(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 42
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->startAnimationToLandingScreen()V

    return-void
.end method

.method private animateBackgroundOut()V
    .locals 4

    .prologue
    .line 400
    const/4 v1, 0x2

    new-array v1, v1, [F

    const/4 v2, 0x0

    const/4 v3, 0x0

    aput v3, v1, v2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/native/client/ActivitySplash;->mBackground:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    neg-int v3, v3

    int-to-float v3, v3

    aput v3, v1, v2

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    .line 401
    .local v0, "animator":Landroid/animation/ValueAnimator;
    new-instance v1, Lcom/native/client/ActivitySplash$9;

    invoke-direct {v1, p0}, Lcom/native/client/ActivitySplash$9;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 408
    new-instance v1, Lcom/native/client/ActivitySplash$10;

    invoke-direct {v1, p0}, Lcom/native/client/ActivitySplash$10;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 433
    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 434
    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 435
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 436
    return-void
.end method

.method private doAfterFetchAppSettings(J)V
    .locals 11
    .param p1, "settingsResponseTime"    # J

    .prologue
    const/4 v8, 0x0

    .line 235
    const-string v5, "fetchEventsInfo"

    iget-wide v6, p0, Lcom/native/client/ActivitySplash;->eventsRequestResponseTime:J

    invoke-static {v5, v6, v7}, Lcom/native/client/managers/RbxReportingManager;->fireAppStartupEvent(Ljava/lang/String;J)V

    .line 236
    const-string v5, "deviceInitialize"

    iget-wide v6, p0, Lcom/native/client/ActivitySplash;->deviceInitResponseTime:J

    invoke-static {v5, v6, v7}, Lcom/native/client/managers/RbxReportingManager;->fireAppStartupEvent(Ljava/lang/String;J)V

    .line 237
    const-string v5, "fetchAppSettings"

    invoke-static {v5, p1, p2}, Lcom/native/client/managers/RbxReportingManager;->fireAppStartupEvent(Ljava/lang/String;J)V

    .line 240
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableAuthCookieAnalytics()Z

    move-result v5

    if-eqz v5, :cond_1

    .line 241
    iget v5, p0, Lcom/native/client/ActivitySplash;->preNumAuthCookiesPresent:I

    iget v6, p0, Lcom/native/client/ActivitySplash;->postNumAuthCookiesPresent:I

    if-ne v5, v6, :cond_0

    iget v5, p0, Lcom/native/client/ActivitySplash;->preLengthOfFirstAuthCookie:I

    iget v6, p0, Lcom/native/client/ActivitySplash;->postLengthOfFirstAuthCookie:I

    if-eq v5, v6, :cond_1

    .line 242
    :cond_0
    iget v5, p0, Lcom/native/client/ActivitySplash;->preNumAuthCookiesPresent:I

    iget v6, p0, Lcom/native/client/ActivitySplash;->preLengthOfFirstAuthCookie:I

    const-string v7, "pre_deviceInitialize"

    invoke-static {v5, v6, v7}, Lcom/native/client/managers/RbxReportingManager;->fireAuthCookieAnalytics(IILjava/lang/String;)V

    .line 243
    iget v5, p0, Lcom/native/client/ActivitySplash;->postNumAuthCookiesPresent:I

    iget v6, p0, Lcom/native/client/ActivitySplash;->postLengthOfFirstAuthCookie:I

    const-string v7, "post_deviceInitialize"

    invoke-static {v5, v6, v7}, Lcom/native/client/managers/RbxReportingManager;->fireAuthCookieAnalytics(IILjava/lang/String;)V

    .line 249
    :cond_1
    iget-object v5, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v6, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    invoke-virtual {v5, v6}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 252
    const-string v4, ""

    .line 254
    .local v4, "versionName":Ljava/lang/String;
    :try_start_0
    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->getPackageName()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v5, v6, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v5

    iget-object v4, v5, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 259
    :goto_0
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyZoneId()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_2

    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f080049

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 260
    .local v1, "adColonyZoneId":Ljava/lang/String;
    :goto_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyAppId()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_3

    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f080048

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 263
    .local v0, "adColonyAppId":Ljava/lang/String;
    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "version:"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ",store:google"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 264
    .local v3, "options":Ljava/lang/String;
    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/String;

    aput-object v1, v5, v8

    invoke-static {p0, v3, v0, v5}, Lcom/jirbo/adcolony/AdColony;->configure(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 266
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5, p0}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;)V

    .line 267
    iget-object v5, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v6, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    const-wide/16 v8, 0x3a98

    invoke-virtual {v5, v6, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 270
    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v5

    invoke-direct {v2, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 271
    .local v2, "handler":Landroid/os/Handler;
    new-instance v5, Lcom/native/client/ActivitySplash$6;

    invoke-direct {v5, p0}, Lcom/native/client/ActivitySplash$6;-><init>(Lcom/native/client/ActivitySplash;)V

    const-wide/16 v6, 0x5dc

    invoke-virtual {v2, v5, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 284
    return-void

    .line 259
    .end local v0    # "adColonyAppId":Ljava/lang/String;
    .end local v1    # "adColonyZoneId":Ljava/lang/String;
    .end local v2    # "handler":Landroid/os/Handler;
    .end local v3    # "options":Ljava/lang/String;
    :cond_2
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyZoneId()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    .line 260
    .restart local v1    # "adColonyZoneId":Ljava/lang/String;
    :cond_3
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->AdColonyAppId()Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    .line 255
    .end local v1    # "adColonyZoneId":Ljava/lang/String;
    :catch_0
    move-exception v5

    goto :goto_0
.end method

.method private hideOrShowGigya()V
    .locals 3

    .prologue
    const/4 v2, 0x0

    .line 214
    const v1, 0x7f0f00ab

    invoke-virtual {p0, v1}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/native/client/components/RbxButton;

    .line 219
    .local v0, "gigyaButton":Lcom/native/client/components/RbxButton;
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 220
    invoke-virtual {v0, v2}, Lcom/native/client/components/RbxButton;->setVisibility(I)V

    .line 221
    const v1, 0x7f0f00ac

    invoke-virtual {p0, v1}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 222
    new-instance v1, Lcom/native/client/ActivitySplash$5;

    invoke-direct {v1, p0}, Lcom/native/client/ActivitySplash$5;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 231
    :goto_0
    return-void

    .line 229
    :cond_0
    const v1, 0x7f0f00aa

    invoke-virtual {p0, v1}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0
.end method

.method private influxRetryLoginHelper()V
    .locals 6

    .prologue
    .line 462
    const-string v0, "fetchUserInfo"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/native/client/ActivitySplash;->retryLoginStartTime:J

    sub-long/2addr v2, v4

    invoke-static {v0, v2, v3}, Lcom/native/client/managers/RbxReportingManager;->fireAppStartupEvent(Ljava/lang/String;J)V

    .line 463
    return-void
.end method

.method private influxStartupFinishedHelper()V
    .locals 6

    .prologue
    .line 458
    const-string v0, "startupFinished"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/native/client/ActivitySplash;->startTime:J

    sub-long/2addr v2, v4

    invoke-static {v0, v2, v3}, Lcom/native/client/managers/RbxReportingManager;->fireAppStartupEvent(Ljava/lang/String;J)V

    .line 459
    return-void
.end method

.method private launchMainActivity()V
    .locals 3

    .prologue
    .line 449
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->influxStartupFinishedHelper()V

    .line 451
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mActivityRef:Landroid/app/Activity;

    const-class v2, Lcom/native/client/ActivityNativeMain;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 452
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v0}, Lcom/native/client/ActivitySplash;->startActivity(Landroid/content/Intent;)V

    .line 453
    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->finish()V

    .line 454
    return-void
.end method

.method private launchSecondStep(J)V
    .locals 1
    .param p1, "firstStepTime"    # J

    .prologue
    .line 200
    new-instance v0, Lcom/native/client/ActivitySplash$4;

    invoke-direct {v0, p0}, Lcom/native/client/ActivitySplash$4;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-static {v0}, Lcom/native/client/AndroidAppSettings;->fetchFromServer(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)Lcom/native/client/http/RbxHttpGetRequest;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/ActivitySplash;->settingsReq:Lcom/native/client/http/RbxHttpGetRequest;

    .line 211
    return-void
.end method

.method private launchStartActivity()V
    .locals 4

    .prologue
    const/4 v3, 0x0

    .line 440
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->influxStartupFinishedHelper()V

    .line 441
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mActivityRef:Landroid/app/Activity;

    const-class v2, Lcom/native/client/ActivityStart;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 442
    .local v0, "intent":Landroid/content/Intent;
    const/high16 v1, 0x10000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 443
    invoke-virtual {p0, v0}, Lcom/native/client/ActivitySplash;->startActivity(Landroid/content/Intent;)V

    .line 444
    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->finish()V

    .line 445
    invoke-virtual {p0, v3, v3}, Lcom/native/client/ActivitySplash;->overridePendingTransition(II)V

    .line 446
    return-void
.end method

.method private onLoginStarted(Ljava/lang/String;)V
    .locals 4
    .param p1, "socialNetwork"    # Ljava/lang/String;

    .prologue
    .line 323
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    const v2, 0x7f0800bf

    .line 324
    invoke-virtual {p0, v2}, Lcom/native/client/ActivitySplash;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 327
    .local v1, "newText":Ljava/lang/String;
    :goto_0
    iget-object v2, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    if-eqz v2, :cond_0

    .line 328
    new-instance v0, Landroid/view/animation/AlphaAnimation;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 329
    .local v0, "fadeOut":Landroid/view/animation/AlphaAnimation;
    const-wide/16 v2, 0xc8

    invoke-virtual {v0, v2, v3}, Landroid/view/animation/AlphaAnimation;->setDuration(J)V

    .line 330
    new-instance v2, Lcom/native/client/ActivitySplash$7;

    invoke-direct {v2, p0, v1}, Lcom/native/client/ActivitySplash$7;-><init>(Lcom/native/client/ActivitySplash;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/animation/AlphaAnimation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 352
    iget-object v2, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    invoke-virtual {v2, v0}, Lcom/native/client/components/RbxTextView;->startAnimation(Landroid/view/animation/Animation;)V

    .line 354
    .end local v0    # "fadeOut":Landroid/view/animation/AlphaAnimation;
    :cond_0
    return-void

    .line 324
    .end local v1    # "newText":Ljava/lang/String;
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f0800be

    .line 325
    invoke-virtual {p0, v3}, Lcom/native/client/ActivitySplash;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " with "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0
.end method

.method private startAnimationToLandingScreen()V
    .locals 3

    .prologue
    .line 357
    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    const/16 v2, 0x190

    invoke-static {v1, v2}, Lcom/native/client/components/RbxAnimHelper;->fadeOut(Landroid/view/View;I)Landroid/view/animation/AlphaAnimation;

    move-result-object v0

    .line 358
    .local v0, "alpha":Landroid/view/animation/AlphaAnimation;
    new-instance v1, Lcom/native/client/ActivitySplash$8;

    invoke-direct {v1, p0}, Lcom/native/client/ActivitySplash$8;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-virtual {v0, v1}, Landroid/view/animation/AlphaAnimation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 395
    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    invoke-virtual {v1, v0}, Lcom/native/client/components/RbxTextView;->startAnimation(Landroid/view/animation/Animation;)V

    .line 396
    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mProgressSpinner:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->startAnimation(Landroid/view/animation/Animation;)V

    .line 397
    return-void
.end method


# virtual methods
.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 4
    .param p1, "notificationId"    # I
    .param p2, "userParams"    # Landroid/os/Bundle;

    .prologue
    .line 288
    const-string v0, ""

    .line 290
    .local v0, "socialNetwork":Ljava/lang/String;
    if-eqz p2, :cond_0

    const-string v1, "socialNetwork"

    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 292
    :cond_0
    packed-switch p1, :pswitch_data_0

    .line 318
    :goto_0
    :pswitch_0
    return-void

    .line 294
    :pswitch_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/native/client/ActivitySplash;->retryLoginStartTime:J

    .line 295
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/native/client/ActivitySplash;->mLoginInProgress:Z

    .line 296
    invoke-direct {p0, v0}, Lcom/native/client/ActivitySplash;->onLoginStarted(Ljava/lang/String;)V

    goto :goto_0

    .line 300
    :pswitch_2
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->influxRetryLoginHelper()V

    .line 301
    iget-object v1, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 302
    iget-boolean v1, p0, Lcom/native/client/ActivitySplash;->enableTransitionAnimation:Z

    if-eqz v1, :cond_1

    .line 303
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->startAnimationToLandingScreen()V

    goto :goto_0

    .line 305
    :cond_1
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->launchMainActivity()V

    goto :goto_0

    .line 310
    :pswitch_3
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->influxRetryLoginHelper()V

    .line 311
    iget-boolean v1, p0, Lcom/native/client/ActivitySplash;->enableTransitionAnimation:Z

    if-eqz v1, :cond_2

    .line 312
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->startAnimationToLandingScreen()V

    goto :goto_0

    .line 314
    :cond_2
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->launchStartActivity()V

    goto :goto_0

    .line 292
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_3
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 14
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 63
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onCreate(Landroid/os/Bundle;)V

    .line 67
    invoke-static {}, Lcom/native/client/Utils;->getNumberAndLengthOfAuthCookies()[I

    move-result-object v8

    .line 68
    .local v8, "result":[I
    const/4 v10, 0x0

    aget v10, v8, v10

    iput v10, p0, Lcom/native/client/ActivitySplash;->preNumAuthCookiesPresent:I

    .line 69
    const/4 v10, 0x1

    aget v10, v8, v10

    iput v10, p0, Lcom/native/client/ActivitySplash;->preLengthOfFirstAuthCookie:I

    .line 72
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iput-wide v10, p0, Lcom/native/client/ActivitySplash;->startTime:J

    .line 74
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableInferredCrashReporting()Z

    move-result v10

    if-eqz v10, :cond_0

    .line 75
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v6

    .line 76
    .local v6, "preferences":Landroid/content/SharedPreferences;
    const-string v10, "NATIVECrash"

    const/4 v11, 0x0

    invoke-interface {v6, v10, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 78
    .local v1, "crash":Z
    new-instance v11, Lcom/native/client/InfluxBuilderV2;

    const-string v10, "Android-NativePlayer-SessionReport-Inferred"

    invoke-direct {v11, v10}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v12, "Session"

    if-eqz v1, :cond_4

    const-string v10, "Crash"

    .line 79
    :goto_0
    invoke-virtual {v11, v12, v10}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v10

    .line 80
    invoke-virtual {v10}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 82
    new-instance v7, Lcom/native/client/http/RbxHttpPostRequest;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/native/client/NativeSettings;->ephemeralCounterUrl()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    if-eqz v1, :cond_5

    const-string v10, "Android-NATIVEPlayer-Session-Inferred-Crash"

    :goto_1
    const/4 v12, 0x1

    .line 83
    invoke-static {v10, v12}, Lcom/native/client/NativeSettings;->ephemeralCounterParams(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    new-instance v13, Lcom/native/client/ActivitySplash$1;

    invoke-direct {v13, p0}, Lcom/native/client/ActivitySplash$1;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-direct {v7, v10, v11, v12, v13}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 90
    .local v7, "report":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v7}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 93
    .end local v1    # "crash":Z
    .end local v6    # "preferences":Landroid/content/SharedPreferences;
    .end local v7    # "report":Lcom/native/client/http/RbxHttpPostRequest;
    :cond_0
    const-string v10, "ActivitySplash"

    const-string v11, "ActivitySplash onCreate"

    invoke-static {v10, v11}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    const v10, 0x7f030020

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->setContentView(I)V

    .line 96
    new-instance v10, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v11

    invoke-direct {v10, v11}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v10, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    .line 98
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v4

    .line 99
    .local v4, "inflater":Landroid/view/LayoutInflater;
    const v10, 0x7f0f00a3

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    .line 100
    .local v0, "container":Landroid/widget/LinearLayout;
    if-eqz v0, :cond_1

    .line 101
    const v10, 0x7f030021

    invoke-virtual {v4, v10, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 104
    :cond_1
    const v10, 0x7f0f00a9

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v9

    .line 105
    .local v9, "startLogo":Landroid/view/View;
    if-eqz v9, :cond_2

    .line 106
    const/4 v10, 0x4

    invoke-virtual {v9, v10}, Landroid/view/View;->setVisibility(I)V

    .line 108
    :cond_2
    const v10, 0x7f0f00a7

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v10

    check-cast v10, Lcom/native/client/components/RbxTextView;

    iput-object v10, p0, Lcom/native/client/ActivitySplash;->mProgressText:Lcom/native/client/components/RbxTextView;

    .line 109
    const v10, 0x7f0f00a6

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v10

    check-cast v10, Landroid/widget/ProgressBar;

    iput-object v10, p0, Lcom/native/client/ActivitySplash;->mProgressSpinner:Landroid/widget/ProgressBar;

    .line 110
    const v10, 0x7f0f00a4

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v10

    iput-object v10, p0, Lcom/native/client/ActivitySplash;->mBackground:Landroid/view/View;

    .line 111
    invoke-static {}, Lcom/native/client/NativeSettings;->finishedFirstLaunch()V

    .line 113
    invoke-static {}, Lcom/native/client/Utils;->isNetworkConnected()Z

    move-result v10

    if-nez v10, :cond_6

    .line 114
    invoke-direct {p0}, Lcom/native/client/ActivitySplash;->launchStartActivity()V

    .line 186
    :cond_3
    :goto_2
    return-void

    .line 78
    .end local v0    # "container":Landroid/widget/LinearLayout;
    .end local v4    # "inflater":Landroid/view/LayoutInflater;
    .end local v9    # "startLogo":Landroid/view/View;
    .restart local v1    # "crash":Z
    .restart local v6    # "preferences":Landroid/content/SharedPreferences;
    :cond_4
    const-string v10, "Success"

    goto/16 :goto_0

    .line 82
    :cond_5
    const-string v10, "Android-NATIVEPlayer-Session-Inferred-Success"

    goto/16 :goto_1

    .line 119
    .end local v1    # "crash":Z
    .end local v6    # "preferences":Landroid/content/SharedPreferences;
    .restart local v0    # "container":Landroid/widget/LinearLayout;
    .restart local v4    # "inflater":Landroid/view/LayoutInflater;
    .restart local v9    # "startLogo":Landroid/view/View;
    :cond_6
    iget-object v10, p0, Lcom/native/client/ActivitySplash;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v11, p0, Lcom/native/client/ActivitySplash;->timeoutToLanding:Ljava/lang/Runnable;

    const-wide/16 v12, 0x3a98

    invoke-virtual {v10, v11, v12, v13}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 120
    invoke-static {}, Lcom/native/client/http/CookieConsistencyChecker;->firstStageCheck()V

    .line 122
    invoke-virtual {p0}, Lcom/native/client/ActivitySplash;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v10

    const-string v11, "android_id"

    invoke-static {v10, v11}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    sput-object v10, Lcom/native/client/NativeSettings;->mDeviceId:Ljava/lang/String;

    .line 126
    new-instance v2, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->deviceIDUrl()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "mobileDeviceId="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    sget-object v12, Lcom/native/client/NativeSettings;->mDeviceId:Ljava/lang/String;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x0

    new-instance v13, Lcom/native/client/ActivitySplash$2;

    invoke-direct {v13, p0}, Lcom/native/client/ActivitySplash$2;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-direct {v2, v10, v11, v12, v13}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 150
    .local v2, "deviceIdReq":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v2}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 152
    sget-object v10, Lcom/native/client/NativeSettings;->eventsData:Ljava/lang/String;

    if-nez v10, :cond_7

    .line 156
    new-instance v3, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->eventsUrl()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Lcom/native/client/ActivitySplash$3;

    invoke-direct {v11, p0}, Lcom/native/client/ActivitySplash$3;-><init>(Lcom/native/client/ActivitySplash;)V

    invoke-direct {v3, v10, v11}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 174
    .local v3, "eventsReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v3}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 177
    .end local v3    # "eventsReq":Lcom/native/client/http/RbxHttpGetRequest;
    :cond_7
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 178
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v10

    invoke-virtual {v10, p0}, Lcom/native/client/managers/NotificationManager;->addObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 180
    const v10, 0x7f0f00b2

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    .line 182
    .local v5, "mFinePrintTextView":Landroid/widget/TextView;
    if-eqz v5, :cond_3

    .line 183
    const v10, 0x7f08012a

    invoke-virtual {p0, v10}, Lcom/native/client/ActivitySplash;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {p0, v5, v10}, Lcom/native/client/Utils;->makeTextViewHtml(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;)V

    goto :goto_2
.end method

.method protected onDestroy()V
    .locals 1

    .prologue
    .line 190
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->removerObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 191
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onDestroy()V

    .line 192
    return-void
.end method

.method protected onResume()V
    .locals 0

    .prologue
    .line 196
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onResume()V

    .line 197
    return-void
.end method
