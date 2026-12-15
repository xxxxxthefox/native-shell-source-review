.class Lcom/native/client/ActivityGlView$6;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView;->showStartupError(Ljava/lang/String;)V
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
    .line 851
    iput-object p1, p0, Lcom/native/client/ActivityGlView$6;->this$0:Lcom/native/client/ActivityGlView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1
    .param p1, "dialog"    # Landroid/content/DialogInterface;
    .param p2, "which"    # I

    .prologue
    .line 854
    iget-object v0, p0, Lcom/native/client/ActivityGlView$6;->this$0:Lcom/native/client/ActivityGlView;

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->finish()V

    .line 855
    return-void
.end method
