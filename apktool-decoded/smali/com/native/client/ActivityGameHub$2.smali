.class Lcom/native/client/ActivityGameHub$2;
.super Ljava/lang/Object;
.source "ActivityGameHub.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGameHub;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGameHub;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGameHub;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGameHub;

    .prologue
    .line 68
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$2;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 71
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$2;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$000(Lcom/native/client/ActivityGameHub;)V

    .line 72
    return-void
.end method
