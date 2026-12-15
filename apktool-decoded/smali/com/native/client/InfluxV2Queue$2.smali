.class Lcom/native/client/InfluxV2Queue$2;
.super Ljava/lang/Object;
.source "InfluxV2Queue.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/InfluxV2Queue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/InfluxV2Queue;


# direct methods
.method constructor <init>(Lcom/native/client/InfluxV2Queue;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/InfluxV2Queue;

    .prologue
    .line 81
    iput-object p1, p0, Lcom/native/client/InfluxV2Queue$2;->this$0:Lcom/native/client/InfluxV2Queue;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 84
    iget-object v0, p0, Lcom/native/client/InfluxV2Queue$2;->this$0:Lcom/native/client/InfluxV2Queue;

    invoke-static {v0}, Lcom/native/client/InfluxV2Queue;->access$100(Lcom/native/client/InfluxV2Queue;)V

    .line 85
    return-void
.end method
