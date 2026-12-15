.class final Lcom/native/client/OfflineSampleLauncher$1;
.super Ljava/lang/Object;
.source "OfflineSampleLauncher.java"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/OfflineSampleLauncher;->showNoAudioTestConfirmation(Landroid/app/Activity;Ljava/io/File;ZLjava/io/File;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 246
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 249
    const-string v0, "CONFIRMATION"

    const-string v1, "\u0623\u064f\u0644\u063a\u064a \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0642\u0628\u0644 \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0645\u062d\u0631\u0643."

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 250
    return-void
.end method
