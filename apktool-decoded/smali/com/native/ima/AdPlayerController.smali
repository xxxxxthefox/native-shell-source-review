.class public Lcom/native/ima/AdPlayerController;
.super Ljava/lang/Object;
.source "AdPlayerController.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/ima/AdPlayerController$AdsLoadedListener;
    }
.end annotation


# instance fields
.field private TAG:Ljava/lang/String;

.field private mAdDisplayContainer:Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

.field private mAdPlayer:Lcom/native/ima/AdPlayer;

.field private mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

.field private mAdsManager:Lcom/google/ads/interactivemedia/v3/api/AdsManager;

.field private mCurrentAdTagUrl:Ljava/lang/String;

.field private mImaSdkFactory:Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

.field private mIsAdPlaying:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/native/ima/AdPlayer;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "adPlayer"    # Lcom/native/ima/AdPlayer;
    .param p3, "language"    # Ljava/lang/String;

    .prologue
    .line 86
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    const-string v1, "RbxIMA_Controller"

    iput-object v1, p0, Lcom/native/ima/AdPlayerController;->TAG:Ljava/lang/String;

    .line 87
    iput-object p2, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    .line 88
    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/native/ima/AdPlayerController;->mIsAdPlaying:Z

    .line 90
    new-instance v0, Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;

    invoke-direct {v0}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;-><init>()V

    .line 91
    .local v0, "imaSdkSettings":Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;
    invoke-virtual {v0, p3}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;->setLanguage(Ljava/lang/String;)V

    .line 92
    invoke-static {}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->getInstance()Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

    move-result-object v1

    iput-object v1, p0, Lcom/native/ima/AdPlayerController;->mImaSdkFactory:Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

    .line 93
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mImaSdkFactory:Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

    invoke-virtual {v1, p1, v0}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsLoader(Landroid/content/Context;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;)Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    move-result-object v1

    iput-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    .line 95
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    new-instance v2, Lcom/native/ima/AdPlayerController$1;

    invoke-direct {v2, p0}, Lcom/native/ima/AdPlayerController$1;-><init>(Lcom/native/ima/AdPlayerController;)V

    invoke-interface {v1, v2}, Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V

    .line 103
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    new-instance v2, Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lcom/native/ima/AdPlayerController$AdsLoadedListener;-><init>(Lcom/native/ima/AdPlayerController;Lcom/native/ima/AdPlayerController$1;)V

    invoke-interface {v1, v2}, Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdsLoadedListener(Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;)V

    .line 106
    return-void
.end method

.method static synthetic access$000(Lcom/native/ima/AdPlayerController;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;
    .locals 1
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;

    .prologue
    .line 21
    iget-object v0, p0, Lcom/native/ima/AdPlayerController;->mAdsManager:Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    return-object v0
.end method

.method static synthetic access$002(Lcom/native/ima/AdPlayerController;Lcom/google/ads/interactivemedia/v3/api/AdsManager;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;
    .locals 0
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;
    .param p1, "x1"    # Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    .prologue
    .line 21
    iput-object p1, p0, Lcom/native/ima/AdPlayerController;->mAdsManager:Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    return-object p1
.end method

.method static synthetic access$200(Lcom/native/ima/AdPlayerController;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;

    .prologue
    .line 21
    invoke-direct {p0}, Lcom/native/ima/AdPlayerController;->resumeContent()V

    return-void
.end method

.method static synthetic access$300(Lcom/native/ima/AdPlayerController;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;

    .prologue
    .line 21
    invoke-direct {p0}, Lcom/native/ima/AdPlayerController;->pauseContent()V

    return-void
.end method

.method static synthetic access$402(Lcom/native/ima/AdPlayerController;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;
    .param p1, "x1"    # Z

    .prologue
    .line 21
    iput-boolean p1, p0, Lcom/native/ima/AdPlayerController;->mIsAdPlaying:Z

    return p1
.end method

.method static synthetic access$500(Lcom/native/ima/AdPlayerController;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController;

    .prologue
    .line 21
    iget-object v0, p0, Lcom/native/ima/AdPlayerController;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method private pauseContent()V
    .locals 1

    .prologue
    .line 109
    iget-object v0, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    invoke-virtual {v0}, Lcom/native/ima/AdPlayer;->pauseContentForAdPlayback()V

    .line 110
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/ima/AdPlayerController;->mIsAdPlaying:Z

    .line 111
    return-void
.end method

.method private resumeContent()V
    .locals 1

    .prologue
    .line 114
    iget-object v0, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    invoke-virtual {v0}, Lcom/native/ima/AdPlayer;->resumeContentAfterAdPlayback()V

    .line 115
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/ima/AdPlayerController;->mIsAdPlaying:Z

    .line 116
    return-void
.end method


# virtual methods
.method public requestAndPlayAds()V
    .locals 3

    .prologue
    .line 120
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mCurrentAdTagUrl:Ljava/lang/String;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mCurrentAdTagUrl:Ljava/lang/String;

    const-string v2, ""

    if-ne v1, v2, :cond_1

    .line 121
    :cond_0
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->TAG:Ljava/lang/String;

    const-string v2, "No VAST ad tag URL specified"

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    invoke-direct {p0}, Lcom/native/ima/AdPlayerController;->resumeContent()V

    .line 144
    :goto_0
    return-void

    .line 127
    :cond_1
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsManager:Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    if-eqz v1, :cond_2

    .line 128
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsManager:Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    invoke-interface {v1}, Lcom/google/ads/interactivemedia/v3/api/AdsManager;->destroy()V

    .line 130
    :cond_2
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    invoke-interface {v1}, Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->contentComplete()V

    .line 132
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mImaSdkFactory:Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

    invoke-virtual {v1}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

    move-result-object v1

    iput-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdDisplayContainer:Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

    .line 133
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdDisplayContainer:Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

    iget-object v2, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    invoke-virtual {v2}, Lcom/native/ima/AdPlayer;->getVideoAdPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setPlayer(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;)V

    .line 134
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdDisplayContainer:Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

    iget-object v2, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    invoke-virtual {v2}, Lcom/native/ima/AdPlayer;->getAdUiContainer()Landroid/view/ViewGroup;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setAdContainer(Landroid/view/ViewGroup;)V

    .line 137
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mImaSdkFactory:Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;

    invoke-virtual {v1}, Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsRequest()Lcom/google/ads/interactivemedia/v3/api/AdsRequest;

    move-result-object v0

    .line 138
    .local v0, "request":Lcom/google/ads/interactivemedia/v3/api/AdsRequest;
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mCurrentAdTagUrl:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdTagUrl(Ljava/lang/String;)V

    .line 139
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdDisplayContainer:Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;

    invoke-interface {v0, v1}, Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdDisplayContainer(Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;)V

    .line 140
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdPlayer:Lcom/native/ima/AdPlayer;

    invoke-virtual {v1}, Lcom/native/ima/AdPlayer;->getContentProgressProvider()Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setContentProgressProvider(Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;)V

    .line 143
    iget-object v1, p0, Lcom/native/ima/AdPlayerController;->mAdsLoader:Lcom/google/ads/interactivemedia/v3/api/AdsLoader;

    invoke-interface {v1, v0}, Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->requestAds(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;)V

    goto :goto_0
.end method

.method public setAdTagUrl(Ljava/lang/String;)V
    .locals 0
    .param p1, "adTagUrl"    # Ljava/lang/String;

    .prologue
    .line 147
    iput-object p1, p0, Lcom/native/ima/AdPlayerController;->mCurrentAdTagUrl:Ljava/lang/String;

    .line 148
    return-void
.end method
