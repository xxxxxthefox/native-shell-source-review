.class Lcom/native/client/FragmentChangePassword$7;
.super Ljava/lang/Object;
.source "FragmentChangePassword.java"

# interfaces
.implements Lcom/native/client/components/OnRbxFocusChanged;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentChangePassword;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
    .line 147
    iput-object p1, p0, Lcom/native/client/FragmentChangePassword$7;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public focusChanged(Landroid/view/View;Z)V
    .locals 2
    .param p1, "v"    # Landroid/view/View;
    .param p2, "hasFocus"    # Z

    .prologue
    const/4 v1, 0x0

    .line 150
    if-nez p2, :cond_1

    .line 151
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword$7;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v0}, Lcom/native/client/FragmentChangePassword;->access$200(Lcom/native/client/FragmentChangePassword;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 156
    :goto_0
    return-void

    .line 152
    :cond_0
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword$7;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v0, v1}, Lcom/native/client/FragmentChangePassword;->access$100(Lcom/native/client/FragmentChangePassword;Z)V

    goto :goto_0

    .line 155
    :cond_1
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword$7;->this$0:Lcom/native/client/FragmentChangePassword;

    invoke-static {v0, v1}, Lcom/native/client/FragmentChangePassword;->access$202(Lcom/native/client/FragmentChangePassword;Z)Z

    goto :goto_0
.end method
