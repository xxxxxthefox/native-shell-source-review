.class Lcom/native/client/StoreManager$5;
.super Ljava/lang/Object;
.source "StoreManager.java"

# interfaces
.implements Lcom/native/iab/IabHelper$OnConsumeFinishedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/StoreManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/StoreManager;


# direct methods
.method constructor <init>(Lcom/native/client/StoreManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 351
    iput-object p1, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onConsumeFinished(Lcom/native/iab/Purchase;Lcom/native/iab/IabResult;)V
    .locals 4
    .param p1, "purchase"    # Lcom/native/iab/Purchase;
    .param p2, "result"    # Lcom/native/iab/IabResult;

    .prologue
    .line 353
    iget-object v0, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Consumption finished. Purchase: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", result: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 356
    iget-object v0, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v0}, Lcom/native/client/StoreManager;->access$000(Lcom/native/client/StoreManager;)Lcom/native/iab/IabHelper;

    move-result-object v0

    if-nez v0, :cond_0

    .line 370
    :goto_0
    return-void

    .line 358
    :cond_0
    invoke-virtual {p2}, Lcom/native/iab/IabResult;->isSuccess()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 359
    const-string v0, "Purchase successful, your product will be delivered shortly."

    invoke-static {v0}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 360
    const/4 v0, 0x1

    iget-object v1, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v1}, Lcom/native/client/StoreManager;->access$400(Lcom/native/client/StoreManager;)J

    move-result-wide v2

    iget-object v1, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v1}, Lcom/native/client/StoreManager;->access$500(Lcom/native/client/StoreManager;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v2, v3, v1}, Lcom/native/client/ActivityGlView;->inGamePurchaseFinished(ZJLjava/lang/String;)V

    .line 367
    :goto_1
    iget-object v0, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v0}, Lcom/native/client/StoreManager;->access$600(Lcom/native/client/StoreManager;)V

    .line 369
    iget-object v0, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    const-string v1, "End consumption flow."

    invoke-virtual {v0, v1}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    goto :goto_0

    .line 363
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Error while purchasing. Receipt verification failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 364
    const/4 v0, 0x0

    iget-object v1, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v1}, Lcom/native/client/StoreManager;->access$400(Lcom/native/client/StoreManager;)J

    move-result-wide v2

    iget-object v1, p0, Lcom/native/client/StoreManager$5;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v1}, Lcom/native/client/StoreManager;->access$500(Lcom/native/client/StoreManager;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v2, v3, v1}, Lcom/native/client/ActivityGlView;->inGamePurchaseFinished(ZJLjava/lang/String;)V

    goto :goto_1
.end method
