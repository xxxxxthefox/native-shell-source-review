.class Lcom/native/client/managers/SessionManager$7;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->onLoginAfterMobileApiLogin(Lorg/json/JSONObject;)Z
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
    .line 401
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$7;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 7
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v6, 0x1

    const/4 v5, 0x0

    .line 404
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    .line 406
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 407
    .local v2, "mJson":Lorg/json/JSONObject;
    const-string v3, "AgeBracket"

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    .line 408
    .local v0, "ageBracket":I
    if-ne v0, v6, :cond_1

    const/4 v3, 0x1

    sput-boolean v3, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    .line 411
    :cond_0
    :goto_0
    const-string v3, "UserEmail"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/native/client/NativeSettings;->setUserEmail(Ljava/lang/String;)V

    .line 419
    .end local v0    # "ageBracket":I
    .end local v2    # "mJson":Lorg/json/JSONObject;
    :goto_1
    return-void

    .line 409
    .restart local v0    # "ageBracket":I
    .restart local v2    # "mJson":Lorg/json/JSONObject;
    :cond_1
    const/4 v3, 0x2

    if-ne v0, v3, :cond_0

    const/4 v3, 0x0

    sput-boolean v3, Lcom/native/client/NativeSettings;->isUserUnder13:Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 412
    .end local v0    # "ageBracket":I
    .end local v2    # "mJson":Lorg/json/JSONObject;
    :catch_0
    move-exception v1

    .line 413
    .local v1, "e":Lorg/json/JSONException;
    invoke-virtual {v1}, Lorg/json/JSONException;->printStackTrace()V

    .line 414
    sput-boolean v5, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    goto :goto_1

    .line 417
    .end local v1    # "e":Lorg/json/JSONException;
    :cond_2
    sput-boolean v5, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    goto :goto_1
.end method
