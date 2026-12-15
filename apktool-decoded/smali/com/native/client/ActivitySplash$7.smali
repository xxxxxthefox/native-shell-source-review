.class Lcom/native/client/ActivitySplash$7;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->onLoginStarted(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivitySplash;

.field final synthetic val$newText:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash;Ljava/lang/String;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 330
    iput-object p1, p0, Lcom/native/client/ActivitySplash$7;->this$0:Lcom/native/client/ActivitySplash;

    iput-object p2, p0, Lcom/native/client/ActivitySplash$7;->val$newText:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 4
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 338
    new-instance v0, Landroid/view/animation/AlphaAnimation;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 339
    .local v0, "fadeIn":Landroid/view/animation/AlphaAnimation;
    const-wide/16 v2, 0xc8

    invoke-virtual {v0, v2, v3}, Landroid/view/animation/AlphaAnimation;->setDuration(J)V

    .line 342
    iget-object v1, p0, Lcom/native/client/ActivitySplash$7;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$1100(Lcom/native/client/ActivitySplash;)Lcom/native/client/components/RbxTextView;

    move-result-object v1

    iget-object v2, p0, Lcom/native/client/ActivitySplash$7;->val$newText:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/native/client/components/RbxTextView;->setText(Ljava/lang/CharSequence;)V

    .line 343
    iget-object v1, p0, Lcom/native/client/ActivitySplash$7;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$1100(Lcom/native/client/ActivitySplash;)Lcom/native/client/components/RbxTextView;

    move-result-object v1

    iget-object v2, p0, Lcom/native/client/ActivitySplash$7;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {v2}, Lcom/native/client/ActivitySplash;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0a001d

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    invoke-static {v2}, Lcom/native/client/Utils;->pixelToDp(I)F

    move-result v2

    invoke-virtual {v1, v2}, Lcom/native/client/components/RbxTextView;->setTextSize(F)V

    .line 344
    iget-object v1, p0, Lcom/native/client/ActivitySplash$7;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$1100(Lcom/native/client/ActivitySplash;)Lcom/native/client/components/RbxTextView;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/native/client/components/RbxTextView;->startAnimation(Landroid/view/animation/Animation;)V

    .line 345
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 350
    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 334
    return-void
.end method
