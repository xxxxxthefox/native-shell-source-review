.class Lcom/native/client/ActivityDiagnostics$6;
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
    .line 138
    iput-object p1, p0, Lcom/native/client/ActivityDiagnostics$6;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 141
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics$6;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v1}, Lcom/native/client/ActivityDiagnostics;->access$200(Lcom/native/client/ActivityDiagnostics;)V

    .line 142
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.SEND"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 143
    .local v0, "share":Landroid/content/Intent;
    const-string v1, "text/plain"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 144
    const-string v1, "android.intent.extra.SUBJECT"

    const-string v2, "\u062a\u0642\u0631\u064a\u0631 \u062a\u0634\u062e\u064a\u0635 Native \u0627\u0644\u0645\u062d\u0644\u064a"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 145
    const-string v1, "android.intent.extra.TEXT"

    iget-object v2, p0, Lcom/native/client/ActivityDiagnostics$6;->this$0:Lcom/native/client/ActivityDiagnostics;

    invoke-static {v2}, Lcom/native/client/ActivityDiagnostics;->access$300(Lcom/native/client/ActivityDiagnostics;)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 146
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics$6;->this$0:Lcom/native/client/ActivityDiagnostics;

    const-string v2, "\u0645\u0634\u0627\u0631\u0643\u0629 \u062a\u0642\u0631\u064a\u0631 \u0627\u0644\u062a\u0634\u062e\u064a\u0635"

    invoke-static {v0, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/native/client/ActivityDiagnostics;->startActivity(Landroid/content/Intent;)V

    .line 147
    return-void
.end method
