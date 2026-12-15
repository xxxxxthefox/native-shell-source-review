.class Lcom/native/client/FragmentLogin$2;
.super Ljava/lang/Object;
.source "FragmentLogin.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentLogin;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
    .line 105
    iput-object p1, p0, Lcom/native/client/FragmentLogin$2;->this$0:Lcom/native/client/FragmentLogin;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 108
    iget-object v0, p0, Lcom/native/client/FragmentLogin$2;->this$0:Lcom/native/client/FragmentLogin;

    invoke-virtual {v0}, Lcom/native/client/FragmentLogin;->closeDialog()V

    .line 109
    return-void
.end method
