.class Lcom/native/hybrid/RBHybridWebView$JSBridge;
.super Ljava/lang/Object;
.source "RBHybridWebView.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/hybrid/RBHybridWebView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "JSBridge"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/hybrid/RBHybridWebView;


# direct methods
.method private constructor <init>(Lcom/native/hybrid/RBHybridWebView;)V
    .locals 0

    .prologue
    .line 50
    iput-object p1, p0, Lcom/native/hybrid/RBHybridWebView$JSBridge;->this$0:Lcom/native/hybrid/RBHybridWebView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/native/hybrid/RBHybridWebView;Lcom/native/hybrid/RBHybridWebView$1;)V
    .locals 0
    .param p1, "x0"    # Lcom/native/hybrid/RBHybridWebView;
    .param p2, "x1"    # Lcom/native/hybrid/RBHybridWebView$1;

    .prologue
    .line 50
    invoke-direct {p0, p1}, Lcom/native/hybrid/RBHybridWebView$JSBridge;-><init>(Lcom/native/hybrid/RBHybridWebView;)V

    return-void
.end method


# virtual methods
.method public executeNative(Ljava/lang/String;)V
    .locals 2
    .param p1, "query"    # Ljava/lang/String;
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .prologue
    .line 56
    iget-object v0, p0, Lcom/native/hybrid/RBHybridWebView$JSBridge;->this$0:Lcom/native/hybrid/RBHybridWebView;

    invoke-static {v0}, Lcom/native/hybrid/RBHybridWebView;->access$100(Lcom/native/hybrid/RBHybridWebView;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lcom/native/hybrid/RBHybridWebView$JSBridge$1;

    invoke-direct {v1, p0, p1}, Lcom/native/hybrid/RBHybridWebView$JSBridge$1;-><init>(Lcom/native/hybrid/RBHybridWebView$JSBridge;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    return-void
.end method
