.class Lcom/native/client/SocialManager$1;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/gigya/socialize/GSResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookLoginStart()V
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
    .line 89
    iput-object p1, p0, Lcom/native/client/SocialManager$1;->this$0:Lcom/native/client/SocialManager;

    iput-wide p2, p0, Lcom/native/client/SocialManager$1;->val$startTime:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGSResponse(Ljava/lang/String;Lcom/gigya/socialize/GSResponse;Ljava/lang/Object;)V
    .locals 12
    .param p1, "s"    # Ljava/lang/String;
    .param p2, "gsResponse"    # Lcom/gigya/socialize/GSResponse;
    .param p3, "o"    # Ljava/lang/Object;

    .prologue
    const/4 v3, 0x1

    .line 92
    if-eqz p2, :cond_0

    const-string v0, "errorCode"

    invoke-virtual {p2, v0, v3}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-nez v0, :cond_0

    .line 93
    iget-object v0, p0, Lcom/native/client/SocialManager$1;->this$0:Lcom/native/client/SocialManager;

    invoke-virtual {p2}, Lcom/gigya/socialize/GSResponse;->getData()Lcom/gigya/socialize/GSObject;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/SocialManager;->access$000(Lcom/native/client/SocialManager;Lcom/gigya/socialize/GSObject;)V

    .line 101
    :goto_0
    return-void

    .line 95
    :cond_0
    iget-object v0, p0, Lcom/native/client/SocialManager$1;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v0}, Lcom/native/client/SocialManager;->access$100(Lcom/native/client/SocialManager;)V

    .line 96
    const-string v1, "FailureGigyaLogin"

    const-string v0, "errorCode"

    .line 97
    invoke-virtual {p2, v0, v3}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v2

    iget-object v0, p0, Lcom/native/client/SocialManager$1;->this$0:Lcom/native/client/SocialManager;

    invoke-static {v0}, Lcom/native/client/SocialManager;->access$200(Lcom/native/client/SocialManager;)Z

    move-result v4

    const-string v5, "GSAPI.login"

    .line 98
    invoke-virtual {p2}, Lcom/gigya/socialize/GSResponse;->getData()Lcom/gigya/socialize/GSObject;

    move-result-object v0

    invoke-virtual {v0}, Lcom/gigya/socialize/GSObject;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, ""

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-wide v10, p0, Lcom/native/client/SocialManager$1;->val$startTime:J

    sub-long/2addr v8, v10

    .line 96
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0
.end method
