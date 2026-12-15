.class public Lcom/native/client/InfluxV2Queue;
.super Ljava/lang/Object;
.source "InfluxV2Queue.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/InfluxV2Queue$STATE;,
        Lcom/native/client/InfluxV2Queue$Holder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "InfluxV2Queue"


# instance fields
.field private finishedListener:Lcom/native/client/InfluxV2StateListener;

.field private looperRunnable:Ljava/lang/Runnable;

.field private mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

.field mReportQueue:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue",
            "<",
            "Lcom/native/client/InfluxBuilderV2;",
            ">;"
        }
    .end annotation
.end field

.field private mThreadHandler:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    sget-object v0, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    iput-object v0, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    .line 73
    new-instance v0, Lcom/native/client/InfluxV2Queue$1;

    invoke-direct {v0, p0}, Lcom/native/client/InfluxV2Queue$1;-><init>(Lcom/native/client/InfluxV2Queue;)V

    iput-object v0, p0, Lcom/native/client/InfluxV2Queue;->finishedListener:Lcom/native/client/InfluxV2StateListener;

    .line 81
    new-instance v0, Lcom/native/client/InfluxV2Queue$2;

    invoke-direct {v0, p0}, Lcom/native/client/InfluxV2Queue$2;-><init>(Lcom/native/client/InfluxV2Queue;)V

    iput-object v0, p0, Lcom/native/client/InfluxV2Queue;->looperRunnable:Ljava/lang/Runnable;

    .line 35
    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    iput-object v0, p0, Lcom/native/client/InfluxV2Queue;->mReportQueue:Ljava/util/Queue;

    .line 37
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-nez v0, :cond_0

    .line 38
    invoke-static {}, Landroid/os/Looper;->prepare()V

    .line 40
    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/native/client/InfluxV2Queue;->mThreadHandler:Landroid/os/Handler;

    .line 41
    return-void
.end method

.method public static GetInstance()Lcom/native/client/InfluxV2Queue;
    .locals 1

    .prologue
    .line 25
    sget-object v0, Lcom/native/client/InfluxV2Queue$Holder;->INSTANCE:Lcom/native/client/InfluxV2Queue;

    return-object v0
.end method

.method static synthetic access$002(Lcom/native/client/InfluxV2Queue;Lcom/native/client/InfluxV2Queue$STATE;)Lcom/native/client/InfluxV2Queue$STATE;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/InfluxV2Queue;
    .param p1, "x1"    # Lcom/native/client/InfluxV2Queue$STATE;

    .prologue
    .line 18
    iput-object p1, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    return-object p1
.end method

.method static synthetic access$100(Lcom/native/client/InfluxV2Queue;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/InfluxV2Queue;

    .prologue
    .line 18
    invoke-direct {p0}, Lcom/native/client/InfluxV2Queue;->processQueue()V

    return-void
.end method

.method private processQueue()V
    .locals 6

    .prologue
    .line 53
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    sget-object v2, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    if-ne v1, v2, :cond_0

    .line 54
    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->PROCESSING:Lcom/native/client/InfluxV2Queue$STATE;

    iput-object v1, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    .line 55
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->InfluxUrl()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 56
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mReportQueue:Ljava/util/Queue;

    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/client/InfluxBuilderV2;

    .line 57
    .local v0, "nextIb":Lcom/native/client/InfluxBuilderV2;
    if-eqz v0, :cond_1

    .line 58
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->finishedListener:Lcom/native/client/InfluxV2StateListener;

    invoke-virtual {v0, v1}, Lcom/native/client/InfluxBuilderV2;->internalFireReport(Lcom/native/client/InfluxV2StateListener;)V

    .line 71
    .end local v0    # "nextIb":Lcom/native/client/InfluxBuilderV2;
    :cond_0
    :goto_0
    return-void

    .line 60
    .restart local v0    # "nextIb":Lcom/native/client/InfluxBuilderV2;
    :cond_1
    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    iput-object v1, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    goto :goto_0

    .line 63
    .end local v0    # "nextIb":Lcom/native/client/InfluxBuilderV2;
    :cond_2
    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    iput-object v1, p0, Lcom/native/client/InfluxV2Queue;->mCurrentState:Lcom/native/client/InfluxV2Queue$STATE;

    .line 64
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/InfluxV2Queue;->looperRunnable:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 65
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mReportQueue:Ljava/util/Queue;

    invoke-interface {v1}, Ljava/util/Queue;->size()I

    move-result v1

    if-lez v1, :cond_0

    .line 67
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/InfluxV2Queue;->looperRunnable:Ljava/lang/Runnable;

    const-wide/16 v4, 0x2710

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0
.end method


# virtual methods
.method public addToQueue(Lcom/native/client/InfluxBuilderV2;)V
    .locals 3
    .param p1, "ib"    # Lcom/native/client/InfluxBuilderV2;

    .prologue
    .line 45
    :try_start_0
    iget-object v1, p0, Lcom/native/client/InfluxV2Queue;->mReportQueue:Ljava/util/Queue;

    invoke-interface {v1, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    :goto_0
    invoke-direct {p0}, Lcom/native/client/InfluxV2Queue;->processQueue()V

    .line 50
    return-void

    .line 46
    :catch_0
    move-exception v0

    .line 47
    .local v0, "ise":Ljava/lang/IllegalStateException;
    const-string v1, "InfluxV2Queue"

    const-string v2, "Queue full! Cannot add more reports."

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method
