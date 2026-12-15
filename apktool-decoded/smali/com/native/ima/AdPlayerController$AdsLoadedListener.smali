.class Lcom/native/ima/AdPlayerController$AdsLoadedListener;
.super Ljava/lang/Object;
.source "AdPlayerController.java"

# interfaces
.implements Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/ima/AdPlayerController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "AdsLoadedListener"
.end annotation


# instance fields
.field private TAG:Ljava/lang/String;

.field final synthetic this$0:Lcom/native/ima/AdPlayerController;


# direct methods
.method private constructor <init>(Lcom/native/ima/AdPlayerController;)V
    .locals 1

    .prologue
    .line 32
    iput-object p1, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    const-string v0, "AdsLoadedListener"

    iput-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->TAG:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Lcom/native/ima/AdPlayerController;Lcom/native/ima/AdPlayerController$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/native/ima/AdPlayerController;
    .param p2, "x1"    # Lcom/native/ima/AdPlayerController$1;

    .prologue
    .line 32
    invoke-direct {p0, p1}, Lcom/native/ima/AdPlayerController$AdsLoadedListener;-><init>(Lcom/native/ima/AdPlayerController;)V

    return-void
.end method

.method static synthetic access$100(Lcom/native/ima/AdPlayerController$AdsLoadedListener;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    .prologue
    .line 32
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->TAG:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public onAdsManagerLoaded(Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;)V
    .locals 2
    .param p1, "adsManagerLoadedEvent"    # Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;

    .prologue
    .line 38
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->TAG:Ljava/lang/String;

    const-string v1, "in loader"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-interface {p1}, Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;->getAdsManager()Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/ima/AdPlayerController;->access$002(Lcom/native/ima/AdPlayerController;Lcom/google/ads/interactivemedia/v3/api/AdsManager;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    .line 40
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-static {v0}, Lcom/native/ima/AdPlayerController;->access$000(Lcom/native/ima/AdPlayerController;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    move-result-object v0

    new-instance v1, Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;

    invoke-direct {v1, p0}, Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;-><init>(Lcom/native/ima/AdPlayerController$AdsLoadedListener;)V

    invoke-interface {v0, v1}, Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V

    .line 48
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-static {v0}, Lcom/native/ima/AdPlayerController;->access$000(Lcom/native/ima/AdPlayerController;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    move-result-object v0

    new-instance v1, Lcom/native/ima/AdPlayerController$AdsLoadedListener$2;

    invoke-direct {v1, p0}, Lcom/native/ima/AdPlayerController$AdsLoadedListener$2;-><init>(Lcom/native/ima/AdPlayerController$AdsLoadedListener;)V

    invoke-interface {v0, v1}, Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdEventListener(Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;)V

    .line 82
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-static {v0}, Lcom/native/ima/AdPlayerController;->access$000(Lcom/native/ima/AdPlayerController;)Lcom/google/ads/interactivemedia/v3/api/AdsManager;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/ads/interactivemedia/v3/api/AdsManager;->init()V

    .line 83
    return-void
.end method
