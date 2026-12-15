.class Lcom/native/client/SocialManager$8;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookDisconnectSecondStage()V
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
    .line 534
    iput-object p1, p0, Lcom/native/client/SocialManager$8;->this$0:Lcom/native/client/SocialManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 11
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const v3, 0x7f0800af

    const/16 v10, 0x10

    .line 537
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    .line 538
    .local v2, "responseCode":I
    const/16 v1, 0xc8

    if-ne v2, v1, :cond_1

    .line 539
    const v1, 0x7f08009c

    invoke-static {v1}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 540
    const/4 v1, 0x0

    sput-boolean v1, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    .line 541
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0xb

    invoke-virtual {v1, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 543
    invoke-static {v2}, Lcom/native/client/managers/RbxReportingManager;->fireSocialDisconnectSuccess(I)V

    .line 576
    :cond_0
    :goto_0
    return-void

    .line 545
    :cond_1
    const/16 v1, 0x193

    if-ne v2, v1, :cond_2

    .line 547
    :try_start_0
    new-instance v9, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 548
    .local v9, "json":Lorg/json/JSONObject;
    const-string v1, "status"

    invoke-virtual {v9, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "failed"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 549
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/16 v3, 0x10

    invoke-virtual {v1, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 550
    const-string v1, "message"

    sget-object v3, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    const v4, 0x7f0800af

    invoke-virtual {v3, v4}, Lcom/native/client/NativeActivity;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 552
    const-string v1, "FailureFailed"

    .line 553
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 554
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 552
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialDisconnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 556
    .end local v9    # "json":Lorg/json/JSONObject;
    :catch_0
    move-exception v0

    .line 557
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 558
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v10}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 559
    const v1, 0x7f08009b

    invoke-static {v1}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 560
    const-string v1, "settings"

    const-string v3, "EndpointReturnedError"

    const-string v4, "disconnectFacebook"

    invoke-static {v1, v3, v4}, Lcom/native/client/RbxAnalytics;->fireClientSideError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 562
    const-string v1, "FailureUnknownError"

    .line 563
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 564
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 562
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialDisconnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto/16 :goto_0

    .line 568
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_2
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v10}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 569
    invoke-static {v3}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 570
    const-string v1, "settings"

    const-string v3, "EndpointReturnedError"

    const-string v4, "disconnectFacebookUnkown403"

    invoke-static {v1, v3, v4}, Lcom/native/client/RbxAnalytics;->fireClientSideError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 572
    const-string v1, "FailureUnexpectedResponseCode"

    .line 573
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v4

    .line 574
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v6

    const-string v8, "facebook"

    .line 572
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialDisconnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto/16 :goto_0
.end method
