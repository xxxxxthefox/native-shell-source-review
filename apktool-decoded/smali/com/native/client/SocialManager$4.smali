.class Lcom/native/client/SocialManager$4;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookSignupStart(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$data:Landroid/os/Bundle;

.field final synthetic val$username:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 350
    iput-object p1, p0, Lcom/native/client/SocialManager$4;->this$0:Lcom/native/client/SocialManager;

    iput-object p2, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    iput-object p3, p0, Lcom/native/client/SocialManager$4;->val$data:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 10
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/16 v4, 0x193

    .line 353
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    .line 354
    .local v2, "responseCode":I
    const-string v8, ""

    .line 356
    .local v8, "status":Ljava/lang/String;
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "status"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 357
    const/16 v1, 0xc8

    if-ne v2, v1, :cond_0

    const-string v1, "success"

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    move-result v1

    if-eqz v1, :cond_0

    .line 359
    :try_start_1
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "userId"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v9

    .line 360
    .local v9, "uId":I
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1, v9}, Lcom/native/client/managers/SessionManager;->setUserId(I)V

    .line 361
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->requestUserInfoUpdate()V

    .line 363
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->setIsLoggedIn()V

    .line 364
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0x9

    invoke-virtual {v1, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 367
    const/4 v1, 0x0

    sput-boolean v1, Lcom/native/client/SocialManager;->wasLoggedOut:Z

    .line 368
    iget-object v1, p0, Lcom/native/client/SocialManager$4;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v1}, Lcom/native/client/SocialManager;->access$400(Lcom/native/client/SocialManager;)V

    .line 370
    iget-object v1, p0, Lcom/native/client/SocialManager$4;->this$0:Lcom/native/client/SocialManager;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v1, v3, v4}, Lcom/native/client/SocialManager;->access$500(Lcom/native/client/SocialManager;Lcom/gigya/socialize/GSObject;Lcom/native/client/OnRbxGetUserInfo;)V

    .line 372
    invoke-static {v2}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupSuccess(I)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 404
    .end local v9    # "uId":I
    :goto_0
    return-void

    .line 373
    :catch_0
    move-exception v0

    .line 374
    .local v0, "e":Lorg/json/JSONException;
    :try_start_2
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 375
    const-string v1, "FailureIncompleteJSON"

    .line 376
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    .line 377
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    .line 375
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    .line 398
    .end local v0    # "e":Lorg/json/JSONException;
    :catch_1
    move-exception v0

    .line 399
    .restart local v0    # "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 400
    const-string v1, "FailureJSONParse"

    .line 401
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    .line 402
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    .line 400
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 379
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_0
    if-ne v2, v4, :cond_1

    :try_start_3
    const-string v1, "alreadyAuthenticated"

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 381
    iget-object v1, p0, Lcom/native/client/SocialManager$4;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v1, v2}, Lcom/native/client/SocialManager;->access$600(Lcom/native/client/SocialManager;I)V

    .line 382
    const-string v1, "AlreadyAuthenticated"

    .line 383
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    .line 384
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    .line 382
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 385
    :cond_1
    if-ne v2, v4, :cond_2

    const-string v1, "captcha"

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 386
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0x12

    iget-object v4, p0, Lcom/native/client/SocialManager$4;->val$data:Landroid/os/Bundle;

    invoke-virtual {v1, v3, v4}, Lcom/native/client/managers/NotificationManager;->postNotification(ILandroid/os/Bundle;)V

    .line 387
    const-string v1, "FailureCaptcha"

    .line 388
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    .line 389
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    .line 387
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 392
    :cond_2
    const v1, 0x7f08009d

    invoke-static {v1}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 393
    iget-object v1, p0, Lcom/native/client/SocialManager$4;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v1}, Lcom/native/client/SocialManager;->access$700(Lcom/native/client/SocialManager;)V

    .line 394
    const-string v1, "FailureUnknownError"

    .line 395
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/SocialManager$4;->val$username:Ljava/lang/String;

    .line 396
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    .line 394
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSocialSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    goto/16 :goto_0
.end method
