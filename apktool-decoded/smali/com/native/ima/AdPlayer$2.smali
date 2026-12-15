.class Lcom/native/ima/AdPlayer$2;
.super Ljava/lang/Object;
.source "AdPlayer.java"

# interfaces
.implements Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/ima/AdPlayer;->init()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/ima/AdPlayer;


# direct methods
.method constructor <init>(Lcom/native/ima/AdPlayer;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/ima/AdPlayer;

    .prologue
    .line 99
    iput-object p1, p0, Lcom/native/ima/AdPlayer$2;->this$0:Lcom/native/ima/AdPlayer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;
    .locals 6

    .prologue
    .line 102
    iget-object v0, p0, Lcom/native/ima/AdPlayer$2;->this$0:Lcom/native/ima/AdPlayer;

    invoke-static {v0}, Lcom/native/ima/AdPlayer;->access$000(Lcom/native/ima/AdPlayer;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/native/ima/AdPlayer$2;->this$0:Lcom/native/ima/AdPlayer;

    invoke-static {v0}, Lcom/native/ima/AdPlayer;->access$100(Lcom/native/ima/AdPlayer;)Lcom/native/ima/VideoPlayer;

    move-result-object v0

    invoke-interface {v0}, Lcom/native/ima/VideoPlayer;->getDuration()I

    move-result v0

    if-gtz v0, :cond_1

    .line 103
    :cond_0
    sget-object v0, Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;

    .line 105
    :goto_0
    return-object v0

    :cond_1
    new-instance v0, Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;

    iget-object v1, p0, Lcom/native/ima/AdPlayer$2;->this$0:Lcom/native/ima/AdPlayer;

    invoke-static {v1}, Lcom/native/ima/AdPlayer;->access$100(Lcom/native/ima/AdPlayer;)Lcom/native/ima/VideoPlayer;

    move-result-object v1

    invoke-interface {v1}, Lcom/native/ima/VideoPlayer;->getCurrentPosition()I

    move-result v1

    int-to-long v2, v1

    iget-object v1, p0, Lcom/native/ima/AdPlayer$2;->this$0:Lcom/native/ima/AdPlayer;

    invoke-static {v1}, Lcom/native/ima/AdPlayer;->access$100(Lcom/native/ima/AdPlayer;)Lcom/native/ima/VideoPlayer;

    move-result-object v1

    invoke-interface {v1}, Lcom/native/ima/VideoPlayer;->getDuration()I

    move-result v1

    int-to-long v4, v1

    invoke-direct {v0, v2, v3, v4, v5}, Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V

    goto :goto_0
.end method
