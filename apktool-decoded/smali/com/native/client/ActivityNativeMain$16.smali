.class Lcom/native/client/ActivityNativeMain$16;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Landroid/support/v7/widget/SearchView$OnQueryTextListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityNativeMain;

.field final synthetic val$id:I


# direct methods
.method constructor <init>(Lcom/native/client/ActivityNativeMain;I)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 1115
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$16;->this$0:Lcom/native/client/ActivityNativeMain;

    iput p2, p0, Lcom/native/client/ActivityNativeMain$16;->val$id:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onQueryTextChange(Ljava/lang/String;)Z
    .locals 1
    .param p1, "s"    # Ljava/lang/String;

    .prologue
    .line 1126
    const/4 v0, 0x0

    return v0
.end method

.method public onQueryTextSubmit(Ljava/lang/String;)Z
    .locals 3
    .param p1, "s"    # Ljava/lang/String;

    .prologue
    .line 1118
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1119
    .local v0, "gameData":Landroid/os/Bundle;
    const-string v1, "query"

    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1120
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    iget v2, p0, Lcom/native/client/ActivityNativeMain$16;->val$id:I

    invoke-virtual {v1, v2, v0}, Lcom/native/client/managers/NotificationManager;->postNotification(ILandroid/os/Bundle;)V

    .line 1121
    const/4 v1, 0x1

    return v1
.end method
