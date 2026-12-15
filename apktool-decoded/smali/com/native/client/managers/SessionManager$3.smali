.class Lcom/native/client/managers/SessionManager$3;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/managers/SessionManager;


# direct methods
.method constructor <init>(Lcom/native/client/managers/SessionManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 165
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$3;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 168
    iget-object v0, p0, Lcom/native/client/managers/SessionManager$3;->this$0:Lcom/native/client/managers/SessionManager;

    iget-object v1, p0, Lcom/native/client/managers/SessionManager$3;->this$0:Lcom/native/client/managers/SessionManager;

    invoke-static {v1}, Lcom/native/client/managers/SessionManager;->access$500(Lcom/native/client/managers/SessionManager;)Lcom/native/client/http/OnRbxHttpRequestFinished;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/native/client/managers/SessionManager;->doSessionCheck(Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 169
    return-void
.end method
