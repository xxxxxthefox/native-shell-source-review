.class final enum Lcom/native/client/InfluxV2Queue$STATE;
.super Ljava/lang/Enum;
.source "InfluxV2Queue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/InfluxV2Queue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "STATE"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/native/client/InfluxV2Queue$STATE;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/native/client/InfluxV2Queue$STATE;

.field public static final enum IDLE:Lcom/native/client/InfluxV2Queue$STATE;

.field public static final enum PROCESSING:Lcom/native/client/InfluxV2Queue$STATE;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 28
    new-instance v0, Lcom/native/client/InfluxV2Queue$STATE;

    const-string v1, "IDLE"

    invoke-direct {v0, v1, v2}, Lcom/native/client/InfluxV2Queue$STATE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    new-instance v0, Lcom/native/client/InfluxV2Queue$STATE;

    const-string v1, "PROCESSING"

    invoke-direct {v0, v1, v3}, Lcom/native/client/InfluxV2Queue$STATE;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/InfluxV2Queue$STATE;->PROCESSING:Lcom/native/client/InfluxV2Queue$STATE;

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/native/client/InfluxV2Queue$STATE;

    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->IDLE:Lcom/native/client/InfluxV2Queue$STATE;

    aput-object v1, v0, v2

    sget-object v1, Lcom/native/client/InfluxV2Queue$STATE;->PROCESSING:Lcom/native/client/InfluxV2Queue$STATE;

    aput-object v1, v0, v3

    sput-object v0, Lcom/native/client/InfluxV2Queue$STATE;->$VALUES:[Lcom/native/client/InfluxV2Queue$STATE;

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
    .line 28
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/native/client/InfluxV2Queue$STATE;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 28
    const-class v0, Lcom/native/client/InfluxV2Queue$STATE;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/native/client/InfluxV2Queue$STATE;

    return-object v0
.end method

.method public static values()[Lcom/native/client/InfluxV2Queue$STATE;
    .locals 1

    .prologue
    .line 28
    sget-object v0, Lcom/native/client/InfluxV2Queue$STATE;->$VALUES:[Lcom/native/client/InfluxV2Queue$STATE;

    invoke-virtual {v0}, [Lcom/native/client/InfluxV2Queue$STATE;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/native/client/InfluxV2Queue$STATE;

    return-object v0
.end method
