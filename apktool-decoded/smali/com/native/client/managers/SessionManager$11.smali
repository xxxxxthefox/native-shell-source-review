.class Lcom/native/client/managers/SessionManager$11;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->callLoginWithMobileApi(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/managers/SessionManager;

.field final synthetic val$mActivityRef:Lcom/native/client/NativeActivity;


# direct methods
.method constructor <init>(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 684
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    iput-object p2, p0, Lcom/native/client/managers/SessionManager$11;->val$mActivityRef:Lcom/native/client/NativeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 15
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 687
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 688
    const-string v1, "FailureNoResponse"

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 689
    invoke-static {v4}, Lcom/native/client/managers/SessionManager;->access$1400(Lcom/native/client/managers/SessionManager;)Z

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    const-string v6, ""

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 688
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 690
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lcom/native/client/managers/SessionManager;->access$1402(Lcom/native/client/managers/SessionManager;Z)Z

    .line 692
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v2

    if-nez v2, :cond_0

    .line 693
    const-string v2, "Login cannot get response"

    invoke-static {v2}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 694
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v2

    const/4 v3, 0x5

    invoke-virtual {v2, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 770
    :cond_0
    :goto_0
    return-void

    .line 697
    :cond_1
    const-string v1, "UnknownError"

    .line 700
    .local v1, "reportAction":Ljava/lang/String;
    :try_start_0
    new-instance v12, Lorg/json/JSONObject;

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v12, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 711
    .local v12, "mJson":Lorg/json/JSONObject;
    const/4 v11, 0x0

    .line 712
    .local v11, "isOk":Z
    const/4 v10, 0x0

    .line 715
    .local v10, "floodchecked":Z
    :try_start_1
    const-string v2, "Status"

    invoke-virtual {v12, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 716
    .local v13, "status":Ljava/lang/String;
    const-string v2, "LoginAsyncTask"

    invoke-static {v2, v13}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 718
    const/4 v2, -0x1

    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    :cond_2
    :goto_1
    packed-switch v2, :pswitch_data_0

    .line 754
    invoke-static {v13}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 760
    :cond_3
    :goto_2
    if-nez v11, :cond_4

    .line 761
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 762
    invoke-static {v4}, Lcom/native/client/managers/SessionManager;->access$1400(Lcom/native/client/managers/SessionManager;)Z

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 763
    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 761
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 767
    .end local v13    # "status":Ljava/lang/String;
    :cond_4
    :goto_3
    if-nez v11, :cond_0

    if-nez v10, :cond_0

    .line 768
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {v2}, Lcom/native/client/managers/SessionManager;->doLogout()V

    goto :goto_0

    .line 701
    .end local v10    # "floodchecked":Z
    .end local v11    # "isOk":Z
    .end local v12    # "mJson":Lorg/json/JSONObject;
    :catch_0
    move-exception v0

    .line 702
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 703
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lcom/native/client/managers/SessionManager;->access$1402(Lcom/native/client/managers/SessionManager;Z)Z

    .line 704
    const-string v1, "FailureJSON"

    .end local v1    # "reportAction":Ljava/lang/String;
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 705
    invoke-static {v4}, Lcom/native/client/managers/SessionManager;->access$1400(Lcom/native/client/managers/SessionManager;)Z

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    .line 706
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 704
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 707
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v2

    const/4 v3, 0x5

    invoke-virtual {v2, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto/16 :goto_0

    .line 718
    .end local v0    # "e":Lorg/json/JSONException;
    .restart local v1    # "reportAction":Ljava/lang/String;
    .restart local v10    # "floodchecked":Z
    .restart local v11    # "isOk":Z
    .restart local v12    # "mJson":Lorg/json/JSONObject;
    .restart local v13    # "status":Ljava/lang/String;
    :sswitch_0
    :try_start_2
    const-string v3, "OK"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x0

    goto :goto_1

    :sswitch_1
    const-string v3, "InvalidUsername"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x1

    goto :goto_1

    :sswitch_2
    const-string v3, "InvalidPassword"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x2

    goto/16 :goto_1

    :sswitch_3
    const-string v3, "MissingRequiredField"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x3

    goto/16 :goto_1

    :sswitch_4
    const-string v3, "SuccessfulLoginFloodcheck"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x4

    goto/16 :goto_1

    :sswitch_5
    const-string v3, "FailedLoginFloodcheck"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x5

    goto/16 :goto_1

    :sswitch_6
    const-string v3, "FailedLoginPerUserFloodcheck"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x6

    goto/16 :goto_1

    :sswitch_7
    const-string v3, "AccountNotApproved"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v2, 0x7

    goto/16 :goto_1

    :sswitch_8
    const-string v3, "BadCookieTryAgain"

    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v2, 0x8

    goto/16 :goto_1

    .line 720
    :pswitch_0
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lcom/native/client/managers/RbxReportingManager;->fireLoginSuccess(IZ)V

    .line 721
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v12}, Lcom/native/client/managers/SessionManager;->access$400(Lcom/native/client/managers/SessionManager;Lorg/json/JSONObject;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 722
    const/4 v11, 0x1

    goto/16 :goto_2

    .line 725
    :pswitch_1
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1500(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 726
    goto/16 :goto_2

    .line 728
    :pswitch_2
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1500(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 729
    goto/16 :goto_2

    .line 731
    :pswitch_3
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1500(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 732
    goto/16 :goto_2

    .line 734
    :pswitch_4
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1600(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 735
    const/4 v10, 0x1

    .line 736
    goto/16 :goto_2

    .line 738
    :pswitch_5
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1600(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 739
    const/4 v10, 0x1

    .line 740
    goto/16 :goto_2

    .line 742
    :pswitch_6
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2, v13}, Lcom/native/client/managers/SessionManager;->access$1600(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 743
    const/4 v10, 0x1

    .line 744
    goto/16 :goto_2

    .line 746
    :pswitch_7
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    iget-object v3, p0, Lcom/native/client/managers/SessionManager$11;->val$mActivityRef:Lcom/native/client/NativeActivity;

    invoke-static {v2, v3, v12}, Lcom/native/client/managers/SessionManager;->access$1700(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    .line 747
    goto/16 :goto_2

    .line 749
    :pswitch_8
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    iget-object v3, p0, Lcom/native/client/managers/SessionManager$11;->val$mActivityRef:Lcom/native/client/NativeActivity;

    invoke-virtual {v2, v3}, Lcom/native/client/managers/SessionManager;->onBadCookie(Lcom/native/client/NativeActivity;)Ljava/lang/String;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-result-object v1

    .line 750
    const/4 v11, 0x1

    .line 752
    goto/16 :goto_2

    .line 757
    .end local v13    # "status":Ljava/lang/String;
    :catch_1
    move-exception v0

    .line 758
    .restart local v0    # "e":Lorg/json/JSONException;
    :try_start_3
    iget-object v2, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v2}, Lcom/native/client/managers/SessionManager;->access$1800(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-result-object v1

    .line 760
    if-nez v11, :cond_4

    .line 761
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 762
    invoke-static {v4}, Lcom/native/client/managers/SessionManager;->access$1400(Lcom/native/client/managers/SessionManager;)Z

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 763
    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 761
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto/16 :goto_3

    .line 760
    .end local v0    # "e":Lorg/json/JSONException;
    :catchall_0
    move-exception v2

    move-object v14, v2

    if-nez v11, :cond_5

    .line 761
    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 762
    invoke-static {v4}, Lcom/native/client/managers/SessionManager;->access$1400(Lcom/native/client/managers/SessionManager;)Z

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$11;->this$0:Lcom/native/client/managers/SessionManager;

    .line 763
    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 761
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 765
    :cond_5
    throw v14

    .line 718
    nop

    :sswitch_data_0
    .sparse-switch
        -0x61741b3a -> :sswitch_6
        -0x60fa3bd2 -> :sswitch_8
        -0x3eb31e6e -> :sswitch_2
        -0xd2370b -> :sswitch_3
        0x9dc -> :sswitch_0
        0x276bbdf6 -> :sswitch_5
        0x3b0091f9 -> :sswitch_4
        0x42789e5d -> :sswitch_7
        0x68ecafcd -> :sswitch_1
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_8
    .end packed-switch
.end method
