.class Lcom/native/client/ActivityNativeMain$1;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->launchOnStartupRequests()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityNativeMain;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 170
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$1;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 4
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 173
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    .line 175
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 176
    .local v1, "json":Lorg/json/JSONObject;
    invoke-static {v1}, Lcom/native/client/NativeSettings;->setAccountNotificationSettings(Lorg/json/JSONObject;)V

    .line 177
    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 178
    :cond_0
    invoke-static {}, Lcom/native/client/NativeSettings;->isPasswordNotificationEnabled()Z

    move-result v2

    if-eqz v2, :cond_2

    sget-boolean v2, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-nez v2, :cond_2

    .line 179
    :cond_1
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain$1;->this$0:Lcom/native/client/ActivityNativeMain;

    const v3, 0x7f0200a0

    invoke-static {v2, v3}, Lcom/native/client/ActivityNativeMain;->access$002(Lcom/native/client/ActivityNativeMain;I)I

    .line 180
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain$1;->this$0:Lcom/native/client/ActivityNativeMain;

    const v3, 0x7f0200a2

    invoke-static {v2, v3}, Lcom/native/client/ActivityNativeMain;->access$102(Lcom/native/client/ActivityNativeMain;I)I

    .line 181
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain$1;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v2}, Lcom/native/client/ActivityNativeMain;->access$200(Lcom/native/client/ActivityNativeMain;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 187
    .end local v1    # "json":Lorg/json/JSONObject;
    :cond_2
    :goto_0
    return-void

    .line 183
    :catch_0
    move-exception v0

    .line 184
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0
.end method
