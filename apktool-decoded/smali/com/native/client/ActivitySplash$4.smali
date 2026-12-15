.class Lcom/native/client/ActivitySplash$4;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->launchSecondStep(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivitySplash;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 200
    iput-object p1, p0, Lcom/native/client/ActivitySplash$4;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(ZLcom/native/client/http/HttpResponse;)V
    .locals 4
    .param p1, "success"    # Z
    .param p2, "responseData"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 203
    if-eqz p1, :cond_0

    .line 204
    iget-object v0, p0, Lcom/native/client/ActivitySplash$4;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$300(Lcom/native/client/ActivitySplash;)V

    .line 205
    iget-object v0, p0, Lcom/native/client/ActivitySplash$4;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {p2}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v2

    invoke-static {v0, v2, v3}, Lcom/native/client/ActivitySplash;->access$400(Lcom/native/client/ActivitySplash;J)V

    .line 209
    :goto_0
    return-void

    .line 207
    :cond_0
    iget-object v0, p0, Lcom/native/client/ActivitySplash$4;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {p2}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v2

    invoke-static {v0, v2, v3}, Lcom/native/client/ActivitySplash;->access$400(Lcom/native/client/ActivitySplash;J)V

    goto :goto_0
.end method
