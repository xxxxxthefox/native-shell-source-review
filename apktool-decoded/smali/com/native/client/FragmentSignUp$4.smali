.class Lcom/native/client/FragmentSignUp$4;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Lcom/native/client/components/OnRbxFocusChanged;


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
    .line 206
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$4;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public focusChanged(Landroid/view/View;Z)V
    .locals 2
    .param p1, "v"    # Landroid/view/View;
    .param p2, "hasFocus"    # Z

    .prologue
    .line 209
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$4;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$100(Lcom/native/client/FragmentSignUp;)Z

    move-result v0

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    .line 210
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$4;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v1, Lcom/native/client/FragmentSignUp$ValidationOp;->PASSWORD:Lcom/native/client/FragmentSignUp$ValidationOp;

    invoke-virtual {v0, v1}, Lcom/native/client/FragmentSignUp;->doValidationTask(Lcom/native/client/FragmentSignUp$ValidationOp;)V

    .line 211
    :cond_0
    return-void
.end method
