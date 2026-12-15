.class Lcom/native/client/SocialManager$13;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/gigya/socialize/GSResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->gigyaLogout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 714
    iput-object p1, p0, Lcom/native/client/SocialManager$13;->this$0:Lcom/native/client/SocialManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGSResponse(Ljava/lang/String;Lcom/gigya/socialize/GSResponse;Ljava/lang/Object;)V
    .locals 2
    .param p1, "s"    # Ljava/lang/String;
    .param p2, "gsResponse"    # Lcom/gigya/socialize/GSResponse;
    .param p3, "o"    # Ljava/lang/Object;

    .prologue
    .line 717
    const-string v0, "errorCode"

    const/4 v1, 0x1

    invoke-virtual {p2, v0, v1}, Lcom/gigya/socialize/GSResponse;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-nez v0, :cond_0

    .line 718
    invoke-static {}, Lcom/native/client/SocialManager;->access$800()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Lcom/gigya/socialize/GSResponse;->getData()Lcom/gigya/socialize/GSObject;

    move-result-object v1

    invoke-virtual {v1}, Lcom/gigya/socialize/GSObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 720
    :cond_0
    return-void
.end method
