.class Lcom/native/client/ActivitySplash$10;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->animateBackgroundOut()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivitySplash;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 408
    iput-object p1, p0, Lcom/native/client/ActivitySplash$10;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0
    .param p1, "animation"    # Landroid/animation/Animator;

    .prologue
    .line 426
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1
    .param p1, "animation"    # Landroid/animation/Animator;

    .prologue
    .line 416
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-nez v0, :cond_0

    .line 417
    iget-object v0, p0, Lcom/native/client/ActivitySplash$10;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1000(Lcom/native/client/ActivitySplash;)V

    .line 421
    :goto_0
    return-void

    .line 419
    :cond_0
    iget-object v0, p0, Lcom/native/client/ActivitySplash$10;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1300(Lcom/native/client/ActivitySplash;)V

    goto :goto_0
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0
    .param p1, "animation"    # Landroid/animation/Animator;

    .prologue
    .line 431
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0
    .param p1, "animation"    # Landroid/animation/Animator;

    .prologue
    .line 412
    return-void
.end method
