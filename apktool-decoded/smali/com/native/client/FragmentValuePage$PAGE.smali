.class public final enum Lcom/native/client/FragmentValuePage$PAGE;
.super Ljava/lang/Enum;
.source "FragmentValuePage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/FragmentValuePage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "PAGE"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/native/client/FragmentValuePage$PAGE;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum CATALOG:Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum FRIENDS:Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum HOME:Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum MESSAGES:Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum MORE:Lcom/native/client/FragmentValuePage$PAGE;

.field public static final enum NONE:Lcom/native/client/FragmentValuePage$PAGE;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    const/4 v7, 0x4

    const/4 v6, 0x3

    const/4 v5, 0x2

    const/4 v4, 0x1

    const/4 v3, 0x0

    .line 14
    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "HOME"

    invoke-direct {v0, v1, v3}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->HOME:Lcom/native/client/FragmentValuePage$PAGE;

    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "FRIENDS"

    invoke-direct {v0, v1, v4}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->FRIENDS:Lcom/native/client/FragmentValuePage$PAGE;

    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "MESSAGES"

    invoke-direct {v0, v1, v5}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MESSAGES:Lcom/native/client/FragmentValuePage$PAGE;

    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "MORE"

    invoke-direct {v0, v1, v6}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MORE:Lcom/native/client/FragmentValuePage$PAGE;

    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "CATALOG"

    invoke-direct {v0, v1, v7}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->CATALOG:Lcom/native/client/FragmentValuePage$PAGE;

    new-instance v0, Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "NONE"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/native/client/FragmentValuePage$PAGE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->NONE:Lcom/native/client/FragmentValuePage$PAGE;

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/native/client/FragmentValuePage$PAGE;

    sget-object v1, Lcom/native/client/FragmentValuePage$PAGE;->HOME:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v1, v0, v3

    sget-object v1, Lcom/native/client/FragmentValuePage$PAGE;->FRIENDS:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v1, v0, v4

    sget-object v1, Lcom/native/client/FragmentValuePage$PAGE;->MESSAGES:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v1, v0, v5

    sget-object v1, Lcom/native/client/FragmentValuePage$PAGE;->MORE:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v1, v0, v6

    sget-object v1, Lcom/native/client/FragmentValuePage$PAGE;->CATALOG:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v1, v0, v7

    const/4 v1, 0x5

    sget-object v2, Lcom/native/client/FragmentValuePage$PAGE;->NONE:Lcom/native/client/FragmentValuePage$PAGE;

    aput-object v2, v0, v1

    sput-object v0, Lcom/native/client/FragmentValuePage$PAGE;->$VALUES:[Lcom/native/client/FragmentValuePage$PAGE;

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
    .line 14
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/native/client/FragmentValuePage$PAGE;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 14
    const-class v0, Lcom/native/client/FragmentValuePage$PAGE;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/native/client/FragmentValuePage$PAGE;

    return-object v0
.end method

.method public static values()[Lcom/native/client/FragmentValuePage$PAGE;
    .locals 1

    .prologue
    .line 14
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->$VALUES:[Lcom/native/client/FragmentValuePage$PAGE;

    invoke-virtual {v0}, [Lcom/native/client/FragmentValuePage$PAGE;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/native/client/FragmentValuePage$PAGE;

    return-object v0
.end method
