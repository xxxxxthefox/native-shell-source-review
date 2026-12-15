.class Lcom/native/client/FragmentSettings$3;
.super Ljava/lang/Object;
.source "FragmentSettings.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentSettings;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentSettings;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSettings;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentSettings;

    .prologue
    .line 77
    iput-object p1, p0, Lcom/native/client/FragmentSettings$3;->this$0:Lcom/native/client/FragmentSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 80
    iget-object v2, p0, Lcom/native/client/FragmentSettings$3;->this$0:Lcom/native/client/FragmentSettings;

    invoke-virtual {v2}, Lcom/native/client/FragmentSettings;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 81
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const v2, 0x7f050002

    const v3, 0x7f050005

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 82
    new-instance v0, Lcom/native/client/FragmentChangePassword;

    invoke-direct {v0}, Lcom/native/client/FragmentChangePassword;-><init>()V

    .line 83
    .local v0, "fragment":Lcom/native/client/FragmentChangePassword;
    iget-object v2, p0, Lcom/native/client/FragmentSettings$3;->this$0:Lcom/native/client/FragmentSettings;

    invoke-virtual {v2}, Lcom/native/client/FragmentSettings;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "change_password_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->replace(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 84
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 85
    return-void
.end method
