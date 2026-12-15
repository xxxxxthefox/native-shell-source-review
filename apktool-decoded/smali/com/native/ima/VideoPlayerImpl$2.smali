.class Lcom/native/ima/VideoPlayerImpl$2;
.super Ljava/lang/Object;
.source "VideoPlayerImpl.java"

# interfaces
.implements Landroid/media/MediaPlayer$OnErrorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/ima/VideoPlayerImpl;->init()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/ima/VideoPlayerImpl;


# direct methods
.method constructor <init>(Lcom/native/ima/VideoPlayerImpl;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/ima/VideoPlayerImpl;

    .prologue
    .line 63
    iput-object p1, p0, Lcom/native/ima/VideoPlayerImpl$2;->this$0:Lcom/native/ima/VideoPlayerImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Landroid/media/MediaPlayer;II)Z
    .locals 3
    .param p1, "mp"    # Landroid/media/MediaPlayer;
    .param p2, "what"    # I
    .param p3, "extra"    # I

    .prologue
    .line 67
    iget-object v1, p0, Lcom/native/ima/VideoPlayerImpl$2;->this$0:Lcom/native/ima/VideoPlayerImpl;

    sget-object v2, Lcom/native/ima/VideoPlayerImpl$PlaybackState;->STOPPED:Lcom/native/ima/VideoPlayerImpl$PlaybackState;

    invoke-static {v1, v2}, Lcom/native/ima/VideoPlayerImpl;->access$002(Lcom/native/ima/VideoPlayerImpl;Lcom/native/ima/VideoPlayerImpl$PlaybackState;)Lcom/native/ima/VideoPlayerImpl$PlaybackState;

    .line 68
    iget-object v1, p0, Lcom/native/ima/VideoPlayerImpl$2;->this$0:Lcom/native/ima/VideoPlayerImpl;

    invoke-static {v1}, Lcom/native/ima/VideoPlayerImpl;->access$100(Lcom/native/ima/VideoPlayerImpl;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/ima/VideoPlayer$PlayerCallback;

    .line 69
    .local v0, "callback":Lcom/native/ima/VideoPlayer$PlayerCallback;
    invoke-interface {v0}, Lcom/native/ima/VideoPlayer$PlayerCallback;->onError()V

    goto :goto_0

    .line 74
    .end local v0    # "callback":Lcom/native/ima/VideoPlayer$PlayerCallback;
    :cond_0
    const/4 v1, 0x1

    return v1
.end method
