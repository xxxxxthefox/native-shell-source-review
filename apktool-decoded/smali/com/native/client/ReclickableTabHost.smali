.class public Lcom/native/client/ReclickableTabHost;
.super Landroid/widget/TabHost;
.source "ReclickableTabHost.java"


# instance fields
.field private mMainReference:Lcom/native/client/ActivityNativeMain;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    .prologue
    .line 13
    invoke-direct {p0, p1}, Landroid/widget/TabHost;-><init>(Landroid/content/Context;)V

    .line 10
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/native/client/ReclickableTabHost;->mMainReference:Lcom/native/client/ActivityNativeMain;

    .line 14
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "attrs"    # Landroid/util/AttributeSet;

    .prologue
    .line 17
    invoke-direct {p0, p1, p2}, Landroid/widget/TabHost;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/native/client/ReclickableTabHost;->mMainReference:Lcom/native/client/ActivityNativeMain;

    .line 18
    return-void
.end method


# virtual methods
.method public setActivityRef(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p1, "ref"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 36
    iput-object p1, p0, Lcom/native/client/ReclickableTabHost;->mMainReference:Lcom/native/client/ActivityNativeMain;

    .line 37
    return-void
.end method

.method public setCurrentTab(I)V
    .locals 2
    .param p1, "index"    # I

    .prologue
    .line 25
    invoke-virtual {p0}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v1

    if-ne p1, v1, :cond_0

    .line 26
    iget-object v1, p0, Lcom/native/client/ReclickableTabHost;->mMainReference:Lcom/native/client/ActivityNativeMain;

    invoke-virtual {v1}, Lcom/native/client/ActivityNativeMain;->getTabContents()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Fragment;

    .line 27
    .local v0, "currentFrag":Landroid/app/Fragment;
    instance-of v1, v0, Lcom/native/client/NativeWebFragment;

    if-eqz v1, :cond_0

    .line 28
    check-cast v0, Lcom/native/client/NativeWebFragment;

    .end local v0    # "currentFrag":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/NativeWebFragment;->loadDefaultUrl()V

    .line 33
    :goto_0
    return-void

    .line 32
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/TabHost;->setCurrentTab(I)V

    goto :goto_0
.end method
