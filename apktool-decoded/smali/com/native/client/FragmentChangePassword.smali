.class public Lcom/native/client/FragmentChangePassword;
.super Landroid/app/DialogFragment;
.source "FragmentChangePassword.java"


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "change_password_window"

.field protected static final PASSWORD_KEY:Ljava/lang/String; = "password"


# instance fields
.field private TAG:Ljava/lang/String;

.field private ctx:Ljava/lang/String;

.field private leavingOldPasswordField:Z

.field private mArgs:Landroid/os/Bundle;

.field private mCancelBtn:Lcom/native/client/components/RbxButton;

.field private mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

.field private mNewPasswordField:Lcom/native/client/components/RbxEditText;

.field private mOldPasswordField:Lcom/native/client/components/RbxEditText;

.field private mSaveBtn:Lcom/native/client/components/RbxProgressButton;

.field private mTitleText:Lcom/native/client/components/RbxTextView;

.field private mViewRef:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 37
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 38
    const-string v0, "FragmentChangePassword"

    iput-object v0, p0, Lcom/native/client/FragmentChangePassword;->TAG:Ljava/lang/String;

    .line 40
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mArgs:Landroid/os/Bundle;

    .line 42
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mCancelBtn:Lcom/native/client/components/RbxButton;

    .line 43
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    .line 44
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    .line 45
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mTitleText:Lcom/native/client/components/RbxTextView;

    .line 47
    iput-object v1, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    .line 49
    const-string v0, "changePassword"

    iput-object v0, p0, Lcom/native/client/FragmentChangePassword;->ctx:Ljava/lang/String;

    .line 50
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/FragmentChangePassword;->leavingOldPasswordField:Z

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentChangePassword;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;
    .param p1, "x1"    # Z

    .prologue
    .line 37
    invoke-direct {p0, p1}, Lcom/native/client/FragmentChangePassword;->onOldPasswordNext(Z)V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/FragmentChangePassword;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;
    .param p1, "x1"    # Z

    .prologue
    .line 37
    invoke-direct {p0, p1}, Lcom/native/client/FragmentChangePassword;->onNewPasswordNext(Z)V

    return-void
.end method

.method static synthetic access$200(Lcom/native/client/FragmentChangePassword;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    iget-boolean v0, p0, Lcom/native/client/FragmentChangePassword;->leavingOldPasswordField:Z

    return v0
.end method

.method static synthetic access$202(Lcom/native/client/FragmentChangePassword;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;
    .param p1, "x1"    # Z

    .prologue
    .line 37
    iput-boolean p1, p0, Lcom/native/client/FragmentChangePassword;->leavingOldPasswordField:Z

    return p1
.end method

.method static synthetic access$300(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/FragmentChangePassword;)Landroid/view/View;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$500(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/FragmentChangePassword;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$700(Lcom/native/client/FragmentChangePassword;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;

    .prologue
    .line 37
    invoke-direct {p0}, Lcom/native/client/FragmentChangePassword;->unlockFields()V

    return-void
.end method

.method static synthetic access$800(Lcom/native/client/FragmentChangePassword;Ljava/lang/String;ZZ)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Z
    .param p3, "x3"    # Z

    .prologue
    .line 37
    invoke-direct {p0, p1, p2, p3}, Lcom/native/client/FragmentChangePassword;->validatePassword(Ljava/lang/String;ZZ)Z

    move-result v0

    return v0
.end method

.method static synthetic access$900(Lcom/native/client/FragmentChangePassword;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentChangePassword;
    .param p1, "x1"    # Ljava/lang/String;
    .param p2, "x2"    # Ljava/lang/String;
    .param p3, "x3"    # Ljava/lang/String;

    .prologue
    .line 37
    invoke-direct {p0, p1, p2, p3}, Lcom/native/client/FragmentChangePassword;->onPasswordChangeFinished(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private lockFields()V
    .locals 3

    .prologue
    .line 307
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v2, 0x7f080153

    invoke-virtual {v0, v1, v2}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 308
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 309
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 310
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 311
    return-void
.end method

.method private onNewPasswordNext(Z)V
    .locals 3
    .param p1, "forceFocus"    # Z

    .prologue
    .line 393
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 394
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const v1, 0x7f08007b

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 395
    if-eqz p1, :cond_0

    .line 396
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 397
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 398
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 404
    :cond_0
    :goto_0
    return-void

    .line 400
    :cond_1
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Lcom/native/client/FragmentChangePassword;->validatePassword(Ljava/lang/String;ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 401
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 402
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/EditText;->requestFocus()Z

    goto :goto_0
.end method

.method private onOldPasswordNext(Z)V
    .locals 2
    .param p1, "forceFocus"    # Z

    .prologue
    .line 377
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 378
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    const v1, 0x7f08007c

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 379
    if-eqz p1, :cond_0

    .line 380
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    .line 381
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 382
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->clearFocus()V

    .line 390
    :cond_0
    :goto_0
    return-void

    .line 386
    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/FragmentChangePassword;->leavingOldPasswordField:Z

    .line 387
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 388
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->requestFocus()Z

    goto :goto_0
.end method

.method private onPasswordChangeFinished(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9
    .param p1, "response"    # Ljava/lang/String;
    .param p2, "savedUsername"    # Ljava/lang/String;
    .param p3, "userNewPassword"    # Ljava/lang/String;

    .prologue
    .line 321
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->TAG:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Change password response: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 323
    const/4 v1, 0x0

    .line 324
    .local v1, "mJson":Lorg/json/JSONObject;
    const/4 v5, 0x0

    .line 325
    .local v5, "success":Z
    const-string v3, "Request failed. Your password was not changed."

    .line 327
    .local v3, "message":Ljava/lang/String;
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 328
    .end local v1    # "mJson":Lorg/json/JSONObject;
    .local v2, "mJson":Lorg/json/JSONObject;
    if-eqz v2, :cond_0

    .line 329
    :try_start_1
    const-string v6, "Success"

    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v5

    .line 330
    const-string v6, "Message"

    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    move-result-object v3

    :cond_0
    move-object v1, v2

    .line 337
    .end local v2    # "mJson":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    :goto_0
    if-eqz v5, :cond_2

    .line 338
    sget-boolean v6, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-nez v6, :cond_1

    invoke-static {}, Lcom/native/client/NativeSettings;->isPasswordNotificationEnabled()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 339
    const/4 v6, 0x1

    sput-boolean v6, Lcom/native/client/NativeSettings;->userHasPassword:Z

    .line 340
    invoke-static {}, Lcom/native/client/NativeSettings;->disablePasswordNotification()V

    .line 341
    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getActivity()Landroid/app/Activity;

    move-result-object v6

    check-cast v6, Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v6}, Lcom/native/client/ActivityNativeMain;->clearSettingsNotification()V

    .line 344
    :cond_1
    const-string v6, "You have successfully changed your password."

    invoke-static {v6}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 345
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v4

    .line 346
    .local v4, "sm":Lcom/native/client/managers/SessionManager;
    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getActivity()Landroid/app/Activity;

    move-result-object v6

    check-cast v6, Lcom/native/client/NativeActivity;

    invoke-virtual {v4, p2, p3, v6}, Lcom/native/client/managers/SessionManager;->doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V

    .line 348
    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->closeDialog()V

    .line 355
    .end local v4    # "sm":Lcom/native/client/managers/SessionManager;
    :goto_1
    return-void

    .line 332
    :catch_0
    move-exception v0

    .line 333
    .local v0, "e":Lorg/json/JSONException;
    :goto_2
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 334
    invoke-direct {p0}, Lcom/native/client/FragmentChangePassword;->unlockFields()V

    goto :goto_0

    .line 352
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_2
    invoke-direct {p0, v3}, Lcom/native/client/FragmentChangePassword;->processErrorResponse(Ljava/lang/String;)V

    .line 353
    invoke-direct {p0}, Lcom/native/client/FragmentChangePassword;->unlockFields()V

    goto :goto_1

    .line 332
    .end local v1    # "mJson":Lorg/json/JSONObject;
    .restart local v2    # "mJson":Lorg/json/JSONObject;
    :catch_1
    move-exception v0

    move-object v1, v2

    .end local v2    # "mJson":Lorg/json/JSONObject;
    .restart local v1    # "mJson":Lorg/json/JSONObject;
    goto :goto_2
.end method

.method private processErrorResponse(Ljava/lang/String;)V
    .locals 3
    .param p1, "msg"    # Ljava/lang/String;

    .prologue
    const/4 v2, 0x0

    .line 364
    const-string v0, "Password must contain at least 2"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 365
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const-string v1, "Invalid password!"

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 366
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0, v2}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 367
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0, v2}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 374
    :cond_0
    :goto_0
    return-void

    .line 369
    :cond_1
    const-string v0, "Your password could not be changed"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 370
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    const-string v1, "Incorrect password!"

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 371
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0, v2}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 372
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0, v2}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    goto :goto_0
.end method

.method private unlockFields()V
    .locals 2

    .prologue
    .line 314
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 315
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 316
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 317
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 318
    return-void
.end method

.method private validatePassword(Ljava/lang/String;ZZ)Z
    .locals 7
    .param p1, "userNewPassword"    # Ljava/lang/String;
    .param p2, "showErrorNewPass"    # Z
    .param p3, "showErrorConfirmPass"    # Z

    .prologue
    const/4 v3, 0x1

    const/4 v6, 0x0

    .line 271
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 272
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/16 v5, 0x8

    if-ge v4, v5, :cond_1

    .line 273
    if-eqz p2, :cond_0

    .line 274
    iget-object v4, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const v5, 0x7f080124

    invoke-virtual {v4, v5}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 275
    :cond_0
    if-eqz p3, :cond_1

    .line 276
    iget-object v4, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v4, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 303
    :cond_1
    :goto_0
    return v3

    .line 280
    :cond_2
    const-string v4, ".*[0-9].*[0-9].*"

    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    .line 281
    .local v2, "p":Ljava/util/regex/Pattern;
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 282
    .local v0, "m":Ljava/util/regex/Matcher;
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v1

    .line 284
    .local v1, "matches":Z
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x4

    if-ge v4, v5, :cond_5

    .line 285
    if-eqz p2, :cond_3

    .line 286
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const v4, 0x7f08011a

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 287
    :cond_3
    if-eqz p3, :cond_4

    .line 288
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v3, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 303
    :cond_4
    :goto_1
    const/4 v3, 0x0

    goto :goto_0

    .line 289
    :cond_5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/16 v5, 0x14

    if-le v4, v5, :cond_7

    .line 290
    if-eqz p2, :cond_6

    .line 291
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const v4, 0x7f080119

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 292
    :cond_6
    if-eqz p3, :cond_4

    .line 293
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v3, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    goto :goto_1

    .line 294
    :cond_7
    if-nez v1, :cond_1

    .line 295
    if-eqz p2, :cond_8

    .line 296
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    const v4, 0x7f080118

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 297
    :cond_8
    if-eqz p3, :cond_4

    .line 298
    iget-object v3, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v3, v6}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    goto :goto_1
.end method


# virtual methods
.method public closeDialog()V
    .locals 4

    .prologue
    .line 202
    iget-object v2, p0, Lcom/native/client/FragmentChangePassword;->ctx:Ljava/lang/String;

    const-string v3, "close"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 204
    iget-object v2, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    invoke-static {v2}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 206
    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 207
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const v2, 0x7f050001

    const v3, 0x7f050006

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 208
    new-instance v0, Lcom/native/client/FragmentSettings;

    invoke-direct {v0}, Lcom/native/client/FragmentSettings;-><init>()V

    .line 209
    .local v0, "frag":Lcom/native/client/FragmentSettings;
    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "settings_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->replace(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 210
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 211
    return-void
.end method

.method public onButtonClicked()V
    .locals 4

    .prologue
    .line 214
    iget-object v1, p0, Lcom/native/client/FragmentChangePassword;->ctx:Ljava/lang/String;

    const-string v2, "submit"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    invoke-direct {p0}, Lcom/native/client/FragmentChangePassword;->lockFields()V

    .line 218
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 219
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/FragmentChangePassword$9;

    invoke-direct {v1, p0}, Lcom/native/client/FragmentChangePassword$9;-><init>(Lcom/native/client/FragmentChangePassword;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 268
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 58
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 60
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->ctx:Ljava/lang/String;

    invoke-static {v0}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 62
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-nez v0, :cond_0

    .line 63
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentChangePassword;->setStyle(II)V

    .line 66
    :goto_0
    return-void

    .line 65
    :cond_0
    const/4 v0, 0x0

    const v1, 0x103000a

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentChangePassword;->setStyle(II)V

    goto :goto_0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v9, 0x5

    const/4 v8, 0x0

    .line 70
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v6

    if-eqz v6, :cond_0

    const v2, 0x7f03003f

    .line 72
    .local v2, "containerId":I
    :goto_0
    const/4 v1, 0x0

    .line 74
    .local v1, "cardContents":Landroid/view/View;
    const v6, 0x7f030041

    invoke-virtual {p1, v6, p2, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v5

    .line 75
    .local v5, "view":Landroid/view/View;
    const v6, 0x7f0f0104

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    .line 77
    .local v4, "swapContainer":Landroid/widget/LinearLayout;
    invoke-virtual {p1, v2, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    .line 79
    .local v0, "cardContainer":Landroid/view/View;
    const v6, 0x7f0f0103

    invoke-virtual {v0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 80
    .local v3, "innerContainer":Landroid/widget/LinearLayout;
    const v6, 0x7f03003e

    invoke-virtual {p1, v6, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    .line 82
    iput-object v5, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    .line 84
    const v6, 0x7f0f0101

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxButton;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mCancelBtn:Lcom/native/client/components/RbxButton;

    .line 85
    const v6, 0x7f0f0102

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxProgressButton;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    .line 86
    const v6, 0x7f0f00fe

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxEditText;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    .line 87
    const v6, 0x7f0f00ff

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxEditText;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    .line 88
    const v6, 0x7f0f0100

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxEditText;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    .line 89
    const v6, 0x7f0f00f0

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxTextView;

    iput-object v6, p0, Lcom/native/client/FragmentChangePassword;->mTitleText:Lcom/native/client/components/RbxTextView;

    .line 92
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mCancelBtn:Lcom/native/client/components/RbxButton;

    new-instance v7, Lcom/native/client/FragmentChangePassword$1;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$1;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mSaveBtn:Lcom/native/client/components/RbxProgressButton;

    new-instance v7, Lcom/native/client/FragmentChangePassword$2;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$2;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxProgressButton;->setOnRbxClickedListener(Lcom/native/client/components/OnRbxClicked;)V

    .line 106
    const v6, 0x7f0f00ef

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangePassword$3;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$3;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-virtual {v6, v9}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 114
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangePassword$4;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$4;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 126
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    new-instance v7, Lcom/native/client/FragmentChangePassword$5;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$5;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 134
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-virtual {v6, v9}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 135
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangePassword$6;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$6;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 147
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    new-instance v7, Lcom/native/client/FragmentChangePassword$7;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$7;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 159
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    const/4 v7, 0x6

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 160
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mConfirmPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    new-instance v7, Lcom/native/client/FragmentChangePassword$8;

    invoke-direct {v7, p0}, Lcom/native/client/FragmentChangePassword$8;-><init>(Lcom/native/client/FragmentChangePassword;)V

    invoke-virtual {v6, v7}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 181
    sget-boolean v6, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-nez v6, :cond_1

    .line 182
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mTitleText:Lcom/native/client/components/RbxTextView;

    const v7, 0x7f080076

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setText(I)V

    .line 183
    const v6, 0x7f0f00fb

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 184
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    const/16 v7, 0x8

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setVisibility(I)V

    .line 185
    const v6, 0x7f0f00fc

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 186
    const v6, 0x7f0f00fd

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/native/client/components/RbxTextView;

    invoke-virtual {p0}, Lcom/native/client/FragmentChangePassword;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f0e0010

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v7

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxTextView;->setTextColor(I)V

    .line 189
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-virtual {v6}, Landroid/widget/EditText;->requestFocus()Z

    .line 190
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    iget-object v7, p0, Lcom/native/client/FragmentChangePassword;->mNewPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v7}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 198
    :goto_1
    return-object v5

    .line 70
    .end local v0    # "cardContainer":Landroid/view/View;
    .end local v1    # "cardContents":Landroid/view/View;
    .end local v2    # "containerId":I
    .end local v3    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v4    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v5    # "view":Landroid/view/View;
    :cond_0
    const v2, 0x7f030040

    goto/16 :goto_0

    .line 194
    .restart local v0    # "cardContainer":Landroid/view/View;
    .restart local v1    # "cardContents":Landroid/view/View;
    .restart local v2    # "containerId":I
    .restart local v3    # "innerContainer":Landroid/widget/LinearLayout;
    .restart local v4    # "swapContainer":Landroid/widget/LinearLayout;
    .restart local v5    # "view":Landroid/view/View;
    :cond_1
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v6}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v6

    invoke-virtual {v6}, Landroid/widget/EditText;->requestFocus()Z

    .line 195
    iget-object v6, p0, Lcom/native/client/FragmentChangePassword;->mViewRef:Landroid/view/View;

    iget-object v7, p0, Lcom/native/client/FragmentChangePassword;->mOldPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v7}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    goto :goto_1
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 359
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 360
    iget-object v0, p0, Lcom/native/client/FragmentChangePassword;->ctx:Ljava/lang/String;

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    return-void
.end method
