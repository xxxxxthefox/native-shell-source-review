.class Lcom/native/client/FragmentSignUp$11;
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
    .line 294
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$11;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2
    .param p1, "x"    # Landroid/view/View;

    .prologue
    .line 296
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$11;->this$0:Lcom/native/client/FragmentSignUp;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/FragmentSignUp;->access$102(Lcom/native/client/FragmentSignUp;Z)Z

    .line 297
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v0

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$11;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v0}, Lcom/native/client/FragmentSignUp;->closeDialog()V

    .line 299
    return-void
.end method
