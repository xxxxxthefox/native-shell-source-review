.class Lcom/native/client/ActivitySplash$8$1;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Lcom/native/client/ProtocolLaunchCheckHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash$8;->onAnimationEnd(Landroid/view/animation/Animation;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/client/ActivitySplash$8;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash$8;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/client/ActivitySplash$8;

    .prologue
    .line 369
    iput-object p1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onParseFinished(Ljava/lang/String;)V
    .locals 3
    .param p1, "placeId"    # Ljava/lang/String;

    .prologue
    .line 372
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    .line 373
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    iget-object v1, v1, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    const-class v2, Lcom/native/client/ActivityNativeMain;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 374
    .local v0, "intent":Landroid/content/Intent;
    const-string v1, "native_placeid"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 375
    const-string v1, "launchWithProtocol"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 377
    iget-object v1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    iget-object v1, v1, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {v1, v0}, Lcom/native/client/ActivitySplash;->startActivity(Landroid/content/Intent;)V

    .line 378
    iget-object v1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    iget-object v1, v1, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-virtual {v1}, Lcom/native/client/ActivitySplash;->finish()V

    .line 386
    .end local v0    # "intent":Landroid/content/Intent;
    :goto_0
    return-void

    .line 380
    :cond_0
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 381
    iget-object v1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    iget-object v1, v1, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$1300(Lcom/native/client/ActivitySplash;)V

    goto :goto_0

    .line 383
    :cond_1
    iget-object v1, p0, Lcom/native/client/ActivitySplash$8$1;->this$1:Lcom/native/client/ActivitySplash$8;

    iget-object v1, v1, Lcom/native/client/ActivitySplash$8;->this$0:Lcom/native/client/ActivitySplash;

    invoke-static {v1}, Lcom/native/client/ActivitySplash;->access$1400(Lcom/native/client/ActivitySplash;)V

    goto :goto_0
.end method
