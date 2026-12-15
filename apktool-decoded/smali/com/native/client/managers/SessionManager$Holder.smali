.class Lcom/native/client/managers/SessionManager$Holder;
.super Ljava/lang/Object;
.source "SessionManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/managers/SessionManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Holder"
.end annotation


# static fields
.field static final INSTANCE:Lcom/native/client/managers/SessionManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 63
    new-instance v0, Lcom/native/client/managers/SessionManager;

    invoke-direct {v0}, Lcom/native/client/managers/SessionManager;-><init>()V

    sput-object v0, Lcom/native/client/managers/SessionManager$Holder;->INSTANCE:Lcom/native/client/managers/SessionManager;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 62
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
