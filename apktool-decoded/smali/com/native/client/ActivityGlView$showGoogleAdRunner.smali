.class public Lcom/native/client/ActivityGlView$showGoogleAdRunner;
.super Ljava/lang/Object;
.source "ActivityGlView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/ActivityGlView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "showGoogleAdRunner"
.end annotation


# instance fields
.field fm:Landroid/app/FragmentManager;

.field mUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/FragmentManager;Ljava/lang/String;)V
    .locals 0
    .param p1, "f"    # Landroid/app/FragmentManager;
    .param p2, "url"    # Ljava/lang/String;

    .prologue
    .line 1001
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1002
    iput-object p1, p0, Lcom/native/client/ActivityGlView$showGoogleAdRunner;->fm:Landroid/app/FragmentManager;

    .line 1003
    iput-object p2, p0, Lcom/native/client/ActivityGlView$showGoogleAdRunner;->mUrl:Ljava/lang/String;

    .line 1004
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .prologue
    .line 1007
    iget-object v3, p0, Lcom/native/client/ActivityGlView$showGoogleAdRunner;->fm:Landroid/app/FragmentManager;

    invoke-virtual {v3}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 1008
    .local v1, "ft":Landroid/app/FragmentTransaction;
    new-instance v2, Lcom/native/ima/FragmentVideo;

    invoke-direct {v2}, Lcom/native/ima/FragmentVideo;-><init>()V

    .line 1009
    .local v2, "fv":Lcom/native/ima/FragmentVideo;
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1010
    .local v0, "args":Landroid/os/Bundle;
    const-string v3, "GoogleUrl"

    iget-object v4, p0, Lcom/native/client/ActivityGlView$showGoogleAdRunner;->mUrl:Ljava/lang/String;

    invoke-virtual {v0, v3, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1011
    invoke-virtual {v2, v0}, Lcom/native/ima/FragmentVideo;->setArguments(Landroid/os/Bundle;)V

    .line 1012
    const v3, 0x7f0f0094

    const-string v4, "dialog_ad"

    invoke-virtual {v1, v3, v2, v4}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 1013
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 1014
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v3

    invoke-static {v3}, Lcom/native/client/ActivityGlView;->access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;

    move-result-object v3

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, Landroid/view/SurfaceView;->setVisibility(I)V

    .line 1015
    return-void
.end method
