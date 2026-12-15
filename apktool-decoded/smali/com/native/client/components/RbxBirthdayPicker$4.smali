.class Lcom/native/client/components/RbxBirthdayPicker$4;
.super Ljava/lang/Object;
.source "RbxBirthdayPicker.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/components/RbxBirthdayPicker;->lock()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/components/RbxBirthdayPicker;


# direct methods
.method constructor <init>(Lcom/native/client/components/RbxBirthdayPicker;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/components/RbxBirthdayPicker;

    .prologue
    .line 176
    iput-object p1, p0, Lcom/native/client/components/RbxBirthdayPicker$4;->this$0:Lcom/native/client/components/RbxBirthdayPicker;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "v"    # Landroid/view/View;
    .param p2, "event"    # Landroid/view/MotionEvent;

    .prologue
    .line 179
    const/4 v0, 0x1

    return v0
.end method
