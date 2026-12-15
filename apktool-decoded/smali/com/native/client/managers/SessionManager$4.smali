.class Lcom/native/client/managers/SessionManager$4;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/managers/SessionManager;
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
    .line 202
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 14
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v3, 0x0

    const/4 v4, 0x1

    .line 205
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v1

    const/16 v2, 0xc8

    if-eq v1, v2, :cond_2

    .line 206
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$600(Lcom/native/client/managers/SessionManager;)J

    move-result-wide v12

    .line 207
    .local v12, "savedLoginTime":J
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 208
    const-wide/16 v6, 0x0

    cmp-long v1, v12, v6

    if-lez v1, :cond_1

    .line 209
    const-string v1, "FailureInvalidUserSession"

    .line 211
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v2

    .line 213
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->url()Ljava/lang/String;

    move-result-object v5

    .line 214
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v12

    invoke-static {v6, v7}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    .line 215
    invoke-static {v7}, Lcom/native/client/managers/SessionManager;->access$100(Lcom/native/client/managers/SessionManager;)Ljava/lang/String;

    move-result-object v7

    .line 216
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v8

    .line 209
    invoke-static/range {v1 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireLoginFailure(Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 218
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$600(Lcom/native/client/managers/SessionManager;)J

    move-result-wide v6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$700(Lcom/native/client/managers/SessionManager;)J

    move-result-wide v10

    invoke-static/range {v6 .. v11}, Lcom/native/client/managers/RbxReportingManager;->fireAutoLoginFailure(JJJ)V

    .line 221
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableAuthCookieAnalytics()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 222
    invoke-static {}, Lcom/native/client/Utils;->getNumberAndLengthOfAuthCookies()[I

    move-result-object v0

    .line 223
    .local v0, "result":[I
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    iget v1, v1, Lcom/native/client/managers/SessionManager;->preNumAuthCookiesPresent:I

    iget-object v2, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    iget v2, v2, Lcom/native/client/managers/SessionManager;->preLengthOfFirstAuthCookie:I

    const-string v5, "pre_getUserInfo"

    invoke-static {v1, v2, v5}, Lcom/native/client/managers/RbxReportingManager;->fireAuthCookieAnalytics(IILjava/lang/String;)V

    .line 224
    aget v1, v0, v3

    aget v2, v0, v4

    const-string v3, "post_getUserInfo"

    invoke-static {v1, v2, v3}, Lcom/native/client/managers/RbxReportingManager;->fireAuthCookieAnalytics(IILjava/lang/String;)V

    .line 228
    .end local v0    # "result":[I
    :cond_0
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$800(Lcom/native/client/managers/SessionManager;)V

    .line 229
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$900(Lcom/native/client/managers/SessionManager;)V

    .line 237
    .end local v12    # "savedLoginTime":J
    :cond_1
    :goto_0
    return-void

    .line 232
    :cond_2
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->setIsLoggedIn()V

    .line 233
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->requestUserInfoUpdate()V

    .line 234
    iget-object v1, p0, Lcom/native/client/managers/SessionManager$4;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/native/client/managers/SessionManager;->access$1000(Lcom/native/client/managers/SessionManager;Ljava/lang/String;)V

    .line 235
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    invoke-virtual {v1, v4}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    goto :goto_0
.end method
