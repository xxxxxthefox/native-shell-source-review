.class Lcom/native/client/FragmentSignUp$5;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentSignUp;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentSignUp;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 216
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$5;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 2
    .param p1, "v"    # Landroid/widget/TextView;
    .param p2, "actionId"    # I
    .param p3, "event"    # Landroid/view/KeyEvent;

    .prologue
    const/4 v0, 0x1

    .line 219
    const/4 v1, 0x5

    if-ne p2, v1, :cond_0

    .line 220
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$5;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$300(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 230
    :goto_0
    return v0

    .line 224
    :cond_0
    const/4 v1, 0x6

    if-ne p2, v1, :cond_1

    .line 225
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$5;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$400(Lcom/native/client/FragmentSignUp;)Landroid/widget/EditText;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/EditText;->clearFocus()V

    .line 226
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$5;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$500(Lcom/native/client/FragmentSignUp;)Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    goto :goto_0

    .line 230
    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method
