.class Lcom/native/client/ActivityGlView$1;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityGlView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGlView;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 98
    iput-object p1, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 101
    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$000(Lcom/native/client/ActivityGlView;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$100(Lcom/native/client/ActivityGlView;)Landroid/widget/TextView;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 108
    :cond_0
    :goto_0
    return-void

    .line 104
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$100(Lcom/native/client/ActivityGlView;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v1}, Lcom/native/client/StartupDiagnostics;->getLatestLiveStatus(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$200(Lcom/native/client/ActivityGlView;)Landroid/os/Handler;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$300(Lcom/native/client/ActivityGlView;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 106
    iget-object v0, p0, Lcom/native/client/ActivityGlView$1;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$200(Lcom/native/client/ActivityGlView;)Landroid/os/Handler;

    move-result-object v0

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0
.end method
