.class public Lcom/native/client/NativeWebFragment;
.super Landroid/app/DialogFragment;
.source "NativeWebFragment.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;
.implements Landroid/support/v4/widget/SwipeRefreshLayout$OnRefreshListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;
    }
.end annotation


# static fields
.field public static final FRAGMENT_TAG_CAPTCHA:Ljava/lang/String; = "captcha_window"

.field private static final TAG:Ljava/lang/String; = "NativeWebFragment"


# instance fields
.field private isBCDialog:Z

.field private isCaptchaDialog:Z

.field private isRobuxDialog:Z

.field private isSocialCaptcha:Z

.field private mDefaultUrl:Ljava/lang/String;

.field private mDialogHeight:I

.field private mPlaceId:Ljava/lang/String;

.field private mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

.field private mURLToLoad:Ljava/lang/String;

.field private mUrlBar:Landroid/widget/TextView;

.field private mWebView:Landroid/webkit/WebView;

.field private mWebViewClientEmbedded:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

.field private mWebviewInterface:Lcom/native/client/WebviewInterface;

.field m_downX:F

.field m_downY:F


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 38
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 42
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mUrlBar:Landroid/widget/TextView;

    .line 43
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    .line 44
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mPlaceId:Ljava/lang/String;

    .line 45
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebViewClientEmbedded:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    .line 46
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    .line 47
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    .line 48
    const/4 v0, 0x0

    iput v0, p0, Lcom/native/client/NativeWebFragment;->m_downY:F

    .line 49
    iput v2, p0, Lcom/native/client/NativeWebFragment;->mDialogHeight:I

    .line 50
    iput-boolean v2, p0, Lcom/native/client/NativeWebFragment;->isSocialCaptcha:Z

    .line 51
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mDefaultUrl:Ljava/lang/String;

    .line 52
    iput-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebviewInterface:Lcom/native/client/WebviewInterface;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/NativeWebFragment;)Landroid/support/v4/widget/SwipeRefreshLayout;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    return-object v0
.end method

.method static synthetic access$100(Lcom/native/client/NativeWebFragment;)Landroid/webkit/WebView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/NativeWebFragment;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isSocialCaptcha:Z

    return v0
.end method

.method static synthetic access$300(Lcom/native/client/NativeWebFragment;Ljava/lang/String;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Z

    .prologue
    .line 38
    invoke-direct {p0, p1, p2}, Lcom/native/client/NativeWebFragment;->shouldEnableZoom(Ljava/lang/String;Z)V

    return-void
.end method

.method static synthetic access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mPlaceId:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$402(Lcom/native/client/NativeWebFragment;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 38
    iput-object p1, p0, Lcom/native/client/NativeWebFragment;->mPlaceId:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$500(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    invoke-direct {p0}, Lcom/native/client/NativeWebFragment;->getDialogContext()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/NativeWebFragment;)Landroid/widget/TextView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/NativeWebFragment;

    .prologue
    .line 38
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mUrlBar:Landroid/widget/TextView;

    return-object v0
.end method

.method private getDialogContext()Ljava/lang/String;
    .locals 1

    .prologue
    .line 456
    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isBCDialog:Z

    if-eqz v0, :cond_0

    .line 457
    const-string v0, "buildersClub"

    .line 463
    :goto_0
    return-object v0

    .line 458
    :cond_0
    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isRobuxDialog:Z

    if-eqz v0, :cond_1

    .line 459
    const-string v0, "robux"

    goto :goto_0

    .line 460
    :cond_1
    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isCaptchaDialog:Z

    if-eqz v0, :cond_2

    .line 461
    const-string v0, "captcha"

    goto :goto_0

    .line 463
    :cond_2
    const-string v0, "undefinedWebContext"

    goto :goto_0
.end method

.method private shouldEnableZoom(Ljava/lang/String;Z)V
    .locals 2
    .param p1, "urlString"    # Ljava/lang/String;
    .param p2, "enableOrDisable"    # Z

    .prologue
    .line 265
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSponsoredZoom()Z

    move-result v0

    if-nez v0, :cond_0

    .line 271
    :goto_0
    return-void

    .line 267
    :cond_0
    const-string v0, "sponsored"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 268
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    goto :goto_0

    .line 270
    :cond_1
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v1

    if-nez p2, :cond_2

    const/4 v0, 0x1

    :goto_1
    invoke-virtual {v1, v0}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    goto :goto_1
.end method


# virtual methods
.method public getJavascriptInterface()Lcom/native/client/WebviewInterface;
    .locals 1

    .prologue
    .line 471
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebviewInterface:Lcom/native/client/WebviewInterface;

    return-object v0
.end method

.method public goBack()Z
    .locals 2

    .prologue
    const/4 v0, 0x0

    .line 420
    iget-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v1}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 421
    iget-object v1, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v1}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lcom/native/client/NativeWebFragment;->shouldEnableZoom(Ljava/lang/String;Z)V

    .line 422
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 423
    const/4 v0, 0x1

    .line 425
    :cond_0
    return v0
.end method

.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 2
    .param p1, "notificationId"    # I
    .param p2, "userParams"    # Landroid/os/Bundle;

    .prologue
    .line 387
    packed-switch p1, :pswitch_data_0

    .line 401
    :cond_0
    :goto_0
    return-void

    .line 389
    :pswitch_0
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->reload()V

    goto :goto_0

    .line 392
    :pswitch_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableSetWebViewBlankOnLogout()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 394
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    const-string v1, "about:blank"

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_0

    .line 387
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public launchGameFromIntent(Ljava/lang/String;)V
    .locals 4
    .param p1, "placeID"    # Ljava/lang/String;

    .prologue
    .line 431
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "--place?id="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 432
    .local v0, "gameDetailsUrl":Ljava/lang/String;
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "games/start?placeid="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 433
    .local v1, "placeLaunchUrl":Ljava/lang/String;
    iget-object v2, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/native/client/NativeWebFragment;->mWebViewClientEmbedded:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    iget-object v3, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v2, v3, v1}, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    .line 434
    :cond_0
    return-void
.end method

.method public loadDefaultUrl()V
    .locals 2

    .prologue
    .line 441
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mDefaultUrl:Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 442
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    iget-object v1, p0, Lcom/native/client/NativeWebFragment;->mDefaultUrl:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 443
    :cond_0
    return-void
.end method

.method public loadURL(Ljava/lang/String;)V
    .locals 1
    .param p1, "url"    # Ljava/lang/String;

    .prologue
    .line 411
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    if-nez v0, :cond_0

    .line 412
    iput-object p1, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    .line 416
    :goto_0
    return-void

    .line 414
    :cond_0
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 12
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 277
    const v7, 0x7f030062

    const/4 v8, 0x0

    invoke-virtual {p1, v7, p2, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v6

    .line 279
    .local v6, "view":Landroid/view/View;
    const v7, 0x7f0f0155

    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mUrlBar:Landroid/widget/TextView;

    .line 281
    new-instance v7, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    const/4 v8, 0x0

    invoke-direct {v7, p0, v8}, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;-><init>(Lcom/native/client/NativeWebFragment;Lcom/native/client/NativeWebFragment$1;)V

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebViewClientEmbedded:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    .line 282
    const v7, 0x7f0f0157

    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/webkit/WebView;

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    .line 283
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    iget-object v8, p0, Lcom/native/client/NativeWebFragment;->mWebViewClientEmbedded:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    invoke-virtual {v7, v8}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 284
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    const/4 v8, 0x1

    invoke-virtual {v7, v8}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 285
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    invoke-static {}, Lcom/native/client/NativeSettings;->userAgent()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 286
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    const/4 v8, -0x1

    invoke-virtual {v7, v8}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    .line 287
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    const/4 v8, 0x0

    invoke-virtual {v7, v8}, Landroid/webkit/WebView;->setHorizontalScrollBarEnabled(Z)V

    .line 288
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    const/4 v8, 0x0

    invoke-virtual {v7, v8}, Landroid/webkit/WebView;->setVerticalScrollBarEnabled(Z)V

    .line 291
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    invoke-virtual {v7}, Landroid/webkit/WebSettings;->getUserAgentString()Ljava/lang/String;

    move-result-object v4

    .line 292
    .local v4, "tempUA":Ljava/lang/String;
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    const/4 v8, 0x0

    invoke-virtual {v7, v8}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 293
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    invoke-virtual {v7}, Landroid/webkit/WebSettings;->getUserAgentString()Ljava/lang/String;

    move-result-object v2

    .line 294
    .local v2, "defaultUA":Ljava/lang/String;
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v7}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v7

    invoke-virtual {v7, v4}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 295
    const/4 v5, 0x0

    .line 296
    .local v5, "useCompat":Z
    const-string v7, "Chrome/"

    invoke-virtual {v2, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_0

    .line 297
    const/4 v5, 0x1

    .line 299
    :cond_0
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    if-eqz v7, :cond_3

    .line 300
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    iget-object v8, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    invoke-virtual {v7, v8}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 302
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    const-string v8, "more_phone.html"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_1

    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    const-string v8, "more.html"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_2

    .line 303
    :cond_1
    new-instance v7, Lcom/native/client/WebviewInterface;

    invoke-virtual {p0}, Lcom/native/client/NativeWebFragment;->getActivity()Landroid/app/Activity;

    move-result-object v8

    iget-object v9, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-direct {v7, v8, v5, v9}, Lcom/native/client/WebviewInterface;-><init>(Landroid/app/Activity;ZLandroid/webkit/WebView;)V

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebviewInterface:Lcom/native/client/WebviewInterface;

    .line 304
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    iget-object v8, p0, Lcom/native/client/NativeWebFragment;->mWebviewInterface:Lcom/native/client/WebviewInterface;

    const-string v9, "interface"

    invoke-virtual {v7, v8, v9}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 307
    :cond_2
    const/4 v7, 0x0

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mURLToLoad:Ljava/lang/String;

    .line 310
    :cond_3
    const v7, 0x7f0f0156

    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/support/v4/widget/SwipeRefreshLayout;

    iput-object v7, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    .line 311
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    invoke-virtual {v7, p0}, Landroid/support/v4/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroid/support/v4/widget/SwipeRefreshLayout$OnRefreshListener;)V

    .line 312
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    const/4 v8, 0x4

    new-array v8, v8, [I

    fill-array-data v8, :array_0

    invoke-virtual {v7, v8}, Landroid/support/v4/widget/SwipeRefreshLayout;->setColorSchemeResources([I)V

    .line 319
    invoke-virtual {p0}, Lcom/native/client/NativeWebFragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    .line 320
    .local v0, "args":Landroid/os/Bundle;
    if-eqz v0, :cond_5

    .line 322
    const-string v7, "showRobux"

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_7

    .line 324
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v3

    .line 325
    .local v3, "sm":Lcom/native/client/managers/SessionManager;
    invoke-virtual {p0}, Lcom/native/client/NativeWebFragment;->getDialog()Landroid/app/Dialog;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Current Balance: R$ "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    move-result-object v9

    invoke-virtual {v3}, Lcom/native/client/managers/SessionManager;->getRobuxBalance()I

    move-result v10

    int-to-long v10, v10

    invoke-virtual {v9, v10, v11}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 326
    const/4 v7, 0x1

    iput-boolean v7, p0, Lcom/native/client/NativeWebFragment;->isRobuxDialog:Z

    .line 337
    .end local v3    # "sm":Lcom/native/client/managers/SessionManager;
    :cond_4
    :goto_0
    const-string v7, "dialogHeight"

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v7

    iput v7, p0, Lcom/native/client/NativeWebFragment;->mDialogHeight:I

    .line 338
    const-string v7, "enablePullToRefresh"

    const/4 v8, 0x1

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-nez v7, :cond_5

    .line 339
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mRefreshLayout:Landroid/support/v4/widget/SwipeRefreshLayout;

    const/4 v8, 0x0

    invoke-virtual {v7, v8}, Landroid/support/v4/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 342
    :cond_5
    iget-object v8, p0, Lcom/native/client/NativeWebFragment;->mUrlBar:Landroid/widget/TextView;

    invoke-static {}, Lcom/native/client/NativeSettings;->isInternalBuild()Z

    move-result v7

    if-eqz v7, :cond_9

    const/4 v7, 0x0

    :goto_1
    invoke-virtual {v8, v7}, Landroid/widget/TextView;->setVisibility(I)V

    .line 344
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    .line 346
    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrl()Ljava/lang/String;

    move-result-object v1

    .line 348
    .local v1, "baseUrl":Ljava/lang/String;
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x13

    if-lt v7, v8, :cond_6

    .line 349
    iget-object v7, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    const/4 v7, 0x1

    invoke-static {v7}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    .line 356
    :cond_6
    return-object v6

    .line 328
    .end local v1    # "baseUrl":Ljava/lang/String;
    :cond_7
    const-string v7, "showBC"

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_8

    .line 329
    const/4 v7, 0x1

    iput-boolean v7, p0, Lcom/native/client/NativeWebFragment;->isBCDialog:Z

    goto :goto_0

    .line 330
    :cond_8
    const-string v7, "showCaptcha"

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_4

    .line 331
    const/4 v7, 0x1

    iput-boolean v7, p0, Lcom/native/client/NativeWebFragment;->isCaptchaDialog:Z

    .line 332
    const-string v7, "isSocial"

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_4

    .line 333
    const/4 v7, 0x1

    iput-boolean v7, p0, Lcom/native/client/NativeWebFragment;->isSocialCaptcha:Z

    goto :goto_0

    .line 342
    :cond_9
    const/16 v7, 0x8

    goto :goto_1

    .line 312
    :array_0
    .array-data 4
        0x7f0e0010
        0x7f0e0010
        0x7f0e0093
        0x7f0e0093
    .end array-data
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 447
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 448
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-nez v0, :cond_1

    .line 450
    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isBCDialog:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isRobuxDialog:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/NativeWebFragment;->isCaptchaDialog:Z

    if-eqz v0, :cond_1

    .line 451
    :cond_0
    invoke-direct {p0}, Lcom/native/client/NativeWebFragment;->getDialogContext()Ljava/lang/String;

    move-result-object v0

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 1

    .prologue
    .line 379
    invoke-super {p0}, Landroid/app/DialogFragment;->onPause()V

    .line 381
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->removerObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 382
    return-void
.end method

.method public onRefresh()V
    .locals 1

    .prologue
    .line 406
    iget-object v0, p0, Lcom/native/client/NativeWebFragment;->mWebView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->reload()V

    .line 407
    return-void
.end method

.method public onResume()V
    .locals 3

    .prologue
    .line 362
    invoke-super {p0}, Landroid/app/DialogFragment;->onResume()V

    .line 364
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, p0}, Lcom/native/client/managers/NotificationManager;->addObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 366
    invoke-virtual {p0}, Lcom/native/client/NativeWebFragment;->getDialog()Landroid/app/Dialog;

    move-result-object v1

    if-eqz v1, :cond_0

    iget v1, p0, Lcom/native/client/NativeWebFragment;->mDialogHeight:I

    if-eqz v1, :cond_0

    .line 369
    invoke-virtual {p0}, Lcom/native/client/NativeWebFragment;->getDialog()Landroid/app/Dialog;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 370
    .local v0, "window":Landroid/view/Window;
    const/4 v1, -0x2

    iget v2, p0, Lcom/native/client/NativeWebFragment;->mDialogHeight:I

    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 372
    .end local v0    # "window":Landroid/view/Window;
    :cond_0
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1, "outState"    # Landroid/os/Bundle;

    .prologue
    .line 469
    return-void
.end method

.method public setDefaultUrl(Ljava/lang/String;)V
    .locals 0
    .param p1, "def"    # Ljava/lang/String;

    .prologue
    .line 437
    iput-object p1, p0, Lcom/native/client/NativeWebFragment;->mDefaultUrl:Ljava/lang/String;

    .line 438
    return-void
.end method
