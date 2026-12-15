.class Lcom/native/client/FragmentSignUp$10;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    .line 283
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$10;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "x"    # Landroid/view/View;

    .prologue
    .line 285
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$10;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$700(Lcom/native/client/FragmentSignUp;)V

    .line 286
    return-void
.end method
