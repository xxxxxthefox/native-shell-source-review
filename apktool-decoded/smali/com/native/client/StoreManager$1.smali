.class Lcom/native/client/StoreManager$1;
.super Ljava/lang/Object;
.source "StoreManager.java"

# interfaces
.implements Lcom/native/iab/IabHelper$OnIabSetupFinishedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/StoreManager;-><init>(Landroid/content/Context;)V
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
    .line 83
    iput-object p1, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onIabSetupFinished(Lcom/native/iab/IabResult;)V
    .locals 2
    .param p1, "result"    # Lcom/native/iab/IabResult;

    .prologue
    .line 87
    invoke-virtual {p1}, Lcom/native/iab/IabResult;->isSuccess()Z

    move-result v0

    if-nez v0, :cond_0

    .line 89
    iget-object v0, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    const-string v1, "Google IAB is not setup"

    invoke-virtual {v0, v1}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 90
    iget-object v0, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/native/client/StoreManager;->access$002(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;)Lcom/native/iab/IabHelper;

    .line 91
    iget-object v0, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_NONE:Lcom/native/client/StoreManager$StoreManagerType;

    iput-object v1, v0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    .line 98
    :goto_0
    return-void

    .line 95
    :cond_0
    iget-object v0, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    const-string v1, "Google IAB is setup"

    invoke-virtual {v0, v1}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 96
    iget-object v0, p0, Lcom/native/client/StoreManager$1;->this$0:Lcom/native/client/StoreManager;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    iput-object v1, v0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    goto :goto_0
.end method
