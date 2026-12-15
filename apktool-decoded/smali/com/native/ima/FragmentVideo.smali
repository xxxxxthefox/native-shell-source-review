.class public Lcom/native/ima/FragmentVideo;
.super Landroid/app/DialogFragment;
.source "FragmentVideo.java"


# instance fields
.field private final TAG:Ljava/lang/String;

.field private mGoogleAdUrl:Ljava/lang/String;

.field private mVideoExampleLayout:Landroid/widget/LinearLayout;

.field private mVideoPlayerController:Lcom/native/ima/AdPlayerController;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 13
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 16
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    .line 17
    const-string v0, "RbxIMA_FragmentVideo"

    iput-object v0, p0, Lcom/native/ima/FragmentVideo;->TAG:Ljava/lang/String;

    return-void
.end method

.method private initUi(Landroid/view/View;)V
    .locals 4
    .param p1, "rootView"    # Landroid/view/View;

    .prologue
    .line 44
    const v1, 0x7f0f0150

    .line 45
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/native/ima/AdPlayer;

    .line 48
    .local v0, "mVideoPlayerWithAdPlayback":Lcom/native/ima/AdPlayer;
    new-instance v1, Lcom/native/ima/AdPlayerController;

    invoke-virtual {p0}, Lcom/native/ima/FragmentVideo;->getActivity()Landroid/app/Activity;

    move-result-object v2

    const-string v3, "en"

    invoke-direct {v1, v2, v0, v3}, Lcom/native/ima/AdPlayerController;-><init>(Landroid/content/Context;Lcom/native/ima/AdPlayer;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/native/ima/FragmentVideo;->mVideoPlayerController:Lcom/native/ima/AdPlayerController;

    .line 49
    return-void
.end method


# virtual methods
.method public loadVideo()V
    .locals 4

    .prologue
    .line 37
    iget-object v1, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    const-string v2, ""

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/native/ima/FragmentVideo;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0800b1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 38
    .local v0, "url":Ljava/lang/String;
    :goto_0
    const-string v1, "RbxIMA_FragmentVideo"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "mGoogleAdUrl: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " | url: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    iget-object v1, p0, Lcom/native/ima/FragmentVideo;->mVideoPlayerController:Lcom/native/ima/AdPlayerController;

    invoke-virtual {v1, v0}, Lcom/native/ima/AdPlayerController;->setAdTagUrl(Ljava/lang/String;)V

    .line 40
    iget-object v1, p0, Lcom/native/ima/FragmentVideo;->mVideoPlayerController:Lcom/native/ima/AdPlayerController;

    invoke-virtual {v1}, Lcom/native/ima/AdPlayerController;->requestAndPlayAds()V

    .line 41
    return-void

    .line 37
    .end local v0    # "url":Ljava/lang/String;
    :cond_1
    iget-object v0, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    goto :goto_0
.end method

.method public makeFullscreen(Z)V
    .locals 4
    .param p1, "isFullscreen"    # Z

    .prologue
    .line 55
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_0
    iget-object v2, p0, Lcom/native/ima/FragmentVideo;->mVideoExampleLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-ge v0, v2, :cond_2

    .line 56
    iget-object v2, p0, Lcom/native/ima/FragmentVideo;->mVideoExampleLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 58
    .local v1, "view":Landroid/view/View;
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v2

    const v3, 0x7f0f014f

    if-eq v2, v3, :cond_0

    .line 59
    if-eqz p1, :cond_1

    .line 60
    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    :cond_0
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 62
    :cond_1
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 66
    .end local v1    # "view":Landroid/view/View;
    :cond_2
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 0
    .param p1, "bundle"    # Landroid/os/Bundle;

    .prologue
    .line 20
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onActivityCreated(Landroid/os/Bundle;)V

    .line 21
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 26
    const v2, 0x7f030061

    const/4 v3, 0x0

    invoke-virtual {p1, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    .line 27
    .local v1, "rootView":Landroid/view/View;
    invoke-direct {p0, v1}, Lcom/native/ima/FragmentVideo;->initUi(Landroid/view/View;)V

    .line 29
    invoke-virtual {p0}, Lcom/native/ima/FragmentVideo;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    .line 30
    .local v0, "args":Landroid/os/Bundle;
    if-eqz v0, :cond_0

    .line 31
    const-string v2, "GoogleUrl"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/native/ima/FragmentVideo;->mGoogleAdUrl:Ljava/lang/String;

    .line 33
    :cond_0
    return-object v1
.end method

.method public onPause()V
    .locals 0

    .prologue
    .line 70
    invoke-super {p0}, Landroid/app/DialogFragment;->onPause()V

    .line 71
    return-void
.end method

.method public onResume()V
    .locals 0

    .prologue
    .line 75
    invoke-super {p0}, Landroid/app/DialogFragment;->onResume()V

    .line 76
    invoke-virtual {p0}, Lcom/native/ima/FragmentVideo;->loadVideo()V

    .line 77
    return-void
.end method
