.class Lcom/native/client/FragmentValuePage$1;
.super Ljava/lang/Object;
.source "FragmentValuePage.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentValuePage;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentValuePage;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentValuePage;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentValuePage;

    .prologue
    .line 54
    iput-object p1, p0, Lcom/native/client/FragmentValuePage$1;->this$0:Lcom/native/client/FragmentValuePage;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "buttonView"    # Landroid/view/View;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentValuePage$1;->this$0:Lcom/native/client/FragmentValuePage;

    invoke-virtual {v0}, Lcom/native/client/FragmentValuePage;->getActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->launch(Landroid/app/Activity;)V

    .line 58
    return-void
.end method
