.class public Lcom/native/hybrid/modules/RBHybridModuleSocial;
.super Lcom/native/hybrid/RBHybridModule;
.source "RBHybridModuleSocial.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/hybrid/modules/RBHybridModuleSocial$PresentShareDialog;
    }
.end annotation


# static fields
.field private static final MODULE_ID:Ljava/lang/String; = "Social"


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 18
    const-string v0, "Social"

    invoke-direct {p0, v0}, Lcom/native/hybrid/RBHybridModule;-><init>(Ljava/lang/String;)V

    .line 20
    const-string v0, "presentShareDialog"

    new-instance v1, Lcom/native/hybrid/modules/RBHybridModuleSocial$PresentShareDialog;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/native/hybrid/modules/RBHybridModuleSocial$PresentShareDialog;-><init>(Lcom/native/hybrid/modules/RBHybridModuleSocial;Lcom/native/hybrid/modules/RBHybridModuleSocial$1;)V

    invoke-virtual {p0, v0, v1}, Lcom/native/hybrid/modules/RBHybridModuleSocial;->registerFunction(Ljava/lang/String;Lcom/native/hybrid/RBHybridModule$ModuleFunction;)V

    .line 21
    return-void
.end method
