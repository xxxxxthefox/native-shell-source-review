.class public Lcom/native/hybrid/modules/RBHybridModuleAnalytics;
.super Lcom/native/hybrid/RBHybridModule;
.source "RBHybridModuleAnalytics.java"


# static fields
.field private static final MODULE_ID:Ljava/lang/String; = "Analytics"


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 13
    const-string v0, "Analytics"

    invoke-direct {p0, v0}, Lcom/native/hybrid/RBHybridModule;-><init>(Ljava/lang/String;)V

    .line 14
    return-void
.end method


# virtual methods
.method public execute(Lcom/native/hybrid/RBHybridCommand;)V
    .locals 2
    .param p1, "command"    # Lcom/native/hybrid/RBHybridCommand;

    .prologue
    .line 18
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lcom/native/hybrid/RBHybridCommand;->executeCallback(ZLorg/json/JSONObject;)V

    .line 19
    return-void
.end method
