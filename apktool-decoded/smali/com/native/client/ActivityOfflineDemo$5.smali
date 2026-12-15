.class Lcom/native/client/ActivityOfflineDemo$5;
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
    .line 176
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$5;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 178
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$5;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/OfflineSampleLauncher;->launchBundledConvertedModel(Landroid/app/Activity;)V

    .line 179
    return-void
.end method
