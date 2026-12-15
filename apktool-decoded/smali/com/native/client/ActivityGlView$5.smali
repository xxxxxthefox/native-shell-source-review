.class Lcom/native/client/ActivityGlView$5;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityGlView;->startGame()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityGlView;

.field final synthetic val$applicationContext:Landroid/content/Context;

.field final synthetic val$requestedLocalModelPath:Ljava/lang/String;

.field final synthetic val$requestedLocalPlacePath:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityGlView;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 707
    iput-object p1, p0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    iput-object p2, p0, Lcom/native/client/ActivityGlView$5;->val$applicationContext:Landroid/content/Context;

    iput-object p3, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalPlacePath:Ljava/lang/String;

    iput-object p4, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalModelPath:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 14

    .prologue
    .line 710
    const/4 v0, 0x0

    .line 711
    .local v0, "assetPath":Ljava/lang/String;
    const/4 v2, 0x0

    .line 713
    .local v2, "error":Ljava/lang/String;
    :try_start_0
    const-string v9, "ASSETS"

    const-string v10, "\u0628\u062f\u0621 \u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 OBB \u0648\u0641\u0643 \u0623\u0635\u0648\u0644 \u0627\u0644\u0645\u062d\u0631\u0643."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 716
    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->val$applicationContext:Landroid/content/Context;

    invoke-static {v9}, Lcom/native/client/XAPKManager;->unpackAssets(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 717
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v9

    if-eqz v9, :cond_0

    new-instance v9, Ljava/io/File;

    invoke-direct {v9, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 718
    invoke-virtual {v9}, Ljava/io/File;->isDirectory()Z

    move-result v9

    if-nez v9, :cond_5

    .line 719
    :cond_0
    const-string v2, "\u062a\u0639\u0630\u0651\u0631 \u0641\u0643 \u0623\u0635\u0648\u0644 \u0627\u0644\u0645\u062d\u0631\u0643 \u0645\u0646 \u0645\u0644\u0641 OBB \u0623\u0648 \u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646\u0647\u0627\u061b \u0644\u0646 \u064a\u0628\u062f\u0623 \u0627\u0644\u0639\u0631\u0636 \u0639\u0644\u0649 \u0634\u0627\u0634\u0629 \u0633\u0648\u062f\u0627\u0621."

    .line 720
    const-string v9, "ASSETS"

    const-string v10, "\u0641\u0634\u0644 \u0641\u0643 \u0627\u0644\u0623\u0635\u0648\u0644 \u0623\u0648 \u0644\u0645 \u064a\u0648\u062c\u062f \u0645\u062c\u0644\u062f content."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 737
    :cond_1
    :goto_0
    if-nez v2, :cond_3

    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalModelPath:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_3

    .line 738
    new-instance v3, Ljava/io/File;

    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalModelPath:Ljava/lang/String;

    invoke-direct {v3, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 739
    .local v3, "localModelFile":Ljava/io/File;
    const-string v9, "ASSETS"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u0627\u0644\u062a\u062d\u0642\u0642 \u0645\u0646 \u0646\u0645\u0648\u0630\u062c RBXM \u0627\u0644\u0645\u062d\u0644\u064a: exists="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    .line 740
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", readable="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    move-result v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", bytes="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    .line 741
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v10

    if-eqz v10, :cond_b

    invoke-virtual {v3}, Ljava/io/File;->length()J

    move-result-wide v10

    :goto_1
    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 739
    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 742
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    move-result v9

    if-eqz v9, :cond_2

    .line 743
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    const-string v10, ".rbxm"

    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_3

    .line 744
    :cond_2
    const-string v2, "\u0645\u0644\u0641 \u0627\u0644\u0646\u0645\u0648\u0630\u062c \u0627\u0644\u0645\u062d\u0644\u064a \u200e.rbxm \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f \u0623\u0648 \u063a\u064a\u0631 \u0642\u0627\u0628\u0644 \u0644\u0644\u0642\u0631\u0627\u0621\u0629."
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 753
    .end local v3    # "localModelFile":Ljava/io/File;
    :cond_3
    :goto_2
    move-object v7, v0

    .line 754
    .local v7, "preparedPath":Ljava/lang/String;
    move-object v6, v2

    .line 755
    .local v6, "preparationError":Ljava/lang/String;
    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v9}, Lcom/native/client/ActivityGlView;->access$200(Lcom/native/client/ActivityGlView;)Landroid/os/Handler;

    move-result-object v9

    if-eqz v9, :cond_4

    .line 756
    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->this$0:Lcom/native/client/ActivityGlView;

    invoke-static {v9}, Lcom/native/client/ActivityGlView;->access$200(Lcom/native/client/ActivityGlView;)Landroid/os/Handler;

    move-result-object v9

    new-instance v10, Lcom/native/client/ActivityGlView$5$1;

    invoke-direct {v10, p0, v6, v7}, Lcom/native/client/ActivityGlView$5$1;-><init>(Lcom/native/client/ActivityGlView$5;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v9, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 772
    :cond_4
    return-void

    .line 721
    .end local v6    # "preparationError":Ljava/lang/String;
    .end local v7    # "preparedPath":Ljava/lang/String;
    :cond_5
    :try_start_1
    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalPlacePath:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_a

    .line 722
    new-instance v4, Ljava/io/File;

    iget-object v9, p0, Lcom/native/client/ActivityGlView$5;->val$requestedLocalPlacePath:Ljava/lang/String;

    invoke-direct {v4, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 723
    .local v4, "localPlaceFile":Ljava/io/File;
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    .line 724
    .local v5, "localPlaceName":Ljava/lang/String;
    const-string v9, ".rbxl"

    invoke-virtual {v5, v9}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_6

    const-string v9, ".rbxlx"

    .line 725
    invoke-virtual {v5, v9}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_8

    :cond_6
    const/4 v8, 0x1

    .line 726
    .local v8, "supportedLocalPlace":Z
    :goto_3
    const-string v9, "ASSETS"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u062a\u0645 \u062a\u062c\u0647\u064a\u0632 \u0623\u0635\u0648\u0644 \u0627\u0644\u0645\u062d\u0631\u0643 \u0641\u064a "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, "; local sample exists="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    .line 727
    invoke-virtual {v4}, Ljava/io/File;->isFile()Z

    move-result v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", readable="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    .line 728
    invoke-virtual {v4}, Ljava/io/File;->canRead()Z

    move-result v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", bytes="

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    .line 729
    invoke-virtual {v4}, Ljava/io/File;->isFile()Z

    move-result v10

    if-eqz v10, :cond_9

    invoke-virtual {v4}, Ljava/io/File;->length()J

    move-result-wide v10

    :goto_4
    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 726
    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 730
    invoke-virtual {v4}, Ljava/io/File;->isFile()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v4}, Ljava/io/File;->canRead()Z

    move-result v9

    if-eqz v9, :cond_7

    if-eqz v8, :cond_7

    .line 731
    invoke-virtual {v4}, Ljava/io/File;->length()J

    move-result-wide v10

    const-wide/16 v12, 0x0

    cmp-long v9, v10, v12

    if-lez v9, :cond_7

    .line 732
    invoke-virtual {v4}, Ljava/io/File;->length()J

    move-result-wide v10

    const-wide/32 v12, 0x8000000

    cmp-long v9, v10, v12

    if-lez v9, :cond_1

    .line 733
    :cond_7
    const-string v2, "\u0627\u062e\u062a\u0631 \u0645\u0644\u0641 \u0645\u0643\u0627\u0646 \u200e.rbxl \u0623\u0648 \u200e.rbxlx \u063a\u064a\u0631 \u0641\u0627\u0631\u063a \u0648\u0623\u0642\u0644 \u0645\u0646 128 \u0645\u064a\u063a\u0627\u0628\u0627\u064a\u062a."

    goto/16 :goto_0

    .line 725
    .end local v8    # "supportedLocalPlace":Z
    :cond_8
    const/4 v8, 0x0

    goto :goto_3

    .line 729
    .restart local v8    # "supportedLocalPlace":Z
    :cond_9
    const-wide/16 v10, 0x0

    goto :goto_4

    .line 735
    .end local v4    # "localPlaceFile":Ljava/io/File;
    .end local v5    # "localPlaceName":Ljava/lang/String;
    .end local v8    # "supportedLocalPlace":Z
    :cond_a
    const-string v9, "ASSETS"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u062a\u0645 \u062a\u062c\u0647\u064a\u0632 \u0623\u0635\u0648\u0644 \u0627\u0644\u0645\u062d\u0631\u0643 \u0641\u064a "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_0

    .line 747
    :catch_0
    move-exception v1

    .line 748
    .local v1, "e":Ljava/lang/Exception;
    const-string v9, "ActivityGlView"

    const-string v10, "Asset preparation failed"

    invoke-static {v9, v10, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 749
    const-string v9, "ASSET_PREPARATION_FAILED"

    invoke-static {v9, v1}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 750
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u062a\u0639\u0630\u0651\u0631 \u062a\u062c\u0647\u064a\u0632 \u0623\u0635\u0648\u0644 \u0627\u0644\u0644\u0639\u0628\u0629: "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v1}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_2

    .line 741
    .end local v1    # "e":Ljava/lang/Exception;
    .restart local v3    # "localModelFile":Ljava/io/File;
    :cond_b
    const-wide/16 v10, 0x0

    goto/16 :goto_1
.end method
