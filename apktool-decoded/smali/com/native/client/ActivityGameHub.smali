.class public Lcom/native/client/ActivityGameHub;
.super Landroid/app/Activity;
.source "ActivityGameHub.java"


# static fields
.field private static final PREFS_NAME:Ljava/lang/String; = "python_game_hub"

.field private static final PREF_SERVER_URL:Ljava/lang/String; = "server_url"

.field private static final REQUEST_PICK_FILE:I = 0x10da


# instance fields
.field private mConnectedServer:Ljava/lang/String;

.field private mFilePathCallback:Landroid/webkit/ValueCallback;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/webkit/ValueCallback",
            "<[",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field private mLegacyFilePathCallback:Landroid/webkit/ValueCallback;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field private mProgress:Landroid/widget/ProgressBar;

.field private mServerAddress:Landroid/widget/EditText;

.field private mStatus:Landroid/widget/TextView;

.field private mWebView:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 32
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/ActivityGameHub;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    invoke-direct {p0}, Lcom/native/client/ActivityGameHub;->connectToServer()V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/ActivityGameHub;)Landroid/widget/TextView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mProgress:Landroid/widget/ProgressBar;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/ActivityGameHub;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mConnectedServer:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/ActivityGameHub;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Ljava/lang/String;

    .prologue
    .line 32
    invoke-direct {p0, p1, p2}, Lcom/native/client/ActivityGameHub;->sameServer(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method static synthetic access$500(Lcom/native/client/ActivityGameHub;)Landroid/webkit/ValueCallback;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    return-object v0
.end method

.method static synthetic access$502(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)Landroid/webkit/ValueCallback;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;
    .param p1, "x1"    # Landroid/webkit/ValueCallback;

    .prologue
    .line 32
    iput-object p1, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    return-object p1
.end method

.method static synthetic access$600(Lcom/native/client/ActivityGameHub;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 32
    invoke-direct {p0}, Lcom/native/client/ActivityGameHub;->launchFilePicker()V

    return-void
.end method

.method static synthetic access$700(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;
    .param p1, "x1"    # Landroid/webkit/ValueCallback;

    .prologue
    .line 32
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGameHub;->openLegacyFileChooser(Landroid/webkit/ValueCallback;)V

    return-void
.end method

.method static synthetic access$800(Lcom/native/client/ActivityGameHub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGameHub;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Ljava/lang/String;
    .param p3, "x3"    # Ljava/lang/String;
    .param p4, "x4"    # Ljava/lang/String;

    .prologue
    .line 32
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/native/client/ActivityGameHub;->startDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private configureWebView()V
    .locals 4

    .prologue
    const/4 v3, 0x0

    const/4 v2, 0x1

    .line 99
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    .line 100
    .local v0, "settings":Landroid/webkit/WebSettings;
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 101
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 102
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setSupportZoom(Z)V

    .line 103
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    .line 104
    invoke-virtual {v0, v3}, Landroid/webkit/WebSettings;->setDisplayZoomControls(Z)V

    .line 105
    invoke-virtual {v0, v3}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 106
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setLoadsImagesAutomatically(Z)V

    .line 107
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setVerticalScrollBarEnabled(Z)V

    .line 108
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v1, v3}, Landroid/webkit/WebView;->setHorizontalScrollBarEnabled(Z)V

    .line 109
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V

    .line 111
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    new-instance v2, Lcom/native/client/ActivityGameHub$4;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityGameHub$4;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 132
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    new-instance v2, Lcom/native/client/ActivityGameHub$5;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityGameHub$5;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 191
    iget-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    new-instance v2, Lcom/native/client/ActivityGameHub$6;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityGameHub$6;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setDownloadListener(Landroid/webkit/DownloadListener;)V

    .line 198
    return-void
.end method

.method private connectToServer()V
    .locals 4

    .prologue
    const v3, 0x7f080170

    .line 203
    :try_start_0
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mServerAddress:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/native/client/ActivityGameHub;->normalizeServerAddress(Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v0

    .line 208
    .local v0, "address":Ljava/lang/String;
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    .line 209
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 218
    .end local v0    # "address":Ljava/lang/String;
    :goto_0
    return-void

    .line 204
    :catch_0
    move-exception v1

    .line 205
    .local v1, "error":Ljava/lang/IllegalArgumentException;
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    goto :goto_0

    .line 212
    .end local v1    # "error":Ljava/lang/IllegalArgumentException;
    .restart local v0    # "address":Ljava/lang/String;
    :cond_0
    iput-object v0, p0, Lcom/native/client/ActivityGameHub;->mConnectedServer:Ljava/lang/String;

    .line 213
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mServerAddress:Landroid/widget/EditText;

    invoke-virtual {v2, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 214
    const-string v2, "python_game_hub"

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3}, Lcom/native/client/ActivityGameHub;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "server_url"

    .line 215
    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 216
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    const v3, 0x7f080174

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 217
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v2, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_0
.end method

.method public static launch(Landroid/app/Activity;)V
    .locals 2
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 46
    if-eqz p0, :cond_0

    .line 47
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/native/client/ActivityGameHub;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 49
    :cond_0
    return-void
.end method

.method private launchFilePicker()V
    .locals 5

    .prologue
    const/4 v4, 0x0

    .line 242
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.GET_CONTENT"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 243
    .local v1, "intent":Landroid/content/Intent;
    const-string v2, "android.intent.category.OPENABLE"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 244
    const-string v2, "*/*"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 246
    const v2, 0x7f080171

    :try_start_0
    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    const/16 v3, 0x10da

    invoke-virtual {p0, v2, v3}, Lcom/native/client/ActivityGameHub;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 258
    :goto_0
    return-void

    .line 247
    :catch_0
    move-exception v0

    .line 248
    .local v0, "error":Landroid/content/ActivityNotFoundException;
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v2, :cond_0

    .line 249
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    invoke-interface {v2, v4}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 250
    iput-object v4, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    .line 252
    :cond_0
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v2, :cond_1

    .line 253
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    invoke-interface {v2, v4}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 254
    iput-object v4, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    .line 256
    :cond_1
    const v2, 0x7f080172

    const/4 v3, 0x1

    invoke-static {p0, v2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    goto :goto_0
.end method

.method private normalizeServerAddress(Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .param p1, "value"    # Ljava/lang/String;

    .prologue
    .line 221
    if-nez p1, :cond_0

    const-string v0, ""

    .line 222
    .local v0, "address":Ljava/lang/String;
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_1

    .line 223
    const-string v3, ""

    .line 238
    :goto_1
    return-object v3

    .line 221
    .end local v0    # "address":Ljava/lang/String;
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 225
    .restart local v0    # "address":Ljava/lang/String;
    :cond_1
    const-string v3, "(?i)^https?://.*"

    invoke-virtual {v0, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    .line 226
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "http://"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 228
    :cond_2
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    .line 229
    .local v2, "uri":Landroid/net/Uri;
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    .line 230
    .local v1, "scheme":Ljava/lang/String;
    if-eqz v1, :cond_4

    const-string v3, "http"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "https"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 231
    :cond_3
    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_4

    .line 232
    invoke-virtual {v2}, Landroid/net/Uri;->getUserInfo()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_4

    invoke-virtual {v2}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_4

    invoke-virtual {v2}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_5

    .line 233
    :cond_4
    new-instance v3, Ljava/lang/IllegalArgumentException;

    const-string v4, "Invalid server URL"

    invoke-direct {v3, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v3

    .line 235
    :cond_5
    const-string v3, "/"

    invoke-virtual {v0, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_6

    .line 236
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_6
    move-object v3, v0

    .line 238
    goto/16 :goto_1
.end method

.method private openLegacyFileChooser(Landroid/webkit/ValueCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 277
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v0, :cond_0

    .line 278
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 280
    :cond_0
    iput-object p1, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    .line 281
    invoke-direct {p0}, Lcom/native/client/ActivityGameHub;->launchFilePicker()V

    .line 282
    return-void
.end method

.method private sameServer(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 9
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "baseAddress"    # Ljava/lang/String;

    .prologue
    const/4 v6, 0x0

    .line 332
    if-eqz p1, :cond_0

    if-nez p2, :cond_1

    .line 341
    :cond_0
    :goto_0
    return v6

    .line 335
    :cond_1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    .line 336
    .local v3, "target":Landroid/net/Uri;
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 337
    .local v0, "base":Landroid/net/Uri;
    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v5

    .line 338
    .local v5, "targetScheme":Ljava/lang/String;
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    .line 339
    .local v2, "baseScheme":Ljava/lang/String;
    invoke-virtual {v3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v4

    .line 340
    .local v4, "targetHost":Ljava/lang/String;
    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v1

    .line 341
    .local v1, "baseHost":Ljava/lang/String;
    if-eqz v5, :cond_0

    if-eqz v2, :cond_0

    if-eqz v4, :cond_0

    if-eqz v1, :cond_0

    .line 342
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 343
    invoke-virtual {v4, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 344
    invoke-virtual {v3}, Landroid/net/Uri;->getPort()I

    move-result v7

    invoke-virtual {v0}, Landroid/net/Uri;->getPort()I

    move-result v8

    if-ne v7, v8, :cond_0

    const/4 v6, 0x1

    goto :goto_0
.end method

.method private startDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 8
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "userAgent"    # Ljava/lang/String;
    .param p3, "contentDisposition"    # Ljava/lang/String;
    .param p4, "mimeType"    # Ljava/lang/String;

    .prologue
    const/4 v7, 0x1

    .line 302
    iget-object v5, p0, Lcom/native/client/ActivityGameHub;->mConnectedServer:Ljava/lang/String;

    invoke-direct {p0, p1, v5}, Lcom/native/client/ActivityGameHub;->sameServer(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_0

    .line 303
    const v5, 0x7f08016d

    invoke-static {p0, v5, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V

    .line 329
    :goto_0
    return-void

    .line 307
    :cond_0
    :try_start_0
    const-string v5, "download"

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityGameHub;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/DownloadManager;

    .line 308
    .local v3, "manager":Landroid/app/DownloadManager;
    if-nez v3, :cond_1

    .line 309
    new-instance v5, Ljava/lang/IllegalStateException;

    const-string v6, "Download service unavailable"

    invoke-direct {v5, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 326
    .end local v3    # "manager":Landroid/app/DownloadManager;
    :catch_0
    move-exception v1

    .line 327
    .local v1, "error":Ljava/lang/Exception;
    const v5, 0x7f08016b

    invoke-static {p0, v5, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V

    goto :goto_0

    .line 311
    .end local v1    # "error":Ljava/lang/Exception;
    .restart local v3    # "manager":Landroid/app/DownloadManager;
    :cond_1
    :try_start_1
    invoke-static {p1, p3, p4}, Landroid/webkit/URLUtil;->guessFileName(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 312
    .local v2, "filename":Ljava/lang/String;
    new-instance v4, Landroid/app/DownloadManager$Request;

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    invoke-direct {v4, v5}, Landroid/app/DownloadManager$Request;-><init>(Landroid/net/Uri;)V

    .line 313
    .local v4, "request":Landroid/app/DownloadManager$Request;
    invoke-virtual {v4, v2}, Landroid/app/DownloadManager$Request;->setTitle(Ljava/lang/CharSequence;)Landroid/app/DownloadManager$Request;

    .line 314
    const v5, 0x7f08016a

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityGameHub;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/app/DownloadManager$Request;->setDescription(Ljava/lang/CharSequence;)Landroid/app/DownloadManager$Request;

    .line 315
    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/app/DownloadManager$Request;->setNotificationVisibility(I)Landroid/app/DownloadManager$Request;

    .line 316
    sget-object v5, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    invoke-virtual {v4, v5, v2}, Landroid/app/DownloadManager$Request;->setDestinationInExternalPublicDir(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;

    .line 317
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v5

    invoke-virtual {v5, p1}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 318
    .local v0, "cookie":Ljava/lang/String;
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_2

    .line 319
    const-string v5, "Cookie"

    invoke-virtual {v4, v5, v0}, Landroid/app/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;

    .line 321
    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_3

    .line 322
    const-string v5, "User-Agent"

    invoke-virtual {v4, v5, p2}, Landroid/app/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;

    .line 324
    :cond_3
    invoke-virtual {v3, v4}, Landroid/app/DownloadManager;->enqueue(Landroid/app/DownloadManager$Request;)J

    .line 325
    const v5, 0x7f08016c

    const/4 v6, 0x1

    invoke-static {p0, v5, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0
.end method


# virtual methods
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 5
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    const/4 v1, 0x0

    .line 286
    const/16 v2, 0x10da

    if-ne p1, v2, :cond_4

    .line 287
    const/4 v2, -0x1

    if-ne p2, v2, :cond_2

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    .line 288
    .local v0, "result":Landroid/net/Uri;
    :goto_0
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v2, :cond_0

    .line 289
    iget-object v3, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    if-nez v0, :cond_3

    move-object v2, v1

    :goto_1
    invoke-interface {v3, v2}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 290
    iput-object v1, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    .line 292
    :cond_0
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v2, :cond_1

    .line 293
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    invoke-interface {v2, v0}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 294
    iput-object v1, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    .line 299
    .end local v0    # "result":Landroid/net/Uri;
    :cond_1
    :goto_2
    return-void

    :cond_2
    move-object v0, v1

    .line 287
    goto :goto_0

    .line 289
    .restart local v0    # "result":Landroid/net/Uri;
    :cond_3
    const/4 v2, 0x1

    new-array v2, v2, [Landroid/net/Uri;

    const/4 v4, 0x0

    aput-object v0, v2, v4

    goto :goto_1

    .line 298
    .end local v0    # "result":Landroid/net/Uri;
    :cond_4
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    goto :goto_2
.end method

.method public onBackPressed()V
    .locals 1

    .prologue
    .line 349
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 350
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 354
    :goto_0
    return-void

    .line 352
    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onBackPressed()V

    goto :goto_0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 53
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 54
    const v2, 0x7f03001b

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->setContentView(I)V

    .line 56
    const v2, 0x7f0f008f

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/EditText;

    iput-object v2, p0, Lcom/native/client/ActivityGameHub;->mServerAddress:Landroid/widget/EditText;

    .line 57
    const v2, 0x7f0f0091

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    .line 58
    const v2, 0x7f0f0092

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ProgressBar;

    iput-object v2, p0, Lcom/native/client/ActivityGameHub;->mProgress:Landroid/widget/ProgressBar;

    .line 59
    const v2, 0x7f0f0093

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/webkit/WebView;

    iput-object v2, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    .line 61
    const v2, 0x7f0f008e

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Lcom/native/client/ActivityGameHub$1;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityGameHub$1;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    const v2, 0x7f0f0090

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityGameHub;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    .line 68
    .local v0, "connectButton":Landroid/widget/Button;
    new-instance v2, Lcom/native/client/ActivityGameHub$2;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityGameHub$2;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mServerAddress:Landroid/widget/EditText;

    new-instance v3, Lcom/native/client/ActivityGameHub$3;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityGameHub$3;-><init>(Lcom/native/client/ActivityGameHub;)V

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 87
    invoke-direct {p0}, Lcom/native/client/ActivityGameHub;->configureWebView()V

    .line 88
    const-string v2, "python_game_hub"

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3}, Lcom/native/client/ActivityGameHub;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "server_url"

    const-string v4, ""

    .line 89
    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 90
    .local v1, "savedAddress":Ljava/lang/String;
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mServerAddress:Landroid/widget/EditText;

    invoke-virtual {v2, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 91
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_0

    .line 92
    invoke-direct {p0}, Lcom/native/client/ActivityGameHub;->connectToServer()V

    .line 96
    :goto_0
    return-void

    .line 94
    :cond_0
    iget-object v2, p0, Lcom/native/client/ActivityGameHub;->mStatus:Landroid/widget/TextView;

    const v3, 0x7f080176

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    goto :goto_0
.end method

.method protected onDestroy()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 358
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v0, :cond_0

    .line 359
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    invoke-interface {v0, v1}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 360
    iput-object v1, p0, Lcom/native/client/ActivityGameHub;->mFilePathCallback:Landroid/webkit/ValueCallback;

    .line 362
    :cond_0
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    if-eqz v0, :cond_1

    .line 363
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    invoke-interface {v0, v1}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 364
    iput-object v1, p0, Lcom/native/client/ActivityGameHub;->mLegacyFilePathCallback:Landroid/webkit/ValueCallback;

    .line 366
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    if-eqz v0, :cond_2

    .line 367
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->stopLoading()V

    .line 368
    iget-object v0, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    .line 369
    iput-object v1, p0, Lcom/native/client/ActivityGameHub;->mWebView:Landroid/webkit/WebView;

    .line 371
    :cond_2
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 372
    return-void
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 263
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGameHub;->openLegacyFileChooser(Landroid/webkit/ValueCallback;)V

    .line 264
    return-void
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;Ljava/lang/String;)V
    .locals 0
    .param p2, "acceptType"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 268
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGameHub;->openLegacyFileChooser(Landroid/webkit/ValueCallback;)V

    .line 269
    return-void
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p2, "acceptType"    # Ljava/lang/String;
    .param p3, "capture"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 273
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGameHub;->openLegacyFileChooser(Landroid/webkit/ValueCallback;)V

    .line 274
    return-void
.end method
