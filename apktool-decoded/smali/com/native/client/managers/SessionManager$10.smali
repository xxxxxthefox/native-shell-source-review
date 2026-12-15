.class Lcom/native/client/managers/SessionManager$10;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->callLoginWithApi(Ljava/lang/String;Ljava/lang/String;)V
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
    .line 587
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 13
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v12, 0x0

    .line 591
    const/4 v6, 0x0

    .line 592
    .local v6, "reportAction":Ljava/lang/String;
    const/4 v2, 0x0

    .line 593
    .local v2, "floodchecked":Z
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v0

    .line 594
    .local v0, "code":I
    sparse-switch v0, :sswitch_data_0

    .line 660
    :cond_0
    :goto_0
    if-eqz v6, :cond_1

    .line 661
    const-string v9, "SessionManager"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "SM.callLoginWithApi() code:"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, " error:"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 663
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v9, v6, v12, p1}, Lcom/native/client/managers/SessionManager;->access$1200(Lcom/native/client/managers/SessionManager;Ljava/lang/String;ZLcom/native/client/http/HttpResponse;)V

    .line 665
    if-nez v2, :cond_1

    .line 666
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v9}, Lcom/native/client/managers/SessionManager;->access$1300(Lcom/native/client/managers/SessionManager;)V

    .line 667
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {v9, v12}, Lcom/native/client/managers/SessionManager;->doLogout(Z)V

    .line 670
    :cond_1
    return-void

    .line 596
    :sswitch_0
    const-string v9, "SessionManager"

    const-string v10, "SM.callLoginWithApi() 200"

    invoke-static {v9, v10}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 597
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v9

    invoke-static {v9, v12}, Lcom/native/client/managers/RbxReportingManager;->fireLoginSuccess(IZ)V

    .line 598
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {v9}, Lcom/native/client/managers/SessionManager;->setIsLoggedIn()V

    .line 600
    const/4 v3, 0x0

    .line 602
    .local v3, "jsonResponse":Lorg/json/JSONObject;
    :try_start_0
    new-instance v4, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v4, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .end local v3    # "jsonResponse":Lorg/json/JSONObject;
    .local v4, "jsonResponse":Lorg/json/JSONObject;
    move-object v3, v4

    .line 606
    .end local v4    # "jsonResponse":Lorg/json/JSONObject;
    .restart local v3    # "jsonResponse":Lorg/json/JSONObject;
    :goto_1
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v9, v3}, Lcom/native/client/managers/SessionManager;->access$400(Lcom/native/client/managers/SessionManager;Lorg/json/JSONObject;)Z

    goto :goto_0

    .line 603
    :catch_0
    move-exception v1

    .line 604
    .local v1, "e":Lorg/json/JSONException;
    invoke-virtual {v1}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_1

    .line 610
    .end local v1    # "e":Lorg/json/JSONException;
    .end local v3    # "jsonResponse":Lorg/json/JSONObject;
    :sswitch_1
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    const-string v10, "FailureInvalidUsernamePassword"

    invoke-static {v9, v10, v12}, Lcom/native/client/managers/SessionManager;->access$1100(Lcom/native/client/managers/SessionManager;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v6

    .line 611
    goto :goto_0

    .line 613
    :sswitch_2
    const-string v6, "FailureUnknownError"

    .line 614
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v8

    .line 616
    .local v8, "responseString":Ljava/lang/String;
    const-string v5, ""

    .line 618
    .local v5, "reason":Ljava/lang/String;
    :try_start_1
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 619
    .local v7, "responseJson":Lorg/json/JSONObject;
    const-string v9, "message"

    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    move-result-object v5

    .line 625
    .end local v7    # "responseJson":Lorg/json/JSONObject;
    :goto_2
    const-string v9, "Captcha"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_2

    .line 627
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v9

    const/4 v10, 0x7

    invoke-virtual {v9, v10}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 628
    const-string v9, "captcha"

    invoke-static {v9}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 629
    move-object v6, v5

    .line 630
    const/4 v2, 0x1

    goto/16 :goto_0

    .line 620
    :catch_1
    move-exception v1

    .line 622
    .restart local v1    # "e":Lorg/json/JSONException;
    const-string v9, "Unable to log in."

    invoke-static {v9}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 623
    const-string v6, "FailureJSON"

    goto :goto_2

    .line 632
    .end local v1    # "e":Lorg/json/JSONException;
    :cond_2
    const-string v9, "Credentials"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_3

    .line 634
    iget-object v9, p0, Lcom/native/client/managers/SessionManager$10;->this$0:Lcom/native/client/managers/SessionManager;

    const-string v10, "FailureInvalidUsernamePassword"

    invoke-static {v9, v10, v12}, Lcom/native/client/managers/SessionManager;->access$1100(Lcom/native/client/managers/SessionManager;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v6

    goto/16 :goto_0

    .line 636
    :cond_3
    const-string v9, "Privileged"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_4

    .line 639
    const-string v9, "Unable to log in."

    invoke-static {v9}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 640
    const-string v6, "FailurePrivileged"

    goto/16 :goto_0

    .line 642
    :cond_4
    const-string v9, "TwoStepVerification"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_0

    .line 645
    const-string v9, "Unable to log in."

    invoke-static {v9}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 646
    const-string v6, "FailureTwoStepVerification"

    goto/16 :goto_0

    .line 655
    .end local v5    # "reason":Ljava/lang/String;
    .end local v8    # "responseString":Ljava/lang/String;
    :sswitch_3
    const-string v9, "Unable to log in."

    invoke-static {v9}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 656
    const-string v6, "FailureUnknownError"

    goto/16 :goto_0

    .line 594
    :sswitch_data_0
    .sparse-switch
        0xc8 -> :sswitch_0
        0x190 -> :sswitch_1
        0x193 -> :sswitch_2
        0x194 -> :sswitch_3
        0x1f4 -> :sswitch_3
        0x1f7 -> :sswitch_3
    .end sparse-switch
.end method
