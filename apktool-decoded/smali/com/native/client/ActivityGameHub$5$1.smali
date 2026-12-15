.class Lcom/native/client/ActivityGameHub$5$1;
.super Ljava/lang/Object;
.source "ActivityGameHub.java"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGameHub$5;->onJsConfirm(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/client/ActivityGameHub$5;

.field final synthetic val$result:Landroid/webkit/JsResult;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGameHub$5;Landroid/webkit/JsResult;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/client/ActivityGameHub$5;

    .prologue
    .line 181
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$5$1;->this$1:Lcom/native/client/ActivityGameHub$5;

    iput-object p2, p0, Lcom/native/client/ActivityGameHub$5$1;->val$result:Landroid/webkit/JsResult;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 1
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 184
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5$1;->val$result:Landroid/webkit/JsResult;

    invoke-virtual {v0}, Landroid/webkit/JsResult;->cancel()V

    .line 185
    return-void
.end method
