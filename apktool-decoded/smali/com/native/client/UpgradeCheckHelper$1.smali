.class final Lcom/native/client/UpgradeCheckHelper$1;
.super Ljava/lang/Object;
.source "UpgradeCheckHelper.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/UpgradeCheckHelper;->checkForUpdate(Lcom/native/client/NativeActivity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Lcom/native/client/NativeActivity;


# direct methods
.method constructor <init>(Lcom/native/client/NativeActivity;)V
    .locals 0

    .prologue
    .line 34
    iput-object p1, p0, Lcom/native/client/UpgradeCheckHelper$1;->val$activity:Lcom/native/client/NativeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 1
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/native/client/UpgradeCheckHelper$1;->val$activity:Lcom/native/client/NativeActivity;

    invoke-static {p1, v0}, Lcom/native/client/UpgradeCheckHelper;->access$000(Lcom/native/client/http/HttpResponse;Lcom/native/client/NativeActivity;)V

    .line 38
    return-void
.end method
