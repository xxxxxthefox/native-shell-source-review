.class Lcom/native/client/ActivityGameHub$6;
.super Ljava/lang/Object;
.source "ActivityGameHub.java"

# interfaces
.implements Landroid/webkit/DownloadListener;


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
    .line 191
    iput-object p1, p0, Lcom/native/client/ActivityGameHub$6;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "userAgent"    # Ljava/lang/String;
    .param p3, "contentDisposition"    # Ljava/lang/String;
    .param p4, "mimeType"    # Ljava/lang/String;
    .param p5, "contentLength"    # J

    .prologue
    .line 195
    iget-object v0, p0, Lcom/native/client/ActivityGameHub$6;->this$0:Lcom/native/client/ActivityGameHub;

    invoke-static {v0, p1, p2, p3, p4}, Lcom/native/client/ActivityGameHub;->access$800(Lcom/native/client/ActivityGameHub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    return-void
.end method
