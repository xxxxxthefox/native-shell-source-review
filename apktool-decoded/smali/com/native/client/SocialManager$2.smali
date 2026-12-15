.class Lcom/native/client/SocialManager$2;
.super Ljava/lang/Object;
.source "SocialManager.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/SocialManager;->facebookLoginStartPostLogin(Lcom/gigya/socialize/GSObject;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/SocialManager;

.field final synthetic val$fbd:Lcom/native/models/FacebookSignupData;


# direct methods
.method constructor <init>(Lcom/native/client/SocialManager;Lcom/native/models/FacebookSignupData;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/SocialManager;

    .prologue
    .line 150
    iput-object p1, p0, Lcom/native/client/SocialManager$2;->this$0:Lcom/native/client/SocialManager;

    iput-object p2, p0, Lcom/native/client/SocialManager$2;->val$fbd:Lcom/native/models/FacebookSignupData;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 2
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 153
    iget-object v0, p0, Lcom/native/client/SocialManager$2;->this$0:Lcom/native/client/SocialManager;

    iget-object v1, p0, Lcom/native/client/SocialManager$2;->val$fbd:Lcom/native/models/FacebookSignupData;

    invoke-static {v0, p1, v1}, Lcom/native/client/SocialManager;->access$300(Lcom/native/client/SocialManager;Lcom/native/client/http/HttpResponse;Lcom/native/models/FacebookSignupData;)V

    .line 154
    return-void
.end method
