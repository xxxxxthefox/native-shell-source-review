.class public Lcom/native/client/FragmentLogin;
.super Landroid/app/DialogFragment;
.source "FragmentLogin.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "login_window"

.field private static ctx:Ljava/lang/String;


# instance fields
.field private mCancelButton:Lcom/native/client/components/RbxButton;

.field private mLoginButton:Lcom/native/client/components/RbxProgressButton;

.field private mPasswordEditText:Landroid/widget/EditText;

.field private mPasswordField:Lcom/native/client/components/RbxEditText;

.field private mSignupButton:Lcom/native/client/components/RbxButton;

.field private mUsernameEditText:Landroid/widget/EditText;

.field private mUsernameField:Lcom/native/client/components/RbxEditText;

.field private mViewRef:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 39
    const-string v0, "login"

    sput-object v0, Lcom/native/client/FragmentLogin;->ctx:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 31
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 33
    iput-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    .line 34
    iput-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    .line 36
    iput-object v0, p0, Lcom/native/client/FragmentLogin;->mSignupButton:Lcom/native/client/components/RbxButton;

    .line 37
    iput-object v0, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    .line 40
    iput-object v0, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentLogin;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    invoke-direct {p0}, Lcom/native/client/FragmentLogin;->onLoginButtonClick()V

    return-void
.end method

.method static synthetic access$100(Lcom/native/client/FragmentLogin;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    invoke-direct {p0}, Lcom/native/client/FragmentLogin;->switchToSignup()V

    return-void
.end method

.method static synthetic access$200()Ljava/lang/String;
    .locals 1

    .prologue
    .line 31
    sget-object v0, Lcom/native/client/FragmentLogin;->ctx:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/FragmentLogin;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    invoke-direct {p0}, Lcom/native/client/FragmentLogin;->unlockFields()V

    return-void
.end method

.method static synthetic access$500(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mUsernameField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/FragmentLogin;)Landroid/widget/EditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    return-object v0
.end method

.method static synthetic access$700(Lcom/native/client/FragmentLogin;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$800(Lcom/native/client/FragmentLogin;)Landroid/view/View;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentLogin;

    .prologue
    .line 31
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    return-object v0
.end method

.method private onLoginButtonClick()V
    .locals 4

    .prologue
    .line 150
    iget-object v1, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->clearFocus()V

    .line 151
    iget-object v1, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->clearFocus()V

    .line 152
    iget-object v1, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v2, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v3, 0x7f080120

    invoke-virtual {v1, v2, v3}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 154
    iget-object v1, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    invoke-static {v1}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 155
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->lockFields()V

    .line 157
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 159
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/FragmentLogin$5;

    invoke-direct {v1, p0}, Lcom/native/client/FragmentLogin$5;-><init>(Lcom/native/client/FragmentLogin;)V

    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 189
    return-void
.end method

.method private switchToSignup()V
    .locals 4

    .prologue
    .line 271
    sget-object v2, Lcom/native/client/FragmentLogin;->ctx:Ljava/lang/String;

    const-string v3, "signup"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 274
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const v2, 0x7f050002

    const v3, 0x7f050005

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 275
    new-instance v0, Lcom/native/client/FragmentSignUp;

    invoke-direct {v0}, Lcom/native/client/FragmentSignUp;-><init>()V

    .line 276
    .local v0, "fragment":Lcom/native/client/FragmentSignUp;
    invoke-virtual {v1, p0}, Landroid/app/FragmentTransaction;->hide(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 277
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "signup_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->replace(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 278
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 279
    return-void
.end method

.method private unlockFields()V
    .locals 2

    .prologue
    .line 245
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 246
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 247
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 248
    return-void
.end method


# virtual methods
.method public closeDialog()V
    .locals 3

    .prologue
    .line 193
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v1

    if-nez v1, :cond_0

    .line 194
    sget-object v1, Lcom/native/client/FragmentLogin;->ctx:Ljava/lang/String;

    const-string v2, "close"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    :cond_0
    iget-object v1, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    invoke-static {v1}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 197
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v0

    .line 198
    .local v0, "ft":Landroid/app/FragmentTransaction;
    const/high16 v1, 0x7f050000

    const v2, 0x7f050004

    invoke-virtual {v0, v1, v2}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 199
    invoke-virtual {v0, p0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 200
    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    .line 201
    return-void
.end method

.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 1
    .param p1, "notificationId"    # I
    .param p2, "userParams"    # Landroid/os/Bundle;

    .prologue
    .line 206
    sparse-switch p1, :sswitch_data_0

    .line 221
    :cond_0
    :goto_0
    return-void

    .line 208
    :sswitch_0
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 209
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->closeDialog()V

    goto :goto_0

    .line 213
    :sswitch_1
    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->stopLoginActivity()V

    goto :goto_0

    .line 206
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_0
        0x5 -> :sswitch_1
    .end sparse-switch
.end method

.method public lockFields()V
    .locals 1

    .prologue
    .line 240
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 241
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 242
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 47
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 50
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-nez v0, :cond_0

    .line 51
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentLogin;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentLogin;->setStyle(II)V

    .line 54
    :goto_0
    return-void

    .line 53
    :cond_0
    const/4 v0, 0x0

    const v1, 0x103000a

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentLogin;->setStyle(II)V

    goto :goto_0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 59
    const/4 v2, 0x0

    .line 62
    .local v2, "cardContents":Landroid/view/View;
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v8

    if-eqz v8, :cond_0

    const v3, 0x7f03004a

    .line 64
    .local v3, "containerId":I
    :goto_0
    const v8, 0x7f03004c

    const/4 v9, 0x0

    invoke-virtual {p1, v8, p2, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    .line 65
    .local v7, "view":Landroid/view/View;
    const v8, 0x7f0f011b

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/LinearLayout;

    .line 67
    .local v6, "swapContainer":Landroid/widget/LinearLayout;
    invoke-virtual {p1, v3, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    .line 69
    .local v1, "cardContainer":Landroid/view/View;
    const v8, 0x7f0f0119

    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    .line 70
    .local v4, "innerContainer":Landroid/widget/LinearLayout;
    const v8, 0x7f030049

    invoke-virtual {p1, v8, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v2

    .line 73
    const v8, 0x7f0f011a

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    .line 74
    .local v0, "bg":Landroid/widget/LinearLayout;
    const/4 v8, 0x0

    invoke-virtual {v0, v8}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    .line 78
    .local v5, "sessionManager":Lcom/native/client/managers/SessionManager;
    const v8, 0x7f0f0111

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxEditText;

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameField:Lcom/native/client/components/RbxEditText;

    .line 79
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v8

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    .line 81
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    const/4 v9, 0x5

    invoke-virtual {v8, v9}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 82
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getUsername()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 83
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    invoke-virtual {v8}, Landroid/widget/EditText;->requestFocus()Z

    .line 84
    iput-object v7, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    .line 86
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mViewRef:Landroid/view/View;

    iget-object v9, p0, Lcom/native/client/FragmentLogin;->mUsernameEditText:Landroid/widget/EditText;

    invoke-static {v8, v9}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 89
    const v8, 0x7f0f0112

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxEditText;

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    .line 90
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v8}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v8

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    .line 92
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    const/4 v9, 0x6

    invoke-virtual {v8, v9}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 93
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getPassword()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 94
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mPasswordEditText:Landroid/widget/EditText;

    new-instance v9, Lcom/native/client/FragmentLogin$1;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentLogin$1;-><init>(Lcom/native/client/FragmentLogin;)V

    invoke-virtual {v8, v9}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 104
    const v8, 0x7f0f0115

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxButton;

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mCancelButton:Lcom/native/client/components/RbxButton;

    .line 105
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mCancelButton:Lcom/native/client/components/RbxButton;

    new-instance v9, Lcom/native/client/FragmentLogin$2;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentLogin$2;-><init>(Lcom/native/client/FragmentLogin;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    const v8, 0x7f0f0116

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxProgressButton;

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    .line 113
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    new-instance v9, Lcom/native/client/FragmentLogin$3;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentLogin$3;-><init>(Lcom/native/client/FragmentLogin;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxProgressButton;->setOnRbxClickedListener(Lcom/native/client/components/OnRbxClicked;)V

    .line 120
    const v8, 0x7f0f0117

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxButton;

    iput-object v8, p0, Lcom/native/client/FragmentLogin;->mSignupButton:Lcom/native/client/components/RbxButton;

    .line 121
    iget-object v8, p0, Lcom/native/client/FragmentLogin;->mSignupButton:Lcom/native/client/components/RbxButton;

    new-instance v9, Lcom/native/client/FragmentLogin$4;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentLogin$4;-><init>(Lcom/native/client/FragmentLogin;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 129
    return-object v7

    .line 62
    .end local v0    # "bg":Landroid/widget/LinearLayout;
    .end local v1    # "cardContainer":Landroid/view/View;
    .end local v3    # "containerId":I
    .end local v4    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v5    # "sessionManager":Lcom/native/client/managers/SessionManager;
    .end local v6    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v7    # "view":Landroid/view/View;
    :cond_0
    const v3, 0x7f03004b

    goto/16 :goto_0
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 225
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 226
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-nez v0, :cond_0

    .line 227
    sget-object v0, Lcom/native/client/FragmentLogin;->ctx:Ljava/lang/String;

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .prologue
    .line 135
    invoke-super {p0}, Landroid/app/DialogFragment;->onStart()V

    .line 137
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->addObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 138
    return-void
.end method

.method public onStop()V
    .locals 1

    .prologue
    .line 143
    invoke-super {p0}, Landroid/app/DialogFragment;->onStop()V

    .line 145
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->removerObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 146
    return-void
.end method

.method public showLoginActivity()V
    .locals 3

    .prologue
    .line 231
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v2, 0x7f0800be

    invoke-virtual {v0, v1, v2}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 232
    return-void
.end method

.method public stopLoginActivity()V
    .locals 2

    .prologue
    .line 235
    iget-object v0, p0, Lcom/native/client/FragmentLogin;->mLoginButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 236
    invoke-direct {p0}, Lcom/native/client/FragmentLogin;->unlockFields()V

    .line 237
    return-void
.end method
