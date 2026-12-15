.class Lcom/native/client/ActivityGlView$11$2;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView$11;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGlView$11;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView$11;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGlView$11;

    .prologue
    .line 1139
    iput-object p1, p0, Lcom/native/client/ActivityGlView$11$2;->this$0:Lcom/native/client/ActivityGlView$11;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1
    .param p1, "dialog"    # Landroid/content/DialogInterface;
    .param p2, "which"    # I

    .prologue
    .line 1143
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 1144
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->finish()V

    .line 1145
    return-void
.end method
