.class final Lcom/native/client/InputListener$GestureListener;
.super Ljava/lang/Object;
.source "InputListener.java"

# interfaces
.implements Landroid/view/GestureDetector$OnGestureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/InputListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "GestureListener"
.end annotation


# static fields
.field private static final SWIPE_THRESHOLD:I = 0x64

.field private static final SWIPE_VELOCITY_THRESHOLD:I = 0x64


# instance fields
.field public longPressEventId:I

.field public panEventId:I

.field final synthetic this$0:Lcom/native/client/InputListener;

.field private xCurrPanPos:I

.field private xPanTranslation:I

.field private yCurrPanPos:I

.field private yPanTranslation:I


# direct methods
.method private constructor <init>(Lcom/native/client/InputListener;)V
    .locals 2

    .prologue
    const/4 v1, -0x1

    const/4 v0, 0x0

    .line 666
    iput-object p1, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 671
    iput v1, p0, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    .line 672
    iput v1, p0, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    .line 675
    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    .line 676
    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    .line 677
    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->xPanTranslation:I

    .line 678
    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->yPanTranslation:I

    return-void
.end method

.method synthetic constructor <init>(Lcom/native/client/InputListener;Lcom/native/client/InputListener$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/native/client/InputListener;
    .param p2, "x1"    # Lcom/native/client/InputListener$1;

    .prologue
    .line 666
    invoke-direct {p0, p1}, Lcom/native/client/InputListener$GestureListener;-><init>(Lcom/native/client/InputListener;)V

    return-void
.end method


# virtual methods
.method public endPanGesture()V
    .locals 6

    .prologue
    .line 763
    const/4 v0, -0x1

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    .line 764
    const/4 v0, 0x2

    iget v1, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    iget v2, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    iget v3, p0, Lcom/native/client/InputListener$GestureListener;->xPanTranslation:I

    int-to-float v3, v3

    iget v4, p0, Lcom/native/client/InputListener$GestureListener;->yPanTranslation:I

    int-to-float v4, v4

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/native/client/InputListener;->access$600(IIIFFF)V

    .line 766
    return-void
.end method

.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "e"    # Landroid/view/MotionEvent;

    .prologue
    .line 683
    const/4 v0, 0x1

    return v0
.end method

.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 7
    .param p1, "e1"    # Landroid/view/MotionEvent;
    .param p2, "e2"    # Landroid/view/MotionEvent;
    .param p3, "velocityX"    # F
    .param p4, "velocityY"    # F

    .prologue
    const/4 v6, 0x0

    const/high16 v5, 0x42c80000    # 100.0f

    .line 690
    :try_start_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    sub-float v1, v3, v4

    .line 691
    .local v1, "diffY":F
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    sub-float v0, v3, v4

    .line 692
    .local v0, "diffX":F
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v3

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v3, v3, v4

    if-lez v3, :cond_2

    .line 693
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v3, v3, v5

    if-lez v3, :cond_0

    .line 694
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v3, v3, v5

    if-lez v3, :cond_0

    .line 695
    cmpl-float v3, v0, v6

    if-lez v3, :cond_1

    .line 696
    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-virtual {v3}, Lcom/native/client/InputListener;->onSwipeRight()V

    .line 714
    .end local v0    # "diffX":F
    .end local v1    # "diffY":F
    :cond_0
    :goto_0
    const/4 v3, 0x0

    return v3

    .line 698
    .restart local v0    # "diffX":F
    .restart local v1    # "diffY":F
    :cond_1
    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-virtual {v3}, Lcom/native/client/InputListener;->onSwipeLeft()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 711
    .end local v0    # "diffX":F
    .end local v1    # "diffY":F
    :catch_0
    move-exception v2

    .line 712
    .local v2, "exception":Ljava/lang/Exception;
    invoke-virtual {v2}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_0

    .line 702
    .end local v2    # "exception":Ljava/lang/Exception;
    .restart local v0    # "diffX":F
    .restart local v1    # "diffY":F
    :cond_2
    :try_start_1
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v3, v3, v5

    if-lez v3, :cond_0

    .line 703
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v3, v3, v5

    if-lez v3, :cond_0

    .line 704
    cmpl-float v3, v1, v6

    if-lez v3, :cond_3

    .line 705
    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-virtual {v3}, Lcom/native/client/InputListener;->onSwipeBottom()V

    goto :goto_0

    .line 707
    :cond_3
    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-virtual {v3}, Lcom/native/client/InputListener;->onSwipeTop()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 5
    .param p1, "e"    # Landroid/view/MotionEvent;

    .prologue
    .line 771
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    .line 773
    .local v0, "pointerIndex":I
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v3

    iput v3, p0, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    .line 775
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    iget-object v4, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v4}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v4

    div-float/2addr v3, v4

    float-to-int v1, v3

    .line 776
    .local v1, "xPos":I
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    iget-object v4, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v4}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v4

    div-float/2addr v3, v4

    float-to-int v2, v3

    .line 777
    .local v2, "yPos":I
    const/4 v3, 0x0

    invoke-static {v3, v1, v2}, Lcom/native/client/InputListener;->access$700(III)V

    .line 778
    return-void
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 11
    .param p1, "e1"    # Landroid/view/MotionEvent;
    .param p2, "e2"    # Landroid/view/MotionEvent;
    .param p3, "distanceX"    # F
    .param p4, "distanceY"    # F

    .prologue
    const/4 v10, 0x1

    const/4 v5, 0x0

    .line 734
    const/4 v6, 0x0

    .line 735
    .local v6, "isNewEvent":Z
    iget v0, p0, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    .line 736
    const/4 v6, 0x1

    .line 739
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v7

    .line 741
    .local v7, "pointerIndex":I
    invoke-virtual {p2, v7}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    .line 743
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iget-object v1, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v1}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v1

    div-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    .line 744
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iget-object v1, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v1}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v1

    div-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    .line 746
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iget-object v1, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v1}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v1

    div-float/2addr v0, v1

    float-to-int v8, v0

    .line 747
    .local v8, "xInitPos":I
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iget-object v1, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v1}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v1

    div-float/2addr v0, v1

    float-to-int v9, v0

    .line 749
    .local v9, "yInitPos":I
    iget v0, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    sub-int/2addr v0, v8

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->xPanTranslation:I

    .line 750
    iget v0, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    sub-int/2addr v0, v9

    iput v0, p0, Lcom/native/client/InputListener$GestureListener;->yPanTranslation:I

    .line 752
    if-eqz v6, :cond_1

    .line 753
    const/4 v0, 0x0

    iget v1, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    iget v2, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    iget v3, p0, Lcom/native/client/InputListener$GestureListener;->xPanTranslation:I

    int-to-float v3, v3

    iget v4, p0, Lcom/native/client/InputListener$GestureListener;->yPanTranslation:I

    int-to-float v4, v4

    invoke-static/range {v0 .. v5}, Lcom/native/client/InputListener;->access$600(IIIFFF)V

    .line 759
    :goto_0
    return v10

    .line 756
    :cond_1
    iget v1, p0, Lcom/native/client/InputListener$GestureListener;->xCurrPanPos:I

    iget v2, p0, Lcom/native/client/InputListener$GestureListener;->yCurrPanPos:I

    iget v0, p0, Lcom/native/client/InputListener$GestureListener;->xPanTranslation:I

    int-to-float v3, v0

    iget v0, p0, Lcom/native/client/InputListener$GestureListener;->yPanTranslation:I

    int-to-float v4, v0

    move v0, v10

    invoke-static/range {v0 .. v5}, Lcom/native/client/InputListener;->access$600(IIIFFF)V

    goto :goto_0
.end method

.method public onShowPress(Landroid/view/MotionEvent;)V
    .locals 0
    .param p1, "e"    # Landroid/view/MotionEvent;

    .prologue
    .line 721
    return-void
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 4
    .param p1, "e"    # Landroid/view/MotionEvent;

    .prologue
    .line 725
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v3}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v3

    div-float/2addr v2, v3

    float-to-int v0, v2

    .line 726
    .local v0, "xPos":I
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iget-object v3, p0, Lcom/native/client/InputListener$GestureListener;->this$0:Lcom/native/client/InputListener;

    invoke-static {v3}, Lcom/native/client/InputListener;->access$400(Lcom/native/client/InputListener;)F

    move-result v3

    div-float/2addr v2, v3

    float-to-int v1, v2

    .line 727
    .local v1, "yPos":I
    invoke-static {v0, v1}, Lcom/native/client/InputListener;->access$500(II)V

    .line 728
    const/4 v2, 0x0

    return v2
.end method
