.class Lcom/native/client/ActivitySplash$8;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->startAnimationToLandingScreen()V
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
    .line 358
    iput-object p1, p0, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 2
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    const/4 v1, 0x0

    .line 366
    iget-object v0, p0, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1100(Lcom/native/client/ActivitySplash;)Lcom/native/client/components/RbxTextView;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxTextView;->setAlpha(F)V

    .line 367
    iget-object v0, p0, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1200(Lcom/native/client/ActivitySplash;)Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setAlpha(F)V

    .line 369
    iget-object v0, p0, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {v0}, Lcom/native/client/ActivitySplash;->getIntent()Landroid/content/Intent;

    move-result-object v0

    new-instance v1, Lcom/native/client/ActivitySplash$8$1;

    invoke-direct {v1, p0}, Lcom/native/client/ActivitySplash$8$1;-><init>(Lcom/native/client/ActivitySplash$8;)V

    invoke-static {v0, v1}, Lcom/native/client/Utils;->DoProtocolRegistrationCheck(Landroid/content/Intent;Lcom/native/client/ProtocolLaunchCheckHandler;)V

    .line 388
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 393
    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 362
    return-void
.end method
