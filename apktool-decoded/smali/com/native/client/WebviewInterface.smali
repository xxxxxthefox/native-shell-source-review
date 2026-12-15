.class Lcom/native/client/WebviewInterface;
.super Ljava/lang/Object;
.source "NativeWebFragment.java"


# instance fields
.field private TAG:Ljava/lang/String;

.field isFirstLaunch:Z

.field mActivityRef:Lcom/native/client/ActivityNativeMain;

.field private mWebViewRef:Landroid/webkit/WebView;

.field private useCompat:Z


# direct methods
.method constructor <init>(Landroid/app/Activity;ZLandroid/webkit/WebView;)V
    .locals 4
    .param p1, "act"    # Landroid/app/Activity;
    .param p2, "compat"    # Z
    .param p3, "webview"    # Landroid/webkit/WebView;

    .prologue
    const/4 v3, 0x0

    .line 481
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 475
    iput-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    .line 476
    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/native/client/WebviewInterface;->isFirstLaunch:Z

    .line 477
    const-string v2, "WebviewInterface"

    iput-object v2, p0, Lcom/native/client/WebviewInterface;->TAG:Ljava/lang/String;

    .line 478
    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/native/client/WebviewInterface;->useCompat:Z

    .line 479
    iput-object v3, p0, Lcom/native/client/WebviewInterface;->mWebViewRef:Landroid/webkit/WebView;

    .line 482
    iput-object p3, p0, Lcom/native/client/WebviewInterface;->mWebViewRef:Landroid/webkit/WebView;

    .line 483
    iput-boolean p2, p0, Lcom/native/client/WebviewInterface;->useCompat:Z

    .line 485
    :try_start_0
    check-cast p1, Lcom/native/client/ActivityNativeMain;

    .end local p1    # "act":Landroid/app/Activity;
    iput-object p1, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 492
    :goto_0
    sget-object v2, Lcom/native/client/NativeSettings;->eventsData:Ljava/lang/String;

    if-nez v2, :cond_0

    .line 497
    new-instance v1, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->eventsUrl()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/native/client/WebviewInterface$1;

    invoke-direct {v3, p0}, Lcom/native/client/WebviewInterface$1;-><init>(Lcom/native/client/WebviewInterface;)V

    invoke-direct {v1, v2, v3}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 522
    .local v1, "eventsReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v1}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 524
    .end local v1    # "eventsReq":Lcom/native/client/http/RbxHttpGetRequest;
    :cond_0
    return-void

    .line 487
    :catch_0
    move-exception v0

    .line 489
    .local v0, "cce":Ljava/lang/ClassCastException;
    iget-object v2, p0, Lcom/native/client/WebviewInterface;->TAG:Ljava/lang/String;

    const-string v3, "Tried to cast activity to wrong type."

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method static synthetic access$000(Lcom/native/client/WebviewInterface;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/WebviewInterface;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 474
    invoke-direct {p0, p1}, Lcom/native/client/WebviewInterface;->stripPadding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$100(Lcom/native/client/WebviewInterface;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/WebviewInterface;

    .prologue
    .line 474
    iget-boolean v0, p0, Lcom/native/client/WebviewInterface;->useCompat:Z

    return v0
.end method

.method static synthetic access$200(Lcom/native/client/WebviewInterface;)Landroid/webkit/WebView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/WebviewInterface;

    .prologue
    .line 474
    iget-object v0, p0, Lcom/native/client/WebviewInterface;->mWebViewRef:Landroid/webkit/WebView;

    return-object v0
.end method

.method private stripPadding(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .param p1, "json"    # Ljava/lang/String;

    .prologue
    .line 569
    const/16 v1, 0x8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    .line 570
    .local v0, "stripped":Ljava/lang/String;
    const/4 v1, 0x0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    .line 571
    return-object v0
.end method


# virtual methods
.method public LogMessage(Ljava/lang/String;)V
    .locals 0
    .param p1, "msg"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 529
    return-void
.end method

.method public clearSettingsNotification()V
    .locals 2

    .prologue
    .line 640
    iget-object v0, p0, Lcom/native/client/WebviewInterface;->mWebViewRef:Landroid/webkit/WebView;

    const-string v1, "javascript:clearSettingsNotification();"

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 641
    return-void
.end method

.method public fireScreenLoaded()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 617
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 619
    .local v0, "mainThread":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/WebviewInterface$4;

    invoke-direct {v1, p0}, Lcom/native/client/WebviewInterface$4;-><init>(Lcom/native/client/WebviewInterface;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 626
    return-void
.end method

.method public getInitSettings()Ljava/lang/String;
    .locals 4
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    const/4 v2, 0x0

    .line 533
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 535
    .local v0, "json":Lorg/json/JSONObject;
    :try_start_0
    const-string v1, "baseUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrlWWW()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 536
    const-string v1, "isFirstLaunch"

    iget-boolean v3, p0, Lcom/native/client/WebviewInterface;->isFirstLaunch:Z

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 537
    const-string v1, "isMobile"

    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 538
    const-string v1, "profileUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->profileUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 539
    const-string v1, "characterUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->characterUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 540
    const-string v1, "inventoryUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->inventoryUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 541
    const-string v1, "tradeUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->tradeUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 542
    const-string v1, "groupsUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->groupsUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 543
    const-string v1, "forumUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->forumUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 544
    const-string v1, "blogUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->blogUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 545
    const-string v1, "helpUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->helpUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 546
    const-string v1, "settingsUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->settingsUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 547
    const-string v1, "catalogUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->catalogUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 548
    const-string v1, "reloadMore"

    sget-boolean v3, Lcom/native/client/NativeSettings;->dontReloadMorePage:Z

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 549
    const-string v3, "isEmailNotificationEnabled"

    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    .line 550
    :cond_0
    invoke-static {}, Lcom/native/client/NativeSettings;->isPasswordNotificationEnabled()Z

    move-result v1

    if-eqz v1, :cond_5

    sget-boolean v1, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-nez v1, :cond_5

    :cond_1
    const/4 v1, 0x1

    .line 549
    :goto_0
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 551
    const-string v1, "useCompatibility"

    iget-boolean v3, p0, Lcom/native/client/WebviewInterface;->useCompat:Z

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 552
    sget-object v1, Lcom/native/client/NativeSettings;->eventsData:Ljava/lang/String;

    if-eqz v1, :cond_2

    .line 554
    const-string v1, "eventsData"

    sget-object v3, Lcom/native/client/NativeSettings;->eventsData:Ljava/lang/String;

    invoke-direct {p0, v3}, Lcom/native/client/WebviewInterface;->stripPadding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 561
    :cond_2
    :goto_1
    iget-boolean v1, p0, Lcom/native/client/WebviewInterface;->isFirstLaunch:Z

    if-eqz v1, :cond_3

    iput-boolean v2, p0, Lcom/native/client/WebviewInterface;->isFirstLaunch:Z

    .line 562
    :cond_3
    sget-boolean v1, Lcom/native/client/NativeSettings;->dontReloadMorePage:Z

    if-eqz v1, :cond_4

    sput-boolean v2, Lcom/native/client/NativeSettings;->dontReloadMorePage:Z

    .line 564
    :cond_4
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :cond_5
    move v1, v2

    .line 550
    goto :goto_0

    .line 557
    :catch_0
    move-exception v1

    goto :goto_1
.end method

.method public openGameHub()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 630
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 631
    .local v0, "mainThread":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/WebviewInterface$5;

    invoke-direct {v1, p0}, Lcom/native/client/WebviewInterface$5;-><init>(Lcom/native/client/WebviewInterface;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 637
    return-void
.end method

.method public showSettingsDialog()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 606
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 607
    .local v0, "mainThread":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/WebviewInterface$3;

    invoke-direct {v1, p0}, Lcom/native/client/WebviewInterface$3;-><init>(Lcom/native/client/WebviewInterface;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 613
    return-void
.end method

.method public transitionToColor(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6
    .param p1, "newHeader"    # Ljava/lang/String;
    .param p2, "c"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 577
    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 578
    .local v2, "mainThread":Landroid/os/Handler;
    iget-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v3}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e0020

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 580
    .local v0, "color":Ljava/lang/Integer;
    const-string v3, "blue"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 581
    iget-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v3}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e0001

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 589
    :cond_0
    :goto_0
    new-instance v1, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 590
    .local v1, "finalColor":Ljava/lang/Integer;
    new-instance v3, Lcom/native/client/WebviewInterface$2;

    invoke-direct {v3, p0, v1, p1}, Lcom/native/client/WebviewInterface$2;-><init>(Lcom/native/client/WebviewInterface;Ljava/lang/Integer;Ljava/lang/String;)V

    const-wide/16 v4, 0x190

    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 601
    return-void

    .line 582
    .end local v1    # "finalColor":Ljava/lang/Integer;
    :cond_1
    const-string v3, "orange"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 583
    iget-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v3}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e000f

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    .line 584
    :cond_2
    const-string v3, "green"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 585
    iget-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v3}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e000b

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    .line 586
    :cond_3
    const-string v3, "purple"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 587
    iget-object v3, p0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v3}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x106001a

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0
.end method
