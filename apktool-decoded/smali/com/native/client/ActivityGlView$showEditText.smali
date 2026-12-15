.class public Lcom/native/client/ActivityGlView$showEditText;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityGlView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "showEditText"
.end annotation


# instance fields
.field param:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .param p1, "parameter"    # Ljava/lang/String;

    .prologue
    .line 1048
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1049
    iput-object p1, p0, Lcom/native/client/ActivityGlView$showEditText;->param:Ljava/lang/String;

    .line 1050
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1053
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lcom/native/client/RbxKeyboard;->setVisibility(I)V

    .line 1055
    iget-object v0, p0, Lcom/native/client/ActivityGlView$showEditText;->param:Ljava/lang/String;

    .line 1056
    .local v0, "charText":Ljava/lang/CharSequence;
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/native/client/RbxKeyboard;->setText(Ljava/lang/CharSequence;)V

    .line 1058
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/RbxKeyboard;->requestFocus()Z

    .line 1060
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/ActivityGlView;->access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/SurfaceView;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "input_method"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 1061
    .local v1, "imm":Landroid/view/inputmethod/InputMethodManager;
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v2

    const/4 v3, 0x2

    invoke-virtual {v1, v2, v3}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 1062
    return-void
.end method
