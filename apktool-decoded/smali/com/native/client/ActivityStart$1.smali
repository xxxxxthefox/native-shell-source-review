.class Lcom/native/client/ActivityStart$1;
.super Ljava/lang/Object;
.source "ActivityStart.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityStart;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityStart;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityStart;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityStart;

    .prologue
    .line 114
    iput-object p1, p0, Lcom/native/client/ActivityStart$1;->this$0:Lcom/native/client/ActivityStart;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 117
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 120
    :goto_0
    return-void

    .line 118
    :cond_0
    invoke-static {}, Lcom/native/client/ActivityStart;->access$000()Ljava/lang/String;

    move-result-object v0

    const-string v1, "socialSignIn"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->facebookLoginStart()V

    goto :goto_0
.end method
