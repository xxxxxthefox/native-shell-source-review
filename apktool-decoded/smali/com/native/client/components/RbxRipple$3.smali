.class Lcom/native/client/components/RbxRipple$3;
.super Ljava/lang/Object;
.source "RbxRipple.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/components/RbxRipple;->endRipple()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/components/RbxRipple;


# direct methods
.method constructor <init>(Lcom/native/client/components/RbxRipple;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/components/RbxRipple;

    .prologue
    .line 154
    iput-object p1, p0, Lcom/native/client/components/RbxRipple$3;->this$0:Lcom/native/client/components/RbxRipple;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2
    .param p1, "animation"    # Landroid/animation/ValueAnimator;

    .prologue
    .line 157
    iget-object v1, p0, Lcom/native/client/components/RbxRipple$3;->this$0:Lcom/native/client/components/RbxRipple;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v1, v0}, Lcom/native/client/components/RbxRipple;->access$202(Lcom/native/client/components/RbxRipple;I)I

    .line 158
    iget-object v0, p0, Lcom/native/client/components/RbxRipple$3;->this$0:Lcom/native/client/components/RbxRipple;

    invoke-static {v0}, Lcom/native/client/components/RbxRipple;->access$100(Lcom/native/client/components/RbxRipple;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 159
    return-void
.end method
