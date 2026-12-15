.class Lcom/native/client/ActivityGameHub$4;
.super Landroid/webkit/WebViewClient;
.source "ActivityGameHub.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGameHub;->configureWebView()V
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
    .line 111
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .prologue
    .line 120
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 121
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    iget-object v1, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v1}, Lcom/native/client/ActivityGameHub;->access$300(Lcom/native/client/ActivityGameHub;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p2, v1}, Lcom/native/client/ActivityGameHub;->access$400(Lcom/native/client/ActivityGameHub;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 122
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$100(Lcom/native/client/ActivityGameHub;)Landroid/widget/TextView;

    move-result-object v0

    const v1, 0x7f080173

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 124
    :cond_0
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "favicon"    # Landroid/graphics/Bitmap;

    .prologue
    .line 114
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$100(Lcom/native/client/ActivityGameHub;)Landroid/widget/TextView;

    move-result-object v0

    const v1, 0x7f080174

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 115
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 116
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "errorCode"    # I
    .param p3, "description"    # Ljava/lang/String;
    .param p4, "failingUrl"    # Ljava/lang/String;

    .prologue
    .line 128
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 129
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$4;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$100(Lcom/native/client/ActivityGameHub;)Landroid/widget/TextView;

    move-result-object v0

    const v1, 0x7f080175

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 130
    return-void
.end method
