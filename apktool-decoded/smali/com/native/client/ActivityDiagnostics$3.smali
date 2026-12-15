.class Lcom/native/client/ActivityDiagnostics$3;
.super Ljava/lang/Object;
.source "ActivityDiagnostics.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityDiagnostics;->onCreate(Landroid/os/Bundle;)V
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
    .line 102
    iput-object p1, p0, Lcom/native/client/ActivityDiagnostics$3;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 105
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics$3;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v0}, Lcom/native/client/ActivityDiagnostics;->access$200(Lcom/native/client/ActivityDiagnostics;)V

    .line 106
    return-void
.end method
