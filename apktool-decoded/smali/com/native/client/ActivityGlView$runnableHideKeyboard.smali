.class Lcom/native/client/ActivityGlView$runnableHideKeyboard;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityGlView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "runnableHideKeyboard"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1074
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/native/client/ActivityGlView$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/native/client/ActivityGlView$1;

    .prologue
    .line 1074
    invoke-direct {p0}, Lcom/native/client/ActivityGlView$runnableHideKeyboard;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1079
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/ActivityGlView;->access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "input_method"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 1080
    .local v0, "imm":Landroid/view/inputmethod/InputMethodManager;
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/RbxKeyboard;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 1082
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/ActivityGlView;->access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;

    move-result-object v1

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Lcom/native/client/RbxKeyboard;->setVisibility(I)V

    .line 1083
    return-void
.end method
