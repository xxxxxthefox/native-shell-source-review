.class Lcom/native/client/managers/NotificationManager$3;
.super Ljava/lang/Object;
.source "NotificationManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/managers/NotificationManager;->postLocalNotification(ILandroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/managers/NotificationManager;

.field final synthetic val$notificationId:I

.field final synthetic val$userParams:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Lcom/native/client/managers/NotificationManager;ILandroid/os/Bundle;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/managers/NotificationManager;

    .prologue
    .line 131
    iput-object p1, p0, Lcom/native/client/managers/NotificationManager$3;->this$0:Lcom/native/client/managers/NotificationManager;

    iput p2, p0, Lcom/native/client/managers/NotificationManager$3;->val$notificationId:I

    iput-object p3, p0, Lcom/native/client/managers/NotificationManager$3;->val$userParams:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 134
    iget-object v1, p0, Lcom/native/client/managers/NotificationManager$3;->this$0:Lcom/native/client/managers/NotificationManager;

    invoke-static {v1}, Lcom/native/client/managers/NotificationManager;->access$100(Lcom/native/client/managers/NotificationManager;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/client/managers/NotificationManager$Observer;

    .line 135
    .local v0, "observer":Lcom/native/client/managers/NotificationManager$Observer;
    iget v2, p0, Lcom/native/client/managers/NotificationManager$3;->val$notificationId:I

    iget-object v3, p0, Lcom/native/client/managers/NotificationManager$3;->val$userParams:Landroid/os/Bundle;

    invoke-interface {v0, v2, v3}, Lcom/native/client/managers/NotificationManager$Observer;->handleNotification(ILandroid/os/Bundle;)V

    goto :goto_0

    .line 137
    .end local v0    # "observer":Lcom/native/client/managers/NotificationManager$Observer;
    :cond_0
    return-void
.end method
