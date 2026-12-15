.class Lcom/native/iab/IabHelper$3;
.super Ljava/lang/Object;
.source "IabHelper.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/iab/IabHelper;->consumeAsyncInternal(Ljava/util/List;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/iab/IabHelper;

.field final synthetic val$handler:Landroid/os/Handler;

.field final synthetic val$multiListener:Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;

.field final synthetic val$purchases:Ljava/util/List;

.field final synthetic val$singleListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;


# direct methods
.method constructor <init>(Lcom/native/iab/IabHelper;Ljava/util/List;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Landroid/os/Handler;Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/iab/IabHelper;

    .prologue
    .line 952
    iput-object p1, p0, Lcom/native/iab/IabHelper$3;->this$0:Lcom/native/iab/IabHelper;

    iput-object p2, p0, Lcom/native/iab/IabHelper$3;->val$purchases:Ljava/util/List;

    iput-object p3, p0, Lcom/native/iab/IabHelper$3;->val$singleListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    iput-object p4, p0, Lcom/native/iab/IabHelper$3;->val$handler:Landroid/os/Handler;

    iput-object p5, p0, Lcom/native/iab/IabHelper$3;->val$multiListener:Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .prologue
    .line 954
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 955
    .local v2, "results":Ljava/util/List;, "Ljava/util/List<Lcom/native/iab/IabResult;>;"
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->val$purchases:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/native/iab/Purchase;

    .line 957
    .local v1, "purchase":Lcom/native/iab/Purchase;
    :try_start_0
    iget-object v4, p0, Lcom/native/iab/IabHelper$3;->this$0:Lcom/native/iab/IabHelper;

    invoke-virtual {v4, v1}, Lcom/native/iab/IabHelper;->consume(Lcom/native/iab/Purchase;)V

    .line 958
    new-instance v4, Lcom/native/iab/IabResult;

    const/4 v5, 0x0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Successful consume of sku "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v1}, Lcom/native/iab/Purchase;->getSku()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/native/iab/IabResult;-><init>(ILjava/lang/String;)V

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lcom/native/iab/IabException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 960
    :catch_0
    move-exception v0

    .line 961
    .local v0, "ex":Lcom/native/iab/IabException;
    invoke-virtual {v0}, Lcom/native/iab/IabException;->getResult()Lcom/native/iab/IabResult;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 965
    .end local v0    # "ex":Lcom/native/iab/IabException;
    .end local v1    # "purchase":Lcom/native/iab/Purchase;
    :cond_0
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->this$0:Lcom/native/iab/IabHelper;

    invoke-virtual {v3}, Lcom/native/iab/IabHelper;->flagEndAsync()V

    .line 966
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->this$0:Lcom/native/iab/IabHelper;

    iget-boolean v3, v3, Lcom/native/iab/IabHelper;->mDisposed:Z

    if-nez v3, :cond_1

    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->val$singleListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    if-eqz v3, :cond_1

    .line 967
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->val$handler:Landroid/os/Handler;

    new-instance v4, Lcom/native/iab/IabHelper$3$1;

    invoke-direct {v4, p0, v2}, Lcom/native/iab/IabHelper$3$1;-><init>(Lcom/native/iab/IabHelper$3;Ljava/util/List;)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 973
    :cond_1
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->this$0:Lcom/native/iab/IabHelper;

    iget-boolean v3, v3, Lcom/native/iab/IabHelper;->mDisposed:Z

    if-nez v3, :cond_2

    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->val$multiListener:Lcom/native/iab/IabHelper$OnConsumeMultiFinishedListener;

    if-eqz v3, :cond_2

    .line 974
    iget-object v3, p0, Lcom/native/iab/IabHelper$3;->val$handler:Landroid/os/Handler;

    new-instance v4, Lcom/native/iab/IabHelper$3$2;

    invoke-direct {v4, p0, v2}, Lcom/native/iab/IabHelper$3$2;-><init>(Lcom/native/iab/IabHelper$3;Ljava/util/List;)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 980
    :cond_2
    return-void
.end method
