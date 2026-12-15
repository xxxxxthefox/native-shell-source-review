.class Lcom/native/client/ActivityOfflineDemo$1;
.super Ljava/lang/Object;
.source "ActivityOfflineDemo.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityOfflineDemo;->showHome()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityOfflineDemo;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 152
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$1;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 154
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$1;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/ActivityOfflineDemo;->access$000(Lcom/native/client/ActivityOfflineDemo;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "diagnostics_enabled"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 155
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$1;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/OfflineSampleLauncher;->launchWithDiagnostics(Landroid/app/Activity;)V

    .line 159
    :goto_0
    return-void

    .line 157
    :cond_0
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$1;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/OfflineSampleLauncher;->launch(Landroid/app/Activity;)V

    goto :goto_0
.end method
