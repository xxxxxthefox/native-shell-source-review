.class public Lcom/native/client/ActivityGlView;
.super Lcom/native/client/NativeActivity;
.source "ActivityGlView.java"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/ActivityGlView$runnableHideKeyboard;,
        Lcom/native/client/ActivityGlView$showEditText;,
        Lcom/native/client/ActivityGlView$removeGoogleAdRunner;,
        Lcom/native/client/ActivityGlView$showGoogleAdRunner;
    }
.end annotation


# static fields
.field public static final ALLOW_SAME_PROCESS_DEBUGGING:Z = false

.field private static final SHOW_VIDEO_AD_REQUEST:I = 0x1

.field public static final SURFACE_CREATED:I = 0x2

.field public static final SURFACE_DESTROYED:I = 0x4

.field public static final SURFACE_INVALID:I = -0x1

.field public static final SURFACE_NOT_READY:I = 0x0

.field public static final SURFACE_READY_NOT_CREATED:I = 0x1

.field public static final SURFACE_READY_TO_DESTROY:I = 0x3

.field private static final TAG:Ljava/lang/String; = "ActivityGlView"

.field private static mFragmentManager:Landroid/app/FragmentManager;

.field private static mSingleton:Lcom/native/client/ActivityGlView;


# instance fields
.field private mActivityResumed:Z

.field private mAllowPauseResume:Z

.field private mAlreadyCreated:Z

.field private mAlreadyDestroyed:Z

.field private mAssetPreparationStarted:Z

.field private mAssetsPrepared:Z

.field private mCurrentTextBox:J

.field private mDiagnosticsEnabled:Z

.field private mDiagnosticsOverlayText:Landroid/widget/TextView;

.field private final mDiagnosticsOverlayUpdater:Ljava/lang/Runnable;

.field private mDifferentProcess:Z

.field private mFmodInitialized:Z

.field private mGameStartAttempted:Z

.field private mGlEditTextView:Lcom/native/client/RbxKeyboard;

.field private mInputListener:Lcom/native/client/InputListener;

.field private mMTBFStartTimeMilliseconds:J

.field private mNativeLibrariesLoaded:Z

.field private mOfflineDemo:Z

.field private mPausedForDialog:Z

.field private mPendingStartupError:Ljava/lang/String;

.field private mPreparedAssetPath:Ljava/lang/String;

.field private mStartupAborted:Z

.field private mStartupAccessCode:Ljava/lang/String;

.field private mStartupGameId:Ljava/lang/String;

.field private mStartupJoinRequestType:I

.field private mStartupLocalAvatarPreset:I

.field private mStartupLocalModelPath:Ljava/lang/String;

.field private mStartupLocalPlacePath:Ljava/lang/String;

.field private mStartupLocalPlayerName:Ljava/lang/String;

.field private mStartupPlaceId:I

.field private mStartupUserId:I

.field private mSurfaceReady:Z

.field private mSurfaceState:I

.field private mSurfaceView:Landroid/view/SurfaceView;

.field private mUIThreadHandler:Landroid/os/Handler;

.field private final runnerExit:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 63
    sput-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    .line 111
    sput-object v0, Lcom/native/client/ActivityGlView;->mFragmentManager:Landroid/app/FragmentManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .prologue
    const-wide/16 v4, 0x0

    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 48
    invoke-direct {p0}, Lcom/native/client/NativeActivity;-><init>()V

    .line 65
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    .line 66
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    .line 67
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mDifferentProcess:Z

    .line 68
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    .line 69
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    .line 70
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mFmodInitialized:Z

    .line 71
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    .line 72
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    .line 73
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    .line 74
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mAssetPreparationStarted:Z

    .line 75
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mAssetsPrepared:Z

    .line 76
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mGameStartAttempted:Z

    .line 77
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    .line 78
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mPreparedAssetPath:Ljava/lang/String;

    .line 79
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mPendingStartupError:Ljava/lang/String;

    .line 83
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mStartupAccessCode:Ljava/lang/String;

    .line 84
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mStartupGameId:Ljava/lang/String;

    .line 85
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlacePath:Ljava/lang/String;

    .line 86
    const-string v0, ""

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mStartupLocalModelPath:Ljava/lang/String;

    .line 87
    const-string v0, "Player"

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    .line 88
    iput v1, p0, Lcom/native/client/ActivityGlView;->mStartupLocalAvatarPreset:I

    .line 89
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    .line 90
    iput-wide v4, p0, Lcom/native/client/ActivityGlView;->mCurrentTextBox:J

    .line 91
    iput-wide v4, p0, Lcom/native/client/ActivityGlView;->mMTBFStartTimeMilliseconds:J

    .line 92
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mAlreadyCreated:Z

    .line 93
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    .line 94
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAllowPauseResume:Z

    .line 95
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 96
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    .line 97
    iput-object v2, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    .line 98
    new-instance v0, Lcom/native/client/ActivityGlView$1;

    invoke-direct {v0, p0}, Lcom/native/client/ActivityGlView$1;-><init>(Lcom/native/client/ActivityGlView;)V

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayUpdater:Ljava/lang/Runnable;

    .line 115
    const/4 v0, -0x1

    iput v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 345
    new-instance v0, Lcom/native/client/ActivityGlView$2;

    invoke-direct {v0, p0}, Lcom/native/client/ActivityGlView$2;-><init>(Lcom/native/client/ActivityGlView;)V

    iput-object v0, p0, Lcom/native/client/ActivityGlView;->runnerExit:Ljava/lang/Runnable;

    return-void
.end method

.method private abortStartup(Ljava/lang/String;)V
    .locals 1
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 832
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    .line 833
    const-string v0, "ActivityGlView"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 834
    const-string v0, "STARTUP_ABORTED"

    invoke-static {v0, p1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 835
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-eqz v0, :cond_1

    .line 842
    :cond_0
    :goto_0
    return-void

    .line 837
    :cond_1
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    if-nez v0, :cond_2

    .line 838
    iput-object p1, p0, Lcom/native/client/ActivityGlView;->mPendingStartupError:Ljava/lang/String;

    goto :goto_0

    .line 841
    :cond_2
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGlView;->showStartupError(Ljava/lang/String;)V

    goto :goto_0
.end method

.method static synthetic access$000(Lcom/native/client/ActivityGlView;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    return v0
.end method

.method static synthetic access$100(Lcom/native/client/ActivityGlView;)Landroid/widget/TextView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$1000(Lcom/native/client/ActivityGlView;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 48
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$1102(Lcom/native/client/ActivityGlView;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 48
    iput-object p1, p0, Lcom/native/client/ActivityGlView;->mPreparedAssetPath:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$1202(Lcom/native/client/ActivityGlView;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;
    .param p1, "x1"    # Z

    .prologue
    .line 48
    iput-boolean p1, p0, Lcom/native/client/ActivityGlView;->mAssetsPrepared:Z

    return p1
.end method

.method static synthetic access$1300(Lcom/native/client/ActivityGlView;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->tryStartGameIfReady()V

    return-void
.end method

.method static synthetic access$1400(Lcom/native/client/ActivityGlView;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;
    .param p1, "x1"    # Z

    .prologue
    .line 48
    invoke-direct {p0, p1}, Lcom/native/client/ActivityGlView;->doCrashGuardUpdate(Z)V

    return-void
.end method

.method static synthetic access$1500()V
    .locals 0

    .prologue
    .line 48
    invoke-static {}, Lcom/native/client/ActivityGlView;->nativeCallMessagesFromMainThread()V

    return-void
.end method

.method static synthetic access$1600()Lcom/native/client/ActivityGlView;
    .locals 1

    .prologue
    .line 48
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/ActivityGlView;)Landroid/os/Handler;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/ActivityGlView;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    return v0
.end method

.method static synthetic access$400(Lcom/native/client/ActivityGlView;)I
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    return v0
.end method

.method static synthetic access$500(Lcom/native/client/ActivityGlView;)J
    .locals 2
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-wide v0, p0, Lcom/native/client/ActivityGlView;->mCurrentTextBox:J

    return-wide v0
.end method

.method static synthetic access$600(JLjava/lang/String;ZI)V
    .locals 0
    .param p0, "x0"    # J
    .param p2, "x1"    # Ljava/lang/String;
    .param p3, "x2"    # Z
    .param p4, "x3"    # I

    .prologue
    .line 48
    invoke-static {p0, p1, p2, p3, p4}, Lcom/native/client/ActivityGlView;->nativePassText(JLjava/lang/String;ZI)V

    return-void
.end method

.method static synthetic access$700(Lcom/native/client/ActivityGlView;)Lcom/native/client/RbxKeyboard;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    return-object v0
.end method

.method static synthetic access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    return-object v0
.end method

.method static synthetic access$900(Lcom/native/client/ActivityGlView;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityGlView;

    .prologue
    .line 48
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    return v0
.end method

.method private addDiagnosticsOverlay()V
    .locals 11

    .prologue
    const/4 v10, -0x2

    const/16 v9, 0x8

    const/4 v8, 0x0

    .line 532
    iget-boolean v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    if-eqz v4, :cond_0

    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    if-nez v4, :cond_1

    .line 561
    :cond_0
    :goto_0
    return-void

    .line 535
    :cond_1
    const v4, 0x7f0f0094

    invoke-virtual {p0, v4}, Lcom/native/client/ActivityGlView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    .line 536
    .local v1, "content":Landroid/view/View;
    instance-of v4, v1, Landroid/widget/FrameLayout;

    if-nez v4, :cond_2

    .line 537
    const-string v4, "DIAGNOSTICS_OVERLAY"

    const-string v5, "\u062a\u0639\u0630\u0651\u0631 \u0625\u0646\u0634\u0627\u0621 \u0627\u0644\u0644\u0648\u062d\u0629: \u062d\u0627\u0648\u064a\u0629 GL \u0644\u064a\u0633\u062a FrameLayout."

    invoke-static {v4, v5}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 541
    :cond_2
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    .line 542
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    const/4 v5, -0x1

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 543
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    const/high16 v5, 0x41200000    # 10.0f

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 544
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    sget-object v5, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 545
    const/4 v4, 0x7

    invoke-direct {p0, v4}, Lcom/native/client/ActivityGlView;->diagnosticsDp(I)I

    move-result v2

    .line 546
    .local v2, "padding":I
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-virtual {v4, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 547
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 548
    .local v0, "background":Landroid/graphics/drawable/GradientDrawable;
    const/16 v4, 0xcd

    const/16 v5, 0xc

    const/16 v6, 0x18

    const/16 v7, 0x24

    invoke-static {v4, v5, v6, v7}, Landroid/graphics/Color;->argb(IIII)I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 549
    const/4 v4, 0x6

    invoke-direct {p0, v4}, Lcom/native/client/ActivityGlView;->diagnosticsDp(I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v0, v4}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 550
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 551
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-static {p0}, Lcom/native/client/StartupDiagnostics;->getLatestLiveStatus(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 552
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setClickable(Z)V

    .line 553
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setFocusable(Z)V

    .line 555
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v4, 0x33

    invoke-direct {v3, v10, v10, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 558
    .local v3, "params":Landroid/widget/FrameLayout$LayoutParams;
    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->diagnosticsDp(I)I

    move-result v4

    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->diagnosticsDp(I)I

    move-result v5

    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->diagnosticsDp(I)I

    move-result v6

    invoke-virtual {v3, v4, v5, v6, v8}, Landroid/widget/FrameLayout$LayoutParams;->setMargins(IIII)V

    .line 559
    check-cast v1, Landroid/widget/FrameLayout;

    .end local v1    # "content":Landroid/view/View;
    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayText:Landroid/widget/TextView;

    invoke-virtual {v1, v4, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 560
    const-string v4, "DIAGNOSTICS_OVERLAY"

    const-string v5, "\u062a\u0645 \u0625\u0646\u0634\u0627\u0621 \u0644\u0648\u062d\u0629 \u0627\u0644\u062d\u0627\u0644\u0629 \u0627\u0644\u062d\u064a\u0629 \u062f\u0627\u062e\u0644 \u0627\u0644\u0644\u0639\u0628\u0629."

    invoke-static {v4, v5}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0
.end method

.method private static createRunnable(Ljava/lang/String;)Ljava/lang/Runnable;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 1132
    new-instance v0, Lcom/native/client/ActivityGlView$11;

    invoke-direct {v0, p0}, Lcom/native/client/ActivityGlView$11;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method private diagnosticsDp(I)I
    .locals 2
    .param p1, "value"    # I

    .prologue
    .line 564
    int-to-float v0, p1

    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getResources()Landroid/content/res/Resources;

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

.method private doCrashGuardSetup()V
    .locals 2

    .prologue
    .line 864
    const/4 v0, 0x0

    invoke-static {v0}, Lcom/native/client/Utils;->doCrashGuardCheck(Z)V

    .line 866
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/native/client/ActivityGlView;->mMTBFStartTimeMilliseconds:J

    .line 867
    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lcom/native/client/ActivityGlView;->doCrashGuardUpdate(Z)V

    .line 868
    return-void
.end method

.method private doCrashGuardTeardown(Z)V
    .locals 4
    .param p1, "onDestroy"    # Z

    .prologue
    .line 908
    :try_start_0
    const-string v1, "crash_guard_ok"

    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Lcom/native/client/ActivityGlView;->openFileOutput(Ljava/lang/String;I)Ljava/io/FileOutputStream;

    move-result-object v0

    .line 909
    .local v0, "fos":Ljava/io/FileOutputStream;
    const/16 v1, 0x78

    invoke-virtual {v0, v1}, Ljava/io/FileOutputStream;->write(I)V

    .line 910
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->flush()V

    .line 911
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/FileDescriptor;->sync()V

    .line 912
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 917
    .end local v0    # "fos":Ljava/io/FileOutputStream;
    :goto_0
    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/native/client/ActivityGlView;->mMTBFStartTimeMilliseconds:J

    .line 918
    return-void

    .line 913
    :catch_0
    move-exception v1

    goto :goto_0
.end method

.method private doCrashGuardUpdate(Z)V
    .locals 14
    .param p1, "firstTime"    # Z

    .prologue
    const/4 v8, 0x0

    .line 871
    iget-wide v10, p0, Lcom/native/client/ActivityGlView;->mMTBFStartTimeMilliseconds:J

    const-wide/16 v12, 0x0

    cmp-long v9, v10, v12

    if-nez v9, :cond_0

    .line 904
    :goto_0
    return-void

    .line 875
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    .line 876
    .local v2, "endTimeMilliseconds":J
    iget-wide v10, p0, Lcom/native/client/ActivityGlView;->mMTBFStartTimeMilliseconds:J

    sub-long v6, v2, v10

    .line 877
    .local v6, "milliseconds":J
    const-wide/16 v10, 0x1

    cmp-long v9, v6, v10

    if-gez v9, :cond_1

    .line 878
    const-wide/16 v6, 0x1

    .line 880
    :cond_1
    invoke-static {v6, v7}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->toCharArray()[C

    move-result-object v5

    .line 883
    .local v5, "millisecondsChar":[C
    :try_start_0
    const-string v9, "crash_guard"

    const/4 v10, 0x0

    invoke-virtual {p0, v9, v10}, Lcom/native/client/ActivityGlView;->openFileOutput(Ljava/lang/String;I)Ljava/io/FileOutputStream;

    move-result-object v4

    .line 884
    .local v4, "fos":Ljava/io/FileOutputStream;
    array-length v9, v5

    :goto_1
    if-ge v8, v9, :cond_2

    aget-char v0, v5, v8

    .line 885
    .local v0, "c":C
    int-to-byte v10, v0

    invoke-virtual {v4, v10}, Ljava/io/FileOutputStream;->write(I)V

    .line 884
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    .line 887
    .end local v0    # "c":C
    :cond_2
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->flush()V

    .line 888
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v8

    invoke-virtual {v8}, Ljava/io/FileDescriptor;->sync()V

    .line 889
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 895
    if-eqz p1, :cond_3

    .line 896
    const-string v8, "MTBF_CRASH_GUARD_3"

    const-string v9, "CreateOK"

    invoke-static {v8, v9}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 899
    :cond_3
    iget-object v8, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    new-instance v9, Lcom/native/client/ActivityGlView$7;

    invoke-direct {v9, p0}, Lcom/native/client/ActivityGlView$7;-><init>(Lcom/native/client/ActivityGlView;)V

    const-wide/16 v10, 0x3e8

    invoke-virtual {v8, v9, v10, v11}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 890
    .end local v4    # "fos":Ljava/io/FileOutputStream;
    :catch_0
    move-exception v1

    .line 891
    .local v1, "e":Ljava/io/IOException;
    const-string v8, "MTBF_CRASH_GUARD_3"

    const-string v9, "FailedCreate"

    invoke-static {v8, v9}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method public static exitGame()V
    .locals 2

    .prologue
    .line 1121
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    new-instance v1, Lcom/native/client/ActivityGlView$10;

    invoke-direct {v1}, Lcom/native/client/ActivityGlView$10;-><init>()V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1127
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->finish()V

    .line 1128
    return-void
.end method

.method public static exitGameSilent()V
    .locals 3

    .prologue
    .line 1167
    sget-object v1, Lcom/native/client/NativeSettings;->mKeyValues:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 1169
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "returningFromExitGameSilent"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 1170
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 1171
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 1173
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    invoke-virtual {v1}, Lcom/native/client/ActivityGlView;->finish()V

    .line 1174
    return-void
.end method

.method public static exitGameWithError(Ljava/lang/String;)V
    .locals 2
    .param p0, "errorResId"    # Ljava/lang/String;

    .prologue
    .line 1162
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    invoke-static {p0}, Lcom/native/client/ActivityGlView;->createRunnable(Ljava/lang/String;)Ljava/lang/Runnable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1163
    return-void
.end method

.method public static getApiUrl()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1177
    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrlAPI()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static getSurfaceState()I
    .locals 1

    .prologue
    .line 528
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget v0, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    return v0
.end method

.method public static hideKeyboard()V
    .locals 4

    .prologue
    const-wide/16 v2, 0x0

    .line 1087
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iput-wide v2, v1, Lcom/native/client/ActivityGlView;->mCurrentTextBox:J

    .line 1088
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    invoke-virtual {v1, v2, v3}, Lcom/native/client/RbxKeyboard;->setCurrentTextBox(J)V

    .line 1090
    new-instance v0, Lcom/native/client/ActivityGlView$runnableHideKeyboard;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/native/client/ActivityGlView$runnableHideKeyboard;-><init>(Lcom/native/client/ActivityGlView$1;)V

    .line 1091
    .local v0, "hideKeyboardRunnable":Ljava/lang/Runnable;
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1092
    return-void
.end method

.method public static inGamePurchaseFinished(ZJLjava/lang/String;)V
    .locals 3
    .param p0, "success"    # Z
    .param p1, "player"    # J
    .param p3, "productId"    # Ljava/lang/String;

    .prologue
    .line 1113
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget v0, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    .line 1117
    :cond_0
    :goto_0
    return-void

    .line 1116
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/native/client/ActivityGlView;->nativeInGamePurchaseFinished(ZJLjava/lang/String;)V

    goto :goto_0
.end method

.method private initGlEditTextView()V
    .locals 2

    .prologue
    .line 473
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->setVisibility(I)V

    .line 475
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->setImeOptions(I)V

    .line 476
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->setSingleLine(Z)V

    .line 477
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->setText(Ljava/lang/CharSequence;)V

    .line 479
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    new-instance v1, Lcom/native/client/ActivityGlView$3;

    invoke-direct {v1, p0}, Lcom/native/client/ActivityGlView$3;-><init>(Lcom/native/client/ActivityGlView;)V

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 502
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    new-instance v1, Lcom/native/client/ActivityGlView$4;

    invoke-direct {v1, p0}, Lcom/native/client/ActivityGlView$4;-><init>(Lcom/native/client/ActivityGlView;)V

    invoke-virtual {v0, v1}, Lcom/native/client/RbxKeyboard;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 522
    return-void
.end method

.method private initSurfaceView()V
    .locals 5

    .prologue
    const/4 v4, 0x1

    .line 575
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v2, "SM-T230NU"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 576
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    .line 577
    .local v0, "lp":Landroid/view/ViewGroup$LayoutParams;
    const/16 v1, 0x500

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 578
    const/16 v1, 0x320

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 579
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1, v0}, Landroid/view/SurfaceView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 580
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v1

    const/16 v2, 0x3c0

    const/16 v3, 0x258

    invoke-interface {v1, v2, v3}, Landroid/view/SurfaceHolder;->setFixedSize(II)V

    .line 583
    .end local v0    # "lp":Landroid/view/ViewGroup$LayoutParams;
    :cond_0
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1, v4}, Landroid/view/SurfaceView;->setFocusable(Z)V

    .line 584
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1, v4}, Landroid/view/SurfaceView;->setFocusableInTouchMode(Z)V

    .line 586
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v1

    invoke-interface {v1, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 587
    return-void
.end method

.method public static listenToMotionEvents(Ljava/lang/String;)V
    .locals 2
    .param p0, "motionType"    # Ljava/lang/String;

    .prologue
    .line 1095
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/native/client/InputListener;->startSensorListening(Z)V

    .line 1096
    return-void
.end method

.method private static native nativeCallMessagesFromMainThread()V
.end method

.method private static native nativeHandleBackPressed()V
.end method

.method private static native nativeInGamePurchaseFinished(ZJLjava/lang/String;)V
.end method

.method private static native nativeOnLowMemory()V
.end method

.method private static native nativePassText(JLjava/lang/String;ZI)V
.end method

.method private static native nativeReleaseFocus(J)V
.end method

.method private static native nativeSetDiagnosticsEnabled(Z)V
.end method

.method private static native nativeShutDownGraphics(Landroid/view/Surface;)V
.end method

.method private static native nativeStartGame(Landroid/view/Surface;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;FZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Z
.end method

.method private static native nativeStartUpGraphics(Landroid/view/Surface;FLjava/lang/String;)Z
.end method

.method private static native nativeStopGame()V
.end method

.method private static native nativeVideoAdFinished(Z)V
.end method

.method public static postAppEvent()V
    .locals 2

    .prologue
    .line 982
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    new-instance v1, Lcom/native/client/ActivityGlView$9;

    invoke-direct {v1}, Lcom/native/client/ActivityGlView$9;-><init>()V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 987
    return-void
.end method

.method public static promptNativePurchase(JLjava/lang/String;Ljava/lang/String;)V
    .locals 6
    .param p0, "player"    # J
    .param p2, "productId"    # Ljava/lang/String;
    .param p3, "username"    # Ljava/lang/String;

    .prologue
    .line 1109
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mStoreMgr:Lcom/native/client/StoreManager;

    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    move-object v2, p2

    move-object v3, p3

    move-wide v4, p0

    invoke-virtual/range {v0 .. v5}, Lcom/native/client/StoreManager;->doInAppPurchaseForProduct(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;J)Z

    .line 1110
    return-void
.end method

.method public static releaseFocus(J)V
    .locals 4
    .param p0, "textBoxInFocus"    # J

    .prologue
    .line 924
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget v0, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    .line 925
    const-string v0, "ActivityGlView"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "releaseFocus() called unexpectedly: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    sget-object v2, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget v2, v2, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 930
    :goto_0
    return-void

    .line 929
    :cond_0
    invoke-static {p0, p1}, Lcom/native/client/ActivityGlView;->nativeReleaseFocus(J)V

    goto :goto_0
.end method

.method public static removeGoogleAd()V
    .locals 3

    .prologue
    .line 1019
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    const/4 v2, 0x0

    iput-boolean v2, v1, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 1020
    new-instance v0, Lcom/native/client/ActivityGlView$removeGoogleAdRunner;

    sget-object v1, Lcom/native/client/ActivityGlView;->mFragmentManager:Landroid/app/FragmentManager;

    invoke-direct {v0, v1}, Lcom/native/client/ActivityGlView$removeGoogleAdRunner;-><init>(Landroid/app/FragmentManager;)V

    .line 1021
    .local v0, "removeAdRunnable":Ljava/lang/Runnable;
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1022
    return-void
.end method

.method public static sendAppEvent(Z)V
    .locals 3
    .param p0, "blockUntilSent"    # Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 965
    if-eqz p0, :cond_1

    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 967
    .local v0, "appEventSentSignal":Ljava/util/concurrent/CountDownLatch;
    :goto_0
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    new-instance v2, Lcom/native/client/ActivityGlView$8;

    invoke-direct {v2, p0, v0}, Lcom/native/client/ActivityGlView$8;-><init>(ZLjava/util/concurrent/CountDownLatch;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 976
    if-eqz p0, :cond_0

    .line 977
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 979
    :cond_0
    return-void

    .line 965
    .end local v0    # "appEventSentSignal":Ljava/util/concurrent/CountDownLatch;
    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static showAdColonyAd()V
    .locals 4

    .prologue
    const/4 v3, 0x1

    .line 1099
    new-instance v0, Landroid/content/Intent;

    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    const-class v2, Lcom/native/client/ActivityAdColony;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1103
    .local v0, "intent":Landroid/content/Intent;
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iput-boolean v3, v1, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 1105
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    invoke-virtual {v1, v0, v3}, Lcom/native/client/ActivityGlView;->startActivityForResult(Landroid/content/Intent;I)V

    .line 1106
    return-void
.end method

.method public static showGoogleAd(Ljava/lang/String;)V
    .locals 3
    .param p0, "url"    # Ljava/lang/String;

    .prologue
    .line 991
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 992
    new-instance v0, Lcom/native/client/ActivityGlView$showGoogleAdRunner;

    sget-object v1, Lcom/native/client/ActivityGlView;->mFragmentManager:Landroid/app/FragmentManager;

    invoke-direct {v0, v1, p0}, Lcom/native/client/ActivityGlView$showGoogleAdRunner;-><init>(Landroid/app/FragmentManager;Ljava/lang/String;)V

    .line 993
    .local v0, "showAdRunnable":Ljava/lang/Runnable;
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 994
    return-void
.end method

.method public static showKeyboard(JLjava/lang/String;)V
    .locals 2
    .param p0, "textBox"    # J
    .param p2, "textFromTextBox"    # Ljava/lang/String;

    .prologue
    .line 1067
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iput-wide p0, v1, Lcom/native/client/ActivityGlView;->mCurrentTextBox:J

    .line 1068
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    invoke-virtual {v1, p0, p1}, Lcom/native/client/RbxKeyboard;->setCurrentTextBox(J)V

    .line 1070
    new-instance v0, Lcom/native/client/ActivityGlView$showEditText;

    invoke-direct {v0, p2}, Lcom/native/client/ActivityGlView$showEditText;-><init>(Ljava/lang/String;)V

    .line 1071
    .local v0, "showKeyBoardRunnable":Ljava/lang/Runnable;
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iget-object v1, v1, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1072
    return-void
.end method

.method private showStartupError(Ljava/lang/String;)V
    .locals 3
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 845
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-eqz v0, :cond_1

    .line 858
    :cond_0
    :goto_0
    return-void

    .line 847
    :cond_1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "\u062a\u0639\u0630\u0651\u0631 \u0628\u062f\u0621 \u0627\u0644\u0645\u062d\u0631\u0643"

    .line 848
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 849
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x0

    .line 850
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x104000a

    new-instance v2, Lcom/native/client/ActivityGlView$6;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityGlView$6;-><init>(Lcom/native/client/ActivityGlView;)V

    .line 851
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 857
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    goto :goto_0
.end method

.method private tryStartGameIfReady()V
    .locals 21

    .prologue
    .line 782
    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mGameStartAttempted:Z

    if-nez v2, :cond_0

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mAssetsPrepared:Z

    if-eqz v2, :cond_0

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    if-eqz v2, :cond_0

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    if-eqz v2, :cond_0

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-nez v2, :cond_0

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-nez v2, :cond_0

    .line 783
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_0

    move-object/from16 v0, p0

    iget v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v3, 0x4

    if-ne v2, v3, :cond_0

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    if-eqz v2, :cond_0

    .line 785
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v2}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v18

    .line 786
    .local v18, "currentSurface":Landroid/view/Surface;
    if-eqz v18, :cond_2

    invoke-virtual/range {v18 .. v18}, Landroid/view/Surface;->isValid()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 789
    const/4 v2, 0x1

    move-object/from16 v0, p0

    iput v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 795
    .end local v18    # "currentSurface":Landroid/view/Surface;
    :cond_0
    :goto_0
    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mGameStartAttempted:Z

    if-nez v2, :cond_1

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mAssetsPrepared:Z

    if-eqz v2, :cond_1

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    if-eqz v2, :cond_1

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    if-eqz v2, :cond_1

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-nez v2, :cond_1

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-nez v2, :cond_1

    .line 796
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_1

    move-object/from16 v0, p0

    iget v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    if-nez v2, :cond_3

    .line 829
    :cond_1
    :goto_1
    return-void

    .line 791
    .restart local v18    # "currentSurface":Landroid/view/Surface;
    :cond_2
    const/4 v2, 0x0

    move-object/from16 v0, p0

    iput-boolean v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    goto :goto_0

    .line 800
    .end local v18    # "currentSurface":Landroid/view/Surface;
    :cond_3
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v2}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v1

    .line 801
    .local v1, "surface":Landroid/view/Surface;
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/view/Surface;->isValid()Z

    move-result v2

    if-nez v2, :cond_5

    .line 804
    :cond_4
    const/4 v2, 0x0

    move-object/from16 v0, p0

    iput-boolean v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    .line 805
    const/4 v2, 0x4

    move-object/from16 v0, p0

    iput v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    goto :goto_1

    .line 810
    :cond_5
    const/4 v2, 0x1

    move-object/from16 v0, p0

    iput-boolean v2, v0, Lcom/native/client/ActivityGlView;->mGameStartAttempted:Z

    .line 811
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v19

    .line 812
    .local v19, "metrics":Landroid/util/DisplayMetrics;
    const-string v2, "NATIVE_GAME_START"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "\u0627\u0633\u062a\u062f\u0639\u0627\u0621 nativeStartGame\u061b assets="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/ActivityGlView;->mPreparedAssetPath:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ", surface="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 813
    invoke-virtual {v1}, Landroid/view/Surface;->isValid()Z

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ", density="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, v19

    iget v4, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 812
    invoke-static {v2, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 814
    move-object/from16 v0, p0

    iget v2, v0, Lcom/native/client/ActivityGlView;->mStartupPlaceId:I

    move-object/from16 v0, p0

    iget v3, v0, Lcom/native/client/ActivityGlView;->mStartupUserId:I

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/ActivityGlView;->mStartupAccessCode:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/ActivityGlView;->mStartupGameId:Ljava/lang/String;

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/ActivityGlView;->mStartupJoinRequestType:I

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/native/client/ActivityGlView;->mPreparedAssetPath:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/native/client/ActivityGlView;->mStartupLocalPlacePath:Ljava/lang/String;

    move-object/from16 v0, v19

    iget v9, v0, Landroid/util/DisplayMetrics;->density:F

    .line 817
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v10

    const-string v11, "android.hardware.touchscreen"

    invoke-virtual {v10, v11}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, ""

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 818
    invoke-static {}, Lcom/native/client/Devices;->getDeviceName()Ljava/lang/String;

    move-result-object v12

    invoke-static {}, Lcom/native/client/NativeSettings;->version()Ljava/lang/String;

    move-result-object v13

    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v15, v0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    move-object/from16 v0, p0

    iget v0, v0, Lcom/native/client/ActivityGlView;->mStartupLocalAvatarPreset:I

    move/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/native/client/ActivityGlView;->mStartupLocalModelPath:Ljava/lang/String;

    move-object/from16 v17, v0

    .line 814
    invoke-static/range {v1 .. v17}, Lcom/native/client/ActivityGlView;->nativeStartGame(Landroid/view/Surface;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;FZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Z

    move-result v20

    .line 820
    .local v20, "started":Z
    const-string v2, "NATIVE_GAME_START"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "nativeStartGame returned "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move/from16 v0, v20

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 821
    if-nez v20, :cond_6

    .line 822
    const-string v2, "\u0644\u0645 \u064a\u062a\u0645\u0643\u0646 \u0627\u0644\u0645\u062d\u0631\u0643 \u0645\u0646 \u0625\u0646\u0634\u0627\u0621 \u0627\u0644\u0644\u0639\u0628\u0629 \u0623\u0648 \u0633\u064a\u0627\u0642 \u0627\u0644\u0631\u0633\u0648\u0645\u064a\u0627\u062a."

    move-object/from16 v0, p0

    invoke-direct {v0, v2}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_1

    .line 826
    :cond_6
    const/4 v2, 0x2

    move-object/from16 v0, p0

    iput v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 827
    new-instance v2, Lcom/native/client/InputListener;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    move-object/from16 v0, p0

    invoke-direct {v2, v0, v3}, Lcom/native/client/InputListener;-><init>(Lcom/native/client/ActivityGlView;Landroid/view/SurfaceView;)V

    move-object/from16 v0, p0

    iput-object v2, v0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    .line 828
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    invoke-virtual {v2, v3}, Landroid/view/SurfaceView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    goto/16 :goto_1
.end method


# virtual methods
.method protected allowPauseResume()Z
    .locals 1

    .prologue
    .line 467
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAllowPauseResume:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 2
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    const/4 v1, 0x0

    .line 453
    invoke-super {p0, p1, p2, p3}, Lcom/native/client/NativeActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 454
    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    .line 456
    if-eqz p3, :cond_1

    .line 458
    const-string v0, "shown"

    invoke-virtual {p3, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    invoke-static {v0}, Lcom/native/client/ActivityGlView;->nativeVideoAdFinished(Z)V

    .line 462
    :goto_0
    sget-object v0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    iput-boolean v1, v0, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 464
    :cond_0
    return-void

    .line 460
    :cond_1
    invoke-static {v1}, Lcom/native/client/ActivityGlView;->nativeVideoAdFinished(Z)V

    goto :goto_0
.end method

.method public onBackPressed()V
    .locals 1

    .prologue
    .line 425
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-eqz v0, :cond_1

    .line 426
    :cond_0
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->finish()V

    .line 430
    :goto_0
    return-void

    .line 429
    :cond_1
    invoke-static {}, Lcom/native/client/ActivityGlView;->nativeHandleBackPressed()V

    goto :goto_0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 14
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v10, 0x1

    const/4 v11, 0x0

    .line 122
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onCreate(Landroid/os/Bundle;)V

    .line 127
    const-string v9, "ActivityGlView"

    const-string v12, "ActivityGlView onCreate()"

    invoke-static {v9, v12}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 131
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getIntent()Landroid/content/Intent;

    move-result-object v3

    .line 132
    .local v3, "incomingIntent":Landroid/content/Intent;
    if-eqz v3, :cond_2

    const-string v9, "native_offline_demo"

    invoke-virtual {v3, v9, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_2

    move v9, v10

    :goto_0
    iput-boolean v9, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    .line 133
    if-eqz v3, :cond_3

    const-string v9, "native_diagnostics_enabled"

    .line 134
    invoke-virtual {v3, v9, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_3

    move v9, v10

    :goto_1
    iput-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    .line 135
    if-nez v3, :cond_4

    const/4 v9, 0x0

    .line 136
    :goto_2
    iput-object v9, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    .line 137
    iget-object v9, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    if-eqz v9, :cond_0

    iget-object v9, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-nez v9, :cond_1

    .line 138
    :cond_0
    const-string v9, "Player"

    iput-object v9, p0, Lcom/native/client/ActivityGlView;->mStartupLocalPlayerName:Ljava/lang/String;

    .line 140
    :cond_1
    if-nez v3, :cond_5

    move v9, v11

    .line 141
    :goto_3
    iput v9, p0, Lcom/native/client/ActivityGlView;->mStartupLocalAvatarPreset:I

    .line 142
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    invoke-static {p0, v9}, Lcom/native/client/StartupDiagnostics;->attach(Landroid/content/Context;Z)V

    .line 143
    const-string v9, "GL_ACTIVITY"

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "onCreate; offline="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    iget-boolean v13, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v12

    const-string v13, ", diagnosticCapture="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    iget-boolean v13, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v12

    const-string v13, ", process="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    .line 144
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    .line 143
    invoke-static {v9, v12}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    if-nez v3, :cond_6

    .line 146
    const-string v9, "ActivityGlView"

    const-string v10, "Launching GL Activity without Intent."

    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 147
    const-string v9, "GL_ACTIVITY"

    const-string v10, "\u0644\u0627 \u062a\u0648\u062c\u062f \u0628\u064a\u0627\u0646\u0627\u062a Intent\u061b \u0623\u064f\u0648\u0642\u0641 \u0628\u062f\u0621 \u0627\u0644\u0645\u062d\u0631\u0643."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->finish()V

    .line 292
    :goto_4
    return-void

    :cond_2
    move v9, v11

    .line 132
    goto :goto_0

    :cond_3
    move v9, v11

    .line 134
    goto :goto_1

    .line 135
    :cond_4
    const-string v9, "native_local_player_name"

    .line 136
    invoke-virtual {v3, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    goto :goto_2

    .line 140
    :cond_5
    const-string v9, "native_local_avatar_preset"

    .line 141
    invoke-virtual {v3, v9, v11}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v9

    goto :goto_3

    .line 153
    :cond_6
    const/4 v9, 0x6

    invoke-virtual {p0, v9}, Lcom/native/client/ActivityGlView;->setRequestedOrientation(I)V

    .line 156
    const-string v9, "native_launcher_pid"

    const/4 v12, -0x1

    invoke-virtual {v3, v9, v12}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v5

    .line 157
    .local v5, "launcherPid":I
    const-string v9, "native_launcher_debugger_attached"

    invoke-virtual {v3, v9, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v4

    .line 158
    .local v4, "launcherDebuggerAttached":Z
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v7

    .line 161
    .local v7, "myPid":I
    if-eq v7, v5, :cond_8

    move v9, v10

    :goto_5
    iput-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDifferentProcess:Z

    .line 163
    const-string v12, "Incoming Intent ActivityGlView Pid:%d Debuger:%s"

    const/4 v9, 0x2

    new-array v13, v9, [Ljava/lang/Object;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    aput-object v9, v13, v11

    if-eqz v4, :cond_9

    const-string v9, "attached"

    :goto_6
    aput-object v9, v13, v10

    invoke-static {v12, v13}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    .line 164
    .local v6, "msg":Ljava/lang/String;
    const-string v9, "ActivityGlView"

    invoke-static {v9, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 166
    if-eqz v4, :cond_7

    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDifferentProcess:Z

    if-eqz v9, :cond_7

    .line 167
    const-string v9, "ActivityGlView"

    const-string v10, "ActivityGlView waiting for debugger"

    invoke-static {v9, v10}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    invoke-static {}, Landroid/os/Debug;->waitForDebugger()V

    .line 172
    :cond_7
    sget-object v9, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    if-eqz v9, :cond_a

    .line 173
    const-string v9, "ActivityGlView"

    const-string v10, "*** Trying to Create twice. ***"

    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->finish()V

    goto :goto_4

    .end local v6    # "msg":Ljava/lang/String;
    :cond_8
    move v9, v11

    .line 161
    goto :goto_5

    .line 163
    :cond_9
    const-string v9, "none"

    goto :goto_6

    .line 177
    .restart local v6    # "msg":Ljava/lang/String;
    :cond_a
    sput-object p0, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    .line 179
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDifferentProcess:Z

    if-nez v9, :cond_b

    .line 187
    const-string v9, "ActivityGlView"

    const-string v10, "ActivityGlView launched in same process."

    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 188
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->finish()V

    goto :goto_4

    .line 193
    :cond_b
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-eqz v9, :cond_c

    .line 194
    const-string v9, "native_allow_no_audio_graphics_test"

    invoke-virtual {v3, v9, v11}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    .line 196
    .local v0, "allowNoAudioGraphicsTest":Z
    invoke-static {p0, v0}, Lcom/native/client/OfflineSampleLauncher;->getRuntimeProblem(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v8

    .line 198
    .local v8, "runtimeProblem":Ljava/lang/String;
    if-eqz v8, :cond_c

    .line 199
    invoke-direct {p0, v8}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_4

    .line 208
    .end local v0    # "allowNoAudioGraphicsTest":Z
    .end local v8    # "runtimeProblem":Ljava/lang/String;
    :cond_c
    new-instance v9, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v10

    invoke-direct {v9, v10}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v9, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    .line 209
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v9, :cond_d

    .line 210
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->doCrashGuardSetup()V

    .line 227
    :cond_d
    :try_start_0
    const-string v9, "NATIVE_LIBRARIES"

    const-string v10, "\u0628\u062f\u0621 \u062a\u062d\u0645\u064a\u0644 \u0645\u0643\u062a\u0628\u0627\u062a FMOD \u0648Native \u0627\u0644\u0623\u0635\u0644\u064a\u0629."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_1

    .line 229
    :try_start_1
    const-string v9, "fmod"

    invoke-static {v9}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 230
    const-string v9, "NATIVE_LIBRARIES"

    const-string v10, "\u062a\u0645 \u062a\u062d\u0645\u064a\u0644 libfmod.so."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_0

    .line 237
    :goto_7
    :try_start_2
    const-string v9, "native"

    invoke-static {v9}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 238
    const/4 v9, 0x1

    iput-boolean v9, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    .line 239
    const-string v9, "NATIVE_LIBRARIES"

    const-string v10, "\u062a\u0645 \u062a\u062d\u0645\u064a\u0644 libnative.so."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    invoke-static {v9}, Lcom/native/client/ActivityGlView;->nativeSetDiagnosticsEnabled(Z)V
    :try_end_2
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_2 .. :try_end_2} :catch_1

    .line 251
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getApplication()Landroid/app/Application;

    move-result-object v1

    check-cast v1, Lcom/native/client/NativeApplication;

    .line 252
    .local v1, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v1}, Lcom/native/client/NativeApplication;->checkShowCriticalError()Z

    move-result v9

    if-eqz v9, :cond_e

    .line 253
    const-string v9, "ActivityGlView"

    const-string v10, "Trying to create GLView after critcal error."

    invoke-static {v9, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_4

    .line 231
    .end local v1    # "app":Lcom/native/client/NativeApplication;
    :catch_0
    move-exception v2

    .line 232
    .local v2, "e":Ljava/lang/UnsatisfiedLinkError;
    :try_start_3
    const-string v9, "ActivityGlView"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Release FMOD library unavailable; trying the logging build: "

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v2}, Ljava/lang/UnsatisfiedLinkError;->getMessage()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 233
    const-string v9, "NATIVE_LIBRARIES"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "\u062a\u0639\u0630\u0651\u0631 \u062a\u062d\u0645\u064a\u0644 libfmod.so\u061b \u062a\u062c\u0631\u0628\u0629 libfmodL.so: "

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v2}, Ljava/lang/UnsatisfiedLinkError;->getMessage()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    const-string v9, "fmodL"

    invoke-static {v9}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 235
    const-string v9, "NATIVE_LIBRARIES"

    const-string v10, "\u062a\u0645 \u062a\u062d\u0645\u064a\u0644 libfmodL.so."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_7

    .line 241
    .end local v2    # "e":Ljava/lang/UnsatisfiedLinkError;
    :catch_1
    move-exception v2

    .line 242
    .restart local v2    # "e":Ljava/lang/UnsatisfiedLinkError;
    const-string v9, "ActivityGlView"

    const-string v10, "Unable to load native game libraries"

    invoke-static {v9, v10, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 243
    const-string v9, "NATIVE_LIBRARY_LOAD_FAILED"

    invoke-static {v9, v2}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 244
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u062a\u0639\u0630\u0651\u0631 \u062a\u062d\u0645\u064a\u0644 \u0645\u0643\u062a\u0628\u0627\u062a \u0627\u0644\u0645\u062d\u0631\u0643: "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v2}, Ljava/lang/UnsatisfiedLinkError;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_4

    .line 257
    .end local v2    # "e":Ljava/lang/UnsatisfiedLinkError;
    .restart local v1    # "app":Lcom/native/client/NativeApplication;
    :cond_e
    const v9, 0x7f03001c

    invoke-virtual {p0, v9}, Lcom/native/client/ActivityGlView;->setContentView(I)V

    .line 259
    iget-boolean v9, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v9, :cond_f

    .line 260
    invoke-static {p0}, Lcom/native/client/http/HttpAgent;->onCreate(Landroid/content/Context;)V

    .line 261
    :cond_f
    const-string v9, "NATIVE_SETTINGS"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "\u0628\u062f\u0621 \u062a\u0647\u064a\u0626\u0629 \u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0645\u062d\u0631\u0643 \u0648FastLog\u061b cache="

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getCacheDir()Ljava/io/File;

    move-result-object v12

    invoke-virtual {v12}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    invoke-static {}, Lcom/native/client/NativeSettings;->updateNativeSettings()V

    .line 263
    const-string v9, "NATIVE_SETTINGS"

    const-string v10, "\u0627\u0643\u062a\u0645\u0644\u062a \u062a\u0647\u064a\u0626\u0629 \u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0645\u062d\u0631\u0643 \u0648FastLog."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 265
    const v9, 0x7f0f0097

    invoke-virtual {p0, v9}, Lcom/native/client/ActivityGlView;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/RbxKeyboard;

    iput-object v9, p0, Lcom/native/client/ActivityGlView;->mGlEditTextView:Lcom/native/client/RbxKeyboard;

    .line 266
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->initGlEditTextView()V

    .line 269
    const v9, 0x7f0f0095

    invoke-virtual {p0, v9}, Lcom/native/client/ActivityGlView;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/view/SurfaceView;

    iput-object v9, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    .line 270
    iput v11, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 271
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->addDiagnosticsOverlay()V

    .line 272
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->initSurfaceView()V

    .line 275
    :try_start_4
    const-string v9, "FMOD"

    const-string v10, "\u0628\u062f\u0621 \u062a\u0647\u064a\u0626\u0629 \u0648\u0627\u062c\u0647\u0629 FMOD \u0641\u064a Java."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    invoke-static {p0}, Lorg/fmod/FMOD;->init(Landroid/content/Context;)V

    .line 277
    const/4 v9, 0x1

    iput-boolean v9, p0, Lcom/native/client/ActivityGlView;->mFmodInitialized:Z

    .line 278
    const-string v9, "FMOD"

    const-string v10, "\u0627\u0643\u062a\u0645\u0644\u062a \u062a\u0647\u064a\u0626\u0629 \u0648\u0627\u062c\u0647\u0629 FMOD \u0641\u064a Java."

    invoke-static {v9, v10}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/LinkageError; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_3

    .line 291
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v9

    sput-object v9, Lcom/native/client/ActivityGlView;->mFragmentManager:Landroid/app/FragmentManager;

    goto/16 :goto_4

    .line 279
    :catch_2
    move-exception v2

    .line 280
    .local v2, "e":Ljava/lang/LinkageError;
    const-string v9, "ActivityGlView"

    const-string v10, "FMOD Java initialization failed"

    invoke-static {v9, v10, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 281
    const-string v9, "FMOD_JAVA_LINKAGE_FAILED"

    invoke-static {v9, v2}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 282
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u062a\u0639\u0630\u0651\u0631\u062a \u062a\u0647\u064a\u0626\u0629 \u0645\u0643\u062a\u0628\u0629 FMOD: "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v2}, Ljava/lang/LinkageError;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_4

    .line 284
    .end local v2    # "e":Ljava/lang/LinkageError;
    :catch_3
    move-exception v2

    .line 285
    .local v2, "e":Ljava/lang/RuntimeException;
    const-string v9, "ActivityGlView"

    const-string v10, "FMOD Java initialization failed"

    invoke-static {v9, v10, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 286
    const-string v9, "FMOD_JAVA_INIT_FAILED"

    invoke-static {v9, v2}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 287
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u062a\u0639\u0630\u0651\u0631\u062a \u062a\u0647\u064a\u0626\u0629 \u0645\u0643\u062a\u0628\u0629 FMOD: "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v2}, Ljava/lang/RuntimeException;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {p0, v9}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_4
.end method

.method protected onDestroy()V
    .locals 5

    .prologue
    const/4 v4, 0x1

    .line 296
    const-string v1, "GL_ACTIVITY"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "onDestroy; startupAborted="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-boolean v3, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", surfaceState="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v3, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", gameStartAttempted="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-boolean v3, p0, Lcom/native/client/ActivityGlView;->mGameStartAttempted:Z

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-eqz v1, :cond_0

    .line 299
    const-string v1, "ActivityGlView"

    const-string v2, "*** Trying to Destroy twice. ***"

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 332
    :goto_0
    return-void

    .line 302
    :cond_0
    iput-boolean v4, p0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    .line 304
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v1, :cond_1

    .line 305
    invoke-direct {p0, v4}, Lcom/native/client/ActivityGlView;->doCrashGuardTeardown(Z)V

    .line 306
    :cond_1
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mFmodInitialized:Z

    if-eqz v1, :cond_2

    .line 308
    :try_start_0
    invoke-static {}, Lorg/fmod/FMOD;->close()V
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0

    .line 314
    :cond_2
    :goto_1
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-nez v1, :cond_4

    .line 315
    sget-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    if-ne v1, p0, :cond_3

    .line 316
    const/4 v1, 0x0

    sput-object v1, Lcom/native/client/ActivityGlView;->mSingleton:Lcom/native/client/ActivityGlView;

    .line 318
    :cond_3
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onDestroy()V

    goto :goto_0

    .line 309
    :catch_0
    move-exception v0

    .line 310
    .local v0, "e":Ljava/lang/LinkageError;
    const-string v1, "ActivityGlView"

    const-string v2, "FMOD close failed"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1

    .line 323
    .end local v0    # "e":Ljava/lang/LinkageError;
    :cond_4
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v1, :cond_5

    .line 324
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/gms/analytics/GoogleAnalytics;->dispatchLocalHits()V

    .line 326
    :cond_5
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mDifferentProcess:Z

    if-eqz v1, :cond_6

    .line 328
    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    goto :goto_0

    .line 330
    :cond_6
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onDestroy()V

    goto :goto_0
.end method

.method public onLowMemory()V
    .locals 2

    .prologue
    .line 436
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onLowMemory()V

    .line 437
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-eqz v0, :cond_1

    .line 443
    :cond_0
    :goto_0
    return-void

    .line 440
    :cond_1
    iget v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    .line 441
    invoke-static {}, Lcom/native/client/ActivityGlView;->nativeOnLowMemory()V

    goto :goto_0
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2
    .param p1, "intent"    # Landroid/content/Intent;

    .prologue
    .line 447
    const-string v0, "ActivityGlView"

    const-string v1, "onNewIntent called"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 448
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 449
    return-void
.end method

.method protected onPause()V
    .locals 2

    .prologue
    .line 412
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    .line 413
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    if-eqz v0, :cond_0

    .line 414
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayUpdater:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 416
    :cond_0
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onPause()V

    .line 417
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-eqz v0, :cond_2

    .line 421
    :cond_1
    :goto_0
    return-void

    .line 419
    :cond_2
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v0, :cond_1

    .line 420
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/native/client/http/HttpAgent;->onPause(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_0
.end method

.method protected onResume()V
    .locals 3

    .prologue
    .line 379
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onResume()V

    .line 380
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 381
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    .line 382
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    invoke-static {p0, v1}, Lcom/native/client/StartupDiagnostics;->attach(Landroid/content/Context;Z)V

    .line 383
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mPendingStartupError:Ljava/lang/String;

    if-eqz v1, :cond_1

    .line 384
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mPendingStartupError:Ljava/lang/String;

    .line 385
    .local v0, "message":Ljava/lang/String;
    const/4 v1, 0x0

    iput-object v1, p0, Lcom/native/client/ActivityGlView;->mPendingStartupError:Ljava/lang/String;

    .line 386
    invoke-direct {p0, v0}, Lcom/native/client/ActivityGlView;->showStartupError(Ljava/lang/String;)V

    .line 408
    .end local v0    # "message":Ljava/lang/String;
    :cond_0
    :goto_0
    return-void

    .line 389
    :cond_1
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-nez v1, :cond_0

    .line 391
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mOfflineDemo:Z

    if-nez v1, :cond_2

    .line 392
    const-string v1, "ActivityGlView"

    invoke-static {v1}, Lcom/native/client/Utils;->sendAnalyticsScreen(Ljava/lang/String;)V

    .line 393
    invoke-static {}, Lcom/native/client/http/HttpAgent;->onResume()V

    .line 398
    :cond_2
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/ActivityGlView;->runnerExit:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 400
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    if-eqz v1, :cond_3

    .line 401
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/native/client/InputListener;->startSensorListening(Z)V

    .line 403
    :cond_3
    iget-boolean v1, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsEnabled:Z

    if-eqz v1, :cond_4

    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    if-eqz v1, :cond_4

    .line 404
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayUpdater:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 405
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v2, p0, Lcom/native/client/ActivityGlView;->mDiagnosticsOverlayUpdater:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 407
    :cond_4
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->tryStartGameIfReady()V

    goto :goto_0
.end method

.method protected onStart()V
    .locals 2

    .prologue
    .line 336
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onStart()V

    .line 337
    const-string v0, "ActivityGlView"

    const-string v1, "onStart"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 339
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-eqz v0, :cond_1

    .line 343
    :cond_0
    :goto_0
    return-void

    .line 342
    :cond_1
    const/4 v0, 0x1

    invoke-static {v0}, Lcom/native/client/NativeSettings;->enableNDKProfiler(Z)V

    goto :goto_0
.end method

.method protected onStop()V
    .locals 5

    .prologue
    const/4 v4, 0x2

    const/4 v1, 0x0

    .line 354
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onStop()V

    .line 355
    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mActivityResumed:Z

    .line 357
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mNativeLibrariesLoaded:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-eqz v0, :cond_1

    .line 375
    :cond_0
    :goto_0
    return-void

    .line 360
    :cond_1
    invoke-static {v1}, Lcom/native/client/NativeSettings;->enableNDKProfiler(Z)V

    .line 362
    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mAllowPauseResume:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    if-nez v0, :cond_2

    .line 363
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mUIThreadHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/native/client/ActivityGlView;->runnerExit:Ljava/lang/Runnable;

    const-wide/16 v2, 0x7530

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 365
    :cond_2
    iget v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-ge v0, v4, :cond_4

    .line 366
    const/4 v0, 0x4

    iput v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 372
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    if-eqz v0, :cond_0

    .line 373
    iget-object v0, p0, Lcom/native/client/ActivityGlView;->mInputListener:Lcom/native/client/InputListener;

    invoke-virtual {v0}, Lcom/native/client/InputListener;->stopSensorListening()V

    goto :goto_0

    .line 367
    :cond_4
    iget v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-ne v0, v4, :cond_3

    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->allowPauseResume()Z

    move-result v0

    if-nez v0, :cond_3

    .line 368
    const/4 v0, 0x3

    iput v0, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    goto :goto_1
.end method

.method protected startGame()V
    .locals 17

    .prologue
    .line 661
    move-object/from16 v0, p0

    iget-boolean v14, v0, Lcom/native/client/ActivityGlView;->mAssetPreparationStarted:Z

    if-nez v14, :cond_0

    move-object/from16 v0, p0

    iget-boolean v14, v0, Lcom/native/client/ActivityGlView;->mStartupAborted:Z

    if-nez v14, :cond_0

    move-object/from16 v0, p0

    iget-boolean v14, v0, Lcom/native/client/ActivityGlView;->mAlreadyDestroyed:Z

    if-nez v14, :cond_0

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->isFinishing()Z

    move-result v14

    if-eqz v14, :cond_1

    .line 779
    :cond_0
    :goto_0
    return-void

    .line 664
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->getApplication()Landroid/app/Application;

    move-result-object v2

    check-cast v2, Lcom/native/client/NativeApplication;

    .line 665
    .local v2, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v2}, Lcom/native/client/NativeApplication;->checkShowCriticalError()Z

    move-result v14

    if-eqz v14, :cond_2

    .line 666
    const-string v14, "ActivityGlView"

    const-string v15, "Trying to create GL surface after critcal error."

    invoke-static {v14, v15}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 667
    const-string v14, "\u0623\u0648\u0642\u0641 \u0627\u0644\u062a\u0637\u0628\u064a\u0642 \u062a\u0647\u064a\u0626\u0629 \u0627\u0644\u0645\u062d\u0631\u0643 \u0628\u0633\u0628\u0628 \u062e\u0637\u0623 \u062d\u0631\u062c \u0633\u0627\u0628\u0642."

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto :goto_0

    .line 671
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->getIntent()Landroid/content/Intent;

    move-result-object v6

    .line 672
    .local v6, "intent":Landroid/content/Intent;
    if-nez v6, :cond_3

    .line 673
    const-string v14, "\u062a\u0639\u0630\u0651\u0631 \u0628\u062f\u0621 \u0627\u0644\u0644\u0639\u0628\u0629: \u0628\u064a\u0627\u0646\u0627\u062a \u0627\u0644\u062a\u0634\u063a\u064a\u0644 \u063a\u064a\u0631 \u0645\u0648\u062c\u0648\u062f\u0629."

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto :goto_0

    .line 677
    :cond_3
    const-string v14, "native_placeId"

    const/4 v15, 0x0

    invoke-virtual {v6, v14, v15}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v10

    .line 678
    .local v10, "placeId":I
    const-string v14, "native_userId"

    const/4 v15, 0x0

    invoke-virtual {v6, v14, v15}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v13

    .line 679
    .local v13, "userId":I
    const-string v14, "native_accessCode"

    invoke-virtual {v6, v14}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 680
    .local v1, "accessCode":Ljava/lang/String;
    const-string v14, "native_gameId"

    invoke-virtual {v6, v14}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 681
    .local v5, "gameId":Ljava/lang/String;
    const-string v14, "native_local_place_path"

    invoke-virtual {v6, v14}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 682
    .local v9, "localPlacePath":Ljava/lang/String;
    const-string v14, "native_local_model_path"

    invoke-virtual {v6, v14}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 683
    .local v8, "localModelPath":Ljava/lang/String;
    const-string v14, "native_joinRequestType"

    const/4 v15, -0x1

    invoke-virtual {v6, v14, v15}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v7

    .line 684
    .local v7, "joinRequestType":I
    if-nez v1, :cond_4

    const-string v1, ""

    .line 685
    :cond_4
    if-nez v5, :cond_5

    const-string v5, ""

    .line 686
    :cond_5
    if-nez v9, :cond_6

    const-string v9, ""

    .line 687
    :cond_6
    if-nez v8, :cond_7

    const-string v8, ""

    .line 689
    :cond_7
    const-string v14, "ActivityGlView"

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v16, "Starting place "

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v15

    const-string v16, " with local path "

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    const-string v16, " and local model "

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 691
    const-string v14, "GAME_START"

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v16, "\u0628\u062f\u0623 \u062a\u062c\u0647\u064a\u0632 \u0627\u0644\u0645\u062d\u0631\u0643\u061b placeId="

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v15

    const-string v16, ", joinRequestType="

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v15

    const-string v16, ", localPlace="

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    const-string v16, ", localModel="

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 694
    move-object/from16 v0, p0

    iput v10, v0, Lcom/native/client/ActivityGlView;->mStartupPlaceId:I

    .line 695
    move-object/from16 v0, p0

    iput v13, v0, Lcom/native/client/ActivityGlView;->mStartupUserId:I

    .line 696
    move-object/from16 v0, p0

    iput-object v1, v0, Lcom/native/client/ActivityGlView;->mStartupAccessCode:Ljava/lang/String;

    .line 697
    move-object/from16 v0, p0

    iput-object v5, v0, Lcom/native/client/ActivityGlView;->mStartupGameId:Ljava/lang/String;

    .line 698
    move-object/from16 v0, p0

    iput-object v9, v0, Lcom/native/client/ActivityGlView;->mStartupLocalPlacePath:Ljava/lang/String;

    .line 699
    move-object/from16 v0, p0

    iput-object v8, v0, Lcom/native/client/ActivityGlView;->mStartupLocalModelPath:Ljava/lang/String;

    .line 700
    move-object/from16 v0, p0

    iput v7, v0, Lcom/native/client/ActivityGlView;->mStartupJoinRequestType:I

    .line 701
    const/4 v14, 0x1

    move-object/from16 v0, p0

    iput-boolean v14, v0, Lcom/native/client/ActivityGlView;->mAssetPreparationStarted:Z

    .line 703
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityGlView;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    .line 704
    .local v3, "applicationContext":Landroid/content/Context;
    move-object v12, v9

    .line 705
    .local v12, "requestedLocalPlacePath":Ljava/lang/String;
    move-object v11, v8

    .line 707
    .local v11, "requestedLocalModelPath":Ljava/lang/String;
    :try_start_0
    new-instance v14, Ljava/lang/Thread;

    new-instance v15, Lcom/native/client/ActivityGlView$5;

    move-object/from16 v0, p0

    invoke-direct {v15, v0, v3, v12, v11}, Lcom/native/client/ActivityGlView$5;-><init>(Lcom/native/client/ActivityGlView;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    const-string v16, "Native-AssetPreparation"

    invoke-direct/range {v14 .. v16}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 773
    invoke-virtual {v14}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    .line 774
    :catch_0
    move-exception v4

    .line 775
    .local v4, "e":Ljava/lang/RuntimeException;
    const-string v14, "ActivityGlView"

    const-string v15, "Unable to start asset preparation worker"

    invoke-static {v14, v15, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 776
    const-string v14, "ASSET_WORKER_START_FAILED"

    invoke-static {v14, v4}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 777
    const-string v14, "\u062a\u0639\u0630\u0651\u0631 \u0628\u062f\u0621 \u062a\u062c\u0647\u064a\u0632 \u0623\u0635\u0648\u0644 \u0627\u0644\u0644\u0639\u0628\u0629 \u0641\u064a \u0627\u0644\u062e\u0644\u0641\u064a\u0629. \u0623\u0639\u062f \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0644\u0639\u0628\u0629 \u0648\u062d\u0627\u0648\u0644 \u0645\u062c\u062f\u062f\u064b\u0627."

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto/16 :goto_0
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 3
    .param p1, "holder"    # Landroid/view/SurfaceHolder;
    .param p2, "format"    # I
    .param p3, "w"    # I
    .param p4, "h"    # I

    .prologue
    .line 591
    const-string v0, "SURFACE"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "surfaceChanged format="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", size="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 592
    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 7
    .param p1, "holder"    # Landroid/view/SurfaceHolder;

    .prologue
    const/4 v6, 0x4

    const/4 v5, 0x1

    .line 595
    iput-boolean v5, p0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    .line 596
    const-string v2, "SURFACE"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "surfaceCreated; valid="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/Surface;->isValid()Z

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ", size="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    .line 597
    invoke-virtual {v4}, Landroid/view/SurfaceView;->getWidth()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "x"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v4}, Landroid/view/SurfaceView;->getHeight()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ", state="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget v4, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 596
    invoke-static {v2, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 599
    iget v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-eqz v2, :cond_0

    iget v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-eq v2, v6, :cond_0

    iget v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-ne v2, v5, :cond_2

    .line 601
    :cond_0
    iput v5, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 602
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->startGame()V

    .line 603
    invoke-direct {p0}, Lcom/native/client/ActivityGlView;->tryStartGameIfReady()V

    .line 619
    :cond_1
    :goto_0
    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/native/client/ActivityGlView;->mPausedForDialog:Z

    .line 620
    :goto_1
    return-void

    .line 604
    :cond_2
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->allowPauseResume()Z

    move-result v2

    if-eqz v2, :cond_1

    iget v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 605
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    .line 606
    .local v0, "metrics":Landroid/util/DisplayMetrics;
    const-string v2, "ActivityGlView"

    const-string v3, "*** nativeStartUpGraphics ***"

    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 607
    iget-object v2, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v2}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v1

    .line 609
    .local v1, "surface":Landroid/view/Surface;
    iget v2, v0, Landroid/util/DisplayMetrics;->density:F

    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-static {v1, v2, v3}, Lcom/native/client/ActivityGlView;->nativeStartUpGraphics(Landroid/view/Surface;FLjava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    .line 610
    const-string v2, "RENDERER_RESUME"

    const-string v3, "nativeStartUpGraphics returned false."

    invoke-static {v2, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 611
    iput v6, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    .line 612
    const-string v2, "\u062a\u0639\u0630\u0651\u0631\u062a \u0627\u0633\u062a\u0639\u0627\u062f\u0629 \u0633\u0637\u062d \u0627\u0644\u0631\u0633\u0648\u0645\u064a\u0627\u062a\u061b \u0623\u0648\u0642\u0641 \u0627\u0644\u062a\u0637\u0628\u064a\u0642 \u0627\u0644\u0639\u0631\u0636 \u0628\u062f\u0644 \u0625\u0628\u0642\u0627\u0621 \u0634\u0627\u0634\u0629 \u0633\u0648\u062f\u0627\u0621."

    invoke-direct {p0, v2}, Lcom/native/client/ActivityGlView;->abortStartup(Ljava/lang/String;)V

    goto :goto_1

    .line 615
    :cond_3
    const-string v2, "RENDERER_RESUME"

    const-string v3, "\u0627\u0643\u062a\u0645\u0644\u062a \u0625\u0639\u0627\u062f\u0629 \u062a\u0647\u064a\u0626\u0629 \u0627\u0644\u0631\u0633\u0648\u0645\u064a\u0627\u062a."

    invoke-static {v2, v3}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 4
    .param p1, "holder"    # Landroid/view/SurfaceHolder;

    .prologue
    const/4 v3, 0x4

    .line 623
    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceReady:Z

    .line 624
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->getApplication()Landroid/app/Application;

    move-result-object v0

    check-cast v0, Lcom/native/client/NativeApplication;

    .line 625
    .local v0, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->checkShowCriticalError()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 626
    const-string v1, "ActivityGlView"

    const-string v2, "Trying to shut down GL surface after critcal error."

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 655
    :cond_0
    :goto_0
    return-void

    .line 630
    :cond_1
    iget v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-eqz v1, :cond_2

    iget v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    iget v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    if-ne v1, v3, :cond_3

    .line 632
    :cond_2
    const-string v1, "SURFACE"

    const-string v2, "surfaceDestroyed \u0642\u0628\u0644 \u0625\u0646\u0634\u0627\u0621 \u0627\u0644\u0645\u062d\u0631\u0643\u061b \u0633\u064a\u062a\u0645 \u0627\u0646\u062a\u0638\u0627\u0631 \u0633\u0637\u062d \u0635\u0627\u0644\u062d."

    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 635
    iput v3, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    goto :goto_0

    .line 639
    :cond_3
    iget v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v2, 0x2

    if-eq v1, v2, :cond_4

    iget v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    .line 644
    :cond_4
    invoke-virtual {p0}, Lcom/native/client/ActivityGlView;->allowPauseResume()Z

    move-result v1

    if-eqz v1, :cond_5

    .line 645
    const-string v1, "ActivityGlView"

    const-string v2, "*** nativeShutDownGraphics ***"

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 646
    const-string v1, "RENDERER_PAUSE"

    const-string v2, "\u0627\u0633\u062a\u062f\u0639\u0627\u0621 nativeShutDownGraphics."

    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 647
    iget-object v1, p0, Lcom/native/client/ActivityGlView;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v1

    invoke-interface {v1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/ActivityGlView;->nativeShutDownGraphics(Landroid/view/Surface;)V

    goto :goto_0

    .line 649
    :cond_5
    const-string v1, "ActivityGlView"

    const-string v2, ">>> Calling nativeStopGame"

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 650
    invoke-static {}, Lcom/native/client/ActivityGlView;->nativeStopGame()V

    .line 651
    const-string v1, "ActivityGlView"

    const-string v2, "<<< Returned from nativeStopGame"

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 653
    iput v3, p0, Lcom/native/client/ActivityGlView;->mSurfaceState:I

    goto :goto_0
.end method
