.class Lcom/native/client/SocialManager$5;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/gigya/socialize/GSResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookConnectStart()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$startTime:J


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;J)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 417
    iput-object p1, p0, Lcom/native/client/SocialManager$5;->this$0:Lcom/native/client/SocialManager;

    iput-wide p2, p0, Lcom/native/client/SocialManager$5;->val$startTime:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGSResponse(Ljava/lang/String;Lcom/gigya/socialize/GSResponse;Ljava/lang/Object;)V
    .locals 10
    .param p1, "s"    # Ljava/lang/String;
    .param p2, "gsResponse"    # Lcom/gigya/socialize/GSResponse;
    .param p3, "o"    # Ljava/lang/Object;

    .prologue
    .line 420
    if-eqz p2, :cond_0

    const-string v0, "errorCode"

    const/4 v1, 0x1

    invoke-virtual {p2, v0, v1}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-nez v0, :cond_0

    .line 421
    invoke-static {}, Lcom/native/client/SocialManager;->access$800()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Lcom/gigya/socialize/GSResponse;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 422
    iget-object v0, p0, Lcom/native/client/SocialManager$5;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v0}, Lcom/native/client/SocialManager;->access$900(Lcom/native/client/SocialManager;)V

    .line 436
    :goto_0
    return-void

    .line 424
    :cond_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    const/16 v1, 0xf

    invoke-virtual {v0, v1}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 425
    const v0, 0x7f0800ae

    invoke-static {v0}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    .line 426
    const-string v0, "settings"

    const-string v1, "GigyaReturnedError"

    const-string v2, "connectFacebook"

    invoke-static {v0, v1, v2}, Lcom/native/client/RbxAnalytics;->fireClientSideError(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    const-string v4, ""

    .line 429
    .local v4, "tempBody":Ljava/lang/String;
    if-eqz p2, :cond_1

    .line 430
    invoke-virtual {p2}, Lcom/gigya/socialize/GSResponse;->getResponseText()Ljava/lang/String;

    move-result-object v4

    .line 432
    :cond_1
    const-string v1, "FailureGigya"

    const/4 v2, 0x0

    const-string v3, "GSAPI.addConnection"

    .line 434
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/SocialManager$5;->val$startTime:J

    sub-long/2addr v6, v8

    const-string v8, "facebook"

    .line 432
    invoke-static/range {v1 .. v8}, Lcom/native/client/managers/RbxReportingManager;->fireSocialConnectFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    goto :goto_0
.end method
