.class public Lcom/native/client/Utils;
.super Ljava/lang/Object;
.source "Utils.java"


# static fields
.field public static final CRASH_GUARD:Ljava/lang/String; = "crash_guard"

.field public static final CRASH_GUARD_CHANNEL:Ljava/lang/String; = "MTBF_CRASH_GUARD_3"

.field public static final CRASH_GUARD_OK:Ljava/lang/String; = "crash_guard_ok"

.field private static final TAG:Ljava/lang/String; = "native.utils"

.field public static mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

.field private static mExclusiveDialog:Landroid/app/AlertDialog;

.field private static mExclusiveDialogContext:I

.field private static mRateMeMaybe:Lcom/native/client/RateMeMaybe;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 71
    sput-object v1, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    .line 72
    const/4 v0, 0x0

    sput v0, Lcom/native/client/Utils;->mExclusiveDialogContext:I

    .line 73
    sput-object v1, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static DoProtocolRegistrationCheck(Landroid/content/Intent;Lcom/native/client/ProtocolLaunchCheckHandler;)V
    .locals 5
    .param p0, "incomingIntent"    # Landroid/content/Intent;
    .param p1, "handler"    # Lcom/native/client/ProtocolLaunchCheckHandler;

    .prologue
    .line 704
    const-string v2, "native.utils"

    const-string v3, "in DoProtocolRegistrationCheck"

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 705
    if-nez p1, :cond_1

    .line 706
    const-string v2, "native.utils"

    const-string v3, "Can\'t run ProtocolRegistrationCheck without a ProtocolCheckHandler!"

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 728
    :cond_0
    :goto_0
    return-void

    .line 709
    :cond_1
    if-nez p0, :cond_2

    .line 711
    const-string v2, "native.utils"

    const-string v3, "Launching Web View Activity without Intent."

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 715
    :cond_2
    invoke-virtual {p0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    const-string v3, "android.intent.action.VIEW"

    if-ne v2, v3, :cond_3

    .line 717
    const-string v2, "protocolLaunch"

    invoke-static {v2}, Lcom/native/client/RbxAnalytics;->fireAppLaunch(Ljava/lang/String;)V

    .line 718
    invoke-virtual {p0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object v1

    .line 719
    .local v1, "str":Ljava/lang/String;
    const-string v2, "nativemobile://"

    const-string v3, ""

    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "placeID="

    const-string v4, ""

    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    .line 720
    .local v0, "placeID":Ljava/lang/String;
    const-string v2, "native.utils"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Launching from Protocol, Place ID: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 722
    const-string v2, "nativemobile://\\??(placeID=)?(\\d+)"

    invoke-virtual {v1, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 723
    invoke-interface {p1, v0}, Lcom/native/client/ProtocolLaunchCheckHandler;->onParseFinished(Ljava/lang/String;)V

    goto :goto_0

    .line 726
    .end local v0    # "placeID":Ljava/lang/String;
    .end local v1    # "str":Ljava/lang/String;
    :cond_3
    const-string v2, ""

    invoke-interface {p1, v2}, Lcom/native/client/ProtocolLaunchCheckHandler;->onParseFinished(Ljava/lang/String;)V

    goto :goto_0
.end method

.method static synthetic access$002(Landroid/app/AlertDialog;)Landroid/app/AlertDialog;
    .locals 0
    .param p0, "x0"    # Landroid/app/AlertDialog;

    .prologue
    .line 64
    sput-object p0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    return-object p0
.end method

.method static synthetic access$102(I)I
    .locals 0
    .param p0, "x0"    # I

    .prologue
    .line 64
    sput p0, Lcom/native/client/Utils;->mExclusiveDialogContext:I

    return p0
.end method

.method public static alert(I)Landroid/app/AlertDialog;
    .locals 3
    .param p0, "stringResource"    # I

    .prologue
    .line 293
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/NativeApplication;->getCurrentActivity()Lcom/native/client/NativeActivity;

    move-result-object v0

    .line 294
    .local v0, "context":Landroid/content/Context;
    if-eqz v0, :cond_0

    .line 295
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 296
    .local v1, "s":Ljava/lang/String;
    invoke-static {v1}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    move-result-object v2

    .line 298
    .end local v1    # "s":Ljava/lang/String;
    :goto_0
    return-object v2

    :cond_0
    const-string v2, "Critical error! For safety, please restart this app."

    invoke-static {v2}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    move-result-object v2

    goto :goto_0
.end method

.method protected static alert(Ljava/lang/String;)Landroid/app/AlertDialog;
    .locals 7
    .param p0, "s"    # Ljava/lang/String;

    .prologue
    const/16 v2, 0x96

    const/16 v3, 0x64

    .line 303
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v4

    invoke-virtual {v4}, Lcom/native/client/NativeApplication;->getCurrentActivity()Lcom/native/client/NativeActivity;

    move-result-object v6

    .line 305
    .local v6, "context":Landroid/content/Context;
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, v6}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 306
    .local v1, "t":Landroid/widget/TextView;
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 307
    const v4, 0x10301af

    invoke-virtual {v1, v6, v4}, Landroid/widget/TextView;->setTextAppearance(Landroid/content/Context;I)V

    .line 308
    const/high16 v4, 0x41a00000    # 20.0f

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 309
    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 311
    new-instance v4, Landroid/app/AlertDialog$Builder;

    invoke-direct {v4, v6}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .local v0, "alertDialog":Landroid/app/AlertDialog;
    move v4, v2

    move v5, v3

    .line 312
    invoke-virtual/range {v0 .. v5}, Landroid/app/AlertDialog;->setView(Landroid/view/View;IIII)V

    .line 313
    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroid/app/AlertDialog;->setCanceledOnTouchOutside(Z)V

    .line 315
    :try_start_0
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_0
    .catch Landroid/view/WindowManager$BadTokenException; {:try_start_0 .. :try_end_0} :catch_0

    .line 321
    :goto_0
    return-object v0

    .line 316
    :catch_0
    move-exception v2

    goto :goto_0
.end method

.method public static declared-synchronized alertExclusively(I)Landroid/app/AlertDialog;
    .locals 2
    .param p0, "stringResource"    # I

    .prologue
    .line 333
    const-class v1, Lcom/native/client/Utils;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    if-nez v0, :cond_0

    .line 334
    invoke-static {p0}, Lcom/native/client/Utils;->alert(I)Landroid/app/AlertDialog;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->setExclusiveDialog(Landroid/app/AlertDialog;)V

    .line 335
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 337
    :goto_0
    monitor-exit v1

    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 333
    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public static declared-synchronized alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;
    .locals 2
    .param p0, "s"    # Ljava/lang/String;

    .prologue
    .line 341
    const-class v1, Lcom/native/client/Utils;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    if-nez v0, :cond_0

    .line 342
    invoke-static {p0}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->setExclusiveDialog(Landroid/app/AlertDialog;)V

    .line 343
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 345
    :goto_0
    monitor-exit v1

    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 341
    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public static varargs declared-synchronized alertExclusivelyFormatted(I[Ljava/lang/Object;)Landroid/app/AlertDialog;
    .locals 2
    .param p0, "stringResource"    # I
    .param p1, "args"    # [Ljava/lang/Object;

    .prologue
    .line 349
    const-class v1, Lcom/native/client/Utils;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    if-nez v0, :cond_0

    .line 350
    invoke-static {p0, p1}, Lcom/native/client/Utils;->alertFormatted(I[Ljava/lang/Object;)Landroid/app/AlertDialog;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->setExclusiveDialog(Landroid/app/AlertDialog;)V

    .line 351
    sget-object v0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 353
    :goto_0
    monitor-exit v1

    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 349
    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method protected static varargs alertFormatted(I[Ljava/lang/Object;)Landroid/app/AlertDialog;
    .locals 4
    .param p0, "stringResource"    # I
    .param p1, "args"    # [Ljava/lang/Object;

    .prologue
    .line 326
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v3

    invoke-virtual {v3}, Lcom/native/client/NativeApplication;->getCurrentActivity()Lcom/native/client/NativeActivity;

    move-result-object v0

    .line 327
    .local v0, "context":Landroid/content/Context;
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 328
    .local v1, "format":Ljava/lang/String;
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 329
    .local v2, "s":Ljava/lang/String;
    invoke-static {v2}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    move-result-object v3

    return-object v3
.end method

.method public static alertIfNetworkNotConnected()Z
    .locals 2

    .prologue
    .line 367
    invoke-static {}, Lcom/native/client/Utils;->isNetworkConnected()Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v0, 0x1

    .line 368
    .local v0, "isNotConnected":Z
    :goto_0
    if-eqz v0, :cond_0

    .line 369
    const v1, 0x7f080084

    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 371
    :cond_0
    return v0

    .line 367
    .end local v0    # "isNotConnected":Z
    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static declared-synchronized alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;
    .locals 4
    .param p0, "err"    # Ljava/lang/String;

    .prologue
    .line 357
    const-class v1, Lcom/native/client/Utils;

    monitor-enter v1

    :try_start_0
    const-string v0, "UnexpectedError"

    invoke-static {v0, p0}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    const v0, 0x7f080132

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p0, v2, v3

    invoke-static {v0, v2}, Lcom/native/client/Utils;->alertFormatted(I[Ljava/lang/Object;)Landroid/app/AlertDialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-result-object v0

    monitor-exit v1

    return-object v0

    .line 357
    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method static checkForRawResource(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 4
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "name"    # Ljava/lang/String;

    .prologue
    .line 223
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "raw"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, p1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 224
    .local v0, "id":I
    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :goto_0
    return v1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0
.end method

.method public static chmod(Ljava/lang/String;I)V
    .locals 8
    .param p0, "path"    # Ljava/lang/String;
    .param p1, "mode"    # I

    .prologue
    .line 479
    :try_start_0
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 481
    .local v1, "f":Ljava/io/File;
    const-string v4, "android.os.FileUtils"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 483
    .local v2, "fileUtils":Ljava/lang/Class;
    const-string v4, "setPermissions"

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Class;

    const/4 v6, 0x0

    const-class v7, Ljava/lang/String;

    aput-object v7, v5, v6

    const/4 v6, 0x1

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v5, v6

    const/4 v6, 0x2

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v5, v6

    const/4 v6, 0x3

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v5, v6

    invoke-virtual {v2, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    .line 484
    .local v3, "setPermissions":Ljava/lang/reflect/Method;
    const/4 v4, 0x0

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v5, v6

    const/4 v6, 0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v5, v6

    const/4 v6, 0x2

    const/4 v7, -0x1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v5, v6

    const/4 v6, 0x3

    const/4 v7, -0x1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v5, v6

    invoke-virtual {v3, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 488
    .end local v1    # "f":Ljava/io/File;
    .end local v2    # "fileUtils":Ljava/lang/Class;
    .end local v3    # "setPermissions":Ljava/lang/reflect/Method;
    :goto_0
    return-void

    .line 485
    :catch_0
    move-exception v0

    .line 486
    .local v0, "e":Ljava/lang/Exception;
    const-string v4, "native.utils"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "chmod: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method public static createDirectory(Ljava/io/File;)V
    .locals 0
    .param p0, "path"    # Ljava/io/File;

    .prologue
    .line 182
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 183
    return-void
.end method

.method public static doCrashGuardCheck(Z)V
    .locals 20
    .param p0, "alertIfCrashed"    # Z

    .prologue
    .line 528
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v6

    .line 530
    .local v6, "context":Landroid/content/Context;
    const/4 v14, 0x0

    .line 532
    .local v14, "wasOk":Z
    :try_start_0
    const-string v15, "crash_guard_ok"

    invoke-virtual {v6, v15}, Landroid/content/Context;->openFileInput(Ljava/lang/String;)Ljava/io/FileInputStream;

    move-result-object v8

    .line 533
    .local v8, "fis":Ljava/io/FileInputStream;
    invoke-virtual {v8}, Ljava/io/FileInputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 534
    const/4 v14, 0x1

    .line 539
    .end local v8    # "fis":Ljava/io/FileInputStream;
    :goto_0
    :try_start_1
    const-string v15, "crash_guard"

    invoke-virtual {v6, v15}, Landroid/content/Context;->openFileInput(Ljava/lang/String;)Ljava/io/FileInputStream;

    move-result-object v8

    .line 540
    .restart local v8    # "fis":Ljava/io/FileInputStream;
    const/16 v15, 0x100

    new-array v4, v15, [B

    .line 541
    .local v4, "buffer":[B
    invoke-virtual {v8, v4}, Ljava/io/FileInputStream;->read([B)I

    move-result v12

    .line 542
    .local v12, "nRead":I
    new-array v5, v12, [C

    .line 543
    .local v5, "chars":[C
    const/4 v9, 0x0

    .local v9, "i":I
    :goto_1
    if-ge v9, v12, :cond_0

    .line 544
    aget-byte v15, v4, v9

    int-to-char v15, v15

    aput-char v15, v5, v9

    .line 543
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    .line 546
    :cond_0
    invoke-static {v5}, Ljava/lang/String;->copyValueOf([C)Ljava/lang/String;

    move-result-object v13

    .line 548
    .local v13, "str":Ljava/lang/String;
    if-nez v14, :cond_1

    .line 549
    const-string v15, "native.utils"

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "*** Found Crash Guard: "

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v15 .. v16}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 552
    :cond_1
    invoke-static {v13}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v10

    .line 553
    .local v10, "milliseconds":J
    const-wide/16 v16, 0x3e8

    div-long v2, v10, v16

    .line 554
    .local v2, "bucket":J
    const-wide/16 v16, 0x0

    cmp-long v15, v2, v16

    if-lez v15, :cond_2

    .line 555
    long-to-double v0, v2

    move-wide/from16 v16, v0

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->log(D)D

    move-result-wide v16

    move-wide/from16 v0, v16

    double-to-long v2, v0

    .line 556
    const-wide/high16 v16, 0x4000000000000000L    # 2.0

    long-to-double v0, v2

    move-wide/from16 v18, v0

    invoke-static/range {v16 .. v19}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v16

    move-wide/from16 v0, v16

    double-to-long v2, v0

    .line 559
    :cond_2
    if-eqz v14, :cond_3

    .line 560
    const-string v15, "MTBF_CRASH_GUARD_3"

    const-string v16, "TimeTeardownOk"

    move-object/from16 v0, v16

    invoke-static {v15, v0, v10, v11}, Lcom/native/client/Utils;->sendTiming(Ljava/lang/String;Ljava/lang/String;J)V

    .line 561
    const-string v15, "MTBF_CRASH_GUARD_3"

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "TimeTeardownOk_"

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-static {v15, v0, v10, v11}, Lcom/native/client/Utils;->sendTiming(Ljava/lang/String;Ljava/lang/String;J)V

    .line 566
    :goto_2
    const-string v15, "MTBF_CRASH_GUARD_3"

    const-string v16, "Time"

    move-object/from16 v0, v16

    invoke-static {v15, v0, v10, v11}, Lcom/native/client/Utils;->sendTiming(Ljava/lang/String;Ljava/lang/String;J)V

    .line 568
    invoke-virtual {v8}, Ljava/io/FileInputStream;->close()V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 575
    .end local v2    # "bucket":J
    .end local v4    # "buffer":[B
    .end local v5    # "chars":[C
    .end local v8    # "fis":Ljava/io/FileInputStream;
    .end local v9    # "i":I
    .end local v10    # "milliseconds":J
    .end local v12    # "nRead":I
    .end local v13    # "str":Ljava/lang/String;
    :goto_3
    const-string v15, "crash_guard"

    invoke-virtual {v6, v15}, Landroid/content/Context;->deleteFile(Ljava/lang/String;)Z

    .line 576
    const-string v15, "crash_guard_ok"

    invoke-virtual {v6, v15}, Landroid/content/Context;->deleteFile(Ljava/lang/String;)Z

    .line 577
    return-void

    .line 563
    .restart local v2    # "bucket":J
    .restart local v4    # "buffer":[B
    .restart local v5    # "chars":[C
    .restart local v8    # "fis":Ljava/io/FileInputStream;
    .restart local v9    # "i":I
    .restart local v10    # "milliseconds":J
    .restart local v12    # "nRead":I
    .restart local v13    # "str":Ljava/lang/String;
    :cond_3
    :try_start_2
    const-string v15, "MTBF_CRASH_GUARD_3"

    const-string v16, "CrashFound"

    move-object/from16 v0, v16

    invoke-static {v15, v0, v10, v11}, Lcom/native/client/Utils;->sendTiming(Ljava/lang/String;Ljava/lang/String;J)V

    .line 564
    const-string v15, "MTBF_CRASH_GUARD_3"

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "CrashFound_"

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-static {v15, v0, v10, v11}, Lcom/native/client/Utils;->sendTiming(Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_2

    .line 569
    .end local v2    # "bucket":J
    .end local v4    # "buffer":[B
    .end local v5    # "chars":[C
    .end local v8    # "fis":Ljava/io/FileInputStream;
    .end local v9    # "i":I
    .end local v10    # "milliseconds":J
    .end local v12    # "nRead":I
    .end local v13    # "str":Ljava/lang/String;
    :catch_0
    move-exception v15

    goto :goto_3

    .line 571
    :catch_1
    move-exception v7

    .line 572
    .local v7, "e":Ljava/lang/Exception;
    const-string v15, "MTBF_CRASH_GUARD_3"

    const-string v16, "CrashFoundTimeReadFailure"

    invoke-static/range {v15 .. v16}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 535
    .end local v7    # "e":Ljava/lang/Exception;
    :catch_2
    move-exception v15

    goto/16 :goto_0
.end method

.method public static dpToPixel(F)F
    .locals 1
    .param p0, "pixel"    # F

    .prologue
    .line 617
    invoke-static {}, Lcom/native/client/Utils;->getDeviceDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, p0

    return v0
.end method

.method public static dpToPixel(I)F
    .locals 2
    .param p0, "pixel"    # I

    .prologue
    .line 613
    int-to-float v0, p0

    invoke-static {}, Lcom/native/client/Utils;->getDeviceDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    return v0
.end method

.method public static varargs format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 1
    .param p0, "format"    # Ljava/lang/String;
    .param p1, "args"    # [Ljava/lang/Object;

    .prologue
    .line 265
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v0, p0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static formatRobuxBalance(I)Ljava/lang/String;
    .locals 5
    .param p0, "bal"    # I

    .prologue
    const v4, 0xf4240

    .line 581
    const-string v0, ""

    .line 582
    .local v0, "balString":Ljava/lang/String;
    const/16 v1, 0x61

    .line 583
    .local v1, "mod":C
    const/16 v3, 0x3e8

    if-ge p0, v3, :cond_0

    .line 584
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 600
    :goto_0
    return-object v3

    .line 585
    :cond_0
    if-ge p0, v4, :cond_1

    .line 586
    const/16 v1, 0x4b

    .line 587
    rem-int/lit16 v2, p0, 0x3e8

    .line 588
    .local v2, "rem":I
    sub-int/2addr p0, v2

    .line 589
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 590
    const-string v3, "000"

    const-string v4, ""

    invoke-virtual {v0, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    .line 600
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    const/16 v3, 0x61

    if-ne v1, v3, :cond_2

    const-string v3, ""

    :goto_2
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    .line 593
    .end local v2    # "rem":I
    :cond_1
    const/16 v1, 0x4d

    .line 594
    rem-int v2, p0, v4

    .line 595
    .restart local v2    # "rem":I
    sub-int/2addr p0, v2

    .line 596
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 597
    const-string v3, "000000"

    const-string v4, ""

    invoke-virtual {v0, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 600
    :cond_2
    const-string v3, "+"

    goto :goto_2
.end method

.method public static getCurrentActivityId(Landroid/app/Activity;)I
    .locals 1
    .param p0, "a"    # Landroid/app/Activity;

    .prologue
    .line 610
    const v0, 0x1020002

    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    return v0
.end method

.method public static getDeviceDisplayMetrics()Landroid/util/DisplayMetrics;
    .locals 1

    .prologue
    .line 605
    sget-object v0, Lcom/native/client/Utils;->mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

    if-nez v0, :cond_0

    sget-object v0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 606
    invoke-virtual {v0}, Lcom/native/client/NativeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    sput-object v0, Lcom/native/client/Utils;->mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

    .line 605
    :goto_0
    return-object v0

    .line 606
    :cond_0
    sget-object v0, Lcom/native/client/Utils;->mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

    goto :goto_0
.end method

.method public static getDeviceHasNEON()Z
    .locals 5

    .prologue
    .line 111
    const-string v2, "/proc/cpuinfo"

    invoke-static {v2}, Lcom/native/client/Utils;->readTextFile(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    .line 112
    .local v1, "lines":Ljava/util/List;, "Ljava/util/List<Ljava/lang/String;>;"
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 113
    .local v0, "line":Ljava/lang/String;
    const-string v3, "neon"

    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 114
    const/4 v2, 0x1

    .line 118
    .end local v0    # "line":Ljava/lang/String;
    :goto_0
    return v2

    .line 117
    :cond_1
    new-instance v2, Lcom/native/client/InfluxBuilderV2;

    const-string v3, "NeonNotFound"

    invoke-direct {v2, v3}, Lcom/native/client/InfluxBuilderV2;-><init>(Ljava/lang/String;)V

    const-string v3, "cpuinfo"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lcom/native/client/InfluxBuilderV2;->addField(Ljava/lang/String;Ljava/lang/Object;)Lcom/native/client/InfluxBuilderV2;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/InfluxBuilderV2;->fireReport()Lcom/native/client/InfluxBuilderV2;

    .line 118
    const/4 v2, 0x0

    goto :goto_0
.end method

.method public static getDeviceName()Ljava/lang/String;
    .locals 7

    .prologue
    .line 146
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 147
    .local v1, "manufacturer":Ljava/lang/String;
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 150
    .local v2, "model":Ljava/lang/String;
    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 151
    move-object v3, v2

    .line 156
    .local v3, "name":Ljava/lang/String;
    :goto_0
    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v0

    .line 157
    .local v0, "capital":C
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    return-object v4

    .line 153
    .end local v0    # "capital":C
    .end local v3    # "name":Ljava/lang/String;
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .restart local v3    # "name":Ljava/lang/String;
    goto :goto_0
.end method

.method public static getDeviceTotalMegabytes()I
    .locals 11

    .prologue
    const/4 v8, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    .local v4, "reader":Ljava/io/RandomAccessFile;
    const/4 v6, 0x0

    .line 82
    .local v6, "s":Ljava/lang/String;
    :try_start_0
    new-instance v5, Ljava/io/RandomAccessFile;

    const-string v9, "/proc/meminfo"

    const-string v10, "r"

    invoke-direct {v5, v9, v10}, Ljava/io/RandomAccessFile;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .end local v4    # "reader":Ljava/io/RandomAccessFile;
    .local v5, "reader":Ljava/io/RandomAccessFile;
    :try_start_1
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->readLine()Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-result-object v6

    .line 87
    :try_start_2
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v4, v5

    .line 92
    .end local v5    # "reader":Ljava/io/RandomAccessFile;
    .restart local v4    # "reader":Ljava/io/RandomAccessFile;
    :goto_0
    if-nez v6, :cond_1

    .line 107
    :cond_0
    :goto_1
    return v8

    .line 88
    .end local v4    # "reader":Ljava/io/RandomAccessFile;
    .restart local v5    # "reader":Ljava/io/RandomAccessFile;
    :catch_0
    move-exception v9

    move-object v4, v5

    .line 90
    .end local v5    # "reader":Ljava/io/RandomAccessFile;
    .restart local v4    # "reader":Ljava/io/RandomAccessFile;
    goto :goto_0

    .line 84
    :catch_1
    move-exception v9

    .line 87
    :goto_2
    :try_start_3
    invoke-virtual {v4}, Ljava/io/RandomAccessFile;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_0

    .line 88
    :catch_2
    move-exception v9

    goto :goto_0

    .line 86
    :catchall_0
    move-exception v8

    .line 87
    :goto_3
    :try_start_4
    invoke-virtual {v4}, Ljava/io/RandomAccessFile;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 90
    :goto_4
    throw v8

    .line 96
    :cond_1
    const-string v9, "\\s+"

    invoke-virtual {v6, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    .line 97
    .local v7, "tokens":[Ljava/lang/String;
    array-length v9, v7

    const/4 v10, 0x2

    if-lt v9, v10, :cond_0

    .line 101
    const-wide/16 v2, 0x0

    .line 103
    .local v2, "mb":J
    const/4 v8, 0x1

    :try_start_5
    aget-object v8, v7, v8

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 104
    .local v0, "kb":J
    const-wide/16 v8, 0x400

    div-long v2, v0, v8
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_4

    .line 107
    .end local v0    # "kb":J
    :goto_5
    long-to-int v8, v2

    goto :goto_1

    .line 88
    .end local v2    # "mb":J
    .end local v7    # "tokens":[Ljava/lang/String;
    :catch_3
    move-exception v9

    goto :goto_4

    .line 105
    .restart local v2    # "mb":J
    .restart local v7    # "tokens":[Ljava/lang/String;
    :catch_4
    move-exception v8

    goto :goto_5

    .line 86
    .end local v2    # "mb":J
    .end local v4    # "reader":Ljava/io/RandomAccessFile;
    .end local v7    # "tokens":[Ljava/lang/String;
    .restart local v5    # "reader":Ljava/io/RandomAccessFile;
    :catchall_1
    move-exception v8

    move-object v4, v5

    .end local v5    # "reader":Ljava/io/RandomAccessFile;
    .restart local v4    # "reader":Ljava/io/RandomAccessFile;
    goto :goto_3

    .line 84
    .end local v4    # "reader":Ljava/io/RandomAccessFile;
    .restart local v5    # "reader":Ljava/io/RandomAccessFile;
    :catch_5
    move-exception v9

    move-object v4, v5

    .end local v5    # "reader":Ljava/io/RandomAccessFile;
    .restart local v4    # "reader":Ljava/io/RandomAccessFile;
    goto :goto_2
.end method

.method public static getNumberAndLengthOfAuthCookies()[I
    .locals 11

    .prologue
    const/4 v10, 0x1

    const/4 v9, 0x0

    const/4 v8, -0x1

    .line 740
    const/4 v6, 0x2

    new-array v4, v6, [I

    .line 742
    .local v4, "output":[I
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v6

    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrl()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 743
    .local v0, "cookie":Ljava/lang/String;
    if-eqz v0, :cond_2

    .line 744
    const/4 v2, 0x0

    .line 745
    .local v2, "lastIndex":I
    const-string v1, ".ROBLOSECURITY"

    .line 746
    .local v1, "cookieName":Ljava/lang/String;
    :cond_0
    :goto_0
    if-eq v2, v8, :cond_1

    .line 748
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v2

    .line 750
    if-eq v2, v8, :cond_0

    .line 751
    aget v6, v4, v9

    add-int/lit8 v6, v6, 0x1

    aput v6, v4, v9

    .line 752
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    add-int/2addr v2, v6

    goto :goto_0

    .line 757
    :cond_1
    aget v6, v4, v9

    if-lez v6, :cond_2

    .line 758
    invoke-virtual {v0, v1, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v5

    .line 759
    .local v5, "start":I
    const-string v6, ";"

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v7, v5

    invoke-virtual {v0, v6, v7}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v3

    .line 760
    .local v3, "length":I
    if-eq v3, v8, :cond_3

    .line 761
    aput v3, v4, v10

    .line 769
    .end local v1    # "cookieName":Ljava/lang/String;
    .end local v2    # "lastIndex":I
    .end local v3    # "length":I
    .end local v5    # "start":I
    :cond_2
    :goto_1
    return-object v4

    .line 763
    .restart local v1    # "cookieName":Ljava/lang/String;
    .restart local v2    # "lastIndex":I
    .restart local v3    # "length":I
    .restart local v5    # "start":I
    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v6

    sub-int/2addr v6, v5

    aput v6, v4, v10

    goto :goto_1
.end method

.method public static getScreenDpSize(Landroid/content/Context;)Landroid/graphics/Point;
    .locals 4
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 138
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 139
    .local v1, "metrics":Landroid/util/DisplayMetrics;
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    .line 140
    .local v0, "dp":Landroid/graphics/Point;
    iget v2, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v2, v2

    iget v3, v1, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v2, v3

    float-to-int v2, v2

    iput v2, v0, Landroid/graphics/Point;->x:I

    .line 141
    iget v2, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v2, v2

    iget v3, v1, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v2, v3

    float-to-int v2, v2

    iput v2, v0, Landroid/graphics/Point;->y:I

    .line 142
    return-object v0
.end method

.method public static getScreenDpi(Landroid/content/Context;)Landroid/graphics/Point;
    .locals 3
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 130
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 131
    .local v1, "metrics":Landroid/util/DisplayMetrics;
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    .line 132
    .local v0, "dpi":Landroid/graphics/Point;
    iget v2, v1, Landroid/util/DisplayMetrics;->xdpi:F

    float-to-int v2, v2

    iput v2, v0, Landroid/graphics/Point;->x:I

    .line 133
    iget v2, v1, Landroid/util/DisplayMetrics;->ydpi:F

    float-to-int v2, v2

    iput v2, v0, Landroid/graphics/Point;->y:I

    .line 134
    return-object v0
.end method

.method public static getScreenSize(Landroid/content/Context;)Landroid/graphics/Point;
    .locals 4
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 122
    const-string v3, "window"

    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/WindowManager;

    .line 123
    .local v2, "wm":Landroid/view/WindowManager;
    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    .line 124
    .local v0, "display":Landroid/view/Display;
    new-instance v1, Landroid/graphics/Point;

    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 125
    .local v1, "size":Landroid/graphics/Point;
    invoke-virtual {v0, v1}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    .line 126
    return-object v1
.end method

.method public static getWebkitVersion(Landroid/content/Context;)Ljava/lang/String;
    .locals 5
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 162
    new-instance v3, Landroid/webkit/WebView;

    invoke-direct {v3, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v3

    invoke-virtual {v3}, Landroid/webkit/WebSettings;->getUserAgentString()Ljava/lang/String;

    move-result-object v2

    .line 164
    .local v2, "userAgent":Ljava/lang/String;
    const-string v3, "\\s+"

    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 165
    .local v1, "tokens":[Ljava/lang/String;
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_0
    array-length v3, v1

    if-ge v0, v3, :cond_1

    .line 166
    aget-object v3, v1, v0

    const-string v4, "AppleWebKit"

    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 167
    aget-object v3, v1, v0

    .line 170
    :goto_1
    return-object v3

    .line 165
    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 170
    :cond_1
    const-string v3, "AppleWebKit/Unknown"

    goto :goto_1
.end method

.method public static hideKeyboard(Landroid/view/View;)V
    .locals 2
    .param p0, "viewRef"    # Landroid/view/View;

    .prologue
    .line 672
    if-eqz p0, :cond_0

    .line 673
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 674
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/Utils$6;

    invoke-direct {v1, p0}, Lcom/native/client/Utils$6;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 682
    .end local v0    # "mUIThreadHandler":Landroid/os/Handler;
    :cond_0
    return-void
.end method

.method public static hideKeyboard(Landroid/view/View;Landroid/widget/EditText;)V
    .locals 2
    .param p0, "viewRef"    # Landroid/view/View;
    .param p1, "editRef"    # Landroid/widget/EditText;

    .prologue
    .line 657
    if-eqz p0, :cond_1

    if-eqz p1, :cond_1

    .line 658
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 659
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/Utils$5;

    invoke-direct {v1, p0}, Lcom/native/client/Utils$5;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 669
    .end local v0    # "mUIThreadHandler":Landroid/os/Handler;
    :cond_0
    :goto_0
    return-void

    .line 667
    :cond_1
    if-eqz p0, :cond_0

    if-nez p1, :cond_0

    .line 668
    invoke-static {p0}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    goto :goto_0
.end method

.method public static isDevicePhone(Landroid/content/Context;)Z
    .locals 2
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 175
    new-instance v0, Landroid/webkit/WebView;

    invoke-direct {v0, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/WebSettings;->getUserAgentString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Mobile"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 176
    const/4 v0, 0x1

    .line 178
    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static isNetworkConnected()Z
    .locals 3

    .prologue
    .line 269
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v1

    .line 271
    .local v1, "context":Landroid/content/Context;
    const-string v2, "connectivity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    .line 272
    .local v0, "cm":Landroid/net/ConnectivityManager;
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v2

    invoke-virtual {v2}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    :goto_0
    return v2

    :cond_0
    const/4 v2, 0x0

    goto :goto_0
.end method

.method public static killBackgroundProcesses(Landroid/content/Context;)V
    .locals 3
    .param p0, "c"    # Landroid/content/Context;

    .prologue
    .line 258
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 259
    .local v1, "packageName":Ljava/lang/String;
    const-string v2, "activity"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    .line 260
    .local v0, "activityManager":Landroid/app/ActivityManager;
    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->killBackgroundProcesses(Ljava/lang/String;)V

    .line 261
    return-void
.end method

.method static loadJson(Landroid/content/Context;I)Lorg/json/JSONObject;
    .locals 11
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "res"    # I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 228
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object v2

    .line 229
    .local v2, "is":Ljava/io/InputStream;
    new-instance v7, Ljava/io/StringWriter;

    invoke-direct {v7}, Ljava/io/StringWriter;-><init>()V

    .line 230
    .local v7, "writer":Ljava/io/Writer;
    const/16 v8, 0x400

    new-array v0, v8, [C

    .line 231
    .local v0, "buffer":[C
    const/4 v3, 0x0

    .line 233
    .local v3, "json":Lorg/json/JSONObject;
    :try_start_0
    new-instance v6, Ljava/io/BufferedReader;

    new-instance v8, Ljava/io/InputStreamReader;

    const-string v9, "UTF-8"

    invoke-direct {v8, v2, v9}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v6, v8}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 235
    .local v6, "reader":Ljava/io/Reader;
    :goto_0
    invoke-virtual {v6, v0}, Ljava/io/Reader;->read([C)I

    move-result v5

    .local v5, "n":I
    const/4 v8, -0x1

    if-eq v5, v8, :cond_0

    .line 236
    const/4 v8, 0x0

    invoke-virtual {v7, v0, v8, v5}, Ljava/io/Writer;->write([CII)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 240
    .end local v3    # "json":Lorg/json/JSONObject;
    .end local v5    # "n":I
    .end local v6    # "reader":Ljava/io/Reader;
    :catch_0
    move-exception v1

    .line 241
    .local v1, "e":Ljava/io/IOException;
    :try_start_1
    const-string v8, "native.utils"

    const-string v9, "IOException loading JSON."

    invoke-static {v8, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 242
    new-instance v8, Ljava/io/IOException;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "IOException loading JSON resource # "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 247
    .end local v1    # "e":Ljava/io/IOException;
    :catchall_0
    move-exception v8

    .line 248
    :try_start_2
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 251
    :goto_1
    throw v8

    .line 238
    .restart local v3    # "json":Lorg/json/JSONObject;
    .restart local v5    # "n":I
    .restart local v6    # "reader":Ljava/io/Reader;
    :cond_0
    :try_start_3
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 239
    .local v4, "jsonString":Ljava/lang/String;
    new-instance v3, Lorg/json/JSONObject;

    .end local v3    # "json":Lorg/json/JSONObject;
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 248
    .restart local v3    # "json":Lorg/json/JSONObject;
    :try_start_4
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 253
    :goto_2
    return-object v3

    .line 243
    .end local v3    # "json":Lorg/json/JSONObject;
    .end local v4    # "jsonString":Ljava/lang/String;
    .end local v5    # "n":I
    .end local v6    # "reader":Ljava/io/Reader;
    :catch_1
    move-exception v1

    .line 244
    .local v1, "e":Lorg/json/JSONException;
    :try_start_5
    const-string v8, "native.utils"

    const-string v9, "Cannot parse JSON."

    invoke-static {v8, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 245
    new-instance v8, Ljava/io/IOException;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "Cannot parse JSON resource # "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 249
    .end local v1    # "e":Lorg/json/JSONException;
    .restart local v3    # "json":Lorg/json/JSONObject;
    .restart local v4    # "jsonString":Ljava/lang/String;
    .restart local v5    # "n":I
    .restart local v6    # "reader":Ljava/io/Reader;
    :catch_2
    move-exception v8

    goto :goto_2

    .end local v3    # "json":Lorg/json/JSONObject;
    .end local v4    # "jsonString":Ljava/lang/String;
    .end local v5    # "n":I
    .end local v6    # "reader":Ljava/io/Reader;
    :catch_3
    move-exception v9

    goto :goto_1
.end method

.method public static makeTextViewHtml(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;)V
    .locals 14
    .param p0, "a"    # Landroid/app/Activity;
    .param p1, "tv"    # Landroid/widget/TextView;
    .param p2, "s"    # Ljava/lang/String;

    .prologue
    .line 491
    invoke-static/range {p2 .. p2}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v2

    .line 492
    .local v2, "html":Landroid/text/Spanned;
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 493
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object v9

    invoke-virtual {p1, v9}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 495
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v5

    .line 496
    .local v5, "text":Ljava/lang/CharSequence;
    instance-of v9, v5, Landroid/text/Spannable;

    if-eqz v9, :cond_1

    move-object v3, v5

    .line 497
    check-cast v3, Landroid/text/Spannable;

    .line 498
    .local v3, "sp":Landroid/text/Spannable;
    const/4 v9, 0x0

    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v10

    const-class v11, Landroid/text/style/URLSpan;

    invoke-interface {v3, v9, v10, v11}, Landroid/text/Spannable;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Landroid/text/style/URLSpan;

    .line 499
    .local v8, "urls":[Landroid/text/style/URLSpan;
    new-instance v4, Landroid/text/SpannableStringBuilder;

    invoke-direct {v4, v5}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 500
    .local v4, "style":Landroid/text/SpannableStringBuilder;
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->clearSpans()V

    .line 501
    move-object v0, p0

    .line 502
    .local v0, "activity":Landroid/app/Activity;
    array-length v10, v8

    const/4 v9, 0x0

    :goto_0
    if-ge v9, v10, :cond_0

    aget-object v6, v8, v9

    .line 503
    .local v6, "url":Landroid/text/style/URLSpan;
    move-object v7, v6

    .line 504
    .local v7, "urlFinal":Landroid/text/style/URLSpan;
    new-instance v1, Lcom/native/client/Utils$2;

    invoke-direct {v1, v7, v0}, Lcom/native/client/Utils$2;-><init>(Landroid/text/style/URLSpan;Landroid/app/Activity;)V

    .line 521
    .local v1, "click":Landroid/text/style/ClickableSpan;
    invoke-interface {v3, v6}, Landroid/text/Spannable;->getSpanStart(Ljava/lang/Object;)I

    move-result v11

    invoke-interface {v3, v6}, Landroid/text/Spannable;->getSpanEnd(Ljava/lang/Object;)I

    move-result v12

    const/16 v13, 0x21

    invoke-virtual {v4, v1, v11, v12, v13}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 502
    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    .line 523
    .end local v1    # "click":Landroid/text/style/ClickableSpan;
    .end local v6    # "url":Landroid/text/style/URLSpan;
    .end local v7    # "urlFinal":Landroid/text/style/URLSpan;
    :cond_0
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 525
    .end local v0    # "activity":Landroid/app/Activity;
    .end local v3    # "sp":Landroid/text/Spannable;
    .end local v4    # "style":Landroid/text/SpannableStringBuilder;
    .end local v8    # "urls":[Landroid/text/style/URLSpan;
    :cond_1
    return-void
.end method

.method public static onRateMeMaybe(Landroid/app/Activity;)V
    .locals 9
    .param p0, "a"    # Landroid/app/Activity;

    .prologue
    const/16 v8, 0xa

    .line 446
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    if-nez v5, :cond_0

    .line 447
    invoke-static {p0}, Lcom/native/client/RateMeMaybe;->resetData(Landroid/app/Activity;)V

    .line 448
    new-instance v5, Lcom/native/client/RateMeMaybe;

    invoke-direct {v5, p0}, Lcom/native/client/RateMeMaybe;-><init>(Landroid/app/Activity;)V

    sput-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    .line 455
    :cond_0
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    const/4 v6, 0x1

    const/4 v7, 0x2

    invoke-virtual {v5, v8, v6, v8, v7}, Lcom/native/client/RateMeMaybe;->setPromptMinimums(IIII)V

    .line 457
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/native/client/RateMeMaybe;->setHandleCancelAsNeutral(Ljava/lang/Boolean;)V

    .line 462
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f0800e6

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 463
    .local v1, "rateMeDialogTitle":Ljava/lang/String;
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f0800e5

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 464
    .local v0, "rateMeDialogMessage":Ljava/lang/String;
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f0800e9

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 465
    .local v4, "rateMeRateIt":Ljava/lang/String;
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f0800e8

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 466
    .local v3, "rateMeNotNow":Ljava/lang/String;
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f0800e7

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 468
    .local v2, "rateMeNever":Ljava/lang/String;
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5, v1}, Lcom/native/client/RateMeMaybe;->setDialogTitle(Ljava/lang/String;)V

    .line 469
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5, v0}, Lcom/native/client/RateMeMaybe;->setDialogMessage(Ljava/lang/String;)V

    .line 470
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5, v4}, Lcom/native/client/RateMeMaybe;->setPositiveBtn(Ljava/lang/String;)V

    .line 471
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5, v3}, Lcom/native/client/RateMeMaybe;->setNeutralBtn(Ljava/lang/String;)V

    .line 472
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5, v2}, Lcom/native/client/RateMeMaybe;->setNegativeBtn(Ljava/lang/String;)V

    .line 474
    sget-object v5, Lcom/native/client/Utils;->mRateMeMaybe:Lcom/native/client/RateMeMaybe;

    invoke-virtual {v5}, Lcom/native/client/RateMeMaybe;->run()V

    .line 475
    return-void
.end method

.method public static pixelToDp(F)F
    .locals 1
    .param p0, "dp"    # F

    .prologue
    .line 621
    invoke-static {}, Lcom/native/client/Utils;->getDeviceDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    div-float v0, p0, v0

    return v0
.end method

.method public static pixelToDp(I)F
    .locals 2
    .param p0, "dp"    # I

    .prologue
    .line 625
    int-to-float v0, p0

    invoke-static {}, Lcom/native/client/Utils;->getDeviceDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v0, v1

    return v0
.end method

.method static readTextFile(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .param p0, "path"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 203
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 204
    .local v3, "strings":Ljava/util/List;, "Ljava/util/List<Ljava/lang/String;>;"
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 207
    .local v1, "file":Ljava/io/File;
    :try_start_0
    new-instance v2, Ljava/util/Scanner;

    invoke-direct {v2, v1}, Ljava/util/Scanner;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 213
    .local v2, "scanner":Ljava/util/Scanner;
    :goto_0
    :try_start_1
    invoke-virtual {v2}, Ljava/util/Scanner;->hasNextLine()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 214
    invoke-virtual {v2}, Ljava/util/Scanner;->nextLine()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    .line 217
    :catchall_0
    move-exception v4

    invoke-virtual {v2}, Ljava/util/Scanner;->close()V

    .line 218
    throw v4

    .line 208
    .end local v2    # "scanner":Ljava/util/Scanner;
    :catch_0
    move-exception v0

    .line 219
    :goto_1
    return-object v3

    .line 217
    .restart local v2    # "scanner":Ljava/util/Scanner;
    :cond_0
    invoke-virtual {v2}, Ljava/util/Scanner;->close()V

    goto :goto_1
.end method

.method public static sanitizeEmailAddress(Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .param p0, "email"    # Ljava/lang/String;

    .prologue
    .line 685
    if-nez p0, :cond_0

    .line 686
    const-string v4, ""

    .line 698
    :goto_0
    return-object v4

    .line 688
    :cond_0
    const-string v4, "@"

    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    .line 689
    .local v2, "pos":I
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 690
    .local v1, "newEm":Ljava/lang/StringBuilder;
    const/4 v4, -0x1

    if-eq v2, v4, :cond_2

    .line 691
    const/4 v4, 0x0

    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    .line 692
    .local v3, "sub":Ljava/lang/String;
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v0, v4, :cond_1

    .line 693
    const-string v4, "*"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 692
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 695
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 698
    .end local v0    # "i":I
    .end local v3    # "sub":Ljava/lang/String;
    :cond_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_0
.end method

.method public static sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7
    .param p0, "category"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;

    .prologue
    const/4 v4, 0x0

    .line 375
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableGoogleAnalyticsChange()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 376
    invoke-static {p0, p1, v4, v4}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    .line 388
    :cond_0
    :goto_0
    return-void

    .line 378
    :cond_1
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v0

    .line 379
    .local v0, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->isGooglePlayServicesAvailable()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 380
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->getAndroidTracker()Lcom/google/android/gms/analytics/Tracker;

    move-result-object v2

    .line 382
    .local v2, "t":Lcom/google/android/gms/analytics/Tracker;
    new-instance v3, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    invoke-direct {v3}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;-><init>()V

    invoke-virtual {v3, p0}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setAction(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v1

    .line 383
    .local v1, "eb":Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;
    invoke-virtual {v1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->build()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V

    .line 385
    const-string v3, "native.utils"

    const-string v4, "sendAnalytics: %s %s"

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object p0, v5, v6

    const/4 v6, 0x1

    aput-object p1, v5, v6

    invoke-static {v4, v5}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method public static sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 1
    .param p0, "category"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "value"    # Ljava/lang/Long;

    .prologue
    .line 395
    const/4 v0, 0x0

    invoke-static {p0, p1, v0, p2}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    .line 396
    return-void
.end method

.method public static sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p0, "category"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "label"    # Ljava/lang/String;

    .prologue
    .line 391
    const/4 v0, 0x0

    invoke-static {p0, p1, p2, v0}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    .line 392
    return-void
.end method

.method public static sendAnalytics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 8
    .param p0, "category"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "label"    # Ljava/lang/String;
    .param p3, "value"    # Ljava/lang/Long;

    .prologue
    .line 400
    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 421
    :cond_1
    :goto_0
    return-void

    .line 402
    :cond_2
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v0

    .line 403
    .local v0, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->isGooglePlayServicesAvailable()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 404
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->getAndroidTracker()Lcom/google/android/gms/analytics/Tracker;

    move-result-object v2

    .line 406
    .local v2, "t":Lcom/google/android/gms/analytics/Tracker;
    new-instance v3, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    invoke-direct {v3}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;-><init>()V

    invoke-virtual {v3, p0}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setAction(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v1

    .line 407
    .local v1, "eb":Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_3

    .line 408
    invoke-virtual {v1, p2}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setLabel(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    .line 411
    :goto_1
    if-eqz p3, :cond_4

    .line 412
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v1, v4, v5}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setValue(J)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    .line 416
    :goto_2
    invoke-virtual {v1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->build()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V

    .line 419
    const-string v3, "native.utils"

    const-string v4, "sendAnalytics: %s %s %s %s"

    const/4 v5, 0x4

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object p0, v5, v6

    const/4 v6, 0x1

    aput-object p1, v5, v6

    const/4 v6, 0x2

    aput-object p2, v5, v6

    const/4 v6, 0x3

    invoke-virtual {p3}, Ljava/lang/Long;->toString()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v5, v6

    invoke-static {v4, v5}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 410
    :cond_3
    const-string p2, "NO_LABEL"

    goto :goto_1

    .line 414
    :cond_4
    const-wide/16 v4, 0x0

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    goto :goto_2
.end method

.method public static sendAnalyticsScreen(Ljava/lang/String;)V
    .locals 4
    .param p0, "category"    # Ljava/lang/String;

    .prologue
    .line 437
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v0

    .line 438
    .local v0, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->isGooglePlayServicesAvailable()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 439
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->getAndroidTracker()Lcom/google/android/gms/analytics/Tracker;

    move-result-object v1

    .line 440
    .local v1, "t":Lcom/google/android/gms/analytics/Tracker;
    invoke-virtual {v1, p0}, Lcom/google/android/gms/analytics/Tracker;->setScreenName(Ljava/lang/String;)V

    .line 441
    new-instance v2, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    invoke-direct {v2}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;-><init>()V

    invoke-virtual {v2, p0}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v2

    const-string v3, "ScreenView"

    invoke-virtual {v2, v3}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setAction(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->build()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V

    .line 443
    .end local v1    # "t":Lcom/google/android/gms/analytics/Tracker;
    :cond_0
    return-void
.end method

.method public static sendTiming(Ljava/lang/String;Ljava/lang/String;J)V
    .locals 10
    .param p0, "category"    # Ljava/lang/String;
    .param p1, "action"    # Ljava/lang/String;
    .param p2, "milliseconds"    # J

    .prologue
    const-wide/16 v8, 0x3e8

    .line 424
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v0

    .line 425
    .local v0, "app":Lcom/native/client/NativeApplication;
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->isGooglePlayServicesAvailable()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 426
    invoke-virtual {v0}, Lcom/native/client/NativeApplication;->getAndroidTracker()Lcom/google/android/gms/analytics/Tracker;

    move-result-object v2

    .line 428
    .local v2, "t":Lcom/google/android/gms/analytics/Tracker;
    new-instance v3, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    invoke-direct {v3}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;-><init>()V

    invoke-virtual {v3, p0}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v3

    invoke-virtual {v3, p1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setAction(Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    move-result-object v1

    .line 429
    .local v1, "eb":Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;
    div-long v4, p2, v8

    invoke-virtual {v1, v4, v5}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->setValue(J)Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;

    .line 430
    invoke-virtual {v1}, Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;->build()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V

    .line 432
    const-string v3, "native.utils"

    const-string v4, "sendTiming: %s %s %d"

    const/4 v5, 0x3

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object p0, v5, v6

    const/4 v6, 0x1

    aput-object p1, v5, v6

    const/4 v6, 0x2

    div-long v8, p2, v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    aput-object v7, v5, v6

    invoke-static {v4, v5}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 434
    .end local v1    # "eb":Lcom/google/android/gms/analytics/HitBuilders$EventBuilder;
    .end local v2    # "t":Lcom/google/android/gms/analytics/Tracker;
    :cond_0
    return-void
.end method

.method public static declared-synchronized sendUnexpectedError(Ljava/lang/String;)V
    .locals 2
    .param p0, "err"    # Ljava/lang/String;

    .prologue
    .line 362
    const-class v1, Lcom/native/client/Utils;

    monitor-enter v1

    :try_start_0
    const-string v0, "UnexpectedErrorSilent"

    invoke-static {v0, p0}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 363
    monitor-exit v1

    return-void

    .line 362
    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method private static setExclusiveDialog(Landroid/app/AlertDialog;)V
    .locals 3
    .param p0, "alertDialog"    # Landroid/app/AlertDialog;

    .prologue
    .line 276
    invoke-static {}, Lcom/native/client/NativeApplication;->getInstance()Lcom/native/client/NativeApplication;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/NativeApplication;->getCurrentActivity()Lcom/native/client/NativeActivity;

    move-result-object v0

    .line 277
    .local v0, "context":Landroid/content/Context;
    if-eqz v0, :cond_0

    .line 278
    sput-object p0, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    .line 279
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    sput v1, Lcom/native/client/Utils;->mExclusiveDialogContext:I

    .line 280
    sget-object v1, Lcom/native/client/Utils;->mExclusiveDialog:Landroid/app/AlertDialog;

    new-instance v2, Lcom/native/client/Utils$1;

    invoke-direct {v2}, Lcom/native/client/Utils$1;-><init>()V

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 288
    :cond_0
    return-void
.end method

.method public static showKeyboard(Landroid/view/View;)V
    .locals 2
    .param p0, "viewRef"    # Landroid/view/View;

    .prologue
    .line 644
    if-eqz p0, :cond_0

    .line 645
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 646
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/Utils$4;

    invoke-direct {v1, p0}, Lcom/native/client/Utils$4;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 654
    .end local v0    # "mUIThreadHandler":Landroid/os/Handler;
    :cond_0
    return-void
.end method

.method public static showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V
    .locals 2
    .param p0, "viewRef"    # Landroid/view/View;
    .param p1, "editRef"    # Landroid/widget/EditText;

    .prologue
    .line 629
    if-eqz p0, :cond_1

    if-eqz p1, :cond_1

    .line 630
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 631
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/Utils$3;

    invoke-direct {v1, p0, p1}, Lcom/native/client/Utils$3;-><init>(Landroid/view/View;Landroid/widget/EditText;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 641
    .end local v0    # "mUIThreadHandler":Landroid/os/Handler;
    :cond_0
    :goto_0
    return-void

    .line 639
    :cond_1
    if-eqz p0, :cond_0

    if-nez p1, :cond_0

    .line 640
    invoke-static {p0}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;)V

    goto :goto_0
.end method

.method public static stripSubDomain(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .param p0, "domain"    # Ljava/lang/String;

    .prologue
    .line 731
    const-string v0, "m."

    const-string v1, ""

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    .line 732
    const-string v0, "www."

    const-string v1, ""

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    .line 733
    const-string v0, "api."

    const-string v1, ""

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    .line 734
    const-string v0, "web."

    const-string v1, ""

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    .line 736
    return-object p0
.end method

.method public static writeToFile(Ljava/io/File;Ljava/lang/String;)V
    .locals 6
    .param p0, "path"    # Ljava/io/File;
    .param p1, "data"    # Ljava/lang/String;

    .prologue
    .line 186
    const/4 v1, 0x0

    .line 188
    .local v1, "writer":Ljava/io/BufferedWriter;
    :try_start_0
    new-instance v2, Ljava/io/BufferedWriter;

    new-instance v3, Ljava/io/FileWriter;

    invoke-direct {v3, p0}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    invoke-direct {v2, v3}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    .end local v1    # "writer":Ljava/io/BufferedWriter;
    .local v2, "writer":Ljava/io/BufferedWriter;
    :try_start_1
    invoke-virtual {v2, p1}, Ljava/io/BufferedWriter;->write(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 193
    if-eqz v2, :cond_2

    .line 195
    :try_start_2
    invoke-virtual {v2}, Ljava/io/BufferedWriter;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v1, v2

    .line 200
    .end local v2    # "writer":Ljava/io/BufferedWriter;
    .restart local v1    # "writer":Ljava/io/BufferedWriter;
    :cond_0
    :goto_0
    return-void

    .line 196
    .end local v1    # "writer":Ljava/io/BufferedWriter;
    .restart local v2    # "writer":Ljava/io/BufferedWriter;
    :catch_0
    move-exception v3

    move-object v1, v2

    .line 197
    .end local v2    # "writer":Ljava/io/BufferedWriter;
    .restart local v1    # "writer":Ljava/io/BufferedWriter;
    goto :goto_0

    .line 190
    :catch_1
    move-exception v0

    .line 191
    .local v0, "e":Ljava/io/IOException;
    :goto_1
    :try_start_3
    const-string v3, "Exception"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "File write failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v0}, Ljava/io/IOException;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 193
    if-eqz v1, :cond_0

    .line 195
    :try_start_4
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_0

    .line 196
    :catch_2
    move-exception v3

    goto :goto_0

    .line 193
    .end local v0    # "e":Ljava/io/IOException;
    :catchall_0
    move-exception v3

    :goto_2
    if-eqz v1, :cond_1

    .line 195
    :try_start_5
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 199
    :cond_1
    :goto_3
    throw v3

    .line 196
    :catch_3
    move-exception v4

    goto :goto_3

    .line 193
    .end local v1    # "writer":Ljava/io/BufferedWriter;
    .restart local v2    # "writer":Ljava/io/BufferedWriter;
    :catchall_1
    move-exception v3

    move-object v1, v2

    .end local v2    # "writer":Ljava/io/BufferedWriter;
    .restart local v1    # "writer":Ljava/io/BufferedWriter;
    goto :goto_2

    .line 190
    .end local v1    # "writer":Ljava/io/BufferedWriter;
    .restart local v2    # "writer":Ljava/io/BufferedWriter;
    :catch_4
    move-exception v0

    move-object v1, v2

    .end local v2    # "writer":Ljava/io/BufferedWriter;
    .restart local v1    # "writer":Ljava/io/BufferedWriter;
    goto :goto_1

    .end local v1    # "writer":Ljava/io/BufferedWriter;
    .restart local v2    # "writer":Ljava/io/BufferedWriter;
    :cond_2
    move-object v1, v2

    .end local v2    # "writer":Ljava/io/BufferedWriter;
    .restart local v1    # "writer":Ljava/io/BufferedWriter;
    goto :goto_0
.end method
