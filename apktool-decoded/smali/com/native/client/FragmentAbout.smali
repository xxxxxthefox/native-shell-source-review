.class public Lcom/native/client/FragmentAbout;
.super Landroid/app/Fragment;
.source "FragmentAbout.java"


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "FragmentAbout"


# instance fields
.field private mBackgroundView:Landroid/view/View;

.field private mBaseUrl:Landroid/widget/TextView;

.field private mDialogueView:Landroid/view/View;

.field private mTermsLicenscingPrivacy:Landroid/widget/TextView;

.field private mUserAgent:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0}, Landroid/app/Fragment;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/native/client/FragmentAbout;->mBackgroundView:Landroid/view/View;

    .line 17
    iput-object v0, p0, Lcom/native/client/FragmentAbout;->mDialogueView:Landroid/view/View;

    .line 18
    iput-object v0, p0, Lcom/native/client/FragmentAbout;->mTermsLicenscingPrivacy:Landroid/widget/TextView;

    .line 19
    iput-object v0, p0, Lcom/native/client/FragmentAbout;->mUserAgent:Landroid/widget/TextView;

    .line 20
    iput-object v0, p0, Lcom/native/client/FragmentAbout;->mBaseUrl:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public closeDialog()V
    .locals 3

    .prologue
    .line 76
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v1

    if-nez v1, :cond_0

    .line 77
    const-string v1, "about"

    const-string v2, "close"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    :cond_0
    invoke-virtual {p0}, Lcom/native/client/FragmentAbout;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v0

    .line 80
    .local v0, "ft":Landroid/app/FragmentTransaction;
    const/high16 v1, 0x7f050000

    const v2, 0x7f050004

    invoke-virtual {v0, v1, v2}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 81
    invoke-virtual {v0, p0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 82
    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    .line 83
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v3, 0x0

    .line 24
    const/4 v1, 0x0

    .line 25
    .local v1, "view":Landroid/view/View;
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 27
    const v2, 0x7f030035

    invoke-virtual {p1, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    .line 34
    :goto_0
    const v2, 0x7f0f00c5

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iput-object v2, p0, Lcom/native/client/FragmentAbout;->mBackgroundView:Landroid/view/View;

    .line 35
    const v2, 0x7f0f00c6

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iput-object v2, p0, Lcom/native/client/FragmentAbout;->mDialogueView:Landroid/view/View;

    .line 36
    const v2, 0x7f0f00c7

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/native/client/FragmentAbout;->mTermsLicenscingPrivacy:Landroid/widget/TextView;

    .line 37
    const v2, 0x7f0f00c9

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/native/client/FragmentAbout;->mUserAgent:Landroid/widget/TextView;

    .line 38
    const v2, 0x7f0f00c8

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/native/client/FragmentAbout;->mBaseUrl:Landroid/widget/TextView;

    .line 40
    iget-object v2, p0, Lcom/native/client/FragmentAbout;->mBackgroundView:Landroid/view/View;

    new-instance v3, Lcom/native/client/FragmentAbout$1;

    invoke-direct {v3, p0}, Lcom/native/client/FragmentAbout$1;-><init>(Lcom/native/client/FragmentAbout;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    iget-object v2, p0, Lcom/native/client/FragmentAbout;->mDialogueView:Landroid/view/View;

    if-eqz v2, :cond_0

    .line 49
    iget-object v2, p0, Lcom/native/client/FragmentAbout;->mDialogueView:Landroid/view/View;

    new-instance v3, Lcom/native/client/FragmentAbout$2;

    invoke-direct {v3, p0}, Lcom/native/client/FragmentAbout$2;-><init>(Lcom/native/client/FragmentAbout;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    :cond_0
    const v2, 0x7f08012a

    invoke-virtual {p0, v2}, Lcom/native/client/FragmentAbout;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 56
    .local v0, "res":Ljava/lang/String;
    invoke-virtual {p0}, Lcom/native/client/FragmentAbout;->getActivity()Landroid/app/Activity;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/FragmentAbout;->mTermsLicenscingPrivacy:Landroid/widget/TextView;

    invoke-static {v2, v3, v0}, Lcom/native/client/Utils;->makeTextViewHtml(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 58
    iget-object v2, p0, Lcom/native/client/FragmentAbout;->mUserAgent:Landroid/widget/TextView;

    invoke-static {}, Lcom/native/client/NativeSettings;->userAgent()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    iget-object v2, p0, Lcom/native/client/FragmentAbout;->mBaseUrl:Landroid/widget/TextView;

    invoke-static {}, Lcom/native/client/NativeSettings;->baseUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    return-object v1

    .line 31
    .end local v0    # "res":Ljava/lang/String;
    :cond_1
    const v2, 0x7f030034

    invoke-virtual {p1, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    goto :goto_0
.end method

.method public onResume()V
    .locals 1

    .prologue
    .line 68
    invoke-super {p0}, Landroid/app/Fragment;->onResume()V

    .line 69
    invoke-virtual {p0}, Lcom/native/client/FragmentAbout;->getActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 71
    const-string v0, "AboutScreen"

    invoke-static {v0}, Lcom/native/client/Utils;->sendAnalyticsScreen(Ljava/lang/String;)V

    .line 73
    :cond_0
    return-void
.end method
