.class final Lcom/native/client/managers/RbxReportingManager$1;
.super Ljava/lang/Object;
.source "RbxReportingManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/RbxReportingManager;->reportCounter(Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 289
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 0
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 293
    return-void
.end method
