.class final Lcom/native/client/ActivityGlView$8;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView;->sendAppEvent(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$appEventSentSignal:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$blockUntilSent:Z


# direct methods
.method constructor <init>(ZLjava/util/concurrent/CountDownLatch;)V
    .locals 0

    .prologue
    .line 967
    iput-boolean p1, p0, Lcom/native/client/ActivityGlView$8;->val$blockUntilSent:Z

    iput-object p2, p0, Lcom/native/client/ActivityGlView$8;->val$appEventSentSignal:Ljava/util/concurrent/CountDownLatch;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 969
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1500()V

    .line 970
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView$8;->val$blockUntilSent:Z

    if-eqz v0, :cond_0

    .line 971
    iget-object v0, p0, Lcom/native/client/ActivityGlView$8;->val$appEventSentSignal:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 973
    :cond_0
    return-void
.end method
