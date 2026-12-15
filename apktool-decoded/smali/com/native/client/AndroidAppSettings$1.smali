.class final Lcom/native/client/AndroidAppSettings$1;
.super Ljava/lang/Object;
.source "AndroidAppSettings.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/AndroidAppSettings;->fetchFromServer(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)Lcom/native/client/http/RbxHttpGetRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;


# direct methods
.method constructor <init>(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)V
    .locals 0

    .prologue
    .line 22
    iput-object p1, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 5
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v4, 0x0

    .line 25
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    .line 27
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 28
    .local v1, "j":Lorg/json/JSONObject;
    invoke-static {v1}, Lcom/native/client/AndroidAppSettings;->access$000(Lorg/json/JSONObject;)V

    .line 29
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    if-eqz v2, :cond_0

    .line 30
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    const/4 v3, 0x1

    invoke-interface {v2, v3, p1}, Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;->onFinished(ZLcom/native/client/http/HttpResponse;)V

    .line 31
    :cond_0
    const/4 v2, 0x1

    invoke-static {v2}, Lcom/native/client/AndroidAppSettings;->access$102(Z)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .end local v1    # "j":Lorg/json/JSONObject;
    :cond_1
    :goto_0
    return-void

    .line 32
    :catch_0
    move-exception v0

    .line 33
    .local v0, "e":Ljava/lang/Exception;
    const-string v2, "SettingsRequest"

    const-string v3, "Failed to parse settings!"

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    if-eqz v2, :cond_1

    .line 35
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    invoke-interface {v2, v4, p1}, Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;->onFinished(ZLcom/native/client/http/HttpResponse;)V

    goto :goto_0

    .line 38
    .end local v0    # "e":Ljava/lang/Exception;
    :cond_2
    const-string v2, "SettingsRequest"

    const-string v3, "Failed to retrieve settings!"

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    if-eqz v2, :cond_1

    .line 40
    iget-object v2, p0, Lcom/native/client/AndroidAppSettings$1;->val$callback:Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;

    invoke-interface {v2, v4, p1}, Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;->onFinished(ZLcom/native/client/http/HttpResponse;)V

    goto :goto_0
.end method
