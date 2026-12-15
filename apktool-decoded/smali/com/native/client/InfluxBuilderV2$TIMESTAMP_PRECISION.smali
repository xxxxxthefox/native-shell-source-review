.class public final enum Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;
.super Ljava/lang/Enum;
.source "InfluxBuilderV2.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/InfluxBuilderV2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "TIMESTAMP_PRECISION"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum HOURS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum MICROSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum MINUTES:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum NANOSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

.field public static final enum SECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    const/4 v7, 0x4

    const/4 v6, 0x3

    const/4 v5, 0x2

    const/4 v4, 0x1

    const/4 v3, 0x0

    .line 25
    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "NANOSECONDS"

    invoke-direct {v0, v1, v3}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->NANOSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "MICROSECONDS"

    invoke-direct {v0, v1, v4}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MICROSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "MILLISECONDS"

    invoke-direct {v0, v1, v5}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "SECONDS"

    invoke-direct {v0, v1, v6}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->SECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "MINUTES"

    invoke-direct {v0, v1, v7}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MINUTES:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    new-instance v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const-string v1, "HOURS"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->HOURS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->NANOSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v1, v0, v3

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MICROSECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v1, v0, v4

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MILLISECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v1, v0, v5

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->SECONDS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v1, v0, v6

    sget-object v1, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->MINUTES:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v1, v0, v7

    const/4 v1, 0x5

    sget-object v2, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->HOURS:Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    aput-object v2, v0, v1

    sput-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->$VALUES:[Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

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
    .line 25
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 25
    const-class v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    return-object v0
.end method

.method public static values()[Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;
    .locals 1

    .prologue
    .line 25
    sget-object v0, Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->$VALUES:[Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    invoke-virtual {v0}, [Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/native/client/InfluxBuilderV2$TIMESTAMP_PRECISION;

    return-object v0
.end method
