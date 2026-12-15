.class final Lcom/native/client/WelcomeAnimation$6;
.super Ljava/lang/Object;
.source "WelcomeAnimation.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/WelcomeAnimation;->animateSlideOutOfView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$newStartingBottom:F

.field final synthetic val$newStartingTop:F


# direct methods
.method constructor <init>(FF)V
    .locals 0

    .prologue
    .line 204
    iput p1, p0, Lcom/native/client/WelcomeAnimation$6;->val$newStartingTop:F

    iput p2, p0, Lcom/native/client/WelcomeAnimation$6;->val$newStartingBottom:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4
    .param p1, "animation"    # Landroid/animation/ValueAnimator;

    .prologue
    .line 207
    iget v3, p0, Lcom/native/client/WelcomeAnimation$6;->val$newStartingTop:F

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    sub-float v0, v3, v2

    .line 208
    .local v0, "newX":F
    iget v3, p0, Lcom/native/client/WelcomeAnimation$6;->val$newStartingBottom:F

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    add-float v1, v3, v2

    .line 209
    .local v1, "newX2":F
    invoke-static {}, Lcom/native/client/WelcomeAnimation;->access$100()Lcom/native/client/components/RbxTextView;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/native/client/components/RbxTextView;->setX(F)V

    .line 210
    invoke-static {}, Lcom/native/client/WelcomeAnimation;->access$400()Landroid/widget/ImageView;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/widget/ImageView;->setX(F)V

    .line 211
    return-void
.end method
