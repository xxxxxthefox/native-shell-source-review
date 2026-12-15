.class public Lcom/native/client/ReCaptchaActivity;
.super Landroid/support/v7/app/AppCompatActivity;
.source "ReCaptchaActivity.java"

# interfaces
.implements Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/ReCaptchaActivity$CaptchaTask;
    }
.end annotation


# static fields
.field public static final ACTION:Ljava/lang/String; = "ACTION_EXTRA"

.field public static final ACTION_LOGIN:I = 0x1

.field public static final ACTION_NONE:I = 0x0

.field public static final ACTION_SIGNUP:I = 0x2

.field public static final ACTIVITY_REQUEST_CODE:I = 0x3dd

.field private static final RECAPTCHA_PUBLIC_KEY:Ljava/lang/String; = "6Le88gcTAAAAALG04IFgQDENWlQmc_hy_3tdF1yY"

.field public static final USERNAME:Ljava/lang/String; = "USERNAME_EXTRA"


# instance fields
.field private action:I

.field private captchaText:Landroid/widget/EditText;

.field private captchaTextLayout:Landroid/support/design/widget/TextInputLayout;

.field private container:Landroid/view/View;

.field private progress:Landroid/widget/ProgressBar;

.field private reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

.field private reloadButton:Landroid/widget/Button;

.field private token:Ljava/lang/String;

.field private username:Ljava/lang/String;

.field private verifyButton:Landroid/widget/Button;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 24
    invoke-direct {p0}, Landroid/support/v7/app/AppCompatActivity;-><init>()V

    .line 47
    const/4 v0, 0x0

    iput v0, p0, Lcom/native/client/ReCaptchaActivity;->action:I

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/ReCaptchaActivity;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ReCaptchaActivity;

    .prologue
    .line 24
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->validateCaptcha()V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/ReCaptchaActivity;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ReCaptchaActivity;

    .prologue
    .line 24
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->showChallenge()V

    return-void
.end method

.method private clearInputFocus()V
    .locals 1

    .prologue
    .line 148
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->hasFocus()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 149
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->clearFocus()V

    .line 150
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    invoke-static {v0}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 152
    :cond_0
    return-void
.end method

.method private showChallenge()V
    .locals 2

    .prologue
    .line 113
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->progress:Landroid/widget/ProgressBar;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 114
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/lib/recaptcha/ReCaptcha;->setVisibility(I)V

    .line 117
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 118
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->captchaTextLayout:Landroid/support/design/widget/TextInputLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/support/design/widget/TextInputLayout;->setError(Ljava/lang/CharSequence;)V

    .line 120
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

    const-string v1, "6Le88gcTAAAAALG04IFgQDENWlQmc_hy_3tdF1yY"

    invoke-virtual {v0, v1, p0}, Landroid/lib/recaptcha/ReCaptcha;->showChallengeAsync(Ljava/lang/String;Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;)V

    .line 121
    return-void
.end method

.method private validateCaptcha()V
    .locals 7

    .prologue
    const/4 v6, 0x0

    .line 137
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->clearInputFocus()V

    .line 138
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    invoke-virtual {v1, v6}, Landroid/widget/Button;->setEnabled(Z)V

    .line 140
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->progress:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v6}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 141
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/lib/recaptcha/ReCaptcha;->setVisibility(I)V

    .line 143
    new-instance v0, Lcom/native/client/ReCaptchaActivity$CaptchaTask;

    iget-object v2, p0, Lcom/native/client/ReCaptchaActivity;->username:Ljava/lang/String;

    iget-object v3, p0, Lcom/native/client/ReCaptchaActivity;->token:Ljava/lang/String;

    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    iget v5, p0, Lcom/native/client/ReCaptchaActivity;->action:I

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lcom/native/client/ReCaptchaActivity$CaptchaTask;-><init>(Lcom/native/client/ReCaptchaActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 144
    .local v0, "task":Lcom/native/client/ReCaptchaActivity$CaptchaTask;
    new-array v1, v6, [Ljava/lang/Void;

    invoke-virtual {v0, v1}, Lcom/native/client/ReCaptchaActivity$CaptchaTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 145
    return-void
.end method


# virtual methods
.method public onChallengeShown(ZLjava/lang/String;)V
    .locals 2
    .param p1, "shown"    # Z
    .param p2, "token"    # Ljava/lang/String;

    .prologue
    .line 125
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->progress:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 127
    iput-object p2, p0, Lcom/native/client/ReCaptchaActivity;->token:Ljava/lang/String;

    .line 129
    if-eqz p1, :cond_0

    .line 131
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/lib/recaptcha/ReCaptcha;->setVisibility(I)V

    .line 132
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    .line 134
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 100
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->container:Landroid/view/View;

    if-ne p1, v0, :cond_1

    .line 101
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->clearInputFocus()V

    .line 109
    :cond_0
    :goto_0
    return-void

    .line 103
    :cond_1
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    if-ne p1, v0, :cond_2

    .line 104
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->validateCaptcha()V

    goto :goto_0

    .line 106
    :cond_2
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity;->reloadButton:Landroid/widget/Button;

    if-ne p1, v0, :cond_0

    .line 107
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->showChallenge()V

    goto :goto_0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v3, 0x0

    .line 51
    invoke-super {p0, p1}, Landroid/support/v7/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    .line 52
    const v1, 0x7f03001f

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->setContentView(I)V

    .line 54
    invoke-virtual {p0}, Lcom/native/client/ReCaptchaActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    .line 55
    .local v0, "intent":Landroid/content/Intent;
    if-eqz v0, :cond_0

    .line 56
    const-string v1, "USERNAME_EXTRA"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->username:Ljava/lang/String;

    .line 57
    const-string v1, "ACTION_EXTRA"

    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/native/client/ReCaptchaActivity;->action:I

    .line 60
    :cond_0
    iget v1, p0, Lcom/native/client/ReCaptchaActivity;->action:I

    if-nez v1, :cond_1

    .line 62
    invoke-virtual {p0}, Lcom/native/client/ReCaptchaActivity;->finish()V

    .line 65
    :cond_1
    const v1, 0x7f0f009d

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/lib/recaptcha/ReCaptcha;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->reCaptcha:Landroid/lib/recaptcha/ReCaptcha;

    .line 66
    const v1, 0x7f0f009e

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ProgressBar;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->progress:Landroid/widget/ProgressBar;

    .line 67
    const v1, 0x7f0f009c

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->container:Landroid/view/View;

    .line 68
    const v1, 0x7f0f00a0

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/EditText;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    .line 69
    const v1, 0x7f0f00a1

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    .line 70
    const v1, 0x7f0f00a2

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->reloadButton:Landroid/widget/Button;

    .line 71
    const v1, 0x7f0f009f

    invoke-virtual {p0, v1}, Lcom/native/client/ReCaptchaActivity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/support/design/widget/TextInputLayout;

    iput-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaTextLayout:Landroid/support/design/widget/TextInputLayout;

    .line 74
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaTextLayout:Landroid/support/design/widget/TextInputLayout;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/support/design/widget/TextInputLayout;->setErrorEnabled(Z)V

    .line 75
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaTextLayout:Landroid/support/design/widget/TextInputLayout;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/support/design/widget/TextInputLayout;->setError(Ljava/lang/CharSequence;)V

    .line 77
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 78
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->captchaText:Landroid/widget/EditText;

    new-instance v2, Lcom/native/client/ReCaptchaActivity$1;

    invoke-direct {v2, p0}, Lcom/native/client/ReCaptchaActivity$1;-><init>(Lcom/native/client/ReCaptchaActivity;)V

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 89
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->container:Landroid/view/View;

    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    invoke-virtual {v1, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->reloadButton:Landroid/widget/Button;

    invoke-virtual {v1, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    iget-object v1, p0, Lcom/native/client/ReCaptchaActivity;->verifyButton:Landroid/widget/Button;

    invoke-virtual {v1, v3}, Landroid/widget/Button;->setEnabled(Z)V

    .line 95
    invoke-direct {p0}, Lcom/native/client/ReCaptchaActivity;->showChallenge()V

    .line 96
    return-void
.end method
