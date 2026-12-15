.class Lcom/native/client/ActivityGlView$7;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView;->doCrashGuardUpdate(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGlView;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 899
    iput-object p1, p0, Lcom/native/client/ActivityGlView$7;->this$0:Lcom/native/client/ActivityGlView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 901
    iget-object v0, p0, Lcom/native/client/ActivityGlView$7;->this$0:Lcom/native/client/ActivityGlView;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/native/client/ActivityGlView;->access$1400(Lcom/native/client/ActivityGlView;Z)V

    .line 902
    return-void
.end method
