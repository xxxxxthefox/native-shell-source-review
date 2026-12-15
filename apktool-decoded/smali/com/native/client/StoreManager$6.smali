.class Lcom/native/client/StoreManager$6;
.super Ljava/lang/Object;
.source "StoreManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/StoreManager;->launchVerifyPurchaseReceipt(Lcom/native/client/NativeActivity;Lcom/native/client/StoreManager;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper;ZLcom/native/iab/IabHelper$OnConsumeFinishedListener;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/StoreManager$AmazonPurchasingListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/StoreManager;

.field final synthetic val$amazonListener:Lcom/native/client/StoreManager$AmazonPurchasingListener;

.field final synthetic val$amazonReceiptId:Ljava/lang/String;

.field final synthetic val$consumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

.field final synthetic val$iabHelper:Lcom/native/iab/IabHelper;

.field final synthetic val$isRetry:Z

.field final synthetic val$purchase:Lcom/native/iab/Purchase;

.field final synthetic val$storeManager:Lcom/native/client/StoreManager;


# direct methods
.method constructor <init>(Lcom/native/client/StoreManager;Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 390
    iput-object p1, p0, Lcom/native/client/StoreManager$6;->this$0:Lcom/native/client/StoreManager;

    iput-object p2, p0, Lcom/native/client/StoreManager$6;->val$storeManager:Lcom/native/client/StoreManager;

    iput-object p3, p0, Lcom/native/client/StoreManager$6;->val$iabHelper:Lcom/native/iab/IabHelper;

    iput-object p4, p0, Lcom/native/client/StoreManager$6;->val$purchase:Lcom/native/iab/Purchase;

    iput-object p5, p0, Lcom/native/client/StoreManager$6;->val$consumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    iput-object p6, p0, Lcom/native/client/StoreManager$6;->val$amazonListener:Lcom/native/client/StoreManager$AmazonPurchasingListener;

    iput-object p7, p0, Lcom/native/client/StoreManager$6;->val$amazonReceiptId:Ljava/lang/String;

    iput-boolean p8, p0, Lcom/native/client/StoreManager$6;->val$isRetry:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 8
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 393
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 395
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    .line 396
    const-string v0, "StoreManager"

    const-string v1, "Response NULL"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 418
    :cond_0
    :goto_0
    return-void

    .line 400
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "OK"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 402
    iget-object v0, p0, Lcom/native/client/StoreManager$6;->this$0:Lcom/native/client/StoreManager;

    iget-object v1, p0, Lcom/native/client/StoreManager$6;->val$storeManager:Lcom/native/client/StoreManager;

    iget-object v2, p0, Lcom/native/client/StoreManager$6;->val$iabHelper:Lcom/native/iab/IabHelper;

    iget-object v3, p0, Lcom/native/client/StoreManager$6;->val$purchase:Lcom/native/iab/Purchase;

    iget-object v4, p0, Lcom/native/client/StoreManager$6;->val$consumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    iget-object v5, p0, Lcom/native/client/StoreManager$6;->val$amazonListener:Lcom/native/client/StoreManager$AmazonPurchasingListener;

    iget-object v6, p0, Lcom/native/client/StoreManager$6;->val$amazonReceiptId:Ljava/lang/String;

    iget-boolean v7, p0, Lcom/native/client/StoreManager$6;->val$isRetry:Z

    invoke-static/range {v0 .. v7}, Lcom/native/client/StoreManager;->access$700(Lcom/native/client/StoreManager;Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 405
    :cond_2
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "error"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 407
    :cond_3
    iget-object v0, p0, Lcom/native/client/StoreManager$6;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v0}, Lcom/native/client/StoreManager;->access$800(Lcom/native/client/StoreManager;)V

    goto :goto_0

    .line 414
    :catch_0
    move-exception v0

    goto :goto_0

    .line 409
    :cond_4
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Bogus"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "bogus"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 411
    :cond_5
    iget-object v0, p0, Lcom/native/client/StoreManager$6;->val$storeManager:Lcom/native/client/StoreManager;

    iget-object v1, p0, Lcom/native/client/StoreManager$6;->val$iabHelper:Lcom/native/iab/IabHelper;

    iget-object v2, p0, Lcom/native/client/StoreManager$6;->val$purchase:Lcom/native/iab/Purchase;

    iget-object v3, p0, Lcom/native/client/StoreManager$6;->val$consumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    iget-object v4, p0, Lcom/native/client/StoreManager$6;->val$amazonListener:Lcom/native/client/StoreManager$AmazonPurchasingListener;

    iget-boolean v5, p0, Lcom/native/client/StoreManager$6;->val$isRetry:Z

    invoke-static/range {v0 .. v5}, Lcom/native/client/StoreManager;->access$900(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0
.end method
