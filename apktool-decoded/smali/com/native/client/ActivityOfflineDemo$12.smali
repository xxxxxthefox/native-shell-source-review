.class Lcom/native/client/ActivityOfflineDemo$12;
.super Ljava/lang/Object;
.source "ActivityOfflineDemo.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityOfflineDemo;->showSettings()V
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
    .line 276
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$12;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 278
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$12;->this$0:Lcom/native/client/ActivityOfflineDemo;

    new-instance v1, Landroid/content/Intent;

    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$12;->this$0:Lcom/native/client/ActivityOfflineDemo;

    const-class v3, Lcom/native/client/ActivityDiagnostics;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Lcom/native/client/ActivityOfflineDemo;->startActivity(Landroid/content/Intent;)V

    .line 279
    return-void
.end method
