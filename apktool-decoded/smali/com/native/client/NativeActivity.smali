.class public Lcom/native/client/NativeActivity;
.super Landroid/support/v7/app/AppCompatActivity;
.source "NativeActivity.java"


# static fields
.field protected static final LAST_APP_VERSION_KEY:Ljava/lang/String; = "last_version_code"

.field protected static final TAG:Ljava/lang/String; = "NativeActivity"

.field protected static final WEBVIEW_URL_KEY:Ljava/lang/String; = "webview_url"

.field protected static referenceCount:I


# instance fields
.field private mOfflineDemo:Z

.field protected mStoreMgr:Lcom/native/client/StoreManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 24
    const/4 v0, 0x0

    sput v0, Lcom/native/client/NativeActivity;->referenceCount:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 20
    invoke-direct {p0}, Landroid/support/v7/app/AppCompatActivity;-><init>()V

    .line 25
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    .line 27
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/native/client/NativeActivity;->mStoreMgr:Lcom/native/client/StoreManager;

    return-void
.end method

.method private hideCaptchaCommon()V
    .locals 4

    .prologue
    .line 263
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    const-string v3, "captcha_window"

    invoke-virtual {v2, v3}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 264
    .local v0, "fragWeb":Landroid/app/Fragment;
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 266
    .local v1, "ft":Landroid/app/FragmentTransaction;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Fragment;->isVisible()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 268
    invoke-virtual {v1, v0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 269
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    .line 271
    :cond_0
    return-void
.end method


# virtual methods
.method public getStoreManager()Lcom/native/client/StoreManager;
    .locals 1

    .prologue
    .line 231
    iget-object v0, p0, Lcom/native/client/NativeActivity;->mStoreMgr:Lcom/native/client/StoreManager;

    return-object v0
.end method

.method public hideCaptcha()V
    .locals 2

    .prologue
    .line 274
    invoke-direct {p0}, Lcom/native/client/NativeActivity;->hideCaptchaCommon()V

    .line 277
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, p0, v1}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;Z)V

    .line 278
    return-void
.end method

.method public hideSocialCaptcha()V
    .locals 2

    .prologue
    .line 281
    invoke-direct {p0}, Lcom/native/client/NativeActivity;->hideCaptchaCommon()V

    .line 282
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/native/client/SocialManager;->facebookSignupStart(Landroid/os/Bundle;)V

    .line 283
    return-void
.end method

.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 6
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    .line 181
    iget-boolean v2, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-eqz v2, :cond_0

    .line 182
    invoke-super {p0, p1, p2, p3}, Landroid/support/v7/app/AppCompatActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 217
    :goto_0
    return-void

    .line 186
    :cond_0
    iget-object v2, p0, Lcom/native/client/NativeActivity;->mStoreMgr:Lcom/native/client/StoreManager;

    invoke-virtual {v2, p1, p2, p3}, Lcom/native/client/StoreManager;->handleActivityResult(IILandroid/content/Intent;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 190
    const/16 v2, 0x3dd

    if-ne p1, v2, :cond_3

    .line 191
    const/4 v2, -0x1

    if-ne p2, v2, :cond_2

    .line 192
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->hideCaptcha()V

    .line 210
    :cond_1
    :goto_1
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 211
    .local v0, "handler":Landroid/os/Handler;
    new-instance v2, Lcom/native/client/NativeActivity$1;

    invoke-direct {v2, p0}, Lcom/native/client/NativeActivity$1;-><init>(Lcom/native/client/NativeActivity;)V

    const-wide/16 v4, 0xfa0

    invoke-virtual {v0, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 196
    .end local v0    # "handler":Landroid/os/Handler;
    :cond_2
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    const-string v3, "login_window"

    invoke-virtual {v2, v3}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    check-cast v1, Lcom/native/client/FragmentLogin;

    .line 197
    .local v1, "login":Lcom/native/client/FragmentLogin;
    if-eqz v1, :cond_1

    .line 198
    invoke-virtual {v1}, Lcom/native/client/FragmentLogin;->stopLoginActivity()V

    goto :goto_1

    .line 203
    .end local v1    # "login":Lcom/native/client/FragmentLogin;
    :cond_3
    invoke-super {p0, p1, p2, p3}, Landroid/support/v7/app/AppCompatActivity;->onActivityResult(IILandroid/content/Intent;)V

    goto :goto_1

    .line 206
    :cond_4
    const-string v2, "NativeActivity"

    const-string v3, "onActivityResult handled by Store Manager"

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v1, 0x0

    .line 32
    invoke-super {p0, p1}, Landroid/support/v7/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    .line 33
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    .line 34
    .local v0, "launchIntent":Landroid/content/Intent;
    if-eqz v0, :cond_0

    const-string v2, "native_offline_demo"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    .line 36
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 37
    const/4 v1, 0x7

    invoke-virtual {p0, v1}, Lcom/native/client/NativeActivity;->setRequestedOrientation(I)V

    .line 41
    :goto_0
    iget-boolean v1, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-nez v1, :cond_1

    .line 42
    invoke-static {p0}, Lcom/native/client/http/HttpAgent;->onCreate(Landroid/content/Context;)V

    .line 44
    :cond_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableUtilsAlertFix()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 45
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v1

    invoke-virtual {v1, p0}, Lcom/native/client/NativeApplication;->setCurrentActivity(Lcom/native/client/NativeActivity;)V

    .line 47
    :cond_2
    return-void

    .line 39
    :cond_3
    const/4 v1, 0x6

    invoke-virtual {p0, v1}, Lcom/native/client/NativeActivity;->setRequestedOrientation(I)V

    goto :goto_0
.end method

.method protected onDestroy()V
    .locals 0

    .prologue
    .line 51
    invoke-super {p0}, Landroid/support/v7/app/AppCompatActivity;->onDestroy()V

    .line 52
    return-void
.end method

.method public onLoginCaptchaSolved()V
    .locals 4

    .prologue
    .line 164
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    const-string v3, "captcha_window"

    invoke-virtual {v2, v3}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 165
    .local v0, "fragWeb":Landroid/app/Fragment;
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 167
    .local v1, "ft":Landroid/app/FragmentTransaction;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Fragment;->isVisible()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 170
    invoke-virtual {v1, v0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 171
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 174
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, p0, v3}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;Z)V

    .line 176
    :cond_0
    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 0
    .param p1, "n"    # Landroid/content/Intent;

    .prologue
    .line 134
    invoke-virtual {p0, p1}, Lcom/native/client/NativeActivity;->setIntent(Landroid/content/Intent;)V

    .line 135
    invoke-super {p0, p1}, Landroid/support/v7/app/AppCompatActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 136
    return-void
.end method

.method protected onPause()V
    .locals 4

    .prologue
    .line 105
    iget-boolean v1, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-nez v1, :cond_0

    .line 106
    sget-object v1, Lcom/native/client/NativeSettings;->mKeyValues:Landroid/content/SharedPreferences;

    const-string v2, "webview_url"

    const-string v3, ""

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 107
    .local v0, "url":Ljava/lang/String;
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getCacheDir()Ljava/io/File;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/native/client/http/HttpAgent;->onPause(Ljava/io/File;Ljava/lang/String;)V

    .line 109
    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Lcom/native/client/NativeActivity;->setIntent(Landroid/content/Intent;)V

    .line 112
    .end local v0    # "url":Ljava/lang/String;
    :cond_0
    invoke-super {p0}, Landroid/support/v7/app/AppCompatActivity;->onPause()V

    .line 113
    return-void
.end method

.method protected onResume()V
    .locals 1

    .prologue
    .line 118
    invoke-super {p0}, Landroid/support/v7/app/AppCompatActivity;->onResume()V

    .line 120
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableUtilsAlertFix()Z

    move-result v0

    if-nez v0, :cond_0

    .line 121
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/NativeApplication;->setCurrentActivity(Lcom/native/client/NativeActivity;)V

    .line 123
    :cond_0
    iget-boolean v0, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-nez v0, :cond_1

    .line 124
    invoke-static {}, Lcom/native/client/http/HttpAgent;->onResume()V

    .line 125
    iget-object v0, p0, Lcom/native/client/NativeActivity;->mStoreMgr:Lcom/native/client/StoreManager;

    invoke-virtual {v0}, Lcom/native/client/StoreManager;->handleActivityResume()V

    .line 128
    :cond_1
    return-void
.end method

.method protected onStart()V
    .locals 4

    .prologue
    .line 57
    invoke-super {p0}, Landroid/support/v7/app/AppCompatActivity;->onStart()V

    .line 59
    iget-boolean v2, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-eqz v2, :cond_0

    .line 80
    :goto_0
    return-void

    .line 62
    :cond_0
    sget v2, Lcom/native/client/NativeActivity;->referenceCount:I

    add-int/lit8 v3, v2, 0x1

    sput v3, Lcom/native/client/NativeActivity;->referenceCount:I

    if-nez v2, :cond_1

    .line 64
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 65
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v2, "NATIVECrash"

    const/4 v3, 0x1

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 66
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 68
    .end local v0    # "editor":Landroid/content/SharedPreferences$Editor;
    :cond_1
    invoke-static {p0}, Lcom/native/client/StoreManager;->getStoreManager(Landroid/content/Context;)Lcom/native/client/StoreManager;

    move-result-object v2

    iput-object v2, p0, Lcom/native/client/NativeActivity;->mStoreMgr:Lcom/native/client/StoreManager;

    .line 71
    :try_start_0
    const-string v2, "3QYHHVKPXQPP3BJV7CTP"

    invoke-static {p0, v2}, Lcom/flurry/android/FlurryAgent;->init(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    invoke-static {p0}, Lcom/flurry/android/FlurryAgent;->onStartSession(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    :goto_1
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->writeLastVersionCode()V

    .line 78
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/native/client/NativeService;

    invoke-direct {v1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 79
    .local v1, "intent":Landroid/content/Intent;
    invoke-virtual {p0, v1}, Lcom/native/client/NativeActivity;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    .line 73
    .end local v1    # "intent":Landroid/content/Intent;
    :catch_0
    move-exception v2

    goto :goto_1
.end method

.method protected onStop()V
    .locals 2

    .prologue
    .line 85
    iget-boolean v1, p0, Lcom/native/client/NativeActivity;->mOfflineDemo:Z

    if-nez v1, :cond_0

    .line 87
    :try_start_0
    invoke-static {p0}, Lcom/flurry/android/FlurryAgent;->onEndSession(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    :goto_0
    invoke-static {}, Lcom/native/client/http/HttpAgent;->onStop()V

    .line 92
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 93
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    sget v1, Lcom/native/client/NativeActivity;->referenceCount:I

    add-int/lit8 v1, v1, -0x1

    sput v1, Lcom/native/client/NativeActivity;->referenceCount:I

    if-nez v1, :cond_0

    .line 94
    const-string v1, "NATIVECrash"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 95
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 99
    .end local v0    # "editor":Landroid/content/SharedPreferences$Editor;
    :cond_0
    invoke-super {p0}, Landroid/support/v7/app/AppCompatActivity;->onStop()V

    .line 100
    return-void

    .line 88
    :catch_0
    move-exception v1

    goto :goto_0
.end method

.method public onTrimMemory(I)V
    .locals 1
    .param p1, "level"    # I

    .prologue
    .line 142
    invoke-super {p0, p1}, Landroid/support/v7/app/AppCompatActivity;->onTrimMemory(I)V

    .line 143
    const-string v0, "NativeActivity"

    invoke-static {v0, p1}, Lcom/native/client/NativeApplication;->logTrimMemory(Ljava/lang/String;I)V

    .line 144
    return-void
.end method

.method public showBannedAccountMessage(Landroid/os/Bundle;)V
    .locals 3
    .param p1, "args"    # Landroid/os/Bundle;

    .prologue
    .line 224
    new-instance v0, Lcom/native/client/FragmentBannedAccount;

    invoke-direct {v0}, Lcom/native/client/FragmentBannedAccount;-><init>()V

    .line 225
    .local v0, "fragment":Lcom/native/client/FragmentBannedAccount;
    invoke-virtual {v0, p1}, Lcom/native/client/FragmentBannedAccount;->setArguments(Landroid/os/Bundle;)V

    .line 226
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "banned_window"

    invoke-virtual {v0, v1, v2}, Lcom/native/client/FragmentBannedAccount;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    .line 227
    return-void
.end method

.method public showCaptcha(Z)V
    .locals 3
    .param p1, "isSocial"    # Z

    .prologue
    .line 250
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 251
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/native/client/ReCaptchaActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 252
    .local v0, "intent":Landroid/content/Intent;
    const-string v1, "USERNAME_EXTRA"

    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 253
    const-string v1, "ACTION_EXTRA"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 254
    const/16 v1, 0x3dd

    invoke-virtual {p0, v0, v1}, Lcom/native/client/NativeActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 259
    .end local v0    # "intent":Landroid/content/Intent;
    :goto_0
    return-void

    .line 257
    :cond_0
    invoke-virtual {p0, p1}, Lcom/native/client/NativeActivity;->showWebCaptcha(Z)V

    goto :goto_0
.end method

.method public showWebCaptcha(Z)V
    .locals 5
    .param p1, "isSocial"    # Z

    .prologue
    const/4 v4, 0x1

    .line 235
    new-instance v1, Lcom/native/client/NativeWebFragment;

    invoke-direct {v1}, Lcom/native/client/NativeWebFragment;-><init>()V

    .line 237
    .local v1, "fragment":Lcom/native/client/NativeWebFragment;
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 238
    .local v0, "args":Landroid/os/Bundle;
    const-string v3, "showCaptcha"

    invoke-virtual {v0, v3, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 239
    const-string v3, "isSocial"

    invoke-virtual {v0, v3, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 240
    invoke-virtual {v1, v0}, Lcom/native/client/NativeWebFragment;->setArguments(Landroid/os/Bundle;)V

    .line 242
    invoke-static {}, Lcom/native/client/NativeSettings;->captchaUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    .line 243
    invoke-virtual {v1}, Lcom/native/client/NativeWebFragment;->getTheme()I

    move-result v3

    invoke-virtual {v1, v4, v3}, Lcom/native/client/NativeWebFragment;->setStyle(II)V

    .line 244
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v3

    invoke-virtual {v3}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v2

    .line 245
    .local v2, "ft":Landroid/app/FragmentTransaction;
    const-string v3, "captcha_window"

    invoke-virtual {v2, v1, v3}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 246
    invoke-virtual {v2}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    .line 247
    return-void
.end method

.method protected writeLastVersionCode()V
    .locals 5

    .prologue
    .line 149
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 151
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const/4 v1, -0x1

    .line 153
    .local v1, "versionCode":I
    :try_start_0
    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {p0}, Lcom/native/client/NativeActivity;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v2

    iget v1, v2, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    :goto_0
    const-string v2, "last_version_code"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 159
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 160
    return-void

    .line 154
    :catch_0
    move-exception v2

    goto :goto_0
.end method
