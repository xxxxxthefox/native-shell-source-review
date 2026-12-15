.class Lcom/native/client/FragmentChangeEmail$4;
.super Ljava/lang/Object;
.source "FragmentChangeEmail.java"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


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
    .line 137
    iput-object p1, p0, Lcom/native/client/FragmentChangeEmail$4;->this$0:Lcom/native/client/FragmentChangeEmail;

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

    .line 140
    const/4 v1, 0x5

    if-ne p2, v1, :cond_0

    .line 141
    iget-object v1, p0, Lcom/native/client/FragmentChangeEmail$4;->this$0:Lcom/native/client/FragmentChangeEmail;

    invoke-static {v1, v0}, Lcom/native/client/FragmentChangeEmail;->access$000(Lcom/native/client/FragmentChangeEmail;Z)V

    .line 146
    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
