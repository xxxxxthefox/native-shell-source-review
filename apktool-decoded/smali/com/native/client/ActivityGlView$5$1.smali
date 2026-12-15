.class Lcom/native/client/ActivityGlView$5$1;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView$5;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/client/ActivityGlView$5;

.field final synthetic val$preparationError:Ljava/lang/String;

.field final synthetic val$preparedPath:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView$5;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/client/ActivityGlView$5;

    .prologue
    .line 756
    iput-object p1, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iput-object p2, p0, Lcom/native/client/ActivityGlView$5$1;->val$preparationError:Ljava/lang/String;

    iput-object p3, p0, Lcom/native/client/ActivityGlView$5$1;->val$preparedPath:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 759
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$900(Lcom/native/client/ActivityGlView;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 769
    :cond_0
    :goto_0
    return-void

    .line 761
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->val$preparationError:Ljava/lang/String;

    if-eqz v0, :cond_2

    .line 762
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    iget-object v1, p0, Lcom/native/client/ActivityGlView$5$1;->val$preparationError:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/native/client/ActivityGlView;->access$1000(Lcom/native/client/ActivityGlView;Ljava/lang/String;)V

    goto :goto_0

    .line 765
    :cond_2
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    iget-object v1, p0, Lcom/native/client/ActivityGlView$5$1;->val$preparedPath:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/native/client/ActivityGlView;->access$1102(Lcom/native/client/ActivityGlView;Ljava/lang/String;)Ljava/lang/String;

    .line 766
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/ActivityGlView;->access$1202(Lcom/native/client/ActivityGlView;Z)Z

    .line 767
    const-string v0, "ASSETS"

    const-string v1, "\u0627\u0643\u062a\u0645\u0644 \u062a\u062c\u0647\u064a\u0632 \u0627\u0644\u0623\u0635\u0648\u0644\u061b \u0645\u062a\u0627\u0628\u0639\u0629 \u0627\u0646\u062a\u0638\u0627\u0631 surface \u0648\u0627\u0644\u0646\u0634\u0627\u0637."

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 768
    iget-object v0, p0, Lcom/native/client/ActivityGlView$5$1;->this$1:Lcom/native/client/ActivityGlView$5;

    iget-object v0, v0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->access$1300(Lcom/native/client/ActivityGlView;)V

    goto :goto_0
.end method
