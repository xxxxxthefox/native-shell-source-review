.class Lcom/native/client/ReCaptchaActivity$CaptchaTask;
.super Landroid/os/AsyncTask;
.source "ReCaptchaActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ReCaptchaActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "CaptchaTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Lcom/native/client/http/HttpResponse;",
        ">;"
    }
.end annotation


# instance fields
.field private action:I

.field private answer:Ljava/lang/String;

.field final synthetic this$0:Lcom/native/client/ReCaptchaActivity;

.field private token:Ljava/lang/String;

.field private username:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/native/client/ReCaptchaActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .param p2, "username"    # Ljava/lang/String;
    .param p3, "token"    # Ljava/lang/String;
    .param p4, "answer"    # Ljava/lang/String;
    .param p5, "action"    # I

    .prologue
    .line 161
    iput-object p1, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 162
    iput-object p2, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->username:Ljava/lang/String;

    .line 163
    iput-object p3, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->token:Ljava/lang/String;

    .line 164
    iput-object p4, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->answer:Ljava/lang/String;

    .line 165
    iput p5, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->action:I

    .line 166
    return-void
.end method


# virtual methods
.method protected varargs doInBackground([Ljava/lang/Void;)Lcom/native/client/http/HttpResponse;
    .locals 9
    .param p1, "args"    # [Ljava/lang/Void;

    .prologue
    const/4 v8, 0x2

    const/4 v7, 0x1

    .line 171
    const-string v3, "username=%s&recaptcha_challenge_field=%s&recaptcha_response_field=%s"

    const/4 v4, 0x3

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    iget-object v6, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->username:Ljava/lang/String;

    aput-object v6, v4, v5

    iget-object v5, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->token:Ljava/lang/String;

    aput-object v5, v4, v7

    iget-object v5, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->answer:Ljava/lang/String;

    aput-object v5, v4, v8

    invoke-static {v3, v4}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 173
    .local v1, "params":Ljava/lang/String;
    const/4 v2, 0x0

    .line 175
    .local v2, "url":Ljava/lang/String;
    iget v3, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->action:I

    if-ne v3, v7, :cond_2

    .line 176
    invoke-static {}, Lcom/native/client/NativeSettings;->loginCaptchaValidateUrl()Ljava/lang/String;

    move-result-object v2

    .line 182
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 183
    .local v0, "mResponse":Lcom/native/client/http/HttpResponse;
    if-eqz v2, :cond_1

    .line 184
    const/4 v3, 0x0

    invoke-static {v2, v1, v3}, Lcom/native/client/http/HttpAgent;->readUrl(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Lcom/native/client/http/HttpResponse;

    move-result-object v0

    .line 187
    :cond_1
    return-object v0

    .line 178
    .end local v0    # "mResponse":Lcom/native/client/http/HttpResponse;
    :cond_2
    iget v3, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->action:I

    if-ne v3, v8, :cond_0

    .line 179
    invoke-static {}, Lcom/native/client/NativeSettings;->signupCaptchaValidateUrl()Ljava/lang/String;

    move-result-object v2

    goto :goto_0
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 154
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->doInBackground([Ljava/lang/Void;)Lcom/native/client/http/HttpResponse;

    move-result-object v0

    return-object v0
.end method

.method protected onPostExecute(Lcom/native/client/http/HttpResponse;)V
    .locals 3
    .param p1, "httpResponse"    # Lcom/native/client/http/HttpResponse;

    .prologue
    .line 193
    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/native/client/http/HttpResponse;->responseCode()I

    move-result v0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    .line 195
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->this$0:Lcom/native/client/ReCaptchaActivity;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Lcom/native/client/ReCaptchaActivity;->setResult(I)V

    .line 196
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-virtual {v0}, Lcom/native/client/ReCaptchaActivity;->finish()V

    .line 202
    :goto_0
    return-void

    .line 199
    :cond_0
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-virtual {v0}, Lcom/native/client/ReCaptchaActivity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const v1, 0x7f08015a

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 200
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-static {v0}, Lcom/native/client/ReCaptchaActivity;->access$100(Lcom/native/client/ReCaptchaActivity;)V

    goto :goto_0
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 154
    check-cast p1, Lcom/native/client/http/HttpResponse;

    invoke-virtual {p0, p1}, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->onPostExecute(Lcom/native/client/http/HttpResponse;)V

    return-void
.end method
