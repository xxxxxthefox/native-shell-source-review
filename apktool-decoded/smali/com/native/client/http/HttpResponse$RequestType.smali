.class final enum Lcom/native/client/http/HttpResponse$RequestType;
.super Ljava/lang/Enum;
.source "HttpResponse.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/http/HttpResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "RequestType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum",
        "<",
        "Lcom/native/client/http/HttpResponse$RequestType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/native/client/http/HttpResponse$RequestType;

.field public static final enum GET:Lcom/native/client/http/HttpResponse$RequestType;

.field public static final enum POST:Lcom/native/client/http/HttpResponse$RequestType;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 7
    new-instance v0, Lcom/native/client/http/HttpResponse$RequestType;

    const-string v1, "GET"

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/HttpResponse$RequestType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/http/HttpResponse$RequestType;->GET:Lcom/native/client/http/HttpResponse$RequestType;

    new-instance v0, Lcom/native/client/http/HttpResponse$RequestType;

    const-string v1, "POST"

    invoke-direct {v0, v1, v3}, Lcom/native/client/http/HttpResponse$RequestType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/native/client/http/HttpResponse$RequestType;->POST:Lcom/native/client/http/HttpResponse$RequestType;

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/native/client/http/HttpResponse$RequestType;

    sget-object v1, Lcom/native/client/http/HttpResponse$RequestType;->GET:Lcom/native/client/http/HttpResponse$RequestType;

    aput-object v1, v0, v2

    sget-object v1, Lcom/native/client/http/HttpResponse$RequestType;->POST:Lcom/native/client/http/HttpResponse$RequestType;

    aput-object v1, v0, v3

    sput-object v0, Lcom/native/client/http/HttpResponse$RequestType;->$VALUES:[Lcom/native/client/http/HttpResponse$RequestType;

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
    .line 7
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/native/client/http/HttpResponse$RequestType;
    .locals 1
    .param p0, "name"    # Ljava/lang/String;

    .prologue
    .line 7
    const-class v0, Lcom/native/client/http/HttpResponse$RequestType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/native/client/http/HttpResponse$RequestType;

    return-object v0
.end method

.method public static values()[Lcom/native/client/http/HttpResponse$RequestType;
    .locals 1

    .prologue
    .line 7
    sget-object v0, Lcom/native/client/http/HttpResponse$RequestType;->$VALUES:[Lcom/native/client/http/HttpResponse$RequestType;

    invoke-virtual {v0}, [Lcom/native/client/http/HttpResponse$RequestType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/native/client/http/HttpResponse$RequestType;

    return-object v0
.end method
