.class Lcom/native/client/managers/SessionManager$2;
.super Ljava/lang/Object;
.source "SessionManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/SessionManager;->doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/managers/SessionManager;

.field final synthetic val$ref:Lcom/native/client/NativeActivity;


# direct methods
.method constructor <init>(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/managers/SessionManager;

    .prologue
    .line 145
    iput-object p1, p0, Lcom/native/client/managers/SessionManager$2;->this$0:Lcom/native/client/managers/SessionManager;

    iput-object p2, p0, Lcom/native/client/managers/SessionManager$2;->val$ref:Lcom/native/client/NativeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 148
    iget-object v0, p0, Lcom/native/client/managers/SessionManager$2;->this$0:Lcom/native/client/managers/SessionManager;

    iget-object v1, p0, Lcom/native/client/managers/SessionManager$2;->val$ref:Lcom/native/client/NativeActivity;

    invoke-static {v0, v1}, Lcom/native/client/managers/SessionManager;->access$300(Lcom/native/client/managers/SessionManager;Lcom/native/client/NativeActivity;)V

    .line 149
    return-void
.end method
