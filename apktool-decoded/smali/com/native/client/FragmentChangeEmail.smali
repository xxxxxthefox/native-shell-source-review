.class public Lcom/native/client/FragmentChangeEmail;
.super Landroid/app/DialogFragment;
.source "FragmentChangeEmail.java"


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "change_email_window"


# instance fields
.field private TAG:Ljava/lang/String;

.field private ctx:Ljava/lang/String;

.field private leavingNewEmailField:Z

.field private mArgs:Landroid/os/Bundle;

.field private mCancelBtn:Lcom/native/client/components/RbxButton;

.field private mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

.field private mNewEmailField:Lcom/native/client/components/RbxEditText;

.field private mSaveBtn:Lcom/native/client/components/RbxProgressButton;

.field private mTitleText:Lcom/native/client/components/RbxTextView;

.field private mViewRef:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 30
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 31
    const-string v0, "FragmentChangeEmail"

    iput-object v0, p0, Lcom/native/client/FragmentChangeEmail;->TAG:Ljava/lang/String;

    .line 33
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mArgs:Landroid/os/Bundle;

    .line 34
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    .line 35
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    .line 36
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mCancelBtn:Lcom/native/client/components/RbxButton;

    .line 37
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    .line 38
    iput-object v1, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    .line 39
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/FragmentChangeEmail;->leavingNewEmailField:Z

    .line 42
    const-string v0, "changeEmail"

    iput-object v0, p0, Lcom/native/client/FragmentChangeEmail;->ctx:Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentChangeEmail;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangeEmail;
    .param p1, "x1"    # Z

    .prologue
    .line 30
    invoke-direct {p0, p1}, Lcom/native/client/FragmentChangeEmail;->onNewEmailNext(Z)V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/FragmentChangeEmail;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangeEmail;

    .prologue
    .line 30
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/FragmentChangeEmail;)Landroid/view/View;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangeEmail;

    .prologue
    .line 30
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/FragmentChangeEmail;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangeEmail;

    .prologue
    .line 30
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/FragmentChangeEmail;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangeEmail;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 30
    invoke-direct {p0, p1}, Lcom/native/client/FragmentChangeEmail;->onEmailChangeFinished(Ljava/lang/String;)V

    return-void
.end method

.method private lockFields()V
    .locals 3

    .prologue
    .line 312
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v2, 0x7f080153

    invoke-virtual {v0, v1, v2}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 313
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 314
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 315
    return-void
.end method

.method private onEmailChangeFinished(Ljava/lang/String;)V
    .locals 8
    .param p1, "response"    # Ljava/lang/String;

    .prologue
    .line 270
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->TAG:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Change email response: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 272
    const/4 v1, 0x0

    .line 273
    .local v1, "mJson":Lorg/json/JSONObject;
    const/4 v4, 0x0

    .line 274
    .local v4, "success":Z
    const-string v3, "Request failed. Your email was not changed."

    .line 276
    .local v3, "message":Ljava/lang/String;
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 277
    .end local v1    # "mJson":Lorg/json/JSONObject;
    .local v2, "mJson":Lorg/json/JSONObject;
    if-eqz v2, :cond_0

    .line 279
    :try_start_1
    const-string v5, "Success"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    .line 280
    const-string v5, "Message"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    move-result-object v3

    :cond_0
    move-object v1, v2

    .line 286
    .end local v2    # "mJson":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    :goto_0
    if-eqz v4, :cond_1

    .line 287
    invoke-direct {p0}, Lcom/native/client/FragmentChangeEmail;->onSuccess()V

    .line 294
    :goto_1
    return-void

    .line 282
    :catch_0
    move-exception v0

    .line 283
    .local v0, "e":Lorg/json/JSONException;
    :goto_2
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_0

    .line 291
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_1
    invoke-static {v3}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 292
    invoke-direct {p0}, Lcom/native/client/FragmentChangeEmail;->unlockFields()V

    goto :goto_1

    .line 282
    .end local v1    # "mJson":Lorg/json/JSONObject;
    .restart local v2    # "mJson":Lorg/json/JSONObject;
    :catch_1
    move-exception v0

    move-object v1, v2

    .end local v2    # "mJson":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    goto :goto_2
.end method

.method private onNewEmailNext(Z)V
    .locals 2
    .param p1, "forceFocus"    # Z

    .prologue
    .line 185
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 186
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v1, 0x7f08006e

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 187
    if-eqz p1, :cond_0

    .line 188
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 189
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 203
    :cond_0
    :goto_0
    return-void

    .line 191
    :cond_1
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/native/client/NativeSettings;->getSanitizedUserEmail()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 192
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v1, 0x7f080070

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 193
    if-eqz p1, :cond_0

    .line 194
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 195
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    goto :goto_0

    .line 199
    :cond_2
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/FragmentChangeEmail;->leavingNewEmailField:Z

    .line 200
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 201
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    goto :goto_0
.end method

.method private onSuccess()V
    .locals 1

    .prologue
    .line 298
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/native/client/NativeSettings;->setUserEmail(Ljava/lang/String;)V

    .line 301
    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 302
    invoke-static {}, Lcom/native/client/NativeSettings;->disableEmailNotification()V

    .line 304
    invoke-virtual {p0}, Lcom/native/client/FragmentChangeEmail;->getActivity()Landroid/app/Activity;

    move-result-object v0

    check-cast v0, Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v0}, Lcom/native/client/ActivityNativeMain;->clearSettingsNotification()V

    .line 307
    :cond_0
    const-string v0, "You have successfully changed your email address."

    invoke-static {v0}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 308
    invoke-virtual {p0}, Lcom/native/client/FragmentChangeEmail;->closeDialog()V

    .line 309
    return-void
.end method

.method private unlockFields()V
    .locals 2

    .prologue
    .line 318
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 319
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 320
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 321
    return-void
.end method


# virtual methods
.method public closeDialog()V
    .locals 4

    .prologue
    .line 207
    iget-object v2, p0, Lcom/native/client/FragmentChangeEmail;->ctx:Ljava/lang/String;

    const-string v3, "close"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    iget-object v2, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    invoke-static {v2}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 211
    invoke-virtual {p0}, Lcom/native/client/FragmentChangeEmail;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 212
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const v2, 0x7f050001

    const v3, 0x7f050006

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 213
    new-instance v0, Lcom/native/client/FragmentSettings;

    invoke-direct {v0}, Lcom/native/client/FragmentSettings;-><init>()V

    .line 214
    .local v0, "frag":Lcom/native/client/FragmentSettings;
    invoke-virtual {p0}, Lcom/native/client/FragmentChangeEmail;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "settings_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->replace(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 215
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 216
    return-void
.end method

.method public onButtonClicked()V
    .locals 8

    .prologue
    const/4 v7, 0x0

    .line 220
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->ctx:Ljava/lang/String;

    const-string v6, "submit"

    invoke-static {v5, v6}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    invoke-direct {p0}, Lcom/native/client/FragmentChangeEmail;->lockFields()V

    .line 223
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v3

    .line 224
    .local v3, "userNewEmail":Ljava/lang/String;
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v2

    .line 226
    .local v2, "userCurrPassword":Ljava/lang/String;
    const/4 v4, 0x0

    .line 228
    .local v4, "wasError":Z
    if-eqz v3, :cond_0

    const-string v5, ""

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    .line 229
    :cond_0
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v6, 0x7f08006e

    invoke-virtual {v5, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 230
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 231
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 232
    const/4 v4, 0x1

    .line 241
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    const-string v5, ""

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    .line 242
    :cond_2
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    const v6, 0x7f08006f

    invoke-virtual {v5, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 243
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 244
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 245
    const/4 v4, 0x1

    .line 248
    :cond_3
    if-eqz v4, :cond_6

    .line 249
    invoke-direct {p0}, Lcom/native/client/FragmentChangeEmail;->unlockFields()V

    .line 267
    :goto_1
    return-void

    .line 234
    :cond_4
    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-static {}, Lcom/native/client/NativeSettings;->getSanitizedUserEmail()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 235
    :cond_5
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v6, 0x7f080070

    invoke-virtual {v5, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 236
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 237
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 238
    const/4 v4, 0x1

    goto :goto_0

    .line 253
    :cond_6
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5, v7}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 254
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v5}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 255
    iget-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    invoke-static {v5}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 258
    invoke-static {v3, v2}, Lcom/native/client/NativeSettings;->changeEmailParams(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 259
    .local v1, "params":Ljava/lang/String;
    new-instance v0, Lcom/native/client/http/RbxHttpPostRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->changeEmailUrl()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lcom/native/client/FragmentChangeEmail$7;

    invoke-direct {v6, p0}, Lcom/native/client/FragmentChangeEmail$7;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-direct {v0, v5, v1, v7, v6}, Lcom/native/client/http/RbxHttpPostRequest;-><init>(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 266
    .local v0, "changeEmailRequest":Lcom/native/client/http/RbxHttpPostRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpPostRequest;->execute()V

    goto :goto_1
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 46
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 48
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->ctx:Ljava/lang/String;

    invoke-static {v0}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 49
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-nez v0, :cond_0

    .line 50
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentChangeEmail;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentChangeEmail;->setStyle(II)V

    .line 53
    :goto_0
    return-void

    .line 52
    :cond_0
    const/4 v0, 0x0

    const v1, 0x103000a

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentChangeEmail;->setStyle(II)V

    goto :goto_0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 8
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 58
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v6

    if-eqz v6, :cond_0

    const v2, 0x7f030039

    .line 59
    .local v2, "containerId":I
    :goto_0
    const/4 v1, 0x0

    .line 61
    .local v1, "cardContents":Landroid/view/View;
    const v6, 0x7f03003b

    const/4 v7, 0x0

    invoke-virtual {p1, v6, p2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v5

    .line 62
    .local v5, "view":Landroid/view/View;
    const v6, 0x7f0f00ec

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    .line 64
    .local v4, "swapContainer":Landroid/widget/LinearLayout;
    invoke-virtual {p1, v2, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    .line 66
    .local v0, "cardContainer":Landroid/view/View;
    const v6, 0x7f0f00eb

    invoke-virtual {v0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 67
    .local v3, "innerContainer":Landroid/widget/LinearLayout;
    const v6, 0x7f030038

    invoke-virtual {p1, v6, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    .line 69
    iput-object v5, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    .line 71
    const v6, 0x7f0f00d7

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxTextView;

    iput-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    .line 72
    const v6, 0x7f0f00e5

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxEditText;

    iput-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    .line 73
    const v6, 0x7f0f00e6

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxEditText;

    iput-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    .line 74
    const v6, 0x7f0f00e7

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxButton;

    iput-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCancelBtn:Lcom/native/client/components/RbxButton;

    .line 75
    const v6, 0x7f0f00e8

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxProgressButton;

    iput-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    .line 77
    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2

    .line 78
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-static {}, Lcom/native/client/NativeSettings;->getSanitizedUserEmail()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setTextBoxText(Ljava/lang/String;)V

    .line 79
    sget-boolean v6, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    if-eqz v6, :cond_1

    .line 80
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    const v7, 0x7f080074

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setText(I)V

    .line 81
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006d

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    .line 98
    :goto_1
    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 99
    const v6, 0x7f0f00e2

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 100
    const v6, 0x7f0f00e9

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    const/16 v7, 0x8

    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 101
    sget-boolean v6, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    if-eqz v6, :cond_4

    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006d

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 111
    :goto_2
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 112
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mViewRef:Landroid/view/View;

    iget-object v7, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v7}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 115
    const v6, 0x7f0f00d6

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangeEmail$1;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$1;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCancelBtn:Lcom/native/client/components/RbxButton;

    new-instance v7, Lcom/native/client/FragmentChangeEmail$2;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$2;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 129
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    new-instance v7, Lcom/native/client/FragmentChangeEmail$3;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$3;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxProgressButton;->setOnRbxClickedListener(Lcom/native/client/components/OnRbxClicked;)V

    .line 136
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    const/4 v7, 0x5

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 137
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangeEmail$4;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$4;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 149
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    new-instance v7, Lcom/native/client/FragmentChangeEmail$5;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$5;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 157
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    const/4 v7, 0x6

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 158
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mCurrentPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangeEmail$6;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangeEmail$6;-><init>(Lcom/native/client/FragmentChangeEmail;)V

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 181
    return-object v5

    .line 58
    .end local v0    # "cardContainer":Landroid/view/View;
    .end local v1    # "cardContents":Landroid/view/View;
    .end local v2    # "containerId":I
    .end local v3    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v4    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v5    # "view":Landroid/view/View;
    :cond_0
    const v2, 0x7f03003a

    goto/16 :goto_0

    .line 83
    .restart local v0    # "cardContainer":Landroid/view/View;
    .restart local v1    # "cardContents":Landroid/view/View;
    .restart local v2    # "containerId":I
    .restart local v3    # "innerContainer":Landroid/widget/LinearLayout;
    .restart local v4    # "swapContainer":Landroid/widget/LinearLayout;
    .restart local v5    # "view":Landroid/view/View;
    :cond_1
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    const v7, 0x7f080073

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setText(I)V

    .line 84
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006c

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    goto/16 :goto_1

    .line 88
    :cond_2
    sget-boolean v6, Lcom/native/client/NativeSettings;->isUserUnder13:Z

    if-eqz v6, :cond_3

    .line 89
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    const v7, 0x7f08006a

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setText(I)V

    .line 90
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006d

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    goto/16 :goto_1

    .line 93
    :cond_3
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mTitleText:Lcom/native/client/components/RbxTextView;

    const v7, 0x7f080069

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setText(I)V

    .line 94
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006c

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    goto/16 :goto_1

    .line 102
    :cond_4
    iget-object v6, p0, Lcom/native/client/FragmentChangeEmail;->mNewEmailField:Lcom/native/client/components/RbxEditText;

    const v7, 0x7f08006c

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    goto/16 :goto_2

    .line 106
    :cond_5
    const v6, 0x7f0f00e4

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxTextView;

    const/16 v7, 0x14

    invoke-static {v7}, Lcom/native/client/Utils;->pixelToDp(I)F

    move-result v7

    float-to-int v7, v7

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setHeight(I)V

    .line 107
    const v6, 0x7f0f00e3

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    const/16 v7, 0x8

    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 108
    const v6, 0x7f0f00e9

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    const/4 v7, 0x4

    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    goto/16 :goto_2
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 325
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 326
    iget-object v0, p0, Lcom/native/client/FragmentChangeEmail;->ctx:Ljava/lang/String;

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 327
    return-void
.end method
