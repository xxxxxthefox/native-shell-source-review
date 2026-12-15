.class Lcom/native/client/FragmentLogin$5;
.super Ljava/lang/Object;
.source "FragmentLogin.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentLogin;->onLoginButtonClick()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentLogin;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentLogin;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 159
    iput-object p1, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 162
    invoke-static {}, Lcom/native/client/FragmentLogin;->access$200()Ljava/lang/String;

    move-result-object v2

    const-string v3, "submit"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$300(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    .line 164
    .local v1, "username":Ljava/lang/String;
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 166
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$400(Lcom/native/client/FragmentLogin;)V

    .line 167
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$500(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const v3, 0x7f080116

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 187
    :goto_0
    return-void

    .line 170
    :cond_0
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$500(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/components/RbxEditText;->reset()V

    .line 172
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$600(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 173
    .local v0, "password":Ljava/lang/String;
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 175
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$400(Lcom/native/client/FragmentLogin;)V

    .line 176
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$700(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    const v3, 0x7f080115

    invoke-virtual {v2, v3}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 177
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$600(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/EditText;->requestFocus()Z

    .line 178
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$800(Lcom/native/client/FragmentLogin;)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v3}, Lcom/native/client/FragmentLogin;->access$600(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;

    move-result-object v3

    invoke-static {v2, v3}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    goto :goto_0

    .line 182
    :cond_1
    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-static {v2}, Lcom/native/client/FragmentLogin;->access$700(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/components/RbxEditText;->reset()V

    .line 186
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v3

    iget-object v2, p0, Lcom/native/client/FragmentLogin$5;->this$0:Lcom/native/client/FragmentLogin;

    invoke-virtual {v2}, Lcom/native/client/FragmentLogin;->getActivity()Landroid/app/Activity;

    move-result-object v2

    check-cast v2, Lcom/native/client/NativeActivity;

    invoke-virtual {v3, v1, v0, v2}, Lcom/native/client/managers/SessionManager;->doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V

    goto :goto_0
.end method
