.class Lcom/native/client/managers/SessionManager$8;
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
    .line 462
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$8;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 2
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 465
    iget-object v0, p0, Lcom/native/client/managers/SessionManager$8;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/managers/SessionManager;->access$1000(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)V

    .line 466
    return-void
.end method
