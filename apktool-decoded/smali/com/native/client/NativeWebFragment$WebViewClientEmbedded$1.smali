.class Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;
.super Ljava/lang/Object;
.source "NativeWebFragment.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;


# direct methods
.method constructor <init>(Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    .prologue
    .line 82
    iput-object p1, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;->this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1, "v"    # Landroid/view/View;
    .param p2, "event"    # Landroid/view/MotionEvent;

    .prologue
    .line 86
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 96
    :goto_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_1
    return v0

    .line 88
    :pswitch_0
    iget-object v0, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;->this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iput v1, v0, Lcom/native/client/NativeWebFragment;->m_downX:F

    .line 89
    iget-object v0, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;->this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    iput v1, v0, Lcom/native/client/NativeWebFragment;->m_downY:F

    goto :goto_0

    .line 92
    :pswitch_1
    iget-object v0, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;->this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    iget-object v0, v0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    iget v0, v0, Lcom/native/client/NativeWebFragment;->m_downX:F

    iget-object v1, p0, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded$1;->this$1:Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;

    iget-object v1, v1, Lcom/native/client/NativeWebFragment$WebViewClientEmbedded;->this$0:Lcom/native/client/NativeWebFragment;

    iget v1, v1, Lcom/native/client/NativeWebFragment;->m_downY:F

    invoke-virtual {p2, v0, v1}, Landroid/view/MotionEvent;->setLocation(FF)V

    goto :goto_0

    .line 96
    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    .line 86
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
