.class final Lcom/native/client/OfflineOpenSLAudio;
.super Ljava/lang/Object;
.source "OfflineOpenSLAudio.java"


# static fields
.field private static final AVAILABLE:Z

.field private static final TAG:Ljava/lang/String; = "OfflineOpenSLAudio"


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 12
    :try_start_0
    const-string v2, "offlineaudio"

    invoke-static {v2}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    const/4 v1, 0x1

    .line 18
    .local v1, "loaded":Z
    :goto_0
    sput-boolean v1, Lcom/native/client/OfflineOpenSLAudio;->AVAILABLE:Z

    .line 19
    return-void

    .line 14
    .end local v1    # "loaded":Z
    :catch_0
    move-exception v0

    .line 15
    .local v0, "error":Ljava/lang/UnsatisfiedLinkError;
    const-string v2, "OfflineOpenSLAudio"

    const-string v3, "OpenSL ES test library is not packaged"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    const/4 v1, 0x0

    .restart local v1    # "loaded":Z
    goto :goto_0
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    return-void
.end method

.method static isAvailable()Z
    .locals 1

    .prologue
    .line 25
    sget-boolean v0, Lcom/native/client/OfflineOpenSLAudio;->AVAILABLE:Z

    return v0
.end method

.method private static native nativePlayTestTone(II)I
.end method

.method private static native nativeStop()V
.end method

.method static playTestTone()I
    .locals 2

    .prologue
    .line 29
    sget-boolean v0, Lcom/native/client/OfflineOpenSLAudio;->AVAILABLE:Z

    if-eqz v0, :cond_0

    const/16 v0, 0x1b8

    const/16 v1, 0x1f4

    invoke-static {v0, v1}, Lcom/native/client/OfflineOpenSLAudio;->nativePlayTestTone(II)I

    move-result v0

    :goto_0
    return v0

    :cond_0
    const/4 v0, -0x1

    goto :goto_0
.end method

.method static stop()V
    .locals 1

    .prologue
    .line 33
    sget-boolean v0, Lcom/native/client/OfflineOpenSLAudio;->AVAILABLE:Z

    if-eqz v0, :cond_0

    .line 34
    invoke-static {}, Lcom/native/client/OfflineOpenSLAudio;->nativeStop()V

    .line 36
    :cond_0
    return-void
.end method
