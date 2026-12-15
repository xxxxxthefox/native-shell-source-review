.class Lcom/native/client/InfluxBuilderV2$1;
.super Ljava/lang/Object;
.source "InfluxBuilderV2.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/InfluxBuilderV2;->internalFireReport(Lcom/native/client/InfluxV2StateListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/InfluxBuilderV2;

.field final synthetic val$listener:Lcom/native/client/InfluxV2StateListener;


# direct methods
.method constructor <init>(Lcom/native/client/InfluxBuilderV2;Lcom/native/client/InfluxV2StateListener;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/InfluxBuilderV2;

    .prologue
    .line 108
    iput-object p1, p0, Lcom/native/client/InfluxBuilderV2$1;->this$0:Lcom/native/client/InfluxBuilderV2;

    iput-object p2, p0, Lcom/native/client/InfluxBuilderV2$1;->val$listener:Lcom/native/client/InfluxV2StateListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 1
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 111
    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2$1;->val$listener:Lcom/native/client/InfluxV2StateListener;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/InfluxBuilderV2$1;->val$listener:Lcom/native/client/InfluxV2StateListener;

    invoke-interface {v0}, Lcom/native/client/InfluxV2StateListener;->onReportFinished()V

    .line 118
    :cond_0
    return-void
.end method
