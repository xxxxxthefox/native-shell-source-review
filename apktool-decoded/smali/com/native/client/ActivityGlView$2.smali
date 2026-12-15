.class Lcom/native/client/ActivityGlView$2;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityGlView;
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
    .line 345
    iput-object p1, p0, Lcom/native/client/ActivityGlView$2;->this$0:Lcom/native/client/ActivityGlView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    .prologue
    .line 348
    invoke-static {}, Lcom/native/client/ActivityGlView;->exitGameSilent()V

    .line 349
    return-void
.end method
