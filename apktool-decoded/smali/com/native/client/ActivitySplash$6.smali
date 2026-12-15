.class Lcom/native/client/ActivitySplash$6;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->doAfterFetchAppSettings(J)V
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
    .line 271
    iput-object p1, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 274
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->willStartLogin()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$500(Lcom/native/client/ActivitySplash;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 275
    iget-object v0, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$700(Lcom/native/client/ActivitySplash;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$600(Lcom/native/client/ActivitySplash;)Ljava/lang/Runnable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 276
    iget-object v0, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$800(Lcom/native/client/ActivitySplash;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 277
    iget-object v0, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$900(Lcom/native/client/ActivitySplash;)V

    .line 282
    :cond_0
    :goto_0
    return-void

    .line 279
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivitySplash$6;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1000(Lcom/native/client/ActivitySplash;)V

    goto :goto_0
.end method
