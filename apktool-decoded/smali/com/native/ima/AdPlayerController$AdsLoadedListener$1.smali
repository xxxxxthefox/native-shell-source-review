.class Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;
.super Ljava/lang/Object;
.source "AdPlayerController.java"

# interfaces
.implements Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/ima/AdPlayerController$AdsLoadedListener;->onAdsManagerLoaded(Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/ima/AdPlayerController$AdsLoadedListener;


# direct methods
.method constructor <init>(Lcom/native/ima/AdPlayerController$AdsLoadedListener;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    .prologue
    .line 40
    iput-object p1, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;->this$1:Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAdError(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;)V
    .locals 3
    .param p1, "adErrorEvent"    # Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;

    .prologue
    .line 43
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;->this$1:Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    invoke-static {v0}, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->access$100(Lcom/native/ima/AdPlayerController$AdsLoadedListener;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Error loading ad: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-interface {p1}, Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;->getError()Lcom/google/ads/interactivemedia/v3/api/AdError;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    iget-object v0, p0, Lcom/native/ima/AdPlayerController$AdsLoadedListener$1;->this$1:Lcom/native/ima/AdPlayerController$AdsLoadedListener;

    iget-object v0, v0, Lcom/native/ima/AdPlayerController$AdsLoadedListener;->this$0:Lcom/native/ima/AdPlayerController;

    invoke-static {v0}, Lcom/native/ima/AdPlayerController;->access$200(Lcom/native/ima/AdPlayerController;)V

    .line 45
    return-void
.end method
