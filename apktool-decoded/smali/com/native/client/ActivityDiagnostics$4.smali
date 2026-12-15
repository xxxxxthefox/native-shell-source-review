.class Lcom/native/client/ActivityDiagnostics$4;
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
    .line 111
    iput-object p1, p0, Lcom/native/client/ActivityDiagnostics$4;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 114
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics$4;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v1}, Lcom/native/client/ActivityDiagnostics;->access$200(Lcom/native/client/ActivityDiagnostics;)V

    .line 115
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics$4;->this$0:Lcom/native/client/ActivityDiagnostics;

    const-string v2, "clipboard"

    invoke-virtual {v1, v2}, Lcom/native/client/ActivityDiagnostics;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    .line 116
    .local v0, "clipboard":Landroid/content/ClipboardManager;
    if-eqz v0, :cond_0

    .line 117
    const-string v1, "Native offline diagnostics"

    iget-object v2, p0, Lcom/native/client/ActivityDiagnostics$4;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v2}, Lcom/native/client/ActivityDiagnostics;->access$300(Lcom/native/client/ActivityDiagnostics;)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 118
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics$4;->this$0:Lcom/native/client/ActivityDiagnostics;

    const-string v2, "\u062a\u0645 \u0646\u0633\u062e \u0627\u0644\u062a\u0642\u0631\u064a\u0631."

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 120
    :cond_0
    return-void
.end method
