.class Lcom/native/client/ActivityDiagnostics$1;
.super Ljava/lang/Object;
.source "ActivityDiagnostics.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityDiagnostics;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityDiagnostics;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityDiagnostics;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 38
    iput-object p1, p0, Lcom/native/client/ActivityDiagnostics$1;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 41
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics$1;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v0}, Lcom/native/client/ActivityDiagnostics;->access$000(Lcom/native/client/ActivityDiagnostics;)V

    .line 42
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics$1;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v0}, Lcom/native/client/ActivityDiagnostics;->access$100(Lcom/native/client/ActivityDiagnostics;)Landroid/os/Handler;

    move-result-object v0

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    return-void
.end method
