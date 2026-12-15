.class public Lcom/native/client/UpgradeCheckHelper;
.super Ljava/lang/Object;
.source "UpgradeCheckHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UpgradeCheckHelper"

.field private static alert:Landroid/app/AlertDialog;

.field private static mActivity:Lcom/native/client/NativeActivity;

.field private static upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 27
    sput-object v0, Lcom/native/client/UpgradeCheckHelper;->mActivity:Lcom/native/client/NativeActivity;

    .line 28
    sput-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/http/HttpResponse;Lcom/native/client/NativeActivity;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/http/HttpResponse;
    .param p1, "x1"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 14
    invoke-static {p0, p1}, Lcom/native/client/UpgradeCheckHelper;->evaluateResponse(Lcom/native/client/http/HttpResponse;Lcom/native/client/NativeActivity;)V

    return-void
.end method

.method static synthetic access$100()Lcom/native/client/NativeActivity;
    .locals 1

    .prologue
    .line 14
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->mActivity:Lcom/native/client/NativeActivity;

    return-object v0
.end method

.method public static checkForUpdate(Lcom/native/client/NativeActivity;)V
    .locals 3
    .param p0, "activity"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 32
    const/4 v1, 0x0

    sput-object v1, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    .line 33
    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->UnKnown:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sput-object v1, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 34
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->upgradeCheckUrl()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/UpgradeCheckHelper$1;

    invoke-direct {v2, p0}, Lcom/native/client/UpgradeCheckHelper$1;-><init>(Lcom/native/client/NativeActivity;)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 40
    .local v0, "upgradeCheck":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 42
    return-void
.end method

.method private static evaluateResponse(Lcom/native/client/http/HttpResponse;Lcom/native/client/NativeActivity;)V
    .locals 4
    .param p0, "response"    # Lcom/native/client/http/HttpResponse;
    .param p1, "activity"    # Lcom/native/client/NativeActivity;

    .prologue
    .line 47
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p0}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 48
    .local v1, "mJson":Lorg/json/JSONObject;
    const-string v3, "data"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 49
    .local v0, "dataJsonObj":Lorg/json/JSONObject;
    if-nez v0, :cond_1

    .line 72
    .end local v0    # "dataJsonObj":Lorg/json/JSONObject;
    .end local v1    # "mJson":Lorg/json/JSONObject;
    :cond_0
    :goto_0
    return-void

    .line 52
    .restart local v0    # "dataJsonObj":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    :cond_1
    const-string v3, "UpgradeAction"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 53
    .local v2, "status":Ljava/lang/String;
    const-string v3, "Required"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 55
    sget-object v3, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sput-object v3, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 64
    :goto_1
    if-eqz p1, :cond_0

    .line 65
    invoke-static {p1}, Lcom/native/client/UpgradeCheckHelper;->showUpdateDialogIfRequired(Lcom/native/client/NativeActivity;)Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    goto :goto_0

    .line 67
    .end local v0    # "dataJsonObj":Lorg/json/JSONObject;
    .end local v1    # "mJson":Lorg/json/JSONObject;
    .end local v2    # "status":Ljava/lang/String;
    :catch_0
    move-exception v3

    goto :goto_0

    .line 57
    .restart local v0    # "dataJsonObj":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    .restart local v2    # "status":Ljava/lang/String;
    :cond_2
    const-string v3, "Recommended"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 59
    sget-object v3, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sput-object v3, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    goto :goto_1

    .line 62
    :cond_3
    sget-object v3, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->NotRequired:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sput-object v3, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1
.end method

.method public static showUpdateDialogIfRequired(Lcom/native/client/NativeActivity;)Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    .locals 3
    .param p0, "activity"    # Lcom/native/client/NativeActivity;

    .prologue
    const v2, 0x7f080136

    .line 75
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    if-ne v0, v1, :cond_1

    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    if-nez v0, :cond_1

    .line 76
    sput-object p0, Lcom/native/client/UpgradeCheckHelper;->mActivity:Lcom/native/client/NativeActivity;

    .line 77
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "NATIVE Upgrade"

    .line 78
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 79
    invoke-virtual {v0, v2}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "Upgrade"

    new-instance v2, Lcom/native/client/UpgradeCheckHelper$2;

    invoke-direct {v2}, Lcom/native/client/UpgradeCheckHelper$2;-><init>()V

    .line 80
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x0

    .line 90
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object v0

    sput-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    .line 115
    :cond_0
    :goto_0
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    return-object v0

    .line 92
    :cond_1
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->upgradeStatus:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    if-ne v0, v1, :cond_2

    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    if-nez v0, :cond_2

    .line 93
    sput-object p0, Lcom/native/client/UpgradeCheckHelper;->mActivity:Lcom/native/client/NativeActivity;

    .line 94
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "NATIVE Upgrade"

    .line 95
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 96
    invoke-virtual {v0, v2}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "Upgrade"

    new-instance v2, Lcom/native/client/UpgradeCheckHelper$4;

    invoke-direct {v2}, Lcom/native/client/UpgradeCheckHelper$4;-><init>()V

    .line 97
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "Not Now"

    new-instance v2, Lcom/native/client/UpgradeCheckHelper$3;

    invoke-direct {v2}, Lcom/native/client/UpgradeCheckHelper$3;-><init>()V

    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 111
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object v0

    sput-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    goto :goto_0

    .line 112
    :cond_2
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_0

    .line 113
    sget-object v0, Lcom/native/client/UpgradeCheckHelper;->alert:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    goto :goto_0
.end method
