.class Lcom/native/client/SocialManager$9;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookGetUserInfoStart(Lcom/native/client/OnRbxGetUserInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$listener:Lcom/native/client/OnRbxGetUserInfo;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;Lcom/native/client/OnRbxGetUserInfo;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 583
    iput-object p1, p0, Lcom/native/client/SocialManager$9;->this$0:Lcom/native/client/SocialManager;

    iput-object p2, p0, Lcom/native/client/SocialManager$9;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 8
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 587
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 588
    .local v1, "json":Lorg/json/JSONObject;
    const-string v3, "status"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "success"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 589
    const-string v3, "timestamp"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    .line 590
    .local v4, "timestamp":J
    const-string v3, "uidSignature"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 592
    .local v2, "signature":Ljava/lang/String;
    const-wide/16 v6, 0x0

    cmp-long v3, v4, v6

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    .line 593
    iget-object v3, p0, Lcom/native/client/SocialManager$9;->this$0:Lcom/native/client/SocialManager;

    iget-object v6, p0, Lcom/native/client/SocialManager$9;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-static {v3, v4, v5, v2, v6}, Lcom/native/client/SocialManager;->access$1100(Lcom/native/client/SocialManager;JLjava/lang/String;Lcom/native/client/OnRbxGetUserInfo;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 598
    .end local v1    # "json":Lorg/json/JSONObject;
    .end local v2    # "signature":Ljava/lang/String;
    .end local v4    # "timestamp":J
    :cond_0
    :goto_0
    return-void

    .line 595
    :catch_0
    move-exception v0

    .line 596
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0
.end method
