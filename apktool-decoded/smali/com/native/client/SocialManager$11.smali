.class Lcom/native/client/SocialManager$11;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/gigya/socialize/GSResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookGetUserInfoFinalStage(Lcom/gigya/socialize/GSObject;Lcom/native/client/OnRbxGetUserInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$listener:Lcom/native/client/OnRbxGetUserInfo;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;Lcom/native/client/OnRbxGetUserInfo;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 641
    iput-object p1, p0, Lcom/native/client/SocialManager$11;->this$0:Lcom/native/client/SocialManager;

    iput-object p2, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGSResponse(Ljava/lang/String;Lcom/gigya/socialize/GSResponse;Ljava/lang/Object;)V
    .locals 6
    .param p1, "s"    # Ljava/lang/String;
    .param p2, "gsResponse"    # Lcom/gigya/socialize/GSResponse;
    .param p3, "o"    # Ljava/lang/Object;

    .prologue
    const/4 v4, 0x0

    const/4 v3, 0x1

    .line 645
    const-string v2, "errorCode"

    invoke-virtual {p2, v2, v3}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v2

    if-nez v2, :cond_3

    .line 649
    :try_start_0
    new-instance v1, Lcom/gigya/socialize/GSObject;

    const-string v2, "identities"

    const/4 v3, 0x0

    invoke-virtual {p2, v2, v3}, Lcom/gigya/socialize/GSResponse;->getArray(Ljava/lang/String;Lcom/gigya/socialize/GSArray;)Lcom/gigya/socialize/GSArray;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lcom/gigya/socialize/GSArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/gigya/socialize/GSObject;-><init>(Ljava/lang/String;)V

    .line 650
    .local v1, "temp":Lcom/gigya/socialize/GSObject;
    const-string v2, "provider"

    const-string v3, ""

    invoke-virtual {v1, v2, v3}, Lcom/gigya/socialize/GSObject;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "facebook"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 651
    const/4 v2, 0x1

    sput-boolean v2, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    .line 652
    :cond_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v2

    const/16 v3, 0xc

    invoke-virtual {v2, v3}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 656
    const-string v2, "facebookGetUserInfo"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "isConnectedFacebook="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget-boolean v4, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 657
    iget-object v2, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    if-eqz v2, :cond_1

    .line 658
    iget-object v2, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-virtual {v2}, Lcom/native/client/OnRbxGetUserInfo;->onResponse()V

    .line 665
    .end local v1    # "temp":Lcom/gigya/socialize/GSObject;
    :cond_1
    :goto_0
    return-void

    .line 653
    :catch_0
    move-exception v0

    .line 654
    .local v0, "e":Ljava/lang/Exception;
    const/4 v2, 0x0

    :try_start_1
    sput-boolean v2, Lcom/native/client/SocialManager;->isConnectedFacebook:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 656
    const-string v2, "facebookGetUserInfo"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "isConnectedFacebook="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget-boolean v4, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 657
    iget-object v2, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    if-eqz v2, :cond_1

    .line 658
    iget-object v2, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-virtual {v2}, Lcom/native/client/OnRbxGetUserInfo;->onResponse()V

    goto :goto_0

    .line 656
    .end local v0    # "e":Ljava/lang/Exception;
    :catchall_0
    move-exception v2

    const-string v3, "facebookGetUserInfo"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "isConnectedFacebook="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-boolean v5, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 657
    iget-object v3, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    if-eqz v3, :cond_2

    .line 658
    iget-object v3, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-virtual {v3}, Lcom/native/client/OnRbxGetUserInfo;->onResponse()V

    .line 659
    :cond_2
    throw v2

    .line 660
    :cond_3
    const-string v2, "errorCode"

    invoke-virtual {p2, v2, v3}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v2

    const v3, 0x6263d

    if-ne v2, v3, :cond_1

    .line 662
    invoke-static {}, Lcom/gigya/socialize/android/GSAPI;->getInstance()Lcom/gigya/socialize/android/GSAPI;

    move-result-object v2

    invoke-virtual {v2, v4}, Lcom/gigya/socialize/android/GSAPI;->setSession(Lcom/gigya/socialize/android/GSSession;)V

    .line 663
    iget-object v2, p0, Lcom/native/client/SocialManager$11;->this$0:Lcom/native/client/SocialManager;

    iget-object v3, p0, Lcom/native/client/SocialManager$11;->val$listener:Lcom/native/client/OnRbxGetUserInfo;

    invoke-virtual {v2, v3}, Lcom/native/client/SocialManager;->facebookGetUserInfoStart(Lcom/native/client/OnRbxGetUserInfo;)V

    goto :goto_0
.end method
