.class public Lcom/native/client/StoreManager;
.super Ljava/lang/Object;
.source "StoreManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/StoreManager$AmazonPurchasingListener;,
        Lcom/native/client/StoreManager$StoreManagerType;
    }
.end annotation


# static fields
.field protected static final PENDING_PURCHASE_AMAZON_RECEIPT_ID:Ljava/lang/String; = "AmazonReceiptIDForPendingAmazonPurchase"

.field protected static final PENDING_PURCHASE_AMAZON_USER_ID:Ljava/lang/String; = "AmazonUserIDForPendingAmazonPurchase"

.field protected static final PENDING_PURCHASE_NATIVE_USER_NAME:Ljava/lang/String; = "NativeUserNameForPendingAmazonPurchase"

.field protected static final TAG:Ljava/lang/String; = "StoreManager"

.field private static storeMgr:Lcom/native/client/StoreManager;


# instance fields
.field private bDebugPurchasing:Z

.field public iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

.field private mActivity:Lcom/native/client/NativeActivity;

.field mConsumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

.field private mContext:Landroid/content/Context;

.field private mGoogleIABHelper:Lcom/native/iab/IabHelper;

.field mGotInventoryListener:Lcom/native/iab/IabHelper$QueryInventoryFinishedListener;

.field private mKeyValues:Landroid/content/SharedPreferences;

.field private mPlayerPtr:J

.field private mProductId:Ljava/lang/String;

.field mPurchaseFinishedListener:Lcom/native/iab/IabHelper$OnIabPurchaseFinishedListener;

.field private mUserName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 63
    const/4 v0, 0x0

    sput-object v0, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    return-void
.end method

.method protected constructor <init>(Landroid/content/Context;)V
    .locals 4
    .param p1, "ctx"    # Landroid/content/Context;

    .prologue
    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    const/4 v1, 0x0

    iput-object v1, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    .line 44
    const-string v1, ""

    iput-object v1, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    .line 45
    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/native/client/StoreManager;->mPlayerPtr:J

    .line 47
    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/native/client/StoreManager;->bDebugPurchasing:Z

    .line 55
    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_UNKNOWN:Lcom/native/client/StoreManager$StoreManagerType;

    iput-object v1, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    .line 262
    new-instance v1, Lcom/native/client/StoreManager$3;

    invoke-direct {v1, p0}, Lcom/native/client/StoreManager$3;-><init>(Lcom/native/client/StoreManager;)V

    iput-object v1, p0, Lcom/native/client/StoreManager;->mGotInventoryListener:Lcom/native/iab/IabHelper$QueryInventoryFinishedListener;

    .line 332
    new-instance v1, Lcom/native/client/StoreManager$4;

    invoke-direct {v1, p0}, Lcom/native/client/StoreManager$4;-><init>(Lcom/native/client/StoreManager;)V

    iput-object v1, p0, Lcom/native/client/StoreManager;->mPurchaseFinishedListener:Lcom/native/iab/IabHelper$OnIabPurchaseFinishedListener;

    .line 351
    new-instance v1, Lcom/native/client/StoreManager$5;

    invoke-direct {v1, p0}, Lcom/native/client/StoreManager$5;-><init>(Lcom/native/client/StoreManager;)V

    iput-object v1, p0, Lcom/native/client/StoreManager;->mConsumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    .line 65
    iput-object p1, p0, Lcom/native/client/StoreManager;->mContext:Landroid/content/Context;

    .line 66
    sget-object v1, Lcom/native/client/NativeSettings;->mKeyValues:Landroid/content/SharedPreferences;

    iput-object v1, p0, Lcom/native/client/StoreManager;->mKeyValues:Landroid/content/SharedPreferences;

    .line 76
    const-string v0, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0gQsTOERl7cAXlms9RMRN+XhTyE9h1oX/Wubr0x6FthR6gqktjdHOJ7ge6RR5Tbdpnv9/uhBMjk2hZOG/UktG8gxHbC0FZYdgm2T56tZrkpmodVk3+jN4gPBDIDhSPoKPIbu0dCbiTNOudL68nJVj+jRZI3nk4UDATTktWL7mzHkkt2B9BvKoA7MLJdGVhOSQzMgcTycI14em75apxWliIUDPz11L2USvIddTT+oPvRqLGe+BmIIvS5rCqdEqpLN4G0Qn6ioCw5R6I+kBy0cDY1604Vs5/FEPI+fSk48Kme+peiX+hGVlPF6ZZ9jF6yT/vAjpvn/DEEwkMMa7JnmhwIDAQAB"

    .line 77
    .local v0, "base64EncodedPublicKey":Ljava/lang/String;
    new-instance v1, Lcom/native/iab/IabHelper;

    iget-object v2, p0, Lcom/native/client/StoreManager;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2, v0}, Lcom/native/iab/IabHelper;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    .line 80
    iget-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    iget-boolean v2, p0, Lcom/native/client/StoreManager;->bDebugPurchasing:Z

    invoke-virtual {v1, v2}, Lcom/native/iab/IabHelper;->enableDebugLogging(Z)V

    .line 82
    iget-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    new-instance v2, Lcom/native/client/StoreManager$1;

    invoke-direct {v2, p0}, Lcom/native/client/StoreManager$1;-><init>(Lcom/native/client/StoreManager;)V

    invoke-virtual {v1, v2}, Lcom/native/iab/IabHelper;->startSetup(Lcom/native/iab/IabHelper$OnIabSetupFinishedListener;)V

    .line 101
    return-void
.end method

.method static synthetic access$000(Lcom/native/client/StoreManager;)Lcom/native/iab/IabHelper;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    return-object v0
.end method

.method static synthetic access$002(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;)Lcom/native/iab/IabHelper;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/StoreManager;
    .param p1, "x1"    # Lcom/native/iab/IabHelper;

    .prologue
    .line 35
    iput-object p1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    return-object p1
.end method

.method static synthetic access$100(Lcom/native/client/StoreManager;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    invoke-direct {p0}, Lcom/native/client/StoreManager;->internalDoInAppPurchase()Z

    move-result v0

    return v0
.end method

.method static synthetic access$1000(Lcom/native/client/StoreManager;)Landroid/content/SharedPreferences;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/StoreManager;->mKeyValues:Landroid/content/SharedPreferences;

    return-object v0
.end method

.method static synthetic access$1100(Lcom/native/client/StoreManager;)Lcom/native/client/NativeActivity;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    return-object v0
.end method

.method static synthetic access$1200()Lcom/native/client/StoreManager;
    .locals 1

    .prologue
    .line 35
    sget-object v0, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    return-object v0
.end method

.method static synthetic access$1300(Lcom/native/client/StoreManager;Lcom/native/client/NativeActivity;Lcom/native/client/StoreManager;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper;ZLcom/native/iab/IabHelper$OnConsumeFinishedListener;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/StoreManager$AmazonPurchasingListener;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/StoreManager;
    .param p1, "x1"    # Lcom/native/client/NativeActivity;
    .param p2, "x2"    # Lcom/native/client/StoreManager;
    .param p3, "x3"    # Lcom/native/iab/Purchase;
    .param p4, "x4"    # Lcom/native/iab/IabHelper;
    .param p5, "x5"    # Z
    .param p6, "x6"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p7, "x7"    # Ljava/lang/String;
    .param p8, "x8"    # Ljava/lang/String;
    .param p9, "x9"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;

    .prologue
    .line 35
    invoke-direct/range {p0 .. p9}, Lcom/native/client/StoreManager;->launchVerifyPurchaseReceipt(Lcom/native/client/NativeActivity;Lcom/native/client/StoreManager;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper;ZLcom/native/iab/IabHelper$OnConsumeFinishedListener;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/StoreManager$AmazonPurchasingListener;)V

    return-void
.end method

.method static synthetic access$200(Lcom/native/client/StoreManager;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/StoreManager;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-boolean v0, p0, Lcom/native/client/StoreManager;->bDebugPurchasing:Z

    return v0
.end method

.method static synthetic access$400(Lcom/native/client/StoreManager;)J
    .locals 2
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-wide v0, p0, Lcom/native/client/StoreManager;->mPlayerPtr:J

    return-wide v0
.end method

.method static synthetic access$500(Lcom/native/client/StoreManager;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    iget-object v0, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/StoreManager;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    invoke-direct {p0}, Lcom/native/client/StoreManager;->resetPurchaseData()V

    return-void
.end method

.method static synthetic access$700(Lcom/native/client/StoreManager;Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/StoreManager;
    .param p1, "x1"    # Lcom/native/client/StoreManager;
    .param p2, "x2"    # Lcom/native/iab/IabHelper;
    .param p3, "x3"    # Lcom/native/iab/Purchase;
    .param p4, "x4"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p5, "x5"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;
    .param p6, "x6"    # Ljava/lang/String;
    .param p7, "x7"    # Z

    .prologue
    .line 35
    invoke-direct/range {p0 .. p7}, Lcom/native/client/StoreManager;->verifySuccessResponse(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method static synthetic access$800(Lcom/native/client/StoreManager;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/StoreManager;

    .prologue
    .line 35
    invoke-direct {p0}, Lcom/native/client/StoreManager;->verifyErrorResponse()V

    return-void
.end method

.method static synthetic access$900(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/StoreManager;
    .param p1, "x1"    # Lcom/native/iab/IabHelper;
    .param p2, "x2"    # Lcom/native/iab/Purchase;
    .param p3, "x3"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p4, "x4"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;
    .param p5, "x5"    # Z

    .prologue
    .line 35
    invoke-static/range {p0 .. p5}, Lcom/native/client/StoreManager;->verifyBogusResponse(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Z)V

    return-void
.end method

.method private doCommonValidationCheck(Ljava/lang/String;)V
    .locals 4
    .param p1, "params"    # Ljava/lang/String;

    .prologue
    .line 213
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->validatePurchaseUrl()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-instance v3, Lcom/native/client/StoreManager$2;

    invoke-direct {v3, p0}, Lcom/native/client/StoreManager$2;-><init>(Lcom/native/client/StoreManager;)V

    invoke-direct {v0, v1, p1, v2, v3}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 234
    .local v0, "req":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 235
    return-void
.end method

.method public static getStoreManager(Landroid/content/Context;)Lcom/native/client/StoreManager;
    .locals 1
    .param p0, "ctx"    # Landroid/content/Context;

    .prologue
    .line 104
    sget-object v0, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    if-nez v0, :cond_0

    .line 105
    new-instance v0, Lcom/native/client/StoreManager;

    invoke-direct {v0, p0}, Lcom/native/client/StoreManager;-><init>(Landroid/content/Context;)V

    sput-object v0, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    .line 107
    :cond_0
    sget-object v0, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    return-object v0
.end method

.method private internalDoInAppPurchase()Z
    .locals 8

    .prologue
    .line 114
    :try_start_0
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_1

    .line 116
    const-string v0, "Do Google Purchase Initiate"

    invoke-virtual {p0, v0}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 117
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    iget-object v1, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    iget-object v2, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2711

    iget-object v4, p0, Lcom/native/client/StoreManager;->mPurchaseFinishedListener:Lcom/native/iab/IabHelper$OnIabPurchaseFinishedListener;

    iget-object v5, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, Lcom/native/iab/IabHelper;->launchPurchaseFlow(Landroid/app/Activity;Ljava/lang/String;ILcom/native/iab/IabHelper$OnIabPurchaseFinishedListener;Ljava/lang/String;)V

    .line 139
    :cond_0
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    .line 119
    :cond_1
    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_0

    .line 121
    iget-object v0, p0, Lcom/native/client/StoreManager;->mKeyValues:Landroid/content/SharedPreferences;

    const-string v1, "NativeUserNameForPendingAmazonPurchase"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 122
    .local v7, "pendingAmazonPurchaseUserName":Ljava/lang/String;
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 123
    const-string v0, "Do Amazon Purchase Initiate"

    invoke-virtual {p0, v0}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 124
    iget-object v0, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/amazon/device/iap/PurchasingService;->purchase(Ljava/lang/String;)Lcom/amazon/device/iap/model/RequestId;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 133
    .end local v7    # "pendingAmazonPurchaseUserName":Ljava/lang/String;
    :catch_0
    move-exception v6

    .line 136
    .local v6, "e":Ljava/lang/IllegalStateException;
    const-string v0, "StoreManager IllegalStateException"

    invoke-static {v0}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 137
    const/4 v0, 0x0

    goto :goto_1

    .line 128
    .end local v6    # "e":Ljava/lang/IllegalStateException;
    .restart local v7    # "pendingAmazonPurchaseUserName":Ljava/lang/String;
    :cond_2
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "There is a pending Purchase with NATIVE User Name. Please login with User Name: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/Utils;->alertExclusively(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 129
    invoke-virtual {p0}, Lcom/native/client/StoreManager;->grantPendingPurchases()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0
.end method

.method private launchVerifyPurchaseReceipt(Lcom/native/client/NativeActivity;Lcom/native/client/StoreManager;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper;ZLcom/native/iab/IabHelper$OnConsumeFinishedListener;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/StoreManager$AmazonPurchasingListener;)V
    .locals 16
    .param p1, "activity"    # Lcom/native/client/NativeActivity;
    .param p2, "storeManager"    # Lcom/native/client/StoreManager;
    .param p3, "purchase"    # Lcom/native/iab/Purchase;
    .param p4, "iabHelper"    # Lcom/native/iab/IabHelper;
    .param p5, "isRetry"    # Z
    .param p6, "consumeFinishedListener"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p7, "amazonReceiptId"    # Ljava/lang/String;
    .param p8, "amazonUserId"    # Ljava/lang/String;
    .param p9, "amazonListener"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;

    .prologue
    .line 383
    const-string v12, ""

    .line 385
    .local v12, "url":Ljava/lang/String;
    move-object/from16 v0, p2

    iget-object v3, v0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v4, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v3, v4, :cond_1

    .line 386
    move-object/from16 v0, p3

    move/from16 v1, p5

    invoke-static {v0, v1}, Lcom/native/client/NativeSettings;->verifyPurchaseReceiptUrlForGoogle(Lcom/native/iab/Purchase;Z)Ljava/lang/String;

    move-result-object v12

    .line 390
    :cond_0
    :goto_0
    new-instance v13, Lcom/native/client/http/RbxHttpPostRequest;

    const-string v14, ""

    const/4 v15, 0x0

    new-instance v3, Lcom/native/client/StoreManager$6;

    move-object/from16 v4, p0

    move-object/from16 v5, p2

    move-object/from16 v6, p4

    move-object/from16 v7, p3

    move-object/from16 v8, p6

    move-object/from16 v9, p9

    move-object/from16 v10, p7

    move/from16 v11, p5

    invoke-direct/range {v3 .. v11}, Lcom/native/client/StoreManager$6;-><init>(Lcom/native/client/StoreManager;Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)V

    invoke-direct {v13, v12, v14, v15, v3}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 420
    .local v13, "verifyPurchaseReq":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v13}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    .line 421
    return-void

    .line 387
    .end local v13    # "verifyPurchaseReq":Lcom/native/client/http/RbxHttpPostRequest;
    :cond_1
    move-object/from16 v0, p2

    iget-object v3, v0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v4, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v3, v4, :cond_0

    .line 388
    move-object/from16 v0, p7

    move-object/from16 v1, p8

    move/from16 v2, p5

    invoke-static {v0, v1, v2}, Lcom/native/client/NativeSettings;->verifyPurchaseReceiptUrlForAmazon(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v12

    goto :goto_0
.end method

.method private resetPurchaseData()V
    .locals 4

    .prologue
    .line 145
    const-string v1, ""

    iput-object v1, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    .line 146
    const/4 v1, 0x0

    iput-object v1, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    .line 147
    const-string v1, ""

    iput-object v1, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    .line 148
    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/native/client/StoreManager;->mPlayerPtr:J

    .line 149
    iget-object v1, p0, Lcom/native/client/StoreManager;->mKeyValues:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 150
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    const-string v1, "NativeUserNameForPendingAmazonPurchase"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 151
    const-string v1, "AmazonUserIDForPendingAmazonPurchase"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 152
    const-string v1, "AmazonReceiptIDForPendingAmazonPurchase"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 153
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 154
    return-void
.end method

.method private static verifyBogusResponse(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Z)V
    .locals 2
    .param p0, "storeManager"    # Lcom/native/client/StoreManager;
    .param p1, "iabHelper"    # Lcom/native/iab/IabHelper;
    .param p2, "purchase"    # Lcom/native/iab/Purchase;
    .param p3, "consumeFinishedListener"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p4, "amazonListener"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;
    .param p5, "isRetry"    # Z

    .prologue
    .line 451
    const-string v0, "StoreManager"

    const-string v1, "Bogus Amazon Receipt"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 452
    const-string v0, "StoreManager"

    const-string v1, "BogusAmazonReceiptDetected"

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_1

    .line 454
    invoke-virtual {p1, p2, p3}, Lcom/native/iab/IabHelper;->consumeAsync(Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;)V

    .line 457
    :cond_0
    :goto_0
    return-void

    .line 455
    :cond_1
    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_0

    .line 456
    const-string v0, ""

    invoke-virtual {p4, v0, p5}, Lcom/native/client/StoreManager$AmazonPurchasingListener;->consumePurchase(Ljava/lang/String;Z)V

    goto :goto_0
.end method

.method private verifyErrorResponse()V
    .locals 2

    .prologue
    .line 437
    const-string v0, "StoreManager"

    const-string v1, "NATIVE Billing service is down"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 438
    const-string v0, "StoreManager"

    const-string v1, "PurchaseFailedDueToBillingServiceFailed"

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 448
    return-void
.end method

.method private verifySuccessResponse(Lcom/native/client/StoreManager;Lcom/native/iab/IabHelper;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;Lcom/native/client/StoreManager$AmazonPurchasingListener;Ljava/lang/String;Z)Z
    .locals 2
    .param p1, "storeManager"    # Lcom/native/client/StoreManager;
    .param p2, "iabHelper"    # Lcom/native/iab/IabHelper;
    .param p3, "purchase"    # Lcom/native/iab/Purchase;
    .param p4, "consumeFinishedListener"    # Lcom/native/iab/IabHelper$OnConsumeFinishedListener;
    .param p5, "amazonListener"    # Lcom/native/client/StoreManager$AmazonPurchasingListener;
    .param p6, "amazonReceiptId"    # Ljava/lang/String;
    .param p7, "isRetry"    # Z

    .prologue
    .line 425
    const-string v0, "StoreManager"

    const-string v1, "PurchaseOK"

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 426
    const-string v0, "StoreManager"

    const-string v1, "Receipt Verification Successful"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 427
    iget-object v0, p1, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_0

    .line 428
    invoke-virtual {p2, p3, p4}, Lcom/native/iab/IabHelper;->consumeAsync(Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper$OnConsumeFinishedListener;)V

    .line 433
    :goto_0
    const/4 v0, 0x0

    :goto_1
    return v0

    .line 429
    :cond_0
    iget-object v0, p1, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_1

    .line 430
    invoke-virtual {p5, p6, p7}, Lcom/native/client/StoreManager$AmazonPurchasingListener;->consumePurchase(Ljava/lang/String;Z)V

    goto :goto_0

    .line 432
    :cond_1
    const/4 v0, 0x1

    goto :goto_1
.end method


# virtual methods
.method public destroy()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 461
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    invoke-virtual {v0}, Lcom/native/iab/IabHelper;->dispose()V

    .line 462
    :cond_0
    iput-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    .line 463
    sput-object v1, Lcom/native/client/StoreManager;->storeMgr:Lcom/native/client/StoreManager;

    .line 464
    return-void
.end method

.method public doInAppPurchaseForProduct(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;J)Z
    .locals 2
    .param p1, "activity"    # Lcom/native/client/NativeActivity;
    .param p2, "productId"    # Ljava/lang/String;
    .param p3, "userName"    # Ljava/lang/String;
    .param p4, "playerPtr"    # J

    .prologue
    .line 161
    iput-object p3, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    .line 162
    iput-object p1, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    .line 163
    iput-object p2, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    .line 164
    iput-wide p4, p0, Lcom/native/client/StoreManager;->mPlayerPtr:J

    .line 167
    invoke-virtual {p0}, Lcom/native/client/StoreManager;->purchasingEnabled()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 168
    iget-object v1, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    invoke-static {v1}, Lcom/native/client/NativeSettings;->validatePurchaseParams(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 169
    .local v0, "params":Ljava/lang/String;
    invoke-direct {p0, v0}, Lcom/native/client/StoreManager;->doCommonValidationCheck(Ljava/lang/String;)V

    .line 171
    const/4 v1, 0x1

    .line 174
    .end local v0    # "params":Ljava/lang/String;
    :goto_0
    return v1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0
.end method

.method public doInAppPurchaseForUrl(Lcom/native/client/NativeActivity;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3
    .param p1, "activity"    # Lcom/native/client/NativeActivity;
    .param p2, "urlString"    # Ljava/lang/String;
    .param p3, "userName"    # Ljava/lang/String;

    .prologue
    .line 195
    iput-object p3, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    .line 196
    iput-object p1, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    .line 197
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 198
    .local v1, "uriObject":Landroid/net/Uri;
    const-string v2, "id"

    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    .line 202
    invoke-virtual {p0}, Lcom/native/client/StoreManager;->purchasingEnabled()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 203
    iget-object v2, p0, Lcom/native/client/StoreManager;->mProductId:Ljava/lang/String;

    invoke-static {v2}, Lcom/native/client/NativeSettings;->validatePurchaseParams(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 204
    .local v0, "params":Ljava/lang/String;
    invoke-direct {p0, v0}, Lcom/native/client/StoreManager;->doCommonValidationCheck(Ljava/lang/String;)V

    .line 206
    const/4 v2, 0x1

    .line 209
    .end local v0    # "params":Ljava/lang/String;
    :goto_0
    return v2

    :cond_0
    const/4 v2, 0x0

    goto :goto_0
.end method

.method public grantPendingPurchases()V
    .locals 2

    .prologue
    .line 179
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_1

    .line 180
    const-string v0, "Do Amazon Purchase GrantPending"

    invoke-virtual {p0, v0}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 181
    iget-object v0, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    iget-object v1, p0, Lcom/native/client/StoreManager;->mGotInventoryListener:Lcom/native/iab/IabHelper$QueryInventoryFinishedListener;

    invoke-virtual {v0, v1}, Lcom/native/iab/IabHelper;->queryInventoryAsync(Lcom/native/iab/IabHelper$QueryInventoryFinishedListener;)V

    .line 188
    :cond_0
    :goto_0
    return-void

    .line 183
    :cond_1
    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_0

    .line 185
    const-string v0, "Do Amazon Purchase GrantPending"

    invoke-virtual {p0, v0}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 186
    const/4 v0, 0x1

    invoke-static {v0}, Lcom/amazon/device/iap/PurchasingService;->getPurchaseUpdates(Z)Lcom/amazon/device/iap/model/RequestId;

    goto :goto_0
.end method

.method public handleActivityResult(IILandroid/content/Intent;)Z
    .locals 3
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    const/4 v0, 0x0

    .line 238
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "onActivityResult("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 239
    iget-object v1, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v2, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    if-nez v1, :cond_1

    .line 246
    :cond_0
    :goto_0
    return v0

    .line 243
    :cond_1
    iget-object v1, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    invoke-virtual {v1, p1, p2, p3}, Lcom/native/iab/IabHelper;->handleActivityResult(IILandroid/content/Intent;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 244
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public handleActivityResume()V
    .locals 2

    .prologue
    .line 252
    iget-object v0, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v1, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v0, v1, :cond_0

    .line 254
    const-string v0, "Handle Activity Resume"

    invoke-virtual {p0, v0}, Lcom/native/client/StoreManager;->printLogMessage(Ljava/lang/String;)V

    .line 255
    invoke-static {}, Lcom/amazon/device/iap/PurchasingService;->getUserData()Lcom/amazon/device/iap/model/RequestId;

    .line 256
    invoke-virtual {p0}, Lcom/native/client/StoreManager;->grantPendingPurchases()V

    .line 258
    :cond_0
    return-void
.end method

.method printLogMessage(Ljava/lang/String;)V
    .locals 1
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 59
    iget-boolean v0, p0, Lcom/native/client/StoreManager;->bDebugPurchasing:Z

    if-eqz v0, :cond_0

    .line 60
    const-string v0, "StoreManager"

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    :cond_0
    return-void
.end method

.method purchasingEnabled()Z
    .locals 3

    .prologue
    .line 292
    const/4 v0, 0x0

    .line 293
    .local v0, "retVal":Z
    iget-object v1, p0, Lcom/native/client/StoreManager;->mUserName:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v2, Lcom/native/client/StoreManager$StoreManagerType;->IAB_AMAZON:Lcom/native/client/StoreManager$StoreManagerType;

    if-eq v1, v2, :cond_0

    iget-object v1, p0, Lcom/native/client/StoreManager;->iabStoreType:Lcom/native/client/StoreManager$StoreManagerType;

    sget-object v2, Lcom/native/client/StoreManager$StoreManagerType;->IAB_GOOGLE:Lcom/native/client/StoreManager$StoreManagerType;

    if-ne v1, v2, :cond_1

    .line 295
    :cond_0
    const/4 v0, 0x1

    .line 298
    :cond_1
    return v0
.end method

.method verifyDeveloperPayload(Lcom/native/iab/Purchase;Z)V
    .locals 10
    .param p1, "p"    # Lcom/native/iab/Purchase;
    .param p2, "isRetry"    # Z

    .prologue
    const/4 v9, 0x0

    .line 328
    iget-object v1, p0, Lcom/native/client/StoreManager;->mActivity:Lcom/native/client/NativeActivity;

    iget-object v4, p0, Lcom/native/client/StoreManager;->mGoogleIABHelper:Lcom/native/iab/IabHelper;

    if-eqz p2, :cond_0

    move-object v6, v9

    :goto_0
    const-string v7, ""

    const-string v8, ""

    move-object v0, p0

    move-object v2, p0

    move-object v3, p1

    move v5, p2

    invoke-direct/range {v0 .. v9}, Lcom/native/client/StoreManager;->launchVerifyPurchaseReceipt(Lcom/native/client/NativeActivity;Lcom/native/client/StoreManager;Lcom/native/iab/Purchase;Lcom/native/iab/IabHelper;ZLcom/native/iab/IabHelper$OnConsumeFinishedListener;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/StoreManager$AmazonPurchasingListener;)V

    .line 329
    return-void

    .line 328
    :cond_0
    iget-object v6, p0, Lcom/native/client/StoreManager;->mConsumeFinishedListener:Lcom/native/iab/IabHelper$OnConsumeFinishedListener;

    goto :goto_0
.end method
