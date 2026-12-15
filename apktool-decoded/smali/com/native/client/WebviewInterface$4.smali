.class Lcom/native/client/WebviewInterface$4;
.super Ljava/lang/Object;
.source "NativeWebFragment.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/WebviewInterface;->fireScreenLoaded()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/WebviewInterface;


# direct methods
.method constructor <init>(Lcom/native/client/WebviewInterface;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/WebviewInterface;

    .prologue
    .line 619
    iput-object p1, p0, Lcom/native/client/WebviewInterface$4;->this$0:Lcom/native/client/WebviewInterface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 622
    iget-object v0, p0, Lcom/native/client/WebviewInterface$4;->this$0:Lcom/native/client/WebviewInterface;

    iget-object v0, v0, Lcom/native/client/WebviewInterface;->mActivityRef:Lcom/native/client/ActivityNativeMain;

    const-string v0, "tabMore"

    sput-object v0, Lcom/native/client/ActivityNativeMain;->latestMorePage:Ljava/lang/String;

    .line 623
    const-string v0, "more"

    invoke-static {v0}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 624
    return-void
.end method
