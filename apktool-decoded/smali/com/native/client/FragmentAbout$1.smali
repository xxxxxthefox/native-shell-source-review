.class Lcom/native/client/FragmentAbout$1;
.super Ljava/lang/Object;
.source "FragmentAbout.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentAbout;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentAbout;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentAbout;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentAbout;

    .prologue
    .line 40
    iput-object p1, p0, Lcom/native/client/FragmentAbout$1;->this$0:Lcom/native/client/FragmentAbout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "x"    # Landroid/view/View;

    .prologue
    .line 42
    iget-object v0, p0, Lcom/native/client/FragmentAbout$1;->this$0:Lcom/native/client/FragmentAbout;

    invoke-virtual {v0}, Lcom/native/client/FragmentAbout;->closeDialog()V

    .line 43
    return-void
.end method
