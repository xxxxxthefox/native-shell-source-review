.class public final Lcom/native/client/StartupDiagnostics;
.super Ljava/lang/Object;
.source "StartupDiagnostics.java"


# static fields
.field private static final ENGINE_LOG_FILENAME:Ljava/lang/String; = "diagnostics_engine.txt"

.field private static final LIVE_TAIL_BYTES:I = 0x10000

.field private static final LOCK:Ljava/lang/Object;

.field private static final LOG_FILENAME:Ljava/lang/String; = "startup-diagnostics.txt"

.field private static final MAX_REPORT_CHARS:I = 0x64000

.field private static final SESSION_MARKER_FILENAME:Ljava/lang/String; = "startup-diagnostics-start.txt"

.field private static final TAG:Ljava/lang/String; = "NativeDiagnostics"

.field private static appContext:Landroid/content/Context;

.field private static crashHandlerInstalled:Z

.field private static volatile enabled:Z

.field private static volatile sessionStartedAt:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 28
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/native/client/StartupDiagnostics;->LOCK:Ljava/lang/Object;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Z
    .locals 1

    .prologue
    .line 21
    sget-boolean v0, Lcom/native/client/StartupDiagnostics;->enabled:Z

    return v0
.end method

.method private static appendFile(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/io/File;I)V
    .locals 10
    .param p0, "report"    # Ljava/lang/StringBuilder;
    .param p1, "title"    # Ljava/lang/String;
    .param p2, "file"    # Ljava/io/File;
    .param p3, "remainingChars"    # I

    .prologue
    const/4 v9, -0x1

    .line 194
    const-string v6, "\n========== "

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, " ==========\n"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    invoke-virtual {p2}, Ljava/io/File;->isFile()Z

    move-result v6

    if-nez v6, :cond_1

    .line 196
    const-string v6, "[\u0644\u0645 \u064a\u064f\u0646\u0634\u0623 \u0627\u0644\u0645\u0644\u0641 \u0628\u0639\u062f.]\n"

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    :cond_0
    :goto_0
    return-void

    .line 199
    :cond_1
    const/4 v3, 0x0

    .line 201
    .local v3, "reader":Ljava/io/BufferedReader;
    :try_start_0
    new-instance v4, Ljava/io/BufferedReader;

    new-instance v6, Ljava/io/InputStreamReader;

    new-instance v7, Ljava/io/FileInputStream;

    invoke-direct {v7, p2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    const-string v8, "UTF-8"

    invoke-direct {v6, v7, v8}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v4, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 202
    .end local v3    # "reader":Ljava/io/BufferedReader;
    .local v4, "reader":Ljava/io/BufferedReader;
    const/16 v6, 0x1000

    :try_start_1
    new-array v0, v6, [C

    .line 204
    .local v0, "buffer":[C
    const/4 v6, 0x0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v7

    sub-int v7, p3, v7

    add-int/lit8 v7, v7, -0x28

    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 205
    .local v5, "remaining":I
    :goto_1
    if-lez v5, :cond_2

    const/4 v6, 0x0

    array-length v7, v0

    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-virtual {v4, v0, v6, v7}, Ljava/io/BufferedReader;->read([CII)I

    move-result v1

    .local v1, "count":I
    if-eq v1, v9, :cond_2

    .line 206
    const/4 v6, 0x0

    invoke-virtual {p0, v0, v6, v1}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 207
    sub-int/2addr v5, v1

    goto :goto_1

    .line 209
    .end local v1    # "count":I
    :cond_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->read()I

    move-result v6

    if-eq v6, v9, :cond_3

    .line 210
    const-string v6, "\n[\u0627\u0642\u062a\u064f\u0637\u0639 \u0647\u0630\u0627 \u0627\u0644\u0645\u0644\u0641 \u0639\u0646\u062f \u062d\u062f \u062d\u062c\u0645 \u0627\u0644\u062a\u0642\u0631\u064a\u0631.]\n"

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 215
    :cond_3
    if-eqz v4, :cond_5

    .line 216
    :try_start_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v3, v4

    .end local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    goto :goto_0

    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v4    # "reader":Ljava/io/BufferedReader;
    :catch_0
    move-exception v6

    move-object v3, v4

    .end local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    goto :goto_0

    .line 212
    .end local v0    # "buffer":[C
    .end local v5    # "remaining":I
    :catch_1
    move-exception v2

    .line 213
    .local v2, "error":Ljava/io/IOException;
    :goto_2
    :try_start_3
    const-string v6, "[\u062a\u0639\u0630\u0651\u0631\u062a \u0642\u0631\u0627\u0621\u0629 \u0627\u0644\u0645\u0644\u0641: "

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v2}, Ljava/io/IOException;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "]\n"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 215
    if-eqz v3, :cond_0

    .line 216
    :try_start_4
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_0

    :catch_2
    move-exception v6

    goto :goto_0

    .line 215
    .end local v2    # "error":Ljava/io/IOException;
    :catchall_0
    move-exception v6

    :goto_3
    if-eqz v3, :cond_4

    .line 216
    :try_start_5
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 218
    :cond_4
    :goto_4
    throw v6

    .line 216
    :catch_3
    move-exception v7

    goto :goto_4

    .line 215
    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v4    # "reader":Ljava/io/BufferedReader;
    :catchall_1
    move-exception v6

    move-object v3, v4

    .end local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    goto :goto_3

    .line 212
    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v4    # "reader":Ljava/io/BufferedReader;
    :catch_4
    move-exception v2

    move-object v3, v4

    .end local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    goto :goto_2

    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v0    # "buffer":[C
    .restart local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v5    # "remaining":I
    :cond_5
    move-object v3, v4

    .end local v4    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    goto :goto_0
.end method

.method public static attach(Landroid/content/Context;Z)V
    .locals 2
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "captureEnabled"    # Z

    .prologue
    .line 70
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    .line 71
    sput-boolean p1, Lcom/native/client/StartupDiagnostics;->enabled:Z

    .line 72
    if-eqz p1, :cond_0

    .line 73
    invoke-static {}, Lcom/native/client/StartupDiagnostics;->installCrashHandler()V

    .line 74
    const-string v0, "PROCESS"

    const-string v1, "\u062a\u0645 \u062a\u0641\u0639\u064a\u0644 \u0627\u0644\u062a\u0633\u062c\u064a\u0644 \u062f\u0627\u062e\u0644 \u0639\u0645\u0644\u064a\u0629 \u0627\u0644\u0644\u0639\u0628\u0629."

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    :cond_0
    return-void
.end method

.method public static beginSession(Landroid/content/Context;Ljava/lang/String;)V
    .locals 8
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "reason"    # Ljava/lang/String;

    .prologue
    .line 38
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    sput-object v4, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sput-wide v4, Lcom/native/client/StartupDiagnostics;->sessionStartedAt:J

    .line 40
    const/4 v4, 0x1

    sput-boolean v4, Lcom/native/client/StartupDiagnostics;->enabled:Z

    .line 41
    invoke-static {}, Lcom/native/client/StartupDiagnostics;->installCrashHandler()V

    .line 42
    invoke-static {}, Lcom/native/client/StartupDiagnostics;->writeSessionMarker()V

    .line 43
    sget-object v5, Lcom/native/client/StartupDiagnostics;->LOCK:Ljava/lang/Object;

    monitor-enter v5

    .line 44
    const/4 v2, 0x0

    .line 46
    .local v2, "output":Ljava/io/FileOutputStream;
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-static {}, Lcom/native/client/StartupDiagnostics;->getLogFile()Ljava/io/File;

    move-result-object v4

    const/4 v6, 0x0

    invoke-direct {v3, v4, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 47
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .local v3, "output":Ljava/io/FileOutputStream;
    :try_start_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "NATIVE OFFLINE GAMEPLAY DIAGNOSTICS\nStarted: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 48
    invoke-static {}, Lcom/native/client/StartupDiagnostics;->timestamp()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\nReason: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 49
    invoke-static {p1}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\nDevice: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v7, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, " "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    sget-object v7, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 50
    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\nAndroid: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-object v6, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, " (API "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, ")\nBuild: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v7, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "/"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    sget-object v7, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, " / "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    sget-object v7, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 52
    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\nABI: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-object v6, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 53
    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\nPackage: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 54
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, "\n\n"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 55
    .local v1, "header":Ljava/lang/String;
    const-string v4, "UTF-8"

    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/FileOutputStream;->write([B)V

    .line 56
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 60
    :try_start_2
    invoke-static {v3}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object v2, v3

    .line 62
    .end local v1    # "header":Ljava/lang/String;
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    :goto_0
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    const-string v4, "SESSION"

    const-string v5, "\u0628\u062f\u0623\u062a \u062c\u0644\u0633\u0629 \u062a\u0634\u062e\u064a\u0635 \u062c\u062f\u064a\u062f\u0629\u061b \u0633\u062c\u0644\u0627\u062a \u0627\u0644\u062c\u0644\u0633\u0629 \u0627\u0644\u0633\u0627\u0628\u0642\u0629 \u0627\u0633\u062a\u064f\u0628\u062f\u0644\u062a."

    invoke-static {v4, v5}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    const-string v4, "RUNTIME"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "SDK="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ", release="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    sget-object v6, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ", model="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    sget-object v6, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 65
    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ", manufacturer="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    sget-object v6, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ", ABI="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    sget-object v6, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 66
    invoke-static {v6}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 64
    invoke-static {v4, v5}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    return-void

    .line 57
    :catch_0
    move-exception v0

    .line 58
    .local v0, "error":Ljava/lang/Exception;
    :goto_1
    :try_start_4
    const-string v4, "NativeDiagnostics"

    const-string v6, "Could not start diagnostic log"

    invoke-static {v4, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 60
    :try_start_5
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    goto :goto_0

    .line 62
    .end local v0    # "error":Ljava/lang/Exception;
    :catchall_0
    move-exception v4

    :goto_2
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw v4

    .line 60
    :catchall_1
    move-exception v4

    :goto_3
    :try_start_6
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    .line 61
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 62
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v1    # "header":Ljava/lang/String;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catchall_2
    move-exception v4

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_2

    .line 60
    .end local v1    # "header":Ljava/lang/String;
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catchall_3
    move-exception v4

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_3

    .line 57
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catch_1
    move-exception v0

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_1
.end method

.method public static buildReport(Landroid/content/Context;)Ljava/lang/String;
    .locals 7
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    const v6, 0x64000

    .line 117
    if-nez p0, :cond_0

    sget-object v2, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    .line 118
    .local v2, "source":Landroid/content/Context;
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .local v1, "report":Ljava/lang/StringBuilder;
    const-string v3, "\u062a\u0634\u062e\u064a\u0635 \u0645\u062d\u0644\u064a \u0627\u062e\u062a\u064a\u0627\u0631\u064a: \u064a\u0633\u062c\u0644 \u0623\u062d\u062f\u0627\u062b \u0627\u0644\u062a\u0637\u0628\u064a\u0642\u060c \u0623\u062e\u0637\u0627\u0621 Java/Lua\u060c \u0631\u0633\u0627\u0626\u0644 \u0627\u0644\u0645\u062d\u0631\u0643\u060c"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " \u0648\u0644\u0645\u0633\u0627\u062a \u0623\u0632\u0631\u0627\u0631 \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0648\u062d\u0627\u0644\u0629 \u0627\u0644\u062d\u0631\u0643\u0629. \u0644\u0627 \u064a\u0633\u062c\u0644 \u0646\u0635\u0648\u0635 \u0627\u0644\u0643\u062a\u0627\u0628\u0629 \u0623\u0648 \u0628\u064a\u0627\u0646\u0627\u062a \u0627\u0644\u062d\u0633\u0627\u0628."

    .line 120
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " \u0627\u0644\u0631\u0633\u0627\u0626\u0644 \u0627\u0644\u062a\u064a \u064a\u0635\u0646\u0641\u0647\u0627 \u0627\u0644\u0645\u062d\u0631\u0643 \u062d\u0633\u0627\u0633\u0629 \u062a\u064f\u062d\u062c\u0628 \u0642\u0628\u0644 \u062d\u0641\u0638\u0647\u0627.\n\n"

    .line 121
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    if-nez v2, :cond_1

    .line 124
    const-string v3, "\u0644\u0627 \u064a\u0648\u062c\u062f \u0633\u064a\u0627\u0642 \u062a\u0637\u0628\u064a\u0642 \u0644\u0642\u0631\u0627\u0621\u0629 \u0627\u0644\u062a\u0642\u0631\u064a\u0631.\n"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 135
    :goto_1
    return-object v3

    .line 117
    .end local v1    # "report":Ljava/lang/StringBuilder;
    .end local v2    # "source":Landroid/content/Context;
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    goto :goto_0

    .line 128
    .restart local v1    # "report":Ljava/lang/StringBuilder;
    .restart local v2    # "source":Landroid/content/Context;
    :cond_1
    const-string v3, "\u0623\u062d\u062f\u0627\u062b \u0627\u0644\u062a\u0637\u0628\u064a\u0642 \u0648\u0627\u0644\u0623\u062e\u0637\u0627\u0621"

    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->getLogFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object v4

    invoke-static {v1, v3, v4, v6}, Lcom/native/client/StartupDiagnostics;->appendFile(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/io/File;I)V

    .line 129
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->getEngineLogFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object v0

    .line 130
    .local v0, "engineLog":Ljava/io/File;
    const-string v3, "\u0631\u0633\u0627\u0626\u0644 \u0627\u0644\u0645\u062d\u0631\u0643 \u0648\u0623\u062e\u0637\u0627\u0621 \u0627\u0644\u0633\u0643\u0631\u0628\u062a"

    const/4 v4, 0x0

    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    sub-int v5, v6, v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    .line 130
    invoke-static {v1, v3, v0, v4}, Lcom/native/client/StartupDiagnostics;->appendFile(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/io/File;I)V

    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-nez v3, :cond_2

    .line 133
    const-string v3, "\u0644\u0645 \u064a\u064f\u0633\u062c\u0651\u0644 \u0627\u062e\u062a\u0628\u0627\u0631 \u062a\u0634\u062e\u064a\u0635 \u0628\u0639\u062f. \u0627\u0636\u063a\u0637 \u0632\u0631 \u0628\u062f\u0621 \u0627\u0644\u0627\u062e\u062a\u0628\u0627\u0631 \u0623\u0648\u0644\u064b\u0627."

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    :cond_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_1
.end method

.method private static callerPath()Ljava/lang/String;
    .locals 8

    .prologue
    .line 251
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v4

    .line 252
    .local v4, "frames":[Ljava/lang/StackTraceElement;
    const-class v5, Lcom/native/client/StartupDiagnostics;

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    .line 253
    .local v1, "diagnosticsClass":Ljava/lang/String;
    array-length v6, v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v6, :cond_3

    aget-object v3, v4, v5

    .line 254
    .local v3, "frame":Ljava/lang/StackTraceElement;
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v0

    .line 255
    .local v0, "className":Ljava/lang/String;
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_0

    const-class v7, Ljava/lang/Thread;

    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 253
    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 258
    :cond_1
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    move-result-object v2

    .line 259
    .local v2, "fileName":Ljava/lang/String;
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    if-nez v2, :cond_2

    const/16 v6, 0x2e

    const/16 v7, 0x2f

    invoke-virtual {v0, v6, v7}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v2

    .end local v2    # "fileName":Ljava/lang/String;
    :cond_2
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    .line 260
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getLineNumber()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 262
    .end local v0    # "className":Ljava/lang/String;
    .end local v3    # "frame":Ljava/lang/StackTraceElement;
    :goto_1
    return-object v5

    :cond_3
    const-string v5, "Android/unknown"

    goto :goto_1
.end method

.method private static close(Ljava/io/FileOutputStream;)V
    .locals 1
    .param p0, "output"    # Ljava/io/FileOutputStream;

    .prologue
    .line 271
    if-eqz p0, :cond_0

    .line 272
    :try_start_0
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 274
    :cond_0
    :goto_0
    return-void

    .line 272
    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method private static getEngineLogFile(Landroid/content/Context;)Ljava/io/File;
    .locals 4
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 230
    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "Log"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-string v2, "diagnostics_engine.txt"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object v0
.end method

.method public static getLatestLiveStatus(Landroid/content/Context;)Ljava/lang/String;
    .locals 20
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 140
    if-nez p0, :cond_1

    sget-object v10, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    .line 141
    .local v10, "source":Landroid/content/Context;
    :goto_0
    if-nez v10, :cond_2

    .line 142
    const-string v15, "\u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0645\u0639\u0644\u0648\u0645\u0627\u062a \u0627\u0644\u0644\u0639\u0628\u0629\u2026"

    .line 190
    :cond_0
    :goto_1
    return-object v15

    .line 140
    .end local v10    # "source":Landroid/content/Context;
    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v10

    goto :goto_0

    .line 144
    .restart local v10    # "source":Landroid/content/Context;
    :cond_2
    invoke-static {v10}, Lcom/native/client/StartupDiagnostics;->getEngineLogFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object v9

    .line 145
    .local v9, "log":Ljava/io/File;
    invoke-virtual {v9}, Ljava/io/File;->isFile()Z

    move-result v15

    if-nez v15, :cond_3

    .line 146
    const-string v15, "\u0627\u0644\u0625\u0637\u0627\u0631\u0627\u062a: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0645\u062d\u0631\u0643\n\u0627\u0644\u0644\u0645\u0633: \u2014  | \u0627\u0644\u0634\u062e\u0635\u064a\u0629: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0638\u0647\u0648\u0631"

    goto :goto_1

    .line 149
    :cond_3
    const/4 v2, 0x0

    .line 150
    .local v2, "input":Ljava/io/RandomAccessFile;
    const/4 v5, 0x0

    .line 151
    .local v5, "latestScriptStatus":Ljava/lang/String;
    const/4 v4, 0x0

    .line 153
    .local v4, "latestNativeFrames":Ljava/lang/String;
    :try_start_0
    new-instance v3, Ljava/io/RandomAccessFile;

    const-string v15, "r"

    invoke-direct {v3, v9, v15}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    .end local v2    # "input":Ljava/io/RandomAccessFile;
    .local v3, "input":Ljava/io/RandomAccessFile;
    :try_start_1
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->length()J

    move-result-wide v6

    .line 155
    .local v6, "length":J
    const-wide/16 v16, 0x0

    const-wide/32 v18, 0x10000

    sub-long v18, v6, v18

    invoke-static/range {v16 .. v19}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    .line 156
    .local v12, "start":J
    invoke-virtual {v3, v12, v13}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 157
    const-wide/16 v16, 0x0

    cmp-long v15, v12, v16

    if-lez v15, :cond_4

    .line 158
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->readLine()Ljava/lang/String;

    .line 161
    :cond_4
    :goto_2
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->readLine()Ljava/lang/String;

    move-result-object v8

    .local v8, "line":Ljava/lang/String;
    if-eqz v8, :cond_6

    .line 162
    const-string v15, "[OFFLINE_DIAG_STATUS]"

    invoke-virtual {v8, v15}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v14

    .line 163
    .local v14, "statusAt":I
    if-ltz v14, :cond_5

    .line 164
    const-string v15, "[OFFLINE_DIAG_STATUS]"

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v15

    add-int/2addr v15, v14

    invoke-virtual {v8, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    .line 166
    :cond_5
    const-string v15, "Offline render loop:"

    invoke-virtual {v8, v15}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    .line 167
    .local v1, "framesAt":I
    if-ltz v1, :cond_4

    .line 168
    const-string v15, "Offline render loop:"

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v15

    add-int/2addr v15, v1

    invoke-virtual {v8, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-result-object v4

    goto :goto_2

    .line 174
    .end local v1    # "framesAt":I
    .end local v14    # "statusAt":I
    :cond_6
    if-eqz v3, :cond_7

    .line 175
    :try_start_2
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 179
    :cond_7
    :goto_3
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .local v11, "status":Ljava/lang/StringBuilder;
    if-eqz v4, :cond_8

    .line 181
    const-string v15, "\u0627\u0644\u0645\u062d\u0631\u0643: "

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    :cond_8
    if-eqz v5, :cond_a

    .line 184
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->length()I

    move-result v15

    if-lez v15, :cond_9

    const/16 v15, 0xa

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 185
    :cond_9
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    :cond_a
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->length()I

    move-result v15

    if-nez v15, :cond_c

    .line 188
    const-string v15, "\u0627\u0644\u0625\u0637\u0627\u0631\u0627\u062a: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0623\u0648\u0644 \u062a\u062d\u062f\u064a\u062b\n\u0627\u0644\u0644\u0645\u0633: \u2014  | \u0627\u0644\u0634\u062e\u0635\u064a\u0629: \u0628\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0638\u0647\u0648\u0631"

    goto/16 :goto_1

    .line 171
    .end local v3    # "input":Ljava/io/RandomAccessFile;
    .end local v6    # "length":J
    .end local v8    # "line":Ljava/lang/String;
    .end local v11    # "status":Ljava/lang/StringBuilder;
    .end local v12    # "start":J
    .restart local v2    # "input":Ljava/io/RandomAccessFile;
    :catch_0
    move-exception v0

    .line 172
    .local v0, "error":Ljava/lang/Exception;
    :goto_4
    :try_start_3
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v16, "\u062a\u0639\u0630\u0631\u062a \u0642\u0631\u0627\u0621\u0629 \u0627\u0644\u062d\u0627\u0644\u0629 \u0627\u0644\u062d\u064a\u0629: "

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v16

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-result-object v15

    .line 174
    if-eqz v2, :cond_0

    .line 175
    :try_start_4
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    goto/16 :goto_1

    :catch_1
    move-exception v16

    goto/16 :goto_1

    .line 174
    .end local v0    # "error":Ljava/lang/Exception;
    :catchall_0
    move-exception v15

    :goto_5
    if-eqz v2, :cond_b

    .line 175
    :try_start_5
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 177
    :cond_b
    :goto_6
    throw v15

    .line 190
    .end local v2    # "input":Ljava/io/RandomAccessFile;
    .restart local v3    # "input":Ljava/io/RandomAccessFile;
    .restart local v6    # "length":J
    .restart local v8    # "line":Ljava/lang/String;
    .restart local v11    # "status":Ljava/lang/StringBuilder;
    .restart local v12    # "start":J
    :cond_c
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    goto/16 :goto_1

    .line 175
    .end local v11    # "status":Ljava/lang/StringBuilder;
    :catch_2
    move-exception v15

    goto :goto_3

    .end local v3    # "input":Ljava/io/RandomAccessFile;
    .end local v6    # "length":J
    .end local v8    # "line":Ljava/lang/String;
    .end local v12    # "start":J
    .restart local v2    # "input":Ljava/io/RandomAccessFile;
    :catch_3
    move-exception v16

    goto :goto_6

    .line 174
    .end local v2    # "input":Ljava/io/RandomAccessFile;
    .restart local v3    # "input":Ljava/io/RandomAccessFile;
    :catchall_1
    move-exception v15

    move-object v2, v3

    .end local v3    # "input":Ljava/io/RandomAccessFile;
    .restart local v2    # "input":Ljava/io/RandomAccessFile;
    goto :goto_5

    .line 171
    .end local v2    # "input":Ljava/io/RandomAccessFile;
    .restart local v3    # "input":Ljava/io/RandomAccessFile;
    :catch_4
    move-exception v0

    move-object v2, v3

    .end local v3    # "input":Ljava/io/RandomAccessFile;
    .restart local v2    # "input":Ljava/io/RandomAccessFile;
    goto :goto_4
.end method

.method private static getLogFile()Ljava/io/File;
    .locals 1

    .prologue
    .line 222
    sget-object v0, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    invoke-static {v0}, Lcom/native/client/StartupDiagnostics;->getLogFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object v0

    return-object v0
.end method

.method private static getLogFile(Landroid/content/Context;)Ljava/io/File;
    .locals 3
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 226
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "startup-diagnostics.txt"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object v0
.end method

.method private static declared-synchronized installCrashHandler()V
    .locals 3

    .prologue
    .line 277
    const-class v2, Lcom/native/client/StartupDiagnostics;

    monitor-enter v2

    :try_start_0
    sget-boolean v1, Lcom/native/client/StartupDiagnostics;->crashHandlerInstalled:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    .line 296
    .local v0, "previous":Ljava/lang/Thread$UncaughtExceptionHandler;
    :goto_0
    monitor-exit v2

    return-void

    .line 280
    .end local v0    # "previous":Ljava/lang/Thread$UncaughtExceptionHandler;
    :cond_0
    :try_start_1
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    .line 281
    .restart local v0    # "previous":Ljava/lang/Thread$UncaughtExceptionHandler;
    new-instance v1, Lcom/native/client/StartupDiagnostics$1;

    invoke-direct {v1, v0}, Lcom/native/client/StartupDiagnostics$1;-><init>(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-static {v1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 295
    const/4 v1, 0x1

    sput-boolean v1, Lcom/native/client/StartupDiagnostics;->crashHandlerInstalled:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    .line 277
    :catchall_0
    move-exception v1

    monitor-exit v2

    throw v1
.end method

.method public static isEnabled()Z
    .locals 1

    .prologue
    .line 79
    sget-boolean v0, Lcom/native/client/StartupDiagnostics;->enabled:Z

    return v0
.end method

.method public static record(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7
    .param p0, "step"    # Ljava/lang/String;
    .param p1, "detail"    # Ljava/lang/String;

    .prologue
    .line 83
    sget-boolean v4, Lcom/native/client/StartupDiagnostics;->enabled:Z

    if-eqz v4, :cond_0

    sget-object v4, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    if-nez v4, :cond_1

    .line 101
    :cond_0
    :goto_0
    return-void

    .line 86
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/native/client/StartupDiagnostics;->timestamp()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " [APP] path="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-static {}, Lcom/native/client/StartupDiagnostics;->callerPath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " event="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 87
    invoke-static {p0}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " detail="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-static {p1}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 88
    .local v1, "line":Ljava/lang/String;
    sget-object v5, Lcom/native/client/StartupDiagnostics;->LOCK:Ljava/lang/Object;

    monitor-enter v5

    .line 89
    const/4 v2, 0x0

    .line 91
    .local v2, "output":Ljava/io/FileOutputStream;
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-static {}, Lcom/native/client/StartupDiagnostics;->getLogFile()Ljava/io/File;

    move-result-object v4

    const/4 v6, 0x1

    invoke-direct {v3, v4, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 92
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .local v3, "output":Ljava/io/FileOutputStream;
    :try_start_1
    const-string v4, "UTF-8"

    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/FileOutputStream;->write([B)V

    .line 93
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 97
    :try_start_2
    invoke-static {v3}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object v2, v3

    .line 99
    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    :goto_1
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 100
    const-string v4, "NativeDiagnostics"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ": "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 94
    :catch_0
    move-exception v0

    .line 95
    .local v0, "error":Ljava/lang/Exception;
    :goto_2
    :try_start_4
    const-string v4, "NativeDiagnostics"

    const-string v6, "Could not append diagnostic log"

    invoke-static {v4, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 97
    :try_start_5
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    goto :goto_1

    .line 99
    .end local v0    # "error":Ljava/lang/Exception;
    :catchall_0
    move-exception v4

    :goto_3
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw v4

    .line 97
    :catchall_1
    move-exception v4

    :goto_4
    :try_start_6
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    .line 98
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 99
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catchall_2
    move-exception v4

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_3

    .line 97
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catchall_3
    move-exception v4

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_4

    .line 94
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v3    # "output":Ljava/io/FileOutputStream;
    :catch_1
    move-exception v0

    move-object v2, v3

    .end local v3    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    goto :goto_2
.end method

.method public static recordException(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4
    .param p0, "step"    # Ljava/lang/String;
    .param p1, "error"    # Ljava/lang/Throwable;

    .prologue
    .line 104
    if-nez p1, :cond_0

    .line 105
    const-string v2, "\u062d\u062f\u062b \u062e\u0637\u0623 \u063a\u064a\u0631 \u0645\u062d\u062f\u062f."

    invoke-static {p0, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    :goto_0
    return-void

    .line 108
    :cond_0
    new-instance v0, Ljava/io/StringWriter;

    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 109
    .local v0, "buffer":Ljava/io/StringWriter;
    new-instance v1, Ljava/io/PrintWriter;

    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 110
    .local v1, "writer":Ljava/io/PrintWriter;
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    .line 111
    invoke-virtual {v1}, Ljava/io/PrintWriter;->flush()V

    .line 112
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/native/client/StartupDiagnostics;->safeLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\n"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 113
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 112
    invoke-static {p0, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method private static safeLine(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .param p0, "value"    # Ljava/lang/String;

    .prologue
    const/16 v3, 0x20

    .line 266
    if-nez p0, :cond_0

    const-string v0, "(null)"

    .line 267
    :goto_0
    return-object v0

    :cond_0
    const/16 v0, 0xd

    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\n"

    const-string v2, "\\n"

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    goto :goto_0
.end method

.method private static timestamp()Ljava/lang/String;
    .locals 3

    .prologue
    .line 247
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "yyyy-MM-dd HH:mm:ss.SSS"

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static writeSessionMarker()V
    .locals 6

    .prologue
    .line 234
    const/4 v1, 0x0

    .line 236
    .local v1, "output":Ljava/io/FileOutputStream;
    :try_start_0
    new-instance v2, Ljava/io/FileOutputStream;

    new-instance v3, Ljava/io/File;

    sget-object v4, Lcom/native/client/StartupDiagnostics;->appContext:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v4

    const-string v5, "startup-diagnostics-start.txt"

    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 237
    .end local v1    # "output":Ljava/io/FileOutputStream;
    .local v2, "output":Ljava/io/FileOutputStream;
    :try_start_1
    sget-wide v4, Lcom/native/client/StartupDiagnostics;->sessionStartedAt:J

    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v3

    const-string v4, "UTF-8"

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/FileOutputStream;->write([B)V

    .line 238
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 242
    invoke-static {v2}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    move-object v1, v2

    .line 244
    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v1    # "output":Ljava/io/FileOutputStream;
    :goto_0
    return-void

    .line 239
    :catch_0
    move-exception v0

    .line 240
    .local v0, "error":Ljava/lang/Exception;
    :goto_1
    :try_start_2
    const-string v3, "NativeDiagnostics"

    const-string v4, "Could not write diagnostic session marker"

    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 242
    invoke-static {v1}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    goto :goto_0

    .end local v0    # "error":Ljava/lang/Exception;
    :catchall_0
    move-exception v3

    :goto_2
    invoke-static {v1}, Lcom/native/client/StartupDiagnostics;->close(Ljava/io/FileOutputStream;)V

    .line 243
    throw v3

    .line 242
    .end local v1    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    :catchall_1
    move-exception v3

    move-object v1, v2

    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v1    # "output":Ljava/io/FileOutputStream;
    goto :goto_2

    .line 239
    .end local v1    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "output":Ljava/io/FileOutputStream;
    :catch_1
    move-exception v0

    move-object v1, v2

    .end local v2    # "output":Ljava/io/FileOutputStream;
    .restart local v1    # "output":Ljava/io/FileOutputStream;
    goto :goto_1
.end method
