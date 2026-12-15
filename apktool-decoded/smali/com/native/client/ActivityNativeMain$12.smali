.class Lcom/native/client/ActivityNativeMain$12;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityNativeMain;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 987
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$12;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2
    .param p1, "valueAnimator"    # Landroid/animation/ValueAnimator;

    .prologue
    .line 990
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain$12;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v0}, Lcom/native/client/ActivityNativeMain;->access$800(Lcom/native/client/ActivityNativeMain;)Landroid/support/v7/widget/Toolbar;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 991
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain$12;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v0}, Lcom/native/client/ActivityNativeMain;->access$800(Lcom/native/client/ActivityNativeMain;)Landroid/support/v7/widget/Toolbar;

    move-result-object v1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/support/v7/widget/Toolbar;->setBackgroundColor(I)V

    .line 993
    :cond_0
    return-void
.end method
