.class Lcom/native/client/FragmentChangePassword$9;
.super Ljava/lang/Object;
.source "FragmentChangePassword.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentChangePassword;->onButtonClicked()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentChangePassword;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentChangePassword;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 219
    iput-object p1, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 12

    .prologue
    const/4 v11, 0x0

    const/4 v10, 0x1

    .line 222
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$600(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v7

    .line 223
    .local v7, "userOldPassword":Ljava/lang/String;
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$500(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v6

    .line 224
    .local v6, "userNewPassword":Ljava/lang/String;
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$300(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v5

    .line 226
    .local v5, "userConfirmPassword":Ljava/lang/String;
    const/4 v2, 0x0

    .line 228
    .local v2, "missing":Z
    if-eqz v7, :cond_0

    const-string v8, ""

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    .line 229
    :cond_0
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$600(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    const v9, 0x7f08007c

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 230
    :cond_1
    if-eqz v6, :cond_2

    const-string v8, ""

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    .line 231
    :cond_2
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$500(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    const v9, 0x7f08007b

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 232
    :cond_3
    if-eqz v5, :cond_4

    const-string v8, ""

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_5

    .line 233
    :cond_4
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$300(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    const v9, 0x7f080079

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 235
    :cond_5
    if-eqz v2, :cond_7

    .line 236
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$700(Lcom/native/client/FragmentChangePassword;)V

    .line 266
    :cond_6
    :goto_0
    return-void

    .line 240
    :cond_7
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    .line 242
    .local v1, "keyValues":Landroid/content/SharedPreferences;
    const-string v8, "username"

    const-string v9, ""

    invoke-interface {v1, v8, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 244
    .local v4, "savedUsername":Ljava/lang/String;
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_8

    .line 246
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$500(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    const v9, 0x7f08007a

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 248
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$600(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 249
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$500(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 250
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$300(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 252
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$300(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;

    move-result-object v8

    invoke-virtual {v8, v11}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 253
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8}, Lcom/native/client/FragmentChangePassword;->access$700(Lcom/native/client/FragmentChangePassword;)V

    goto :goto_0

    .line 254
    :cond_8
    iget-object v8, p0, Lcom/native/client/FragmentChangePassword$9;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v8, v6, v10, v10}, Lcom/native/client/FragmentChangePassword;->access$800(Lcom/native/client/FragmentChangePassword;Ljava/lang/String;ZZ)Z

    move-result v8

    if-eqz v8, :cond_6

    .line 256
    invoke-static {v7, v6, v5}, Lcom/native/client/NativeSettings;->changePasswordParams(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 257
    .local v3, "params":Ljava/lang/String;
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->changePasswordUrl()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lcom/native/client/FragmentChangePassword$9$1;

    invoke-direct {v9, p0, v4, v6}, Lcom/native/client/FragmentChangePassword$9$1;-><init>(Lcom/native/client/FragmentChangePassword$9;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v8, v3, v11, v9}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 264
    .local v0, "changePasswordRequest":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    goto :goto_0
.end method
