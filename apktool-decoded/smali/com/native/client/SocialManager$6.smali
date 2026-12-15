.class Lcom/native/client/SocialManager$6;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookConnectUpdateInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 441
    iput-object p1, p0, Lcom/native/client/SocialManager$6;->this$0:Lcom/native/client/SocialManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 13
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const v12, 0x7f08009d

    const/16 v11, 0xf

    const/4 v10, 0x1

    .line 444
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    .line 445
    .local v2, "responseCode":I
    const/16 v1, 0xc8

    if-ne v2, v1, :cond_0

    .line 446
    const v1, 0x7f08009a

    invoke-static {v1}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 447
    sput-boolean v10, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    .line 448
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0xa

    invoke-virtual {v1, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 450
    invoke-static {v2}, Lcom/native/client/managers/RbxReportingManager;->fireSocialConnectSuccess(I)V

    .line 495
    :goto_0
    return-void

    .line 452
    :cond_0
    const/16 v1, 0x193

    if-ne v2, v1, :cond_2

    .line 454
    :try_start_0
    new-instance v9, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 455
    .local v9, "json":Lorg/json/JSONObject;
    const-string v1, "status"

    const-string v3, ""

    invoke-virtual {v9, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "failed"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 456
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0xf

    invoke-virtual {v1, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 457
    const-string v1, "message"

    sget-object v3, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 458
    invoke-virtual {v3}, Lcom/native/client/NativeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f08009d

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 457
    invoke-virtual {v9, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 460
    const-string v1, "FailureFailed"

    .line 461
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 462
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 460
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialConnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 478
    .end local v9    # "json":Lorg/json/JSONObject;
    :cond_1
    :goto_1
    iget-object v1, p0, Lcom/native/client/SocialManager$6;->this$0:Lcom/native/client/SocialManager;

    invoke-virtual {v1, v10}, Lcom/native/client/SocialManager;->facebookDisconnectStart(Z)V

    goto :goto_0

    .line 464
    :catch_0
    move-exception v0

    .line 465
    .local v0, "e":Ljava/lang/Exception;
    invoke-static {}, Lcom/native/client/SocialManager;->access$800()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 466
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v11}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 467
    sget-object v1, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 469
    invoke-virtual {v1}, Lcom/native/client/NativeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    .line 470
    invoke-virtual {v1, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 467
    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 471
    const-string v1, "settings"

    const-string v3, "EndpointReturnedError"

    const-string v4, "connectFacebook"

    invoke-static {v1, v3, v4}, Lcom/native/client/RbxAnalytics;->fireClientSideError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 473
    const-string v1, "FailureUnknownError"

    .line 474
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 475
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 473
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialConnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_1

    .line 481
    .end local v0    # "e":Ljava/lang/Exception;
    :cond_2
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v11}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 482
    sget-object v1, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 484
    invoke-virtual {v1}, Lcom/native/client/NativeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    .line 485
    invoke-virtual {v1, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 482
    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 487
    const-string v1, "settings"

    const-string v3, "EndpointReturnedError"

    const-string v4, "connectFacebookUnknown403"

    invoke-static {v1, v3, v4}, Lcom/native/client/RbxAnalytics;->fireClientSideError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 489
    const-string v1, "FailureUnexpectedResponseCode"

    .line 490
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 491
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 489
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialConnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    .line 493
    iget-object v1, p0, Lcom/native/client/SocialManager$6;->this$0:Lcom/native/client/SocialManager;

    invoke-virtual {v1, v10}, Lcom/native/client/SocialManager;->facebookDisconnectStart(Z)V

    goto/16 :goto_0
.end method
