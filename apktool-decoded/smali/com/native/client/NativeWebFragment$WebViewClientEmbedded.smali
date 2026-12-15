.class Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;
.super Landroid/webkit/WebViewClient;
.source "NativeWebFragment.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/NativeWebFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "WebViewClientEmbedded"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/NativeWebFragment;


# direct methods
.method private constructor <init>(Lcom/native/client/NativeWebFragment;)V
    .locals 0

    .prologue
    .line 58
    iput-object p1, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/native/client/NativeWebFragment;Lcom/native/client/NativeWebFragment$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/native/client/NativeWebFragment;
    .param p2, "x1"    # Lcom/native/client/NativeWebFragment$1;

    .prologue
    .line 58
    invoke-direct {p0, p1}, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;-><init>(Lcom/native/client/NativeWebFragment;)V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .prologue
    .line 67
    iget-object v0, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    invoke-static {v0}, Lcom/native/client/NativeWebFragment;->access$000(Lcom/native/client/NativeWebFragment;)Landroid/support/v4/widget/SwipeRefreshLayout;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/support/v4/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 68
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "favicon"    # Landroid/graphics/Bitmap;

    .prologue
    .line 62
    iget-object v0, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    invoke-static {v0}, Lcom/native/client/NativeWebFragment;->access$000(Lcom/native/client/NativeWebFragment;)Landroid/support/v4/widget/SwipeRefreshLayout;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/support/v4/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 63
    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 25
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "urlString"    # Ljava/lang/String;

    .prologue
    .line 73
    const-string v20, "NativeWebFragment"

    new-instance v21, Ljava/lang/StringBuilder;

    invoke-direct/range {v21 .. v21}, Ljava/lang/StringBuilder;-><init>()V

    const-string v22, "-> "

    invoke-virtual/range {v21 .. v22}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    move-object/from16 v0, v21

    move-object/from16 v1, p2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v20 .. v21}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v20

    if-eqz v20, :cond_0

    .line 77
    const/16 v20, 0x1

    .line 260
    :goto_0
    return v20

    .line 80
    :cond_0
    if-eqz p2, :cond_2

    const-string v20, "more.html"

    move-object/from16 v0, p2

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v20

    if-nez v20, :cond_1

    const-string v20, "more_phone.html"

    move-object/from16 v0, p2

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v20

    if-eqz v20, :cond_2

    .line 82
    :cond_1
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$100(Lcom/native/client/NativeWebFragment;)Landroid/webkit/WebView;

    move-result-object v20

    new-instance v21, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;

    move-object/from16 v0, v21

    move-object/from16 v1, p0

    invoke-direct {v0, v1}, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;-><init>(Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;)V

    invoke-virtual/range {v20 .. v21}, Landroid/webkit/WebView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 125
    :goto_1
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    const/16 v21, 0x1

    move-object/from16 v0, v20

    move-object/from16 v1, p2

    move/from16 v2, v21

    invoke-static {v0, v1, v2}, Lcom/native/client/NativeWebFragment;->access$300(Lcom/native/client/NativeWebFragment;Ljava/lang/String;Z)V

    .line 127
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v5

    .line 128
    .local v5, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v5}, Lcom/native/client/NativeApplication;->checkShowCriticalError()Z

    move-result v20

    if-eqz v20, :cond_7

    .line 130
    const-string v20, "NativeWebFragment"

    const-string v21, "Trying to use WebView after critical error."

    invoke-static/range {v20 .. v21}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 131
    const/16 v20, 0x1

    goto :goto_0

    .line 100
    .end local v5    # "app":Lcom/native/client/NativeApplication;
    :cond_2
    invoke-static {}, Lcom/native/client/NativeSettings;->captchaSolvedUrl()Ljava/lang/String;

    move-result-object v20

    move-object/from16 v0, p2

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_4

    .line 102
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$200(Lcom/native/client/NativeWebFragment;)Z

    move-result v20

    if-eqz v20, :cond_3

    .line 103
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v20

    const/16 v21, 0x11

    invoke-virtual/range {v20 .. v21}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 106
    :goto_2
    const/16 v20, 0x1

    goto :goto_0

    .line 105
    :cond_3
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v20

    const/16 v21, 0x6

    invoke-virtual/range {v20 .. v21}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_2

    .line 108
    :cond_4
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableShellLogoutOnWebViewLogout()Z

    move-result v20

    if-eqz v20, :cond_6

    invoke-static/range {p2 .. p2}, Lcom/native/client/NativeSettings;->isLoginRequiredWebUrl(Ljava/lang/String;)Z

    move-result v20

    if-eqz v20, :cond_6

    .line 110
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-virtual/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->getActivity()Landroid/app/Activity;

    move-result-object v6

    .line 111
    .local v6, "context":Landroid/content/Context;
    if-eqz v6, :cond_5

    .line 112
    const/4 v7, 0x0

    .line 113
    .local v7, "duration":I
    const v20, 0x7f08017f

    move/from16 v0, v20

    invoke-static {v6, v0, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v15

    .line 114
    .local v15, "toast":Landroid/widget/Toast;
    invoke-virtual {v15}, Landroid/widget/Toast;->show()V

    .line 117
    .end local v7    # "duration":I
    .end local v15    # "toast":Landroid/widget/Toast;
    :cond_5
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Lcom/native/client/managers/SessionManager;->doLogout()V

    .line 118
    const/16 v20, 0x1

    goto/16 :goto_0

    .line 122
    .end local v6    # "context":Landroid/content/Context;
    :cond_6
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$100(Lcom/native/client/NativeWebFragment;)Landroid/webkit/WebView;

    move-result-object v20

    const/16 v21, 0x0

    invoke-virtual/range {v20 .. v21}, Landroid/webkit/WebView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    goto/16 :goto_1

    .line 134
    .restart local v5    # "app":Lcom/native/client/NativeApplication;
    :cond_7
    const-string v20, "WebView"

    move-object/from16 v0, v20

    move-object/from16 v1, p2

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    const-string v20, "/games/start?"

    move-object/from16 v0, p2

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v20

    const/16 v21, -0x1

    move/from16 v0, v20

    move/from16 v1, v21

    if-le v0, v1, :cond_12

    .line 138
    invoke-static {}, Lcom/native/client/NativeSettings;->deviceNotSupportedString()Ljava/lang/String;

    move-result-object v10

    .line 139
    .local v10, "reason":Ljava/lang/String;
    if-eqz v10, :cond_8

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableNeonBlocker()Z

    move-result v20

    if-eqz v20, :cond_8

    .line 141
    invoke-static {}, Lcom/native/client/NativeSettings;->deviceNotSupportedSkippable()Z

    move-result v20

    if-nez v20, :cond_8

    .line 143
    const v20, 0x7f080134

    const/16 v21, 0x1

    move/from16 v0, v21

    new-array v0, v0, [Ljava/lang/Object;

    move-object/from16 v21, v0

    const/16 v22, 0x0

    aput-object v10, v21, v22

    invoke-static/range {v20 .. v21}, Lcom/native/client/Utils;->alertExclusivelyFormatted(I[Ljava/lang/Object;)Landroid/app/AlertDialog;

    .line 144
    const/16 v20, 0x1

    goto/16 :goto_0

    .line 149
    :cond_8
    const/4 v3, 0x0

    .line 150
    .local v3, "accessId":Ljava/lang/String;
    const/4 v8, 0x0

    .line 151
    .local v8, "gameInstanceId":Ljava/lang/String;
    const/16 v17, 0x0

    .line 156
    .local v17, "userId":Ljava/lang/String;
    const/4 v11, -0x1

    .line 158
    .local v11, "requestType":I
    invoke-static/range {p2 .. p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v16

    .line 159
    .local v16, "uriObject":Landroid/net/Uri;
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    const-string v21, "placeid"

    move-object/from16 v0, v16

    move-object/from16 v1, v21

    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v20 .. v21}, Lcom/native/client/NativeWebFragment;->access$402(Lcom/native/client/NativeWebFragment;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v20

    if-nez v20, :cond_b

    .line 162
    const-string v20, "userID"

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    .line 163
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v20

    if-nez v20, :cond_9

    if-nez v17, :cond_9

    .line 165
    const-string v20, "Missing placeid and userID."

    invoke-static/range {v20 .. v20}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 166
    const/16 v20, 0x1

    goto/16 :goto_0

    .line 168
    :cond_9
    const/4 v11, 0x1

    .line 190
    :cond_a
    :goto_3
    const/16 v20, -0x1

    move/from16 v0, v20

    if-ne v11, v0, :cond_e

    .line 192
    const-string v20, "NativeWebFragment"

    const-string v21, "Game join request type not set."

    invoke-static/range {v20 .. v21}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 193
    const-string v20, "Error joining game - could not determine join type."

    invoke-static/range {v20 .. v20}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 194
    const/16 v20, 0x0

    goto/16 :goto_0

    .line 170
    :cond_b
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v20

    if-eqz v20, :cond_a

    if-nez v17, :cond_a

    .line 175
    const-string v20, "accessCode"

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 176
    if-nez v3, :cond_d

    .line 178
    const-string v20, "gameInstanceId"

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 179
    if-nez v8, :cond_c

    .line 180
    const/4 v11, 0x0

    goto :goto_3

    .line 182
    :cond_c
    const/4 v11, 0x3

    goto :goto_3

    .line 186
    :cond_d
    const/4 v11, 0x2

    goto :goto_3

    .line 197
    :cond_e
    const-string v20, "NativeWebFragment"

    const-string v21, "Signalling Service PlaceId:%s"

    const/16 v22, 0x1

    move/from16 v0, v22

    new-array v0, v0, [Ljava/lang/Object;

    move-object/from16 v22, v0

    const/16 v23, 0x0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v24, v0

    invoke-static/range {v24 .. v24}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v24

    aput-object v24, v22, v23

    invoke-static/range {v21 .. v22}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v20 .. v21}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-virtual/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->getActivity()Landroid/app/Activity;

    move-result-object v12

    check-cast v12, Lcom/native/client/NativeActivity;

    .line 200
    .local v12, "nativeActivity":Lcom/native/client/NativeActivity;
    invoke-static {v12}, Lcom/native/client/UpgradeCheckHelper;->showUpdateDialogIfRequired(Lcom/native/client/NativeActivity;)Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    move-result-object v13

    .line 202
    .local v13, "status":Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    sget-object v20, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    move-object/from16 v0, v20

    if-eq v13, v0, :cond_f

    sget-object v20, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    move-object/from16 v0, v20

    if-eq v13, v0, :cond_f

    .line 205
    new-instance v18, Landroid/os/Bundle;

    invoke-direct/range {v18 .. v18}, Landroid/os/Bundle;-><init>()V

    .line 206
    .local v18, "userParams":Landroid/os/Bundle;
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v20

    if-eqz v20, :cond_10

    .line 207
    const-string v20, "placeId"

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v21, v0

    invoke-static/range {v21 .. v21}, Lcom/native/client/NativeWebFragment;->access$400(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v21

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 218
    :goto_4
    const-string v20, "accessCode"

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 219
    const-string v20, "gameId"

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    invoke-virtual {v0, v1, v8}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    const-string v20, "requestType"

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    invoke-virtual {v0, v1, v11}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 224
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v20

    const/16 v21, 0x65

    move-object/from16 v0, v20

    move/from16 v1, v21

    move-object/from16 v2, v18

    invoke-virtual {v0, v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(ILandroid/os/Bundle;)V

    .line 228
    .end local v18    # "userParams":Landroid/os/Bundle;
    :cond_f
    const/16 v20, 0x1

    goto/16 :goto_0

    .line 210
    .restart local v18    # "userParams":Landroid/os/Bundle;
    :cond_10
    const-string v20, "placeId"

    const/16 v21, 0x0

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 212
    if-eqz v17, :cond_11

    .line 213
    const-string v20, "userId"

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v21

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    goto :goto_4

    .line 215
    :cond_11
    const-string v20, "userId"

    const/16 v21, 0x0

    move-object/from16 v0, v18

    move-object/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    goto :goto_4

    .line 230
    .end local v3    # "accessId":Ljava/lang/String;
    .end local v8    # "gameInstanceId":Ljava/lang/String;
    .end local v10    # "reason":Ljava/lang/String;
    .end local v11    # "requestType":I
    .end local v12    # "nativeActivity":Lcom/native/client/NativeActivity;
    .end local v13    # "status":Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    .end local v16    # "uriObject":Landroid/net/Uri;
    .end local v17    # "userId":Ljava/lang/String;
    .end local v18    # "userParams":Landroid/os/Bundle;
    :cond_12
    const-string v20, "mobile-app-upgrades/buy?"

    move-object/from16 v0, p2

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v20

    const/16 v21, -0x1

    move/from16 v0, v20

    move/from16 v1, v21

    if-le v0, v1, :cond_15

    .line 232
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-virtual/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->getActivity()Landroid/app/Activity;

    move-result-object v4

    check-cast v4, Lcom/native/client/NativeActivity;

    .line 233
    .local v4, "activity":Lcom/native/client/NativeActivity;
    invoke-virtual {v4}, Lcom/native/client/NativeActivity;->getStoreManager()Lcom/native/client/StoreManager;

    move-result-object v14

    .line 234
    .local v14, "storeManager":Lcom/native/client/StoreManager;
    if-nez v14, :cond_14

    .line 236
    const-string v20, "Please upgrade your Android Version to allow Purchasing"

    invoke-static/range {v20 .. v20}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 237
    const-string v20, "WebView"

    new-instance v21, Ljava/lang/StringBuilder;

    invoke-direct/range {v21 .. v21}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, v21

    move-object/from16 v1, p2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    const-string v22, "/PurchaseFailedDueToOldAndroidVersion"

    invoke-virtual/range {v21 .. v22}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v20 .. v21}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    :cond_13
    :goto_5
    const/16 v20, 0x1

    goto/16 :goto_0

    .line 241
    :cond_14
    invoke-static/range {p2 .. p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v16

    .line 242
    .restart local v16    # "uriObject":Landroid/net/Uri;
    const-string v20, "id"

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 243
    .local v9, "productId":Ljava/lang/String;
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$500(Lcom/native/client/NativeWebFragment;)Ljava/lang/String;

    move-result-object v20

    new-instance v21, Ljava/lang/StringBuilder;

    invoke-direct/range {v21 .. v21}, Ljava/lang/StringBuilder;-><init>()V

    const-string v22, "purchaseStart"

    invoke-virtual/range {v21 .. v22}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    move-object/from16 v0, v21

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v21

    invoke-static/range {v20 .. v21}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v20

    const-string v21, "isReturningFromPurchase"

    const/16 v22, 0x1

    invoke-interface/range {v20 .. v22}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 247
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v19

    .line 248
    .local v19, "username":Ljava/lang/String;
    move-object/from16 v0, p2

    move-object/from16 v1, v19

    invoke-virtual {v14, v4, v0, v1}, Lcom/native/client/StoreManager;->doInAppPurchaseForUrl(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v20

    if-nez v20, :cond_13

    .line 250
    const-string v20, "Please setup Google Play Store to make purchases."

    invoke-static/range {v20 .. v20}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 251
    const-string v20, "StoreManager"

    const-string v21, "PurchaseFailedDueToGooglePlayStoreNotSetup"

    invoke-static/range {v20 .. v21}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 257
    .end local v4    # "activity":Lcom/native/client/NativeActivity;
    .end local v9    # "productId":Ljava/lang/String;
    .end local v14    # "storeManager":Lcom/native/client/StoreManager;
    .end local v16    # "uriObject":Landroid/net/Uri;
    .end local v19    # "username":Ljava/lang/String;
    :cond_15
    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    move-object/from16 v20, v0

    invoke-static/range {v20 .. v20}, Lcom/native/client/NativeWebFragment;->access$600(Lcom/native/client/NativeWebFragment;)Landroid/widget/TextView;

    move-result-object v20

    move-object/from16 v0, v20

    move-object/from16 v1, p2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 258
    invoke-virtual/range {p1 .. p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 260
    const/16 v20, 0x1

    goto/16 :goto_0
.end method
