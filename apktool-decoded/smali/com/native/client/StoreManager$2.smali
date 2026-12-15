.class Lcom/native/client/StoreManager$2;
.super Ljava/lang/Object;
.source "StoreManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/StoreManager;->doCommonValidationCheck(Ljava/lang/String;)V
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
    .line 213
    iput-object p1, p0, Lcom/native/client/StoreManager$2;->this$0:Lcom/native/client/StoreManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 3
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 217
    :try_start_0
    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v1

    .line 218
    .local v1, "responseStr":Ljava/lang/String;
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    .line 219
    const-string v2, "OK"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 220
    iget-object v2, p0, Lcom/native/client/StoreManager$2;->this$0:Lcom/native/client/StoreManager;

    invoke-static {v2}, Lcom/native/client/StoreManager;->access$100(Lcom/native/client/StoreManager;)Z

    .line 232
    .end local v1    # "responseStr":Ljava/lang/String;
    :cond_0
    :goto_0
    return-void

    .line 221
    .restart local v1    # "responseStr":Ljava/lang/String;
    :cond_1
    const-string v2, "Error"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 222
    const v2, 0x7f0800e1

    invoke-static {v2}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 229
    .end local v1    # "responseStr":Ljava/lang/String;
    :catch_0
    move-exception v0

    .line 230
    .local v0, "e":Ljava/lang/Exception;
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_0

    .line 223
    .end local v0    # "e":Ljava/lang/Exception;
    .restart local v1    # "responseStr":Ljava/lang/String;
    :cond_2
    :try_start_1
    const-string v2, "Retry"

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 224
    invoke-static {v1}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    goto :goto_0

    .line 225
    :cond_3
    const-string v2, "Limit"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 226
    const v2, 0x7f0800e2

    invoke-static {v2}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0
.end method
