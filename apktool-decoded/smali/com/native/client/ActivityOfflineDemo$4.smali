.class Lcom/native/client/ActivityOfflineDemo$4;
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
    .line 171
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$4;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 173
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$4;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/ActivityOfflineDemo;->access$200(Lcom/native/client/ActivityOfflineDemo;)V

    .line 174
    return-void
.end method
