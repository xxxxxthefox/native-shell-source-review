.class Lcom/native/client/InfluxV2Queue$1;
.super Ljava/lang/Object;
.source "InfluxV2Queue.java"

# interfaces
.implements Lcom/native/client/InfluxV2StateListener;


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
    .line 73
    iput-object p1, p0, Lcom/native/client/InfluxV2Queue$1;->this$0:Lcom/native/client/InfluxV2Queue;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onReportFinished()V
    .locals 2

    .prologue
    .line 76
    iget-object v0, p0, Lcom/native/client/InfluxV2Queue$1;->this$0:Lcom/native/client/InfluxV2Queue;

    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    invoke-static {v0, v1}, Lcom/native/client/InfluxV2Queue;->access$002(Lcom/native/client/InfluxV2Queue;Lcom/native/client/InfluxV2Queue$STATE;)Lcom/native/client/InfluxV2Queue$STATE;

    .line 77
    iget-object v0, p0, Lcom/native/client/InfluxV2Queue$1;->this$0:Lcom/native/client/InfluxV2Queue;

    invoke-static {v0}, Lcom/native/client/InfluxV2Queue;->access$100(Lcom/native/client/InfluxV2Queue;)V

    .line 78
    return-void
.end method
