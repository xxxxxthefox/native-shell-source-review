.class Lcom/native/client/FragmentCreateUsername$9;
.super Ljava/lang/Object;
.source "FragmentCreateUsername.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentCreateUsername;->launchUsernameSuggestion(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentCreateUsername;

.field final synthetic val$onLaunch:Z


# direct methods
.method constructor <init>(Lcom/native/client/FragmentCreateUsername;Z)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 366
    iput-object p1, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    iput-boolean p2, p0, Lcom/native/client/FragmentCreateUsername$9;->val$onLaunch:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 5
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    const/4 v4, 0x1

    .line 369
    const-string v0, ""

    .line 370
    .local v0, "error":Ljava/lang/String;
    const-string v1, "username"

    .line 371
    .local v1, "field":Ljava/lang/String;
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    .line 372
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$200(Lcom/native/client/FragmentCreateUsername;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 373
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const-string v3, "This username is not allowed! Please try another."

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 374
    const-string v0, "UsernameNotAllowed"

    .line 391
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    .line 392
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    sget-object v3, Lcom/native/client/FragmentCreateUsername$ValidationState;->INVALID:Lcom/native/client/FragmentCreateUsername$ValidationState;

    invoke-static {v2, v3}, Lcom/native/client/FragmentCreateUsername;->access$302(Lcom/native/client/FragmentCreateUsername;Lcom/native/client/FragmentCreateUsername$ValidationState;)Lcom/native/client/FragmentCreateUsername$ValidationState;

    .line 393
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$600(Lcom/native/client/FragmentCreateUsername;)V

    .line 394
    const-string v2, "socialSignUp"

    invoke-static {v2, v1, v4}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 402
    :goto_1
    return-void

    .line 377
    :cond_0
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->setTextBoxText(Ljava/lang/String;)V

    .line 378
    iget-boolean v2, p0, Lcom/native/client/FragmentCreateUsername$9;->val$onLaunch:Z

    if-eqz v2, :cond_1

    .line 379
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const-string v3, "Try this username!"

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 383
    :goto_2
    const-string v0, "UsernameTaken"

    goto :goto_0

    .line 381
    :cond_1
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const-string v3, "That username was already taken! Try this one instead."

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    goto :goto_2

    .line 387
    :cond_2
    const-string v0, "NoResponseSuggestion"

    .line 388
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const-string v3, "Could not contact server. Please try again later."

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    goto :goto_0

    .line 397
    :cond_3
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    sget-object v3, Lcom/native/client/FragmentCreateUsername$ValidationState;->VALID:Lcom/native/client/FragmentCreateUsername$ValidationState;

    invoke-static {v2, v3}, Lcom/native/client/FragmentCreateUsername;->access$302(Lcom/native/client/FragmentCreateUsername;Lcom/native/client/FragmentCreateUsername$ValidationState;)Lcom/native/client/FragmentCreateUsername$ValidationState;

    .line 398
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername$9;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v2}, Lcom/native/client/FragmentCreateUsername;->access$000(Lcom/native/client/FragmentCreateUsername;)V

    .line 400
    const-string v2, "socialSignUp"

    invoke-static {v2, v1, v0, v4}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_1
.end method
