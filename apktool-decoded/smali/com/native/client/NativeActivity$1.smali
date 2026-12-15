.class Lcom/native/client/NativeActivity$1;
.super Ljava/lang/Object;
.source "NativeActivity.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/NativeActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/NativeActivity;


# direct methods
.method constructor <init>(Lcom/native/client/NativeActivity;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 211
    iput-object p1, p0, Lcom/native/client/NativeActivity$1;->this$0:Lcom/native/client/NativeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 214
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->requestUserInfoUpdate()V

    .line 215
    return-void
.end method
