.class Lcom/native/client/ActivityGameHub$3;
.super Ljava/lang/Object;
.source "ActivityGameHub.java"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGameHub;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGameHub;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGameHub;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 74
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$3;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 3
    .param p1, "textView"    # Landroid/widget/TextView;
    .param p2, "actionId"    # I
    .param p3, "event"    # Landroid/view/KeyEvent;

    .prologue
    const/4 v0, 0x1

    .line 77
    const/4 v1, 0x2

    if-eq p2, v1, :cond_0

    if-eqz p3, :cond_1

    .line 78
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v1

    const/16 v2, 0x42

    if-ne v1, v2, :cond_1

    .line 79
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result v1

    if-ne v1, v0, :cond_1

    .line 80
    :cond_0
    iget-object v1, p0, Lcom/native/client/ActivityGameHub$3;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v1}, Lcom/native/client/ActivityGameHub;->access$000(Lcom/native/client/ActivityGameHub;)V

    .line 83
    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method
