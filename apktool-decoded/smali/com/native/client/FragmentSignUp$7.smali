.class Lcom/native/client/FragmentSignUp$7;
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
    .line 242
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$7;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 1
    .param p1, "v"    # Landroid/widget/TextView;
    .param p2, "actionId"    # I
    .param p3, "event"    # Landroid/view/KeyEvent;

    .prologue
    .line 245
    const/4 v0, 0x6

    if-ne p2, v0, :cond_0

    .line 246
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$7;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$600(Lcom/native/client/FragmentSignUp;)Landroid/widget/EditText;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/EditText;->clearFocus()V

    .line 248
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$7;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$500(Lcom/native/client/FragmentSignUp;)Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 249
    const/4 v0, 0x1

    .line 252
    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
