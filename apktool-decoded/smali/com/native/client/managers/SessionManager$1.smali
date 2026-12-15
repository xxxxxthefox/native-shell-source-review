.class Lcom/native/client/managers/SessionManager$1;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->requestUserInfoUpdate()V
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
    .line 94
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 5
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 97
    const/4 v1, 0x0

    .line 99
    .local v1, "mJson":Lorg/json/JSONObject;
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "mJson":Lorg/json/JSONObject;
    .local v2, "mJson":Lorg/json/JSONObject;
    move-object v1, v2

    .line 103
    .end local v2    # "mJson":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    :goto_0
    if-nez v1, :cond_1

    .line 105
    const-string v3, "LoginAsyncTask"

    const-string v4, "NullJSON"

    invoke-static {v3, v4}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v3}, Lcom/native/client/managers/SessionManager;->access$000(Lcom/native/client/managers/SessionManager;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v3}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v3}, Lcom/native/client/managers/SessionManager;->access$200(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    .line 110
    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    sget-object v4, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    invoke-static {v3, v4}, Lcom/native/client/managers/SessionManager;->access$300(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V

    .line 125
    :goto_1
    return-void

    .line 100
    :catch_0
    move-exception v0

    .line 101
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0

    .line 114
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_0
    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {v3}, Lcom/native/client/managers/SessionManager;->doLogout()V

    .line 115
    const v3, 0x7f0800bd

    invoke-static {v3}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    goto :goto_1

    .line 118
    :cond_1
    iget-object v3, p0, Lcom/native/client/managers/SessionManager$1;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v3, v1}, Lcom/native/client/managers/SessionManager;->access$400(Lcom/native/client/managers/SessionManager;Lorg/json/JSONObject;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 120
    const-string v3, "UserInfoAsyncTask"

    const-string v4, "OK"

    invoke-static {v3, v4}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v3

    const/4 v4, 0x3

    invoke-virtual {v3, v4}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_1

    .line 124
    :cond_2
    const-string v3, "LoginAsyncTask"

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1
.end method
