.class Lcom/native/client/ActivityGameHub$5;
.super Landroid/webkit/WebChromeClient;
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
    .line 132
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onJsConfirm(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z
    .locals 3
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "message"    # Ljava/lang/String;
    .param p4, "result"    # Landroid/webkit/JsResult;

    .prologue
    .line 167
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 168
    invoke-virtual {v0, p3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x7f0800d4

    new-instance v2, Lcom/native/client/ActivityGameHub$5$3;

    invoke-direct {v2, p0, p4}, Lcom/native/client/ActivityGameHub$5$3;-><init>(Lcom/native/client/ActivityGameHub$5;Landroid/webkit/JsResult;)V

    .line 169
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x7f080065

    new-instance v2, Lcom/native/client/ActivityGameHub$5$2;

    invoke-direct {v2, p0, p4}, Lcom/native/client/ActivityGameHub$5$2;-><init>(Lcom/native/client/ActivityGameHub$5;Landroid/webkit/JsResult;)V

    .line 175
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Lcom/native/client/ActivityGameHub$5$1;

    invoke-direct {v1, p0, p4}, Lcom/native/client/ActivityGameHub$5$1;-><init>(Lcom/native/client/ActivityGameHub$5;Landroid/webkit/JsResult;)V

    .line 181
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 187
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 188
    const/4 v0, 0x1

    return v0
.end method

.method public onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "newProgress"    # I

    .prologue
    .line 135
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 136
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$200(Lcom/native/client/ActivityGameHub;)Landroid/widget/ProgressBar;

    move-result-object v1

    const/16 v0, 0x64

    if-lt p2, v0, :cond_0

    const/16 v0, 0x8

    :goto_0
    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 137
    return-void

    .line 136
    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public onShowFileChooser(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z
    .locals 2
    .param p1, "webView"    # Landroid/webkit/WebView;
    .param p3, "fileChooserParams"    # Landroid/webkit/WebChromeClient$FileChooserParams;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/WebView;",
            "Landroid/webkit/ValueCallback",
            "<[",
            "Landroid/net/Uri;",
            ">;",
            "Landroid/webkit/WebChromeClient$FileChooserParams;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 142
    .local p2, "filePathCallback":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<[Landroid/net/Uri;>;"
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$500(Lcom/native/client/ActivityGameHub;)Landroid/webkit/ValueCallback;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 143
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$500(Lcom/native/client/ActivityGameHub;)Landroid/webkit/ValueCallback;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Landroid/webkit/ValueCallback;->onReceiveValue(Ljava/lang/Object;)V

    .line 145
    :cond_0
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0, p2}, Lcom/native/client/ActivityGameHub;->access$502(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)Landroid/webkit/ValueCallback;

    .line 146
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0}, Lcom/native/client/ActivityGameHub;->access$600(Lcom/native/client/ActivityGameHub;)V

    .line 147
    const/4 v0, 0x1

    return v0
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 152
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0, p1}, Lcom/native/client/ActivityGameHub;->access$700(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)V

    .line 153
    return-void
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;Ljava/lang/String;)V
    .locals 1
    .param p2, "acceptType"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 157
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0, p1}, Lcom/native/client/ActivityGameHub;->access$700(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)V

    .line 158
    return-void
.end method

.method public openFileChooser(Landroid/webkit/ValueCallback;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p2, "acceptType"    # Ljava/lang/String;
    .param p3, "capture"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/ValueCallback",
            "<",
            "Landroid/net/Uri;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 162
    .local p1, "uploadMessage":Landroid/webkit/ValueCallback;, "Landroid/webkit/ValueCallback<Landroid/net/Uri;>;"
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$5;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0, p1}, Lcom/native/client/ActivityGameHub;->access$700(Lcom/native/client/ActivityGameHub;Landroid/webkit/ValueCallback;)V

    .line 163
    return-void
.end method
