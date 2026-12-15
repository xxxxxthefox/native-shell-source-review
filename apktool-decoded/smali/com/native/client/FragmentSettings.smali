.class public Lcom/native/client/FragmentSettings;
.super Landroid/app/DialogFragment;
.source "FragmentSettings.java"


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "settings_window"


# instance fields
.field private TAG:Ljava/lang/String;

.field private connectFacebookBtn:Lcom/native/client/components/RbxButton;

.field private ctx:Ljava/lang/String;

.field private mChangeEmailBtn:Lcom/native/client/components/RbxButton;

.field private mChangePasswordBtn:Lcom/native/client/components/RbxButton;

.field private mProgressSpinner:Landroid/app/ProgressDialog;

.field private mViewRef:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    .line 18
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 20
    const-string v0, "FragmentSettings"

    iput-object v0, p0, Lcom/native/client/FragmentSettings;->TAG:Ljava/lang/String;

    .line 22
    const-string v0, "settings"

    iput-object v0, p0, Lcom/native/client/FragmentSettings;->ctx:Ljava/lang/String;

    .line 33
    iput-object v1, p0, Lcom/native/client/FragmentSettings;->connectFacebookBtn:Lcom/native/client/components/RbxButton;

    .line 34
    iput-object v1, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    .line 35
    iput-object v1, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    iput-object v1, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentSettings;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSettings;

    .prologue
    .line 18
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->ctx:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public checkNotifications()V
    .locals 8

    .prologue
    const v7, 0x7f0e0010

    const v6, 0x7f0200d4

    const v5, 0x7f0200c4

    const/4 v4, 0x4

    const/4 v3, 0x0

    .line 141
    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/native/client/NativeSettings;->getUserEmail()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 142
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    const v1, 0x7f0f012b

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 143
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setTextColor(I)V

    .line 144
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {v0, v5}, Lcom/native/client/components/RbxButton;->setBackgroundResource(I)V

    .line 151
    :goto_0
    invoke-static {}, Lcom/native/client/NativeSettings;->isPasswordNotificationEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-boolean v0, Lcom/native/client/NativeSettings;->userHasPassword:Z

    if-nez v0, :cond_1

    .line 152
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    const v1, 0x7f0f0129

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 153
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setTextColor(I)V

    .line 154
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {v0, v5}, Lcom/native/client/components/RbxButton;->setBackgroundResource(I)V

    .line 160
    :goto_1
    return-void

    .line 146
    :cond_0
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    const v1, 0x7f0f012b

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 147
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0e0020

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setTextColor(I)V

    .line 148
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {v0, v6}, Lcom/native/client/components/RbxButton;->setBackgroundResource(I)V

    goto :goto_0

    .line 156
    :cond_1
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    const v1, 0x7f0f0129

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 157
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0e0020

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setTextColor(I)V

    .line 158
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    invoke-virtual {v0, v6}, Lcom/native/client/components/RbxButton;->setBackgroundResource(I)V

    goto :goto_1
.end method

.method public closeDialog()V
    .locals 3

    .prologue
    .line 130
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->ctx:Ljava/lang/String;

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v0

    const/high16 v1, 0x7f050000

    const v2, 0x7f050004

    invoke-virtual {v0, v1, v2}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    .line 132
    return-void
.end method

.method public closeSpinner()V
    .locals 1

    .prologue
    .line 170
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;

    if-eqz v0, :cond_0

    .line 171
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;

    invoke-virtual {v0}, Landroid/app/ProgressDialog;->hide()V

    .line 173
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 28
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 30
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentSettings;->setStyle(II)V

    .line 31
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 12
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const v11, 0x7f0f0126

    const/4 v10, 0x0

    .line 39
    iget-object v8, p0, Lcom/native/client/FragmentSettings;->ctx:Ljava/lang/String;

    invoke-static {v8}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 41
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v8

    if-eqz v8, :cond_0

    const v2, 0x7f030050

    .line 43
    .local v2, "containerId":I
    :goto_0
    const/4 v1, 0x0

    .line 45
    .local v1, "cardContainer":Landroid/view/View;
    const v8, 0x7f030053

    invoke-virtual {p1, v8, p2, v10}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    .line 46
    .local v7, "view":Landroid/view/View;
    const v8, 0x7f0f0130

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/LinearLayout;

    .line 48
    .local v6, "swapContainer":Landroid/widget/LinearLayout;
    invoke-virtual {p1, v2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    .line 50
    const v8, 0x7f0f012d

    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    .line 51
    .local v4, "innerContainer":Landroid/widget/LinearLayout;
    const v8, 0x7f03004f

    invoke-virtual {p1, v8, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 53
    const v8, 0x7f0f011d

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    new-instance v9, Lcom/native/client/FragmentSettings$1;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentSettings$1;-><init>(Lcom/native/client/FragmentSettings;)V

    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    const v8, 0x7f0f0127

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxButton;

    iput-object v8, p0, Lcom/native/client/FragmentSettings;->connectFacebookBtn:Lcom/native/client/components/RbxButton;

    .line 62
    const v8, 0x7f0f012a

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxButton;

    iput-object v8, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    .line 63
    const v8, 0x7f0f0128

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxButton;

    iput-object v8, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    .line 64
    const v8, 0x7f0f012c

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/native/client/components/RbxButton;

    .line 66
    .local v0, "cancelBtn":Lcom/native/client/components/RbxButton;
    iget-object v8, p0, Lcom/native/client/FragmentSettings;->mChangeEmailBtn:Lcom/native/client/components/RbxButton;

    new-instance v9, Lcom/native/client/FragmentSettings$2;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentSettings$2;-><init>(Lcom/native/client/FragmentSettings;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    iget-object v8, p0, Lcom/native/client/FragmentSettings;->mChangePasswordBtn:Lcom/native/client/components/RbxButton;

    new-instance v9, Lcom/native/client/FragmentSettings$3;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentSettings$3;-><init>(Lcom/native/client/FragmentSettings;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v8

    if-eqz v8, :cond_1

    .line 89
    invoke-virtual {v7, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v8, v10}, Landroid/view/View;->setVisibility(I)V

    .line 90
    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->updateFacebookButton()V

    .line 92
    iget-object v8, p0, Lcom/native/client/FragmentSettings;->connectFacebookBtn:Lcom/native/client/components/RbxButton;

    new-instance v9, Lcom/native/client/FragmentSettings$4;

    invoke-direct {v9, p0}, Lcom/native/client/FragmentSettings$4;-><init>(Lcom/native/client/FragmentSettings;)V

    invoke-virtual {v8, v9}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    :goto_1
    iput-object v7, p0, Lcom/native/client/FragmentSettings;->mViewRef:Landroid/view/View;

    .line 104
    move-object v5, p0

    .line 105
    .local v5, "ref":Landroid/app/Fragment;
    new-instance v8, Lcom/native/client/FragmentSettings$5;

    invoke-direct {v8, p0}, Lcom/native/client/FragmentSettings$5;-><init>(Lcom/native/client/FragmentSettings;)V

    invoke-virtual {v0, v8}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    :try_start_0
    new-instance v8, Landroid/app/ProgressDialog;

    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->getActivity()Landroid/app/Activity;

    move-result-object v9

    invoke-direct {v8, v9}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    iput-object v8, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    :goto_2
    return-object v7

    .line 41
    .end local v0    # "cancelBtn":Lcom/native/client/components/RbxButton;
    .end local v1    # "cardContainer":Landroid/view/View;
    .end local v2    # "containerId":I
    .end local v4    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v5    # "ref":Landroid/app/Fragment;
    .end local v6    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v7    # "view":Landroid/view/View;
    :cond_0
    const v2, 0x7f030051

    goto/16 :goto_0

    .line 99
    .restart local v0    # "cancelBtn":Lcom/native/client/components/RbxButton;
    .restart local v1    # "cardContainer":Landroid/view/View;
    .restart local v2    # "containerId":I
    .restart local v4    # "innerContainer":Landroid/widget/LinearLayout;
    .restart local v6    # "swapContainer":Landroid/widget/LinearLayout;
    .restart local v7    # "view":Landroid/view/View;
    :cond_1
    invoke-virtual {v7, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    const/16 v9, 0x8

    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 114
    .restart local v5    # "ref":Landroid/app/Fragment;
    :catch_0
    move-exception v3

    .line 115
    .local v3, "e":Ljava/lang/Exception;
    invoke-virtual {v3}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_2
.end method

.method public onResume()V
    .locals 0

    .prologue
    .line 136
    invoke-super {p0}, Landroid/app/DialogFragment;->onResume()V

    .line 137
    invoke-virtual {p0}, Lcom/native/client/FragmentSettings;->checkNotifications()V

    .line 138
    return-void
.end method

.method public showSpinner(Ljava/lang/String;)V
    .locals 1
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 163
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;

    if-eqz v0, :cond_0

    .line 164
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;

    invoke-virtual {v0, p1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 165
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->mProgressSpinner:Landroid/app/ProgressDialog;

    invoke-virtual {v0}, Landroid/app/ProgressDialog;->show()V

    .line 167
    :cond_0
    return-void
.end method

.method public updateFacebookButton()V
    .locals 2

    .prologue
    .line 122
    sget-boolean v0, Lcom/native/client/SocialManager;->isConnectedFacebook:Z

    if-eqz v0, :cond_0

    .line 123
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->connectFacebookBtn:Lcom/native/client/components/RbxButton;

    const-string v1, "Disconnect"

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setText(Ljava/lang/CharSequence;)V

    .line 126
    :goto_0
    return-void

    .line 125
    :cond_0
    iget-object v0, p0, Lcom/native/client/FragmentSettings;->connectFacebookBtn:Lcom/native/client/components/RbxButton;

    const-string v1, "Connect"

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxButton;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0
.end method
