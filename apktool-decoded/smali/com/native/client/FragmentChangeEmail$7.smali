.class Lcom/native/client/FragmentChangeEmail$7;
.super Ljava/lang/Object;
.source "FragmentChangeEmail.java"

# interfaces
.implements Lcom/native/client/http/OnRbxHttpRequestFinished;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentChangeEmail;->onButtonClicked()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentChangeEmail;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentChangeEmail;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentChangeEmail;

    .prologue
    .line 260
    iput-object p1, p0, Lcom/native/client/FragmentChangeEmail$7;->this$0:Lcom/native/client/FragmentChangeEmail;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFinished(Lcom/native/client/http/HttpResponse;)V
    .locals 2
    .param p1, "response"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 263
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail$7;->this$0:Lcom/native/client/FragmentChangeEmail;

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseBodyAsString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/FragmentChangeEmail;->access$400(Lcom/native/client/FragmentChangeEmail;Ljava/lang/String;)V

    .line 264
    return-void
.end method
