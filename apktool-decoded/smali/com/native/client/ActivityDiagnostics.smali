.class public Lcom/native/client/ActivityDiagnostics;
.super Landroid/app/Activity;
.source "ActivityDiagnostics.java"


# static fields
.field private static final LIVE_REFRESH_MS:J = 0x3e8L

.field private static final REQUEST_EXPORT:I = 0x29


# instance fields
.field private final mHandler:Landroid/os/Handler;

.field private final mLiveRefresh:Ljava/lang/Runnable;

.field private mLiveStatus:Landroid/widget/TextView;

.field private mPendingExport:Ljava/lang/String;

.field private mReport:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 30
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 37
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mHandler:Landroid/os/Handler;

    .line 38
    new-instance v0, Lcom/native/client/ActivityDiagnostics$1;

    invoke-direct {v0, p0}, Lcom/native/client/ActivityDiagnostics$1;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    iput-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mLiveRefresh:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/ActivityDiagnostics;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 30
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->refreshLiveStatus()V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/ActivityDiagnostics;)Landroid/os/Handler;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 30
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mHandler:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/ActivityDiagnostics;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 30
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->refreshReport()V

    return-void
.end method

.method static synthetic access$300(Lcom/native/client/ActivityDiagnostics;)Landroid/widget/TextView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 30
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/ActivityDiagnostics;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityDiagnostics;

    .prologue
    .line 30
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->exportReport()V

    return-void
.end method

.method private dp(I)I
    .locals 2
    .param p1, "value"    # I

    .prologue
    .line 284
    int-to-float v0, p1

    invoke-virtual {p0}, Lcom/native/client/ActivityDiagnostics;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method private exportReport()V
    .locals 4

    .prologue
    .line 238
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->refreshReport()V

    .line 239
    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    .line 240
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x13

    if-lt v1, v2, :cond_0

    .line 241
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.CREATE_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 242
    .local v0, "create":Landroid/content/Intent;
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 243
    const-string v1, "text/plain"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 244
    const-string v1, "android.intent.extra.TITLE"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "native-offline-diagnostics-"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->exportTimestamp()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ".txt"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 246
    const/16 v1, 0x29

    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/native/client/ActivityDiagnostics;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 253
    .end local v0    # "create":Landroid/content/Intent;
    :goto_0
    return-void

    .line 248
    .restart local v0    # "create":Landroid/content/Intent;
    :catch_0
    move-exception v1

    .line 252
    .end local v0    # "create":Landroid/content/Intent;
    :cond_0
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->saveToAppFolder()V

    goto :goto_0
.end method

.method private exportTimestamp()Ljava/lang/String;
    .locals 3

    .prologue
    .line 280
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "yyyyMMdd-HHmmss"

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static launch(Landroid/app/Activity;)V
    .locals 2
    .param p0, "activity"    # Landroid/app/Activity;

    .prologue
    .line 47
    if-eqz p0, :cond_0

    .line 48
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/native/client/ActivityDiagnostics;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 50
    :cond_0
    return-void
.end method

.method private makeButton(Ljava/lang/String;)Landroid/widget/Button;
    .locals 2
    .param p1, "label"    # Ljava/lang/String;

    .prologue
    .line 217
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 218
    .local v0, "button":Landroid/widget/Button;
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 219
    const/high16 v1, 0x41500000    # 13.0f

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setTextSize(F)V

    .line 220
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    .line 221
    return-object v0
.end method

.method private refreshLiveStatus()V
    .locals 2

    .prologue
    .line 232
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    .line 233
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    invoke-static {p0}, Lcom/native/client/StartupDiagnostics;->getLatestLiveStatus(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 235
    :cond_0
    return-void
.end method

.method private refreshReport()V
    .locals 2

    .prologue
    .line 225
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    .line 226
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    invoke-static {p0}, Lcom/native/client/StartupDiagnostics;->buildReport(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 228
    :cond_0
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->refreshLiveStatus()V

    .line 229
    return-void
.end method

.method private saveToAppFolder()V
    .locals 9

    .prologue
    const/4 v8, 0x0

    const/4 v7, 0x1

    .line 256
    const-string v5, "diagnostics"

    invoke-virtual {p0, v5}, Lcom/native/client/ActivityDiagnostics;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v1

    .line 257
    .local v1, "directory":Ljava/io/File;
    if-nez v1, :cond_0

    new-instance v1, Ljava/io/File;

    .end local v1    # "directory":Ljava/io/File;
    invoke-virtual {p0}, Lcom/native/client/ActivityDiagnostics;->getFilesDir()Ljava/io/File;

    move-result-object v5

    const-string v6, "diagnostics"

    invoke-direct {v1, v5, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 258
    .restart local v1    # "directory":Ljava/io/File;
    :cond_0
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    move-result v5

    if-nez v5, :cond_1

    .line 259
    const-string v5, "\u062a\u0639\u0630\u0651\u0631 \u0625\u0646\u0634\u0627\u0621 \u0645\u062c\u0644\u062f \u0627\u0644\u062a\u0642\u0631\u064a\u0631."

    invoke-static {p0, v5, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V

    .line 277
    :goto_0
    return-void

    .line 262
    :cond_1
    new-instance v0, Ljava/io/File;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "native-offline-diagnostics-"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->exportTimestamp()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ".txt"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 263
    .local v0, "destination":Ljava/io/File;
    const/4 v3, 0x0

    .line 265
    .local v3, "output":Ljava/io/FileOutputStream;
    :try_start_0
    new-instance v4, Ljava/io/FileOutputStream;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v5}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .local v4, "output":Ljava/io/FileOutputStream;
    :try_start_1
    iget-object v5, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    const-string v6, "UTF-8"

    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/io/FileOutputStream;->write([B)V

    .line 267
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->flush()V

    .line 268
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "\u062d\u064f\u0641\u0638 \u0627\u0644\u062a\u0642\u0631\u064a\u0631 \u0641\u064a: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    invoke-static {p0, v5, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 272
    if-eqz v4, :cond_2

    .line 273
    :try_start_2
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 275
    :cond_2
    :goto_1
    iput-object v8, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    move-object v3, v4

    .line 276
    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    goto :goto_0

    .line 269
    :catch_0
    move-exception v2

    .line 270
    .local v2, "error":Ljava/lang/Exception;
    :goto_2
    :try_start_3
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "\u062a\u0639\u0630\u0651\u0631 \u062d\u0641\u0638 \u0627\u0644\u062a\u0642\u0631\u064a\u0631: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    invoke-static {p0, v5, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v5

    invoke-virtual {v5}, Landroid/widget/Toast;->show()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 272
    if-eqz v3, :cond_3

    .line 273
    :try_start_4
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 275
    :cond_3
    :goto_3
    iput-object v8, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    goto/16 :goto_0

    .line 272
    .end local v2    # "error":Ljava/lang/Exception;
    :catchall_0
    move-exception v5

    :goto_4
    if-eqz v3, :cond_4

    .line 273
    :try_start_5
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 275
    :cond_4
    :goto_5
    iput-object v8, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    .line 276
    throw v5

    .line 273
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    :catch_1
    move-exception v5

    goto :goto_1

    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "error":Ljava/lang/Exception;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catch_2
    move-exception v5

    goto :goto_3

    .end local v2    # "error":Ljava/lang/Exception;
    :catch_3
    move-exception v6

    goto :goto_5

    .line 272
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    :catchall_1
    move-exception v5

    move-object v3, v4

    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    goto :goto_4

    .line 269
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v4    # "output":Ljava/io/FileOutputStream;
    :catch_4
    move-exception v2

    move-object v3, v4

    .end local v4    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    goto :goto_2
.end method


# virtual methods
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 6
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    const/4 v5, 0x0

    .line 190
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 191
    const/16 v3, 0x29

    if-ne p1, v3, :cond_0

    const/4 v3, -0x1

    if-ne p2, v3, :cond_0

    if-nez p3, :cond_1

    .line 214
    :cond_0
    :goto_0
    return-void

    .line 194
    :cond_1
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    .line 195
    .local v0, "destination":Landroid/net/Uri;
    if-eqz v0, :cond_2

    iget-object v3, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    if-nez v3, :cond_3

    .line 196
    :cond_2
    const-string v3, "\u0644\u0645 \u064a\u062a\u0645 \u062a\u062d\u062f\u064a\u062f \u0645\u0644\u0641 \u0644\u0644\u062d\u0641\u0638."

    const/4 v4, 0x0

    invoke-static {p0, v3, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v3

    invoke-virtual {v3}, Landroid/widget/Toast;->show()V

    goto :goto_0

    .line 199
    :cond_3
    const/4 v2, 0x0

    .line 201
    .local v2, "output":Ljava/io/OutputStream;
    :try_start_0
    invoke-virtual {p0}, Lcom/native/client/ActivityDiagnostics;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object v2

    .line 202
    if-nez v2, :cond_5

    new-instance v3, Ljava/lang/IllegalStateException;

    const-string v4, "\u062a\u0639\u0630\u0651\u0631 \u0641\u062a\u062d \u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0645\u062d\u062f\u062f."

    invoke-direct {v3, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    :catch_0
    move-exception v1

    .line 207
    .local v1, "error":Ljava/lang/Exception;
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "\u062a\u0639\u0630\u0651\u0631 \u062d\u0641\u0638 \u0627\u0644\u062a\u0642\u0631\u064a\u0631: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {p0, v3, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v3

    invoke-virtual {v3}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    if-eqz v2, :cond_4

    .line 210
    :try_start_2
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 212
    :cond_4
    :goto_1
    iput-object v5, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    goto :goto_0

    .line 203
    .end local v1    # "error":Ljava/lang/Exception;
    :cond_5
    :try_start_3
    iget-object v3, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    const-string v4, "UTF-8"

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/OutputStream;->write([B)V

    .line 204
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    .line 205
    const-string v3, "\u062a\u0645 \u062d\u0641\u0638 \u062a\u0642\u0631\u064a\u0631 \u0627\u0644\u062a\u0634\u062e\u064a\u0635."

    const/4 v4, 0x1

    invoke-static {p0, v3, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v3

    invoke-virtual {v3}, Landroid/widget/Toast;->show()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 209
    if-eqz v2, :cond_6

    .line 210
    :try_start_4
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 212
    :cond_6
    :goto_2
    iput-object v5, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    goto :goto_0

    .line 209
    :catchall_0
    move-exception v3

    if-eqz v2, :cond_7

    .line 210
    :try_start_5
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 212
    :cond_7
    :goto_3
    iput-object v5, p0, Lcom/native/client/ActivityDiagnostics;->mPendingExport:Ljava/lang/String;

    .line 213
    throw v3

    .line 210
    :catch_1
    move-exception v3

    goto :goto_2

    .restart local v1    # "error":Ljava/lang/Exception;
    :catch_2
    move-exception v3

    goto :goto_1

    .end local v1    # "error":Ljava/lang/Exception;
    :catch_3
    move-exception v4

    goto :goto_3
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 19
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 54
    invoke-super/range {p0 .. p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 55
    const/4 v14, 0x0

    move-object/from16 v0, p0

    invoke-static {v0, v14}, Lcom/native/client/StartupDiagnostics;->attach(Landroid/content/Context;Z)V

    .line 57
    new-instance v8, Landroid/widget/LinearLayout;

    move-object/from16 v0, p0

    invoke-direct {v8, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 58
    .local v8, "root":Landroid/widget/LinearLayout;
    const/4 v14, 0x1

    invoke-virtual {v8, v14}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 59
    const/16 v14, 0xf5

    const/16 v15, 0xf7

    const/16 v16, 0xf9

    invoke-static/range {v14 .. v16}, Landroid/graphics/Color;->rgb(III)I

    move-result v14

    invoke-virtual {v8, v14}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 60
    const/16 v14, 0xc

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v14

    const/16 v15, 0x8

    move-object/from16 v0, p0

    invoke-direct {v0, v15}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v15

    const/16 v16, 0xc

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/16 v17, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v17

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v17

    move/from16 v0, v16

    move/from16 v1, v17

    invoke-virtual {v8, v14, v15, v0, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 62
    new-instance v13, Landroid/widget/TextView;

    move-object/from16 v0, p0

    invoke-direct {v13, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 63
    .local v13, "title":Landroid/widget/TextView;
    const-string v14, "\u062a\u0634\u062e\u064a\u0635 \u0627\u0644\u062d\u0631\u0643\u0629 \u0648\u0627\u0644\u0644\u0645\u0633"

    invoke-virtual {v13, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    const/16 v14, 0x1e

    const/16 v15, 0x28

    const/16 v16, 0x32

    invoke-static/range {v14 .. v16}, Landroid/graphics/Color;->rgb(III)I

    move-result v14

    invoke-virtual {v13, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 65
    const/high16 v14, 0x41a80000    # 21.0f

    invoke-virtual {v13, v14}, Landroid/widget/TextView;->setTextSize(F)V

    .line 66
    sget-object v14, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    const/4 v15, 0x1

    invoke-virtual {v13, v14, v15}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 67
    const/4 v14, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v14

    const/4 v15, 0x6

    move-object/from16 v0, p0

    invoke-direct {v0, v15}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v15

    const/16 v16, 0x4

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/16 v17, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v17

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v17

    invoke-virtual/range {v13 .. v17}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 68
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    const/16 v16, -0x2

    invoke-direct/range {v14 .. v16}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v13, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    new-instance v3, Landroid/widget/TextView;

    move-object/from16 v0, p0

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 72
    .local v3, "explanation":Landroid/widget/TextView;
    const-string v14, "\u064a\u0639\u0631\u0636 \u0623\u062e\u0637\u0627\u0621 \u0627\u0644\u0633\u0643\u0631\u0628\u062a \u0648\u0627\u0644\u0645\u062d\u0631\u0643\u060c \u0627\u0644\u0625\u0637\u0627\u0631\u0627\u062a\u060c \u0623\u062d\u062f\u0627\u062b \u0623\u0632\u0631\u0627\u0631 \u0627\u0644\u0644\u0645\u0633\u060c \u0648\u062d\u0627\u0644\u0629 \u0634\u062e\u0635\u064a\u0629 R6. \u0627\u0644\u0633\u062c\u0644 \u0645\u062d\u0644\u064a\u061b \u0644\u0627 \u064a\u062c\u0645\u0639 \u0646\u0635\u0648\u0635 \u0627\u0644\u0643\u062a\u0627\u0628\u0629 \u0623\u0648 \u0628\u064a\u0627\u0646\u0627\u062a \u0627\u0644\u062d\u0633\u0627\u0628."

    invoke-virtual {v3, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    const/16 v14, 0x41

    const/16 v15, 0x4b

    const/16 v16, 0x55

    invoke-static/range {v14 .. v16}, Landroid/graphics/Color;->rgb(III)I

    move-result v14

    invoke-virtual {v3, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 74
    const/high16 v14, 0x41600000    # 14.0f

    invoke-virtual {v3, v14}, Landroid/widget/TextView;->setTextSize(F)V

    .line 75
    const/4 v14, 0x4

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v14

    const/4 v15, 0x0

    const/16 v16, 0x4

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/16 v17, 0x6

    move-object/from16 v0, p0

    move/from16 v1, v17

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v17

    move/from16 v0, v16

    move/from16 v1, v17

    invoke-virtual {v3, v14, v15, v0, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 76
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    const/16 v16, -0x2

    invoke-direct/range {v14 .. v16}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v3, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    new-instance v14, Landroid/widget/TextView;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    move-object/from16 v0, p0

    iput-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    .line 80
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    const/16 v15, 0x14

    const/16 v16, 0x2a

    const/16 v17, 0x3a

    invoke-static/range {v15 .. v17}, Landroid/graphics/Color;->rgb(III)I

    move-result v15

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTextColor(I)V

    .line 81
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    const/high16 v15, 0x41400000    # 12.0f

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTextSize(F)V

    .line 82
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    sget-object v15, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 83
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    const/16 v15, 0x9

    move-object/from16 v0, p0

    invoke-direct {v0, v15}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v15

    const/16 v16, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/16 v17, 0x9

    move-object/from16 v0, p0

    move/from16 v1, v17

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v17

    const/16 v18, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v18

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v18

    invoke-virtual/range {v14 .. v18}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 84
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    const/4 v15, -0x1

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setBackgroundColor(I)V

    .line 85
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    const-string v15, "\u0627\u0644\u0625\u0637\u0627\u0631\u0627\u062a: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0645\u062d\u0631\u0643\n\u0627\u0644\u0644\u0645\u0633: \u2014  | \u0627\u0644\u0634\u062e\u0635\u064a\u0629: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0638\u0647\u0648\u0631"

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mLiveStatus:Landroid/widget/TextView;

    new-instance v15, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v16, -0x1

    const/16 v17, -0x2

    invoke-direct/range {v15 .. v17}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v14, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    const-string v14, "\u0627\u0628\u062f\u0623 \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0627\u0644\u0645\u062d\u0644\u064a \u0645\u0639 \u0627\u0644\u062a\u0633\u062c\u064a\u0644"

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->makeButton(Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v9

    .line 90
    .local v9, "runButton":Landroid/widget/Button;
    new-instance v14, Lcom/native/client/ActivityDiagnostics$2;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/ActivityDiagnostics$2;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    invoke-virtual {v9, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    const/16 v16, 0x30

    .line 97
    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    invoke-direct/range {v14 .. v16}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 96
    invoke-virtual {v8, v9, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 99
    new-instance v5, Landroid/widget/LinearLayout;

    move-object/from16 v0, p0

    invoke-direct {v5, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 100
    .local v5, "firstActions":Landroid/widget/LinearLayout;
    const/4 v14, 0x0

    invoke-virtual {v5, v14}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 101
    const-string v14, "\u062a\u062d\u062f\u064a\u062b \u0627\u0644\u0633\u062c\u0644"

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->makeButton(Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v6

    .line 102
    .local v6, "refreshButton":Landroid/widget/Button;
    new-instance v14, Lcom/native/client/ActivityDiagnostics$3;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/ActivityDiagnostics$3;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    invoke-virtual {v6, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, 0x0

    const/16 v16, 0x2c

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/high16 v17, 0x3f800000    # 1.0f

    invoke-direct/range {v14 .. v17}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v6, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 110
    const-string v14, "\u0646\u0633\u062e \u0627\u0644\u062a\u0642\u0631\u064a\u0631"

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->makeButton(Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 111
    .local v2, "copyButton":Landroid/widget/Button;
    new-instance v14, Lcom/native/client/ActivityDiagnostics$4;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/ActivityDiagnostics$4;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    invoke-virtual {v2, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, 0x0

    const/16 v16, 0x2c

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/high16 v17, 0x3f800000    # 1.0f

    invoke-direct/range {v14 .. v17}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v2, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 123
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    const/16 v16, -0x2

    invoke-direct/range {v14 .. v16}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v5, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    new-instance v11, Landroid/widget/LinearLayout;

    move-object/from16 v0, p0

    invoke-direct {v11, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 127
    .local v11, "secondActions":Landroid/widget/LinearLayout;
    const/4 v14, 0x0

    invoke-virtual {v11, v14}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 128
    const-string v14, "\u062d\u0641\u0638 / \u062a\u0635\u062f\u064a\u0631 \u0645\u0644\u0641"

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->makeButton(Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v4

    .line 129
    .local v4, "exportButton":Landroid/widget/Button;
    new-instance v14, Lcom/native/client/ActivityDiagnostics$5;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/ActivityDiagnostics$5;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    invoke-virtual {v4, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 135
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, 0x0

    const/16 v16, 0x2c

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/high16 v17, 0x3f800000    # 1.0f

    invoke-direct/range {v14 .. v17}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v11, v4, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    const-string v14, "\u0645\u0634\u0627\u0631\u0643\u0629"

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->makeButton(Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v12

    .line 138
    .local v12, "shareButton":Landroid/widget/Button;
    new-instance v14, Lcom/native/client/ActivityDiagnostics$6;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/ActivityDiagnostics$6;-><init>(Lcom/native/client/ActivityDiagnostics;)V

    invoke-virtual {v12, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 149
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, 0x0

    const/16 v16, 0x2c

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/high16 v17, 0x3f800000    # 1.0f

    invoke-direct/range {v14 .. v17}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v11, v12, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    const/16 v16, -0x2

    invoke-direct/range {v14 .. v16}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v11, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 153
    new-instance v10, Landroid/widget/ScrollView;

    move-object/from16 v0, p0

    invoke-direct {v10, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 154
    .local v10, "scrollView":Landroid/widget/ScrollView;
    const/4 v14, 0x1

    invoke-virtual {v10, v14}, Landroid/widget/ScrollView;->setFillViewport(Z)V

    .line 155
    new-instance v14, Landroid/widget/TextView;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    move-object/from16 v0, p0

    iput-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    .line 156
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    const/16 v15, 0x19

    const/16 v16, 0x23

    const/16 v17, 0x2d

    invoke-static/range {v15 .. v17}, Landroid/graphics/Color;->rgb(III)I

    move-result v15

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTextColor(I)V

    .line 157
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    const/high16 v15, 0x41400000    # 12.0f

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTextSize(F)V

    .line 158
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    sget-object v15, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 159
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    const/4 v15, 0x1

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 160
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    const/16 v15, 0x8

    move-object/from16 v0, p0

    invoke-direct {v0, v15}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v15

    const/16 v16, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v16

    const/16 v17, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v17

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v17

    const/16 v18, 0x8

    move-object/from16 v0, p0

    move/from16 v1, v18

    invoke-direct {v0, v1}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v18

    invoke-virtual/range {v14 .. v18}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 161
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    const/4 v15, -0x1

    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setBackgroundColor(I)V

    .line 162
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/ActivityDiagnostics;->mReport:Landroid/widget/TextView;

    new-instance v15, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v16, -0x1

    const/16 v17, -0x2

    invoke-direct/range {v15 .. v17}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v14, v15}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v14, -0x1

    const/4 v15, 0x0

    const/high16 v16, 0x3f800000    # 1.0f

    move/from16 v0, v16

    invoke-direct {v7, v14, v15, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 166
    .local v7, "reportParams":Landroid/widget/LinearLayout$LayoutParams;
    const/16 v14, 0x8

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityDiagnostics;->dp(I)I

    move-result v14

    iput v14, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 167
    invoke-virtual {v8, v10, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    move-object/from16 v0, p0

    invoke-virtual {v0, v8}, Lcom/native/client/ActivityDiagnostics;->setContentView(Landroid/view/View;)V

    .line 170
    invoke-direct/range {p0 .. p0}, Lcom/native/client/ActivityDiagnostics;->refreshReport()V

    .line 171
    return-void
.end method

.method protected onPause()V
    .locals 2

    .prologue
    .line 184
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics;->mLiveRefresh:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 185
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 186
    return-void
.end method

.method protected onResume()V
    .locals 2

    .prologue
    .line 175
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 176
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/native/client/StartupDiagnostics;->attach(Landroid/content/Context;Z)V

    .line 177
    invoke-direct {p0}, Lcom/native/client/ActivityDiagnostics;->refreshReport()V

    .line 178
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics;->mLiveRefresh:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 179
    iget-object v0, p0, Lcom/native/client/ActivityDiagnostics;->mHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/native/client/ActivityDiagnostics;->mLiveRefresh:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 180
    return-void
.end method
