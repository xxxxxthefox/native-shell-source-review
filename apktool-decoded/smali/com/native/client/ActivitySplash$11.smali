.class Lcom/native/client/ActivitySplash$11;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivitySplash;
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
    .line 465
    iput-object p1, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 470
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1600(Lcom/native/client/ActivitySplash;)Lcom/native/client/http/RbxHttpGetRequest;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1600(Lcom/native/client/ActivitySplash;)Lcom/native/client/http/RbxHttpGetRequest;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->getStatus()Landroid/os/AsyncTask$Status;

    move-result-object v0

    sget-object v1, Landroid/os/AsyncTask$Status;->FINISHED:Landroid/os/AsyncTask$Status;

    if-eq v0, v1, :cond_0

    .line 471
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1600(Lcom/native/client/ActivitySplash;)Lcom/native/client/http/RbxHttpGetRequest;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/native/client/http/RbxHttpGetRequest;->cancel(Z)Z

    .line 475
    :cond_0
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->stopLoginRequest()V

    .line 476
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->stopLoginRequest()V

    .line 478
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$300(Lcom/native/client/ActivitySplash;)V

    .line 480
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$800(Lcom/native/client/ActivitySplash;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 481
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$900(Lcom/native/client/ActivitySplash;)V

    .line 484
    :goto_0
    return-void

    .line 483
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivitySplash$11;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v0}, Lcom/native/client/ActivitySplash;->access$1000(Lcom/native/client/ActivitySplash;)V

    goto :goto_0
.end method
