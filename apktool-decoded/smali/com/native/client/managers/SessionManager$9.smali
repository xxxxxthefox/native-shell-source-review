.class Lcom/native/client/managers/SessionManager$9;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->onLoginAfterApiLogin(Lorg/json/JSONObject;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/managers/SessionManager;


# direct methods
.method constructor <init>(Lcom/native/client/managers/SessionManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 469
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$9;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 4
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 477
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    .line 479
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 480
    .local v1, "json":Lorg/json/JSONObject;
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$9;->this$0:Lcom/native/client/managers/SessionManager;

    const-string v3, "robux"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v3

    iput v3, v2, Lcom/native/client/managers/SessionManager;->mRobuxBalance:I

    .line 481
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$9;->this$0:Lcom/native/client/managers/SessionManager;

    const-string v3, "tickets"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v3

    iput v3, v2, Lcom/native/client/managers/SessionManager;->mTicketsBalance:I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 486
    .end local v1    # "json":Lorg/json/JSONObject;
    :cond_0
    :goto_0
    return-void

    .line 482
    :catch_0
    move-exception v0

    .line 483
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0
.end method
