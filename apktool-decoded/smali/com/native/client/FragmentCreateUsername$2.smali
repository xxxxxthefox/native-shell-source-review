.class Lcom/native/client/FragmentCreateUsername$2;
.super Ljava/lang/Object;
.source "FragmentCreateUsername.java"

# interfaces
.implements Lcom/native/client/components/OnRbxClicked;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentCreateUsername;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentCreateUsername;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentCreateUsername;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 99
    iput-object p1, p0, Lcom/native/client/FragmentCreateUsername$2;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 102
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername$2;->this$0:Lcom/native/client/FragmentCreateUsername;

    invoke-static {v0}, Lcom/native/client/FragmentCreateUsername;->access$000(Lcom/native/client/FragmentCreateUsername;)V

    .line 103
    return-void
.end method
