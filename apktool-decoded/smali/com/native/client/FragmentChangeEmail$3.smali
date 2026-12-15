.class Lcom/native/client/FragmentChangeEmail$3;
.super Ljava/lang/Object;
.source "FragmentChangeEmail.java"

# interfaces
.implements Lcom/native/client/components/OnRbxClicked;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentChangeEmail;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentChangeEmail;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentChangeEmail;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentChangeEmail;

    .prologue
    .line 129
    iput-object p1, p0, Lcom/native/client/FragmentChangeEmail$3;->this$0:Lcom/native/client/FragmentChangeEmail;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 132
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail$3;->this$0:Lcom/native/client/FragmentChangeEmail;

    invoke-virtual {v0}, Lcom/native/client/FragmentChangeEmail;->onButtonClicked()V

    .line 133
    return-void
.end method
