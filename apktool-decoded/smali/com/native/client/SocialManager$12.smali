.class Lcom/native/client/SocialManager$12;
.super Lcom/native/client/OnRbxGetUserInfo;
.source "SocialManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookConnectOrDisconnectStart(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$ctx:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;ZLjava/lang/String;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;
    .param p2, "oldFb"    # Z

    .prologue
    .line 670
    iput-object p1, p0, Lcom/native/client/SocialManager$12;->this$0:Lcom/native/client/SocialManager;

    iput-object p3, p0, Lcom/native/client/SocialManager$12;->val$ctx:Ljava/lang/String;

    invoke-direct {p0, p2}, Lcom/native/client/OnRbxGetUserInfo;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public onResponse()V
    .locals 2

    .prologue
    .line 673
    iget-boolean v0, p0, Lcom/native/client/SocialManager$12;->wasFbConnected:Z

    sget-boolean v1, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    if-ne v0, v1, :cond_2

    .line 674
    sget-boolean v0, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    if-eqz v0, :cond_1

    .line 675
    sget-boolean v0, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-eqz v0, :cond_0

    .line 676
    iget-object v0, p0, Lcom/native/client/SocialManager$12;->val$ctx:Ljava/lang/String;

    const-string v1, "disconnect"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 677
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/native/client/SocialManager;->facebookDisconnectStart(Z)V

    .line 694
    :goto_0
    return-void

    .line 679
    :cond_0
    const-string v0, "Your account needs a password before you can disconnect from Facebook!"

    invoke-static {v0}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    goto :goto_0

    .line 682
    :cond_1
    iget-object v0, p0, Lcom/native/client/SocialManager$12;->val$ctx:Ljava/lang/String;

    const-string v1, "connect"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 683
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->facebookConnectStart()V

    goto :goto_0

    .line 686
    :cond_2
    sget-boolean v0, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    if-eqz v0, :cond_3

    .line 687
    const v0, 0x7f0800ad

    invoke-static {v0}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 688
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_0

    .line 690
    :cond_3
    const v0, 0x7f0800b0

    invoke-static {v0}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 691
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/16 v1, 0xb

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_0
.end method
