.class Lcom/native/client/StoreManager$3;
.super Ljava/lang/Object;
.source "StoreManager.java"

# interfaces
.implements Lcom/native/iab/IabHelper$QueryInventoryFinishedListener;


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
    .line 262
    iput-object p1, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onQueryInventoryFinished(Lcom/native/iab/IabResult;Lcom/native/iab/Inventory;)V
    .locals 6
    .param p1, "result"    # Lcom/native/iab/IabResult;
    .param p2, "inventory"    # Lcom/native/iab/Inventory;

    .prologue
    .line 264
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    const-string v4, "Query inventory finished."

    invoke-virtual {v3, v4}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 267
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v3}, Lcom/native/client/StoreManager;->access$000(Lcom/native/client/StoreManager;)Lcom/native/iab/IabHelper;

    move-result-object v3

    if-nez v3, :cond_1

    .line 287
    :cond_0
    :goto_0
    return-void

    .line 270
    :cond_1
    invoke-virtual {p1}, Lcom/native/iab/IabResult;->isFailure()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 271
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to query inventory: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    goto :goto_0

    .line 275
    :cond_2
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    const-string v4, "Query inventory was successful."

    invoke-virtual {v3, v4}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 277
    invoke-virtual {p2}, Lcom/native/iab/Inventory;->getAllPurchases()Ljava/util/List;

    move-result-object v2

    .line 278
    .local v2, "purchases":Ljava/util/List;, "Ljava/util/List<Lcom/native/iab/Purchase;>;"
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    invoke-interface {v2, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    .local v0, "it":Ljava/util/ListIterator;, "Ljava/util/ListIterator<Lcom/native/iab/Purchase;>;"
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 280
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/native/iab/Purchase;

    .line 281
    .local v1, "purchase":Lcom/native/iab/Purchase;
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v3}, Lcom/native/client/StoreManager;->access$200(Lcom/native/client/StoreManager;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/native/iab/Purchase;->getDeveloperPayload()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 282
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    const/4 v4, 0x1

    invoke-virtual {v3, v1, v4}, Lcom/native/client/StoreManager;->verifyDeveloperPayload(Lcom/native/iab/Purchase;Z)V

    goto :goto_1

    .line 285
    .end local v1    # "purchase":Lcom/native/iab/Purchase;
    :cond_4
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v3}, Lcom/native/client/StoreManager;->access$300(Lcom/native/client/StoreManager;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 286
    iget-object v3, p0, Lcom/native/client/StoreManager$3;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v3}, Lcom/native/client/StoreManager;->access$000(Lcom/native/client/StoreManager;)Lcom/native/iab/IabHelper;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v2, v4}, Lcom/native/iab/IabHelper;->consumeAsync(Ljava/util/List;Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;)V

    goto :goto_0
.end method
