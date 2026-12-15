.class final Lcom/native/client/OfflineSampleLauncher$2;
.super Ljava/lang/Object;
.source "OfflineSampleLauncher.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/OfflineSampleLauncher;->showNoAudioTestConfirmation(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$diagnosticsEnabled:Z

.field final synthetic val$modelFile:Ljava/io/File;

.field final synthetic val$target:Ljava/io/File;


# direct methods
.method constructor <init>(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;)V
    .locals 0

    .prologue
    .line 237
    iput-object p1, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$activity:Landroid/app/Activity;

    iput-object p2, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$target:Ljava/io/File;

    iput-boolean p3, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$diagnosticsEnabled:Z

    iput-object p4, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$modelFile:Ljava/io/File;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 5
    .param p1, "dialog"    # Landroid/content/DialogInterface;
    .param p2, "which"    # I

    .prologue
    .line 240
    iget-object v0, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    .line 241
    const-string v0, "CONFIRMATION"

    const-string v1, "\u0648\u0627\u0641\u0642 \u0627\u0644\u0645\u0633\u062a\u062e\u062f\u0645 \u0639\u0644\u0649 \u0645\u062a\u0627\u0628\u0639\u0629 \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0627\u0644\u0631\u0633\u0648\u0645\u064a \u0627\u0644\u0635\u0627\u0645\u062a."

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    iget-object v0, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$target:Ljava/io/File;

    const/4 v2, 0x1

    iget-boolean v3, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$diagnosticsEnabled:Z

    iget-object v4, p0, Lcom/native/client/OfflineSampleLauncher$2;->val$modelFile:Ljava/io/File;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/native/client/OfflineSampleLauncher;->access$000(Landroid/app/Activity;Ljava/io/File;ZZLjava/io/File;)V

    .line 244
    :cond_0
    return-void
.end method
