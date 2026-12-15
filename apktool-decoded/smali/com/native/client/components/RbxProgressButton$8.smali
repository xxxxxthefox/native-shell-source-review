.class Lcom/native/client/components/RbxProgressButton$8;
.super Ljava/lang/Object;
.source "RbxProgressButton.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/components/RbxProgressButton;->setContainerClickListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/components/RbxProgressButton;


# direct methods
.method constructor <init>(Lcom/native/client/components/RbxProgressButton;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/components/RbxProgressButton;

    .prologue
    .line 406
    iput-object p1, p0, Lcom/native/client/components/RbxProgressButton$8;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 409
    iget-object v0, p0, Lcom/native/client/components/RbxProgressButton$8;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-static {v0}, Lcom/native/client/components/RbxProgressButton;->access$900(Lcom/native/client/components/RbxProgressButton;)Lcom/native/client/components/OnRbxClicked;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 410
    iget-object v0, p0, Lcom/native/client/components/RbxProgressButton$8;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-static {v0}, Lcom/native/client/components/RbxProgressButton;->access$900(Lcom/native/client/components/RbxProgressButton;)Lcom/native/client/components/OnRbxClicked;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/native/client/components/OnRbxClicked;->onClick(Landroid/view/View;)V

    .line 412
    :cond_0
    return-void
.end method
