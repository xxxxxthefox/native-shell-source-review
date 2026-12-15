.class Lcom/native/client/FragmentCreateUsername$7;
.super Ljava/lang/Object;
.source "FragmentCreateUsername.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentCreateUsername;->launchRemoteUsernameCheck(Landroid/os/Handler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentCreateUsername;

.field final synthetic val$uiThreadHandler:Landroid/os/Handler;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentCreateUsername;Landroid/os/Handler;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 263
    iput-object p1, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    iput-object p2, p0, Lcom/native/client/FragmentCreateUsername$7;->val$uiThreadHandler:Landroid/os/Handler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 9
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v8, 0x1

    .line 266
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    .line 268
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 269
    .local v2, "j":Lorg/json/JSONObject;
    const-string v3, "IsValid"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 270
    .local v1, "isValid":Z
    if-eqz v1, :cond_0

    .line 271
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    sget-object v4, Lcom/native/client/FragmentCreateUsername$ValidationState;->VALID:Lcom/native/client/FragmentCreateUsername$ValidationState;

    invoke-static {v3, v4}, Lcom/native/client/FragmentCreateUsername;->access$302(Lcom/native/client/FragmentCreateUsername;Lcom/native/client/FragmentCreateUsername$ValidationState;)Lcom/native/client/FragmentCreateUsername$ValidationState;

    .line 272
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 273
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$000(Lcom/native/client/FragmentCreateUsername;)V

    .line 292
    .end local v1    # "isValid":Z
    .end local v2    # "j":Lorg/json/JSONObject;
    :goto_0
    return-void

    .line 275
    .restart local v1    # "isValid":Z
    .restart local v2    # "j":Lorg/json/JSONObject;
    :cond_0
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->val$uiThreadHandler:Landroid/os/Handler;

    new-instance v4, Lcom/native/client/FragmentCreateUsername$7$1;

    invoke-direct {v4, p0}, Lcom/native/client/FragmentCreateUsername$7$1;-><init>(Lcom/native/client/FragmentCreateUsername$7;)V

    const-wide/16 v6, 0x3e8

    invoke-virtual {v3, v4, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 282
    .end local v1    # "isValid":Z
    .end local v2    # "j":Lorg/json/JSONObject;
    :catch_0
    move-exception v0

    .line 283
    .local v0, "e":Lorg/json/JSONException;
    const-string v3, "socialSignUp"

    const-string v4, "username"

    const-string v5, "ValidationJSONException"

    invoke-static {v3, v4, v5, v8}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 284
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const-string v4, "Server response failed. Please try again later."

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 285
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$600(Lcom/native/client/FragmentCreateUsername;)V

    goto :goto_0

    .line 288
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_1
    const-string v3, "socialSignUp"

    const-string v4, "username"

    const-string v5, "NoResponse"

    invoke-static {v3, v4, v5, v8}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 289
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const-string v4, "Could not contact server. Please try again later."

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 290
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername$7;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v3}, Lcom/native/client/FragmentCreateUsername;->access$600(Lcom/native/client/FragmentCreateUsername;)V

    goto :goto_0
.end method
