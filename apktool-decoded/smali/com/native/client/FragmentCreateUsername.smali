.class public Lcom/native/client/FragmentCreateUsername;
.super Landroid/app/DialogFragment;
.source "FragmentCreateUsername.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/FragmentCreateUsername$ValidationState;
    }
.end annotation


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "create_username_window"


# instance fields
.field private final ctx:Ljava/lang/String;

.field fbd:Lcom/native/models/FacebookSignupData;

.field private mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

.field private mRipple:Lcom/native/client/components/RbxRipple;

.field private mUsername:Ljava/lang/String;

.field private mUsernameEditText:Landroid/widget/EditText;

.field private mUsernameField:Lcom/native/client/components/RbxEditText;

.field private mValidationState:Lcom/native/client/FragmentCreateUsername$ValidationState;

.field private mViewRef:Landroid/view/View;

.field private mViewRoot:Lcom/native/client/components/RbxLinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 46
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 58
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    .line 59
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    .line 60
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameEditText:Landroid/widget/EditText;

    .line 62
    sget-object v0, Lcom/native/client/FragmentCreateUsername$ValidationState;->NONE:Lcom/native/client/FragmentCreateUsername$ValidationState;

    iput-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mValidationState:Lcom/native/client/FragmentCreateUsername$ValidationState;

    .line 63
    const-string v0, "socialSignUp"

    iput-object v0, p0, Lcom/native/client/FragmentCreateUsername;->ctx:Ljava/lang/String;

    .line 64
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mViewRoot:Lcom/native/client/components/RbxLinearLayout;

    .line 65
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mRipple:Lcom/native/client/components/RbxRipple;

    .line 66
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mViewRef:Landroid/view/View;

    .line 68
    iput-object v1, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentCreateUsername;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 46
    invoke-direct {p0}, Lcom/native/client/FragmentCreateUsername;->onCreateUsernameButtonClicked()V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/FragmentCreateUsername;)Landroid/widget/EditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 46
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameEditText:Landroid/widget/EditText;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/FragmentCreateUsername;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 46
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$202(Lcom/native/client/FragmentCreateUsername;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;
    .param p1, "x1"    # Ljava/lang/String;

    .prologue
    .line 46
    iput-object p1, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$302(Lcom/native/client/FragmentCreateUsername;Lcom/native/client/FragmentCreateUsername$ValidationState;)Lcom/native/client/FragmentCreateUsername$ValidationState;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;
    .param p1, "x1"    # Lcom/native/client/FragmentCreateUsername$ValidationState;

    .prologue
    .line 46
    iput-object p1, p0, Lcom/native/client/FragmentCreateUsername;->mValidationState:Lcom/native/client/FragmentCreateUsername$ValidationState;

    return-object p1
.end method

.method static synthetic access$400(Lcom/native/client/FragmentCreateUsername;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 46
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$500(Lcom/native/client/FragmentCreateUsername;Landroid/os/Handler;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;
    .param p1, "x1"    # Landroid/os/Handler;

    .prologue
    .line 46
    invoke-direct {p0, p1}, Lcom/native/client/FragmentCreateUsername;->launchRemoteUsernameCheck(Landroid/os/Handler;)V

    return-void
.end method

.method static synthetic access$600(Lcom/native/client/FragmentCreateUsername;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;

    .prologue
    .line 46
    invoke-direct {p0}, Lcom/native/client/FragmentCreateUsername;->unlockForm()V

    return-void
.end method

.method static synthetic access$700(Lcom/native/client/FragmentCreateUsername;Z)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentCreateUsername;
    .param p1, "x1"    # Z

    .prologue
    .line 46
    invoke-direct {p0, p1}, Lcom/native/client/FragmentCreateUsername;->launchUsernameSuggestion(Z)V

    return-void
.end method

.method private launchRemoteUsernameCheck(Landroid/os/Handler;)V
    .locals 7
    .param p1, "uiThreadHandler"    # Landroid/os/Handler;

    .prologue
    .line 253
    const-string v1, "username"

    .line 256
    .local v1, "field":Ljava/lang/String;
    :try_start_0
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    const-string v4, "UTF-8"

    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 262
    :goto_0
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 263
    new-instance v2, Lcom/native/client/http/RbxHttpGetRequest;

    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    invoke-static {v3}, Lcom/native/client/NativeSettings;->usernameCheckUrlXBOX(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/native/client/FragmentCreateUsername$7;

    invoke-direct {v4, p0, p1}, Lcom/native/client/FragmentCreateUsername$7;-><init>(Lcom/native/client/FragmentCreateUsername;Landroid/os/Handler;)V

    invoke-direct {v2, v3, v4}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 294
    .local v2, "validationReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v2}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 329
    :goto_1
    return-void

    .line 257
    .end local v2    # "validationReq":Lcom/native/client/http/RbxHttpGetRequest;
    :catch_0
    move-exception v0

    .line 258
    .local v0, "e":Ljava/io/UnsupportedEncodingException;
    const-string v3, "socialSignUp"

    const-string v4, "username"

    const-string v5, "NotUTF8"

    const/4 v6, 0x1

    invoke-static {v3, v4, v5, v6}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 259
    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v4, 0x7f0800b6

    invoke-virtual {v3, v4}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    goto :goto_0

    .line 296
    .end local v0    # "e":Ljava/io/UnsupportedEncodingException;
    :cond_0
    new-instance v2, Lcom/native/client/http/RbxHttpGetRequest;

    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    invoke-static {v3}, Lcom/native/client/NativeSettings;->usernameCheckUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/native/client/FragmentCreateUsername$8;

    invoke-direct {v4, p0, p1}, Lcom/native/client/FragmentCreateUsername$8;-><init>(Lcom/native/client/FragmentCreateUsername;Landroid/os/Handler;)V

    invoke-direct {v2, v3, v4}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 327
    .restart local v2    # "validationReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v2}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    goto :goto_1
.end method

.method private launchUsernameSuggestion(Z)V
    .locals 3
    .param p1, "onLaunch"    # Z

    .prologue
    .line 366
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    iget-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    invoke-static {v1}, Lcom/native/client/NativeSettings;->recommendUsernameUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/native/client/FragmentCreateUsername$9;

    invoke-direct {v2, p0, p1}, Lcom/native/client/FragmentCreateUsername$9;-><init>(Lcom/native/client/FragmentCreateUsername;Z)V

    invoke-direct {v0, v1, v2}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 404
    .local v0, "suggestReq":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 405
    return-void
.end method

.method private onCreateUsernameButtonClicked()V
    .locals 4

    .prologue
    .line 336
    const-string v2, "socialSignUp"

    const-string v3, "signup"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 337
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->mValidationState:Lcom/native/client/FragmentCreateUsername$ValidationState;

    sget-object v3, Lcom/native/client/FragmentCreateUsername$ValidationState;->VALID:Lcom/native/client/FragmentCreateUsername$ValidationState;

    if-ne v2, v3, :cond_1

    .line 338
    invoke-virtual {p0}, Lcom/native/client/FragmentCreateUsername;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f08008e

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 339
    .local v1, "progressText":Ljava/lang/String;
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v3, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v2, v3, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;Ljava/lang/String;)V

    .line 340
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v2}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 342
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    if-eqz v2, :cond_0

    .line 343
    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    iput-object v3, v2, Lcom/native/models/FacebookSignupData;->rbxUsername:Ljava/lang/String;

    .line 344
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 345
    .local v0, "b":Landroid/os/Bundle;
    const-string v2, "facebookData"

    iget-object v3, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 346
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/native/client/SocialManager;->facebookSignupStart(Landroid/os/Bundle;)V

    .line 351
    .end local v0    # "b":Landroid/os/Bundle;
    .end local v1    # "progressText":Ljava/lang/String;
    :cond_0
    :goto_0
    return-void

    .line 350
    :cond_1
    invoke-direct {p0}, Lcom/native/client/FragmentCreateUsername;->validateUsername()V

    goto :goto_0
.end method

.method private unlockForm()V
    .locals 2

    .prologue
    .line 408
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 409
    iget-object v0, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 410
    return-void
.end method

.method private validateUsername()V
    .locals 4

    .prologue
    .line 184
    iget-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v2, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const-string v3, "Validating..."

    invoke-virtual {v1, v2, v3}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;Ljava/lang/String;)V

    .line 185
    iget-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v1}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 187
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 188
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/FragmentCreateUsername$6;

    invoke-direct {v1, p0, v0}, Lcom/native/client/FragmentCreateUsername$6;-><init>(Lcom/native/client/FragmentCreateUsername;Landroid/os/Handler;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 250
    return-void
.end method


# virtual methods
.method public closeDialog()V
    .locals 3

    .prologue
    .line 168
    const-string v1, "socialSignUp"

    const-string v2, "cancel"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    iget-object v1, p0, Lcom/native/client/FragmentCreateUsername;->mViewRef:Landroid/view/View;

    invoke-static {v1}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 172
    invoke-virtual {p0}, Lcom/native/client/FragmentCreateUsername;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v0

    .line 173
    .local v0, "ft":Landroid/app/FragmentTransaction;
    const/high16 v1, 0x7f050000

    const v2, 0x7f050004

    invoke-virtual {v0, v1, v2}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 174
    invoke-virtual {v0, p0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 175
    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    .line 176
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 53
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 55
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentCreateUsername;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentCreateUsername;->setStyle(II)V

    .line 56
    return-void
.end method

.method public onCreateSuccess()V
    .locals 3

    .prologue
    .line 354
    invoke-static {}, Lcom/native/client/NativeSettings;->getKeyValues()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 355
    .local v0, "editor":Landroid/content/SharedPreferences$Editor;
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    const-string v1, "username"

    iget-object v2, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 356
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 358
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/native/client/managers/NotificationManager;->postNotification(I)V

    .line 363
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 12
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;
    .annotation build Landroid/support/annotation/Nullable;
    .end annotation

    .prologue
    .line 74
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v9

    if-eqz v9, :cond_1

    const v3, 0x7f030046

    .line 78
    .local v3, "containerId":I
    :goto_0
    const v9, 0x7f030044

    const/4 v10, 0x0

    invoke-virtual {p1, v9, p2, v10}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    .line 79
    .local v7, "view":Landroid/view/View;
    const v9, 0x7f0f0106

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    .line 81
    .local v5, "swapContainer":Landroid/widget/LinearLayout;
    invoke-virtual {p1, v3, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v2

    .line 83
    .local v2, "cardContainer":Landroid/view/View;
    const v9, 0x7f0f010e

    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    .line 84
    .local v4, "innerContainer":Landroid/widget/LinearLayout;
    const v9, 0x7f030045

    invoke-virtual {p1, v9, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 86
    const v9, 0x7f0f010c

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxProgressButton;

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    .line 87
    const v9, 0x7f0f010b

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/native/client/components/RbxButton;

    .line 88
    .local v1, "cancelButton":Lcom/native/client/components/RbxButton;
    const v9, 0x7f0f010a

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxEditText;

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    .line 89
    const v9, 0x7f0f0107

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxLinearLayout;

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mViewRoot:Lcom/native/client/components/RbxLinearLayout;

    .line 90
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v9}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v9

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameEditText:Landroid/widget/EditText;

    .line 92
    const v9, 0x7f0f0105

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    new-instance v10, Lcom/native/client/FragmentCreateUsername$1;

    invoke-direct {v10, p0}, Lcom/native/client/FragmentCreateUsername$1;-><init>(Lcom/native/client/FragmentCreateUsername;)V

    invoke-virtual {v9, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mCreateUsernameButton:Lcom/native/client/components/RbxProgressButton;

    new-instance v10, Lcom/native/client/FragmentCreateUsername$2;

    invoke-direct {v10, p0}, Lcom/native/client/FragmentCreateUsername$2;-><init>(Lcom/native/client/FragmentCreateUsername;)V

    invoke-virtual {v9, v10}, Lcom/native/client/components/RbxProgressButton;->setOnRbxClickedListener(Lcom/native/client/components/OnRbxClicked;)V

    .line 106
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameEditText:Landroid/widget/EditText;

    const/4 v10, 0x6

    invoke-virtual {v9, v10}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 107
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsernameEditText:Landroid/widget/EditText;

    new-instance v10, Lcom/native/client/FragmentCreateUsername$3;

    invoke-direct {v10, p0}, Lcom/native/client/FragmentCreateUsername$3;-><init>(Lcom/native/client/FragmentCreateUsername;)V

    invoke-virtual {v9, v10}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 126
    new-instance v9, Lcom/native/client/FragmentCreateUsername$4;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentCreateUsername$4;-><init>(Lcom/native/client/FragmentCreateUsername;)V

    invoke-virtual {v1, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    invoke-virtual {p0}, Lcom/native/client/FragmentCreateUsername;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    .line 135
    .local v0, "argsForSignup":Landroid/os/Bundle;
    move-object v8, v7

    .line 136
    .local v8, "viewRef":Landroid/view/View;
    if-eqz v0, :cond_3

    .line 137
    const-string v9, "facebookData"

    invoke-virtual {v0, v9}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v9

    check-cast v9, Lcom/native/models/FacebookSignupData;

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    .line 138
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v9, v9, Lcom/native/models/FacebookSignupData;->realName:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_2

    .line 139
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v9, v9, Lcom/native/models/FacebookSignupData;->realName:Ljava/lang/String;

    iput-object v9, p0, Lcom/native/client/FragmentCreateUsername;->mUsername:Ljava/lang/String;

    .line 140
    const/4 v9, 0x1

    invoke-direct {p0, v9}, Lcom/native/client/FragmentCreateUsername;->launchUsernameSuggestion(Z)V

    .line 141
    const v9, 0x7f0f0108

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxTextView;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v11, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v11, v11, Lcom/native/models/FacebookSignupData;->realName:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ", you\'re almost done!"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Lcom/native/client/components/RbxTextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    :goto_1
    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v9, v9, Lcom/native/models/FacebookSignupData;->profileUrl:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_0

    .line 148
    new-instance v6, Lcom/native/client/http/RbxHttpGetImageRequest;

    iget-object v9, p0, Lcom/native/client/FragmentCreateUsername;->fbd:Lcom/native/models/FacebookSignupData;

    iget-object v9, v9, Lcom/native/models/FacebookSignupData;->profileUrl:Ljava/lang/String;

    new-instance v10, Lcom/native/client/FragmentCreateUsername$5;

    invoke-direct {v10, p0, v8}, Lcom/native/client/FragmentCreateUsername$5;-><init>(Lcom/native/client/FragmentCreateUsername;Landroid/view/View;)V

    invoke-direct {v6, v9, v10}, Lcom/native/client/http/RbxHttpGetImageRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpBitmapRequestFinished;)V

    .line 154
    .local v6, "test":Lcom/native/client/http/RbxHttpGetImageRequest;
    const/4 v9, 0x0

    new-array v9, v9, [Ljava/lang/Void;

    invoke-virtual {v6, v9}, Lcom/native/client/http/RbxHttpGetImageRequest;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 161
    .end local v6    # "test":Lcom/native/client/http/RbxHttpGetImageRequest;
    :cond_0
    :goto_2
    iput-object v7, p0, Lcom/native/client/FragmentCreateUsername;->mViewRef:Landroid/view/View;

    .line 163
    const-string v9, "socialSignUp"

    invoke-static {v9}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 164
    return-object v7

    .line 74
    .end local v0    # "argsForSignup":Landroid/os/Bundle;
    .end local v1    # "cancelButton":Lcom/native/client/components/RbxButton;
    .end local v2    # "cardContainer":Landroid/view/View;
    .end local v3    # "containerId":I
    .end local v4    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v5    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v7    # "view":Landroid/view/View;
    .end local v8    # "viewRef":Landroid/view/View;
    :cond_1
    const v3, 0x7f030047

    goto/16 :goto_0

    .line 144
    .restart local v0    # "argsForSignup":Landroid/os/Bundle;
    .restart local v1    # "cancelButton":Lcom/native/client/components/RbxButton;
    .restart local v2    # "cardContainer":Landroid/view/View;
    .restart local v3    # "containerId":I
    .restart local v4    # "innerContainer":Landroid/widget/LinearLayout;
    .restart local v5    # "swapContainer":Landroid/widget/LinearLayout;
    .restart local v7    # "view":Landroid/view/View;
    .restart local v8    # "viewRef":Landroid/view/View;
    :cond_2
    const v9, 0x7f0f0108

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxTextView;

    const-string v10, "You\'re almost done!"

    invoke-virtual {v9, v10}, Lcom/native/client/components/RbxTextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    .line 158
    :cond_3
    const v9, 0x7f0f0108

    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/native/client/components/RbxTextView;

    const-string v10, "You\'re almost done!"

    invoke-virtual {v9, v10}, Lcom/native/client/components/RbxTextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2
.end method

.method public onStart()V
    .locals 0

    .prologue
    .line 180
    invoke-super {p0}, Landroid/app/DialogFragment;->onStart()V

    .line 181
    return-void
.end method
