.class Lcom/native/client/ActivityNativeMain$4;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->onResume()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityNativeMain;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 285
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$4;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 287
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain$4;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v0}, Lcom/native/client/ActivityNativeMain;->access$400(Lcom/native/client/ActivityNativeMain;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 288
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain$4;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v0}, Lcom/native/client/Utils;->killBackgroundProcesses(Landroid/content/Context;)V

    .line 290
    :cond_0
    return-void
.end method
