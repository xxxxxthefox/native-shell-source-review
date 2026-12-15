.class final enum Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
.super Ljava/lang/Enum;
.source "UpgradeCheckHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/UpgradeCheckHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "UpgradeStatus"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

.field public static final enum NotRequired:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

.field public static final enum Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

.field public static final enum Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

.field public static final enum UnKnown:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    const/4 v5, 0x3

    const/4 v4, 0x2

    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 20
    new-instance v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    const-string v1, "UnKnown"

    invoke-direct {v0, v1, v2}, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->UnKnown:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 21
    new-instance v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    const-string v1, "Recommended"

    invoke-direct {v0, v1, v3}, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 22
    new-instance v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    const-string v1, "Required"

    invoke-direct {v0, v1, v4}, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 23
    new-instance v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    const-string v1, "NotRequired"

    invoke-direct {v0, v1, v5}, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->NotRequired:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    .line 18
    const/4 v0, 0x4

    new-array v0, v0, [Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->UnKnown:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    aput-object v1, v0, v2

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Recommended:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    aput-object v1, v0, v3

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->Required:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    aput-object v1, v0, v4

    sget-object v1, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->NotRequired:Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    aput-object v1, v0, v5

    sput-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->$VALUES:[Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 18
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 18
    const-class v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    return-object v0
.end method

.method public static values()[Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;
    .locals 1

    .prologue
    .line 18
    sget-object v0, Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->$VALUES:[Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    invoke-virtual {v0}, [Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/native/client/UpgradeCheckHelper$UpgradeStatus;

    return-object v0
.end method
