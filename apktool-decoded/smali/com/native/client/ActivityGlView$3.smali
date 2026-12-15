.class Lcom/native/client/ActivityGlView$3;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView;->initGlEditTextView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGlView;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 479
    iput-object p1, p0, Lcom/native/client/ActivityGlView$3;->this$0:Lcom/native/client/ActivityGlView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 8
    .param p1, "v"    # Landroid/widget/TextView;
    .param p2, "actionId"    # I
    .param p3, "event"    # Landroid/view/KeyEvent;

    .prologue
    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 482
    const/4 v4, 0x6

    if-eq p2, v4, :cond_0

    const/4 v4, 0x5

    if-ne p2, v4, :cond_1

    .line 483
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    .line 484
    .local v1, "text":Ljava/lang/String;
    iget-object v4, p0, Lcom/native/client/ActivityGlView$3;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v4}, Lcom/native/client/ActivityGlView;->access$400(Lcom/native/client/ActivityGlView;)I

    move-result v4

    const/4 v5, 0x2

    if-ne v4, v5, :cond_2

    .line 485
    iget-object v4, p0, Lcom/native/client/ActivityGlView$3;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v4}, Lcom/native/client/ActivityGlView;->access$500(Lcom/native/client/ActivityGlView;)J

    move-result-wide v4

    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v6

    invoke-static {v4, v5, v1, v3, v6}, Lcom/native/client/ActivityGlView;->access$600(JLjava/lang/String;ZI)V

    .line 489
    :goto_0
    iget-object v4, p0, Lcom/native/client/ActivityGlView$3;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v4}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v4

    const-wide/16 v6, 0x0

    invoke-virtual {v4, v6, v7}, Lcom/native/client/RbxKeyboard;->setCurrentTextBox(J)V

    .line 491
    const/16 v4, 0x8

    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setVisibility(I)V

    .line 493
    iget-object v4, p0, Lcom/native/client/ActivityGlView$3;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v4}, Lcom/native/client/ActivityGlView;->access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/SurfaceView;->getContext()Landroid/content/Context;

    move-result-object v4

    const-string v5, "input_method"

    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 494
    .local v0, "imm":Landroid/view/inputmethod/InputMethodManager;
    invoke-virtual {p1}, Landroid/widget/TextView;->getWindowToken()Landroid/os/IBinder;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    move v2, v3

    .line 498
    .end local v0    # "imm":Landroid/view/inputmethod/InputMethodManager;
    .end local v1    # "text":Ljava/lang/String;
    :cond_1
    return v2

    .line 487
    .restart local v1    # "text":Ljava/lang/String;
    :cond_2
    const-string v4, "ActivityGlView"

    const-string v5, "nativePassText not ready"

    invoke-static {v4, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method
