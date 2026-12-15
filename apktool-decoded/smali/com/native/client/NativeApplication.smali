.class public Lcom/native/client/NativeApplication;
.super Landroid/app/Application;
.source "NativeApplication.java"


# static fields
.field private static TAG:Ljava/lang/String;

.field static mCriticalError:Ljava/lang/String;

.field static mInstance:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference",
            "<",
            "Lcom/native/client/NativeApplication;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;

.field mCurrentActivity:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference",
            "<",
            "Lcom/native/client/NativeActivity;",
            ">;"
        }
    .end annotation
.end field

.field mGooglePlayServicesAvailable:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 18
    const-string v0, "native.app"

    sput-object v0, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    .line 20
    sput-object v1, Lcom/native/client/NativeApplication;->mInstance:Ljava/lang/ref/WeakReference;

    .line 47
    sput-object v1, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 25
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 21
    iput-object v1, p0, Lcom/native/client/NativeApplication;->mCurrentActivity:Ljava/lang/ref/WeakReference;

    .line 22
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/NativeApplication;->mGooglePlayServicesAvailable:Z

    .line 105
    iput-object v1, p0, Lcom/native/client/NativeApplication;->mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;

    .line 26
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/native/client/NativeApplication;->mInstance:Ljava/lang/ref/WeakReference;

    .line 27
    return-void
.end method

.method public static getInstance()Lcom/native/client/NativeApplication;
    .locals 1

    .prologue
    .line 30
    sget-object v0, Lcom/native/client/NativeApplication;->mInstance:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/native/client/NativeApplication;->mInstance:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/client/NativeApplication;

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method static logTrimMemory(Ljava/lang/String;I)V
    .locals 1
    .param p0, "TAG"    # Ljava/lang/String;
    .param p1, "level"    # I

    .prologue
    .line 122
    sparse-switch p1, :sswitch_data_0

    .line 134
    :goto_0
    return-void

    .line 124
    :sswitch_0
    const-string v0, "TRIM_MEMORY_COMPLETE"

    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 125
    :sswitch_1
    const-string v0, "TRIM_MEMORY_MODERATE"

    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 126
    :sswitch_2
    const-string v0, "TRIM_MEMORY_BACKGROUND"

    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 127
    :sswitch_3
    const-string v0, "TRIM_MEMORY_UI_HIDDEN"

    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 122
    :sswitch_data_0
    .sparse-switch
        0x14 -> :sswitch_3
        0x28 -> :sswitch_2
        0x3c -> :sswitch_1
        0x50 -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method protected attachBaseContext(Landroid/content/Context;)V
    .locals 0
    .param p1, "base"    # Landroid/content/Context;

    .prologue
    .line 93
    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    .line 94
    invoke-static {p0}, Landroid/support/multidex/MultiDex;->install(Landroid/content/Context;)V

    .line 95
    return-void
.end method

.method public checkShowCriticalError()Z
    .locals 3

    .prologue
    .line 64
    sget-object v0, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 66
    sget-object v0, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "***  CriticalError: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    sget-object v2, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    :cond_0
    sget-object v0, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method declared-synchronized getAndroidTracker()Lcom/google/android/gms/analytics/Tracker;
    .locals 4

    .prologue
    .line 108
    monitor-enter p0

    :try_start_0
    iget-object v1, p0, Lcom/native/client/NativeApplication;->mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;

    if-nez v1, :cond_0

    .line 110
    invoke-static {p0}, Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;

    move-result-object v0

    .line 111
    .local v0, "analytics":Lcom/google/android/gms/analytics/GoogleAnalytics;
    const/high16 v1, 0x7f060000

    invoke-virtual {v0, v1}, Lcom/google/android/gms/analytics/GoogleAnalytics;->newTracker(I)Lcom/google/android/gms/analytics/Tracker;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/NativeApplication;->mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;

    .line 112
    iget-object v1, p0, Lcom/native/client/NativeApplication;->mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;

    const-wide/high16 v2, 0x4014000000000000L    # 5.0

    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/analytics/Tracker;->setSampleRate(D)V

    .line 114
    .end local v0    # "analytics":Lcom/google/android/gms/analytics/GoogleAnalytics;
    :cond_0
    iget-object v1, p0, Lcom/native/client/NativeApplication;->mAndroidTracker:Lcom/google/android/gms/analytics/Tracker;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v1

    .line 108
    :catchall_0
    move-exception v1

    monitor-exit p0

    throw v1
.end method

.method public getCurrentActivity()Lcom/native/client/NativeActivity;
    .locals 1

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/NativeApplication;->mCurrentActivity:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/native/client/NativeApplication;->mCurrentActivity:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/client/NativeActivity;

    goto :goto_0
.end method

.method protected isGooglePlayServicesAvailable()Z
    .locals 1

    .prologue
    .line 102
    iget-boolean v0, p0, Lcom/native/client/NativeApplication;->mGooglePlayServicesAvailable:Z

    return v0
.end method

.method public onCreate()V
    .locals 5

    .prologue
    .line 72
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 75
    :try_start_0
    invoke-virtual {p0}, Lcom/native/client/NativeApplication;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lcom/native/client/NativeSettings;->initConfig(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    :goto_0
    invoke-static {p0}, Lcom/google/android/gms/common/GooglePlayServicesUtil;->isGooglePlayServicesAvailable(Landroid/content/Context;)I

    move-result v1

    .line 81
    .local v1, "res":I
    if-eqz v1, :cond_0

    .line 82
    sget-object v3, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    const-string v4, "isGooglePlayServicesAvailable: No"

    invoke-static {v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    :goto_1
    invoke-static {}, Lcom/native/client/NativeSettings;->userAgent()Ljava/lang/String;

    move-result-object v2

    .line 88
    .local v2, "ua":Ljava/lang/String;
    sget-object v3, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    return-void

    .line 76
    .end local v1    # "res":I
    .end local v2    # "ua":Ljava/lang/String;
    :catch_0
    move-exception v0

    .line 77
    .local v0, "e":Ljava/io/IOException;
    invoke-virtual {v0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lcom/native/client/NativeApplication;->setCriticalErrorOccured(Ljava/lang/String;)V

    goto :goto_0

    .line 84
    .end local v0    # "e":Ljava/io/IOException;
    .restart local v1    # "res":I
    :cond_0
    const/4 v3, 0x1

    iput-boolean v3, p0, Lcom/native/client/NativeApplication;->mGooglePlayServicesAvailable:Z

    goto :goto_1
.end method

.method public setCriticalErrorOccured(Ljava/lang/String;)V
    .locals 3
    .param p1, "msg"    # Ljava/lang/String;

    .prologue
    .line 51
    sput-object p1, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    .line 52
    sget-object v0, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    const-string v1, "************************************************************"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    sget-object v0, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "***  CriticalError: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    sget-object v2, Lcom/native/client/NativeApplication;->mCriticalError:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    sget-object v0, Lcom/native/client/NativeApplication;->TAG:Ljava/lang/String;

    const-string v1, "************************************************************"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public setCurrentActivity(Lcom/native/client/NativeActivity;)V
    .locals 1
    .param p1, "activity"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 39
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/native/client/NativeApplication;->mCurrentActivity:Ljava/lang/ref/WeakReference;

    .line 40
    return-void
.end method
