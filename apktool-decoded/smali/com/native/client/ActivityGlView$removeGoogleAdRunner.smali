.class public Lcom/native/client/ActivityGlView$removeGoogleAdRunner;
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
    name = "removeGoogleAdRunner"
.end annotation


# instance fields
.field fm:Landroid/app/FragmentManager;


# direct methods
.method public constructor <init>(Landroid/app/FragmentManager;)V
    .locals 0
    .param p1, "f"    # Landroid/app/FragmentManager;

    .prologue
    .line 1028
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1029
    iput-object p1, p0, Lcom/native/client/ActivityGlView$removeGoogleAdRunner;->fm:Landroid/app/FragmentManager;

    .line 1030
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1033
    iget-object v1, p0, Lcom/native/client/ActivityGlView$removeGoogleAdRunner;->fm:Landroid/app/FragmentManager;

    const-string v2, "dialog_ad"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 1034
    .local v0, "frag":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    .line 1036
    iget-object v1, p0, Lcom/native/client/ActivityGlView$removeGoogleAdRunner;->fm:Landroid/app/FragmentManager;

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 1037
    invoke-static {}, Lcom/native/client/ActivityGlView;->access$1600()Lcom/native/client/ActivityGlView;

    move-result-object v1

    invoke-static {v1}, Lcom/native/client/ActivityGlView;->access$800(Lcom/native/client/ActivityGlView;)Landroid/view/SurfaceView;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/SurfaceView;->setVisibility(I)V

    .line 1041
    :cond_0
    return-void
.end method
