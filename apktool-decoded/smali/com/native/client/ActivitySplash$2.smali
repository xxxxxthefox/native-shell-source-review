.class Lcom/native/client/ActivitySplash$2;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivitySplash;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 127
    iput-object p1, p0, Lcom/native/client/ActivitySplash$2;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 6
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 133
    :try_start_0
    invoke-static {}, Lcom/native/client/Utils;->getNumberAndLengthOfAuthCookies()[I

    move-result-object v1

    .line 134
    .local v1, "result":[I
    iget-object v2, p0, Lcom/native/client/ActivitySplash$2;->this$0:Lcom/native/client/ActivitySplash;

    const/4 v3, 0x0

    aget v3, v1, v3

    iput v3, v2, Lcom/native/client/ActivitySplash;->postNumAuthCookiesPresent:I

    .line 135
    iget-object v2, p0, Lcom/native/client/ActivitySplash$2;->this$0:Lcom/native/client/ActivitySplash;

    const/4 v3, 0x1

    aget v3, v1, v3

    iput v3, v2, Lcom/native/client/ActivitySplash;->postLengthOfFirstAuthCookie:I

    .line 138
    new-instance v2, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "browserTrackerId"

    const-string v4, ""

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sput-object v2, Lcom/native/client/NativeSettings;->mBrowserTrackerId:Ljava/lang/String;

    .line 139
    invoke-static {}, Lcom/native/client/http/CookieConsistencyChecker;->secondStageCheck()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    .end local v1    # "result":[I
    :goto_0
    const-string v2, "appLaunch"

    invoke-static {v2}, Lcom/native/client/RbxAnalytics;->fireAppLaunch(Ljava/lang/String;)V

    .line 146
    iget-object v2, p0, Lcom/native/client/ActivitySplash$2;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v4

    invoke-static {v2, v4, v5}, Lcom/native/client/ActivitySplash;->access$002(Lcom/native/client/ActivitySplash;J)J

    .line 147
    iget-object v2, p0, Lcom/native/client/ActivitySplash$2;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseTime()J

    move-result-wide v4

    invoke-static {v2, v4, v5}, Lcom/native/client/ActivitySplash;->access$100(Lcom/native/client/ActivitySplash;J)V

    .line 148
    return-void

    .line 140
    :catch_0
    move-exception v0

    .line 141
    .local v0, "e":Lorg/json/JSONException;
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0
.end method
