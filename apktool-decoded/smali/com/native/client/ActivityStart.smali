.class public Lcom/native/client/ActivityStart;
.super Lcom/native/client/NativeActivity;
.source "ActivityStart.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static ctx:Ljava/lang/String;

.field private static mProgressSpinner:Landroid/app/ProgressDialog;

.field public static mSiteAlertWebView:Landroid/webkit/WebView;


# instance fields
.field private TAG:Ljava/lang/String;

.field mFinePrintTextView:Landroid/widget/TextView;

.field mRobuxBalanceTextView:Landroid/widget/TextView;

.field mTicketsBalanceTextView:Landroid/widget/TextView;

.field mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 48
    sput-object v0, Lcom/native/client/ActivityStart;->mSiteAlertWebView:Landroid/webkit/WebView;

    .line 57
    sput-object v0, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    .line 60
    const-string v0, "landing"

    sput-object v0, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 46
    invoke-direct {p0}, Lcom/native/client/NativeActivity;-><init>()V

    .line 49
    iput-object v1, p0, Lcom/native/client/ActivityStart;->mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;

    .line 50
    const-string v0, "ActivityStart"

    iput-object v0, p0, Lcom/native/client/ActivityStart;->TAG:Ljava/lang/String;

    .line 52
    iput-object v1, p0, Lcom/native/client/ActivityStart;->mRobuxBalanceTextView:Landroid/widget/TextView;

    .line 53
    iput-object v1, p0, Lcom/native/client/ActivityStart;->mTicketsBalanceTextView:Landroid/widget/TextView;

    .line 55
    iput-object v1, p0, Lcom/native/client/ActivityStart;->mFinePrintTextView:Landroid/widget/TextView;

    return-void
.end method

.method static synthetic access$000()Ljava/lang/String;
    .locals 1

    .prologue
    .line 46
    sget-object v0, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    return-object v0
.end method

.method private initializeMAT()V
    .locals 7

    .prologue
    const/4 v3, 0x1

    const/4 v1, 0x0

    .line 228
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const-string v5, "18714"

    const-string v6, "4316dbf38e776530b30b954d3786bd41"

    invoke-static {v4, v5, v6}, Lcom/mobileapptracker/MobileAppTracker;->init(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 229
    invoke-static {}, Lcom/mobileapptracker/MobileAppTracker;->getInstance()Lcom/mobileapptracker/MobileAppTracker;

    move-result-object v4

    iput-object v4, p0, Lcom/native/client/ActivityStart;->mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;

    .line 238
    new-instance v0, Ljava/io/File;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "/gaClientId"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 239
    .local v0, "googleAnalyticsTrace":Ljava/io/File;
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v4

    const-string v5, "last_version_code"

    invoke-interface {v4, v5, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    .line 240
    .local v2, "lastVersionCode":I
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v4

    if-nez v4, :cond_0

    if-eqz v2, :cond_1

    :cond_0
    move v1, v3

    .line 241
    .local v1, "isExistingUser":Z
    :cond_1
    if-eqz v1, :cond_2

    .line 242
    iget-object v4, p0, Lcom/native/client/ActivityStart;->mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;

    invoke-virtual {v4, v3}, Lcom/mobileapptracker/MobileAppTracker;->setExistingUser(Z)V

    .line 246
    :cond_2
    new-instance v3, Ljava/lang/Thread;

    new-instance v4, Lcom/native/client/ActivityStart$2;

    invoke-direct {v4, p0}, Lcom/native/client/ActivityStart$2;-><init>(Lcom/native/client/ActivityStart;)V

    invoke-direct {v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 268
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 269
    return-void
.end method

.method private initializeMenu()V
    .locals 6

    .prologue
    .line 176
    const v5, 0x7f0f00ad

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    .line 177
    .local v1, "loginButton":Landroid/widget/Button;
    invoke-virtual {v1, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    const v5, 0x7f0f00ae

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/Button;

    .line 180
    .local v4, "signupButton":Landroid/widget/Button;
    invoke-virtual {v4, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 182
    const v5, 0x7f0f00af

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/Button;

    .line 183
    .local v3, "playNowButton":Landroid/widget/Button;
    invoke-virtual {v3, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    const v5, 0x7f0f00b0

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    .line 186
    .local v2, "offlineSampleButton":Landroid/widget/Button;
    invoke-virtual {v2, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 188
    const v5, 0x7f0f00b1

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    .line 189
    .local v0, "diagnosticsButton":Landroid/widget/Button;
    invoke-virtual {v0, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 224
    return-void
.end method

.method private onCreateUsernameRequested(Landroid/os/Bundle;)V
    .locals 4
    .param p1, "args"    # Landroid/os/Bundle;

    .prologue
    .line 335
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 336
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const/high16 v2, 0x7f050000

    const v3, 0x7f050004

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 337
    new-instance v0, Lcom/native/client/FragmentCreateUsername;

    invoke-direct {v0}, Lcom/native/client/FragmentCreateUsername;-><init>()V

    .line 338
    .local v0, "fragment":Lcom/native/client/FragmentCreateUsername;
    invoke-virtual {v0, p1}, Lcom/native/client/FragmentCreateUsername;->setArguments(Landroid/os/Bundle;)V

    .line 339
    const v2, 0x7f0f00a8

    const-string v3, "create_username_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 340
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 341
    return-void
.end method

.method private onLoginButtonClicked()V
    .locals 4

    .prologue
    .line 297
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 304
    :goto_0
    return-void

    .line 298
    :cond_0
    sget-object v2, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    const-string v3, "login"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 300
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const/high16 v2, 0x7f050000

    const v3, 0x7f050004

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 301
    new-instance v0, Lcom/native/client/FragmentLogin;

    invoke-direct {v0}, Lcom/native/client/FragmentLogin;-><init>()V

    .line 302
    .local v0, "fragment":Lcom/native/client/FragmentLogin;
    const v2, 0x7f0f00a8

    const-string v3, "login_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 303
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    goto :goto_0
.end method

.method private onPlayNowButtonClicked()V
    .locals 3

    .prologue
    .line 319
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 331
    :goto_0
    return-void

    .line 320
    :cond_0
    sget-object v1, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    const-string v2, "playNow"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 322
    move-object v0, p0

    .line 323
    .local v0, "actRef":Landroid/app/Activity;
    new-instance v1, Lcom/native/client/ActivityStart$3;

    invoke-direct {v1, p0, v0}, Lcom/native/client/ActivityStart$3;-><init>(Lcom/native/client/ActivityStart;Landroid/app/Activity;)V

    invoke-static {p0, v1}, Lcom/native/client/WelcomeAnimation;->fadeInBackground(Landroid/app/Activity;Lcom/native/client/WelcomeAnimationListener;)V

    goto :goto_0
.end method

.method private onSignUpButtonClicked()V
    .locals 4

    .prologue
    .line 308
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 315
    :goto_0
    return-void

    .line 309
    :cond_0
    sget-object v2, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    const-string v3, "signup"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 311
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const/high16 v2, 0x7f050000

    const v3, 0x7f050004

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 312
    new-instance v0, Lcom/native/client/FragmentSignUp;

    invoke-direct {v0}, Lcom/native/client/FragmentSignUp;-><init>()V

    .line 313
    .local v0, "fragment":Lcom/native/client/FragmentSignUp;
    const v2, 0x7f0f00a8

    const-string v3, "signup_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 314
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    goto :goto_0
.end method

.method private onUsernameCreated()V
    .locals 3

    .prologue
    .line 414
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "create_username_window"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 415
    .local v0, "fragCreateUsername":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Fragment;->isVisible()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 416
    check-cast v0, Lcom/native/client/FragmentCreateUsername;

    .end local v0    # "fragCreateUsername":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/FragmentCreateUsername;->onCreateSuccess()V

    .line 417
    :cond_0
    return-void
.end method

.method private testActivityChange()V
    .locals 2

    .prologue
    .line 420
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/native/client/ActivityNativeMain;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 421
    .local v0, "intent":Landroid/content/Intent;
    const/high16 v1, 0x10000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 422
    invoke-virtual {p0, v0}, Lcom/native/client/ActivityStart;->startActivity(Landroid/content/Intent;)V

    .line 423
    return-void
.end method


# virtual methods
.method DoProtocolRegistrationCheck()V
    .locals 7

    .prologue
    .line 446
    iget-object v4, p0, Lcom/native/client/ActivityStart;->TAG:Ljava/lang/String;

    const-string v5, "in DoProtocolRegistrationCheck"

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 447
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getIntent()Landroid/content/Intent;

    move-result-object v0

    .line 448
    .local v0, "incomingIntent":Landroid/content/Intent;
    if-nez v0, :cond_1

    .line 450
    iget-object v4, p0, Lcom/native/client/ActivityStart;->TAG:Ljava/lang/String;

    const-string v5, "Launching Web View Activity without Intent."

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 470
    :cond_0
    :goto_0
    return-void

    .line 454
    :cond_1
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v4

    const-string v5, "android.intent.action.VIEW"

    if-ne v4, v5, :cond_0

    .line 456
    const-string v4, "protocolLaunch"

    invoke-static {v4}, Lcom/native/client/RbxAnalytics;->fireAppLaunch(Ljava/lang/String;)V

    .line 457
    invoke-virtual {v0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object v3

    .line 458
    .local v3, "str":Ljava/lang/String;
    const-string v4, "nativemobile://"

    const-string v5, ""

    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "placeID="

    const-string v6, ""

    invoke-virtual {v4, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    .line 459
    .local v2, "placeID":Ljava/lang/String;
    iget-object v4, p0, Lcom/native/client/ActivityStart;->TAG:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Launching from Protocol, Place ID: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 461
    const-string v4, "nativemobile://\\??(placeID=)?(\\d+)"

    invoke-virtual {v3, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 462
    new-instance v1, Landroid/content/Intent;

    const-class v4, Lcom/native/client/ActivityNativeMain;

    invoke-direct {v1, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 463
    .local v1, "intent":Landroid/content/Intent;
    const-string v4, "native_placeid"

    invoke-virtual {v1, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 464
    const-string v4, "launchWithProtocol"

    const/4 v5, 0x1

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 466
    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->startActivity(Landroid/content/Intent;)V

    .line 467
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->finish()V

    goto :goto_0
.end method

.method public closeSpinner()V
    .locals 1

    .prologue
    .line 408
    sget-object v0, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    if-eqz v0, :cond_0

    .line 409
    sget-object v0, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    invoke-virtual {v0}, Landroid/app/ProgressDialog;->hide()V

    .line 411
    :cond_0
    return-void
.end method

.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 3
    .param p1, "notificationId"    # I
    .param p2, "userParam"    # Landroid/os/Bundle;

    .prologue
    .line 358
    sparse-switch p1, :sswitch_data_0

    .line 405
    :cond_0
    :goto_0
    return-void

    .line 361
    :sswitch_0
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->onPlayNowButtonClicked()V

    goto :goto_0

    .line 365
    :sswitch_1
    sget-object v1, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    if-eqz v1, :cond_0

    .line 367
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "login_window"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 368
    .local v0, "f":Landroid/app/Fragment;
    if-nez v0, :cond_0

    .line 369
    sget-object v1, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    invoke-virtual {v1}, Landroid/app/ProgressDialog;->show()V

    goto :goto_0

    .line 374
    .end local v0    # "f":Landroid/app/Fragment;
    :sswitch_2
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->closeSpinner()V

    goto :goto_0

    .line 378
    :sswitch_3
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->closeSpinner()V

    .line 379
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->hideCaptcha()V

    goto :goto_0

    .line 382
    :sswitch_4
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->closeSpinner()V

    .line 383
    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->showCaptcha(Z)V

    goto :goto_0

    .line 386
    :sswitch_5
    invoke-direct {p0, p2}, Lcom/native/client/ActivityStart;->onCreateUsernameRequested(Landroid/os/Bundle;)V

    goto :goto_0

    .line 389
    :sswitch_6
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->testActivityChange()V

    goto :goto_0

    .line 392
    :sswitch_7
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->onUsernameCreated()V

    goto :goto_0

    .line 395
    :sswitch_8
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->closeSpinner()V

    .line 396
    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->showCaptcha(Z)V

    goto :goto_0

    .line 399
    :sswitch_9
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->closeSpinner()V

    .line 400
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->hideSocialCaptcha()V

    goto :goto_0

    .line 358
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_0
        0x4 -> :sswitch_1
        0x5 -> :sswitch_2
        0x6 -> :sswitch_3
        0x7 -> :sswitch_4
        0x8 -> :sswitch_5
        0x9 -> :sswitch_7
        0x11 -> :sswitch_9
        0x12 -> :sswitch_8
        0x3e7 -> :sswitch_6
    .end sparse-switch
.end method

.method public onAbout(Landroid/view/View;)V
    .locals 4
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 345
    sget-object v2, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    const-string v3, "about"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 347
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const/high16 v2, 0x7f050000

    const v3, 0x7f050004

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 348
    new-instance v0, Lcom/native/client/FragmentAbout;

    invoke-direct {v0}, Lcom/native/client/FragmentAbout;-><init>()V

    .line 349
    .local v0, "fragment":Lcom/native/client/FragmentAbout;
    const v2, 0x7f0f00a8

    const-string v3, "FragmentAbout"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 350
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 352
    const-string v2, "ActivityNativeMain"

    const-string v3, "about"

    invoke-static {v2, v3}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    return-void
.end method

.method public onBackPressed()V
    .locals 6

    .prologue
    .line 427
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    const-string v5, "signup_window"

    invoke-virtual {v4, v5}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v2

    .line 428
    .local v2, "fragSignup":Landroid/app/Fragment;
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    const-string v5, "login_window"

    invoke-virtual {v4, v5}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    .line 429
    .local v1, "fragLogin":Landroid/app/Fragment;
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    invoke-virtual {v4}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v3

    .line 431
    .local v3, "ft":Landroid/app/FragmentTransaction;
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/app/Fragment;->isVisible()Z

    move-result v4

    if-eqz v4, :cond_1

    .line 432
    check-cast v2, Lcom/native/client/FragmentSignUp;

    .end local v2    # "fragSignup":Landroid/app/Fragment;
    invoke-virtual {v2}, Lcom/native/client/FragmentSignUp;->closeDialog()V

    .line 440
    .end local v1    # "fragLogin":Landroid/app/Fragment;
    :cond_0
    :goto_0
    return-void

    .line 433
    .restart local v1    # "fragLogin":Landroid/app/Fragment;
    .restart local v2    # "fragSignup":Landroid/app/Fragment;
    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/app/Fragment;->isVisible()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 434
    check-cast v1, Lcom/native/client/FragmentLogin;

    .end local v1    # "fragLogin":Landroid/app/Fragment;
    invoke-virtual {v1}, Lcom/native/client/FragmentLogin;->closeDialog()V

    goto :goto_0

    .line 436
    .restart local v1    # "fragLogin":Landroid/app/Fragment;
    :cond_2
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    const-string v5, "create_username_window"

    invoke-virtual {v4, v5}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 437
    .local v0, "fragCreateUsername":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Fragment;->isVisible()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 438
    check-cast v0, Lcom/native/client/FragmentCreateUsername;

    .end local v0    # "fragCreateUsername":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/FragmentCreateUsername;->closeDialog()V

    goto :goto_0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 276
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 293
    :goto_0
    return-void

    .line 278
    :pswitch_0
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->onLoginButtonClicked()V

    goto :goto_0

    .line 281
    :pswitch_1
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->onSignUpButtonClicked()V

    goto :goto_0

    .line 284
    :pswitch_2
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->onPlayNowButtonClicked()V

    goto :goto_0

    .line 287
    :pswitch_3
    invoke-static {p0}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;)V

    goto :goto_0

    .line 290
    :pswitch_4
    invoke-static {p0}, Lcom/native/client/ActivityDiagnostics;->launch(Landroid/app/Activity;)V

    goto :goto_0

    .line 276
    :pswitch_data_0
    .packed-switch 0x7f0f00ad
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 4
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v3, 0x0

    .line 64
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onCreate(Landroid/os/Bundle;)V

    .line 88
    sget-object v1, Lcom/native/client/ActivityStart;->ctx:Ljava/lang/String;

    invoke-static {v1}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 90
    const v1, 0x7f030021

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->setContentView(I)V

    .line 92
    new-instance v1, Landroid/app/ProgressDialog;

    invoke-direct {v1, p0}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    sput-object v1, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    .line 93
    sget-object v1, Lcom/native/client/ActivityStart;->mProgressSpinner:Landroid/app/ProgressDialog;

    const v2, 0x7f0800bf

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityStart;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 97
    invoke-static {p0}, Lcom/facebook/appevents/AppEventsLogger;->activateApp(Landroid/content/Context;)V

    .line 100
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->initializeMAT()V

    .line 102
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    sput-object v1, Lcom/native/client/Utils;->mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

    .line 104
    const v1, 0x7f0f00b2

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lcom/native/client/ActivityStart;->mFinePrintTextView:Landroid/widget/TextView;

    .line 106
    iget-object v1, p0, Lcom/native/client/ActivityStart;->mFinePrintTextView:Landroid/widget/TextView;

    if-eqz v1, :cond_0

    .line 107
    iget-object v1, p0, Lcom/native/client/ActivityStart;->mFinePrintTextView:Landroid/widget/TextView;

    const v2, 0x7f08012a

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityStart;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0, v1, v2}, Lcom/native/client/Utils;->makeTextViewHtml(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 110
    :cond_0
    const v1, 0x7f0f00ab

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/native/client/components/RbxButton;

    .line 111
    .local v0, "gigyaButton":Lcom/native/client/components/RbxButton;
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 112
    invoke-virtual {v0, v3}, Lcom/native/client/components/RbxButton;->setVisibility(I)V

    .line 113
    const v1, 0x7f0f00ac

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 114
    new-instance v1, Lcom/native/client/ActivityStart$1;

    invoke-direct {v1, p0}, Lcom/native/client/ActivityStart$1;-><init>(Lcom/native/client/ActivityStart;)V

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    :goto_0
    return-void

    .line 123
    :cond_1
    const v1, 0x7f0f00aa

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityStart;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0
.end method

.method protected onPause()V
    .locals 1

    .prologue
    .line 164
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onPause()V

    .line 166
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->removerObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 169
    invoke-static {}, Lcom/jirbo/adcolony/AdColony;->pause()V

    .line 170
    return-void
.end method

.method protected onResume()V
    .locals 2

    .prologue
    .line 139
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onResume()V

    .line 141
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, p0}, Lcom/native/client/managers/NotificationManager;->addObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 143
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    .line 144
    .local v0, "sm":Lcom/native/client/managers/SessionManager;
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 146
    invoke-static {}, Lcom/native/client/Utils;->isNetworkConnected()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getPassword()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 147
    :cond_0
    invoke-static {p0}, Lcom/native/client/UpgradeCheckHelper;->checkForUpdate(Lcom/native/client/NativeActivity;)V

    .line 151
    :cond_1
    iget-object v1, p0, Lcom/native/client/ActivityStart;->mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;

    invoke-virtual {v1, p0}, Lcom/mobileapptracker/MobileAppTracker;->setReferralSources(Landroid/app/Activity;)V

    .line 153
    iget-object v1, p0, Lcom/native/client/ActivityStart;->mobileAppTracker:Lcom/mobileapptracker/MobileAppTracker;

    invoke-virtual {v1}, Lcom/mobileapptracker/MobileAppTracker;->measureSession()V

    .line 156
    invoke-static {p0}, Lcom/jirbo/adcolony/AdColony;->resume(Landroid/app/Activity;)V

    .line 158
    invoke-virtual {p0}, Lcom/native/client/ActivityStart;->DoProtocolRegistrationCheck()V

    .line 159
    return-void
.end method

.method protected onStart()V
    .locals 0

    .prologue
    .line 131
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onStart()V

    .line 133
    invoke-direct {p0}, Lcom/native/client/ActivityStart;->initializeMenu()V

    .line 134
    return-void
.end method
