.class public Lcom/native/client/FragmentValuePage;
.super Landroid/app/DialogFragment;
.source "FragmentValuePage.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/FragmentValuePage$PAGE;
    }
.end annotation


# instance fields
.field private mPage:Lcom/native/client/FragmentValuePage$PAGE;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 13
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;
    .annotation build Landroid/support/annotation/Nullable;
    .end annotation

    .prologue
    .line 20
    invoke-virtual {p0}, Lcom/native/client/FragmentValuePage;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    .line 21
    .local v0, "args":Landroid/os/Bundle;
    if-eqz v0, :cond_1

    .line 22
    const-string v4, "page"

    invoke-virtual {v0, v4}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/native/client/FragmentValuePage$PAGE;

    iput-object v4, p0, Lcom/native/client/FragmentValuePage;->mPage:Lcom/native/client/FragmentValuePage$PAGE;

    .line 26
    :goto_0
    const v4, 0x7f03005b

    const/4 v5, 0x0

    invoke-virtual {p1, v4, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v3

    .line 29
    .local v3, "view":Landroid/view/View;
    sget-object v4, Lcom/native/client/FragmentValuePage$2;->$SwitchMap$com$native$client$FragmentValuePage$PAGE:[I

    iget-object v5, p0, Lcom/native/client/FragmentValuePage;->mPage:Lcom/native/client/FragmentValuePage$PAGE;

    invoke-virtual {v5}, Lcom/native/client/FragmentValuePage$PAGE;->ordinal()I

    move-result v5

    aget v4, v4, v5

    packed-switch v4, :pswitch_data_0

    .line 46
    const v1, 0x7f03005c

    .line 49
    .local v1, "cardResource":I
    :goto_1
    const v4, 0x7f0f014c

    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/native/client/components/RbxLinearLayout;

    invoke-virtual {p1, v1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 51
    iget-object v4, p0, Lcom/native/client/FragmentValuePage;->mPage:Lcom/native/client/FragmentValuePage$PAGE;

    sget-object v5, Lcom/native/client/FragmentValuePage$PAGE;->MORE:Lcom/native/client/FragmentValuePage$PAGE;

    if-ne v4, v5, :cond_0

    .line 52
    const v4, 0x7f0f014d

    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    .line 53
    .local v2, "gameHubButton":Landroid/view/View;
    if-eqz v2, :cond_0

    .line 54
    new-instance v4, Lcom/native/client/FragmentValuePage$1;

    invoke-direct {v4, p0}, Lcom/native/client/FragmentValuePage$1;-><init>(Lcom/native/client/FragmentValuePage;)V

    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .end local v2    # "gameHubButton":Landroid/view/View;
    :cond_0
    return-object v3

    .line 24
    .end local v1    # "cardResource":I
    .end local v3    # "view":Landroid/view/View;
    :cond_1
    sget-object v4, Lcom/native/client/FragmentValuePage$PAGE;->NONE:Lcom/native/client/FragmentValuePage$PAGE;

    iput-object v4, p0, Lcom/native/client/FragmentValuePage;->mPage:Lcom/native/client/FragmentValuePage$PAGE;

    goto :goto_0

    .line 31
    .restart local v3    # "view":Landroid/view/View;
    :pswitch_0
    const v1, 0x7f03005e

    .line 32
    .restart local v1    # "cardResource":I
    goto :goto_1

    .line 34
    .end local v1    # "cardResource":I
    :pswitch_1
    const v1, 0x7f03005d

    .line 35
    .restart local v1    # "cardResource":I
    goto :goto_1

    .line 37
    .end local v1    # "cardResource":I
    :pswitch_2
    const v1, 0x7f03005f

    .line 38
    .restart local v1    # "cardResource":I
    goto :goto_1

    .line 40
    .end local v1    # "cardResource":I
    :pswitch_3
    const v1, 0x7f030060

    .line 41
    .restart local v1    # "cardResource":I
    goto :goto_1

    .line 43
    .end local v1    # "cardResource":I
    :pswitch_4
    const v1, 0x7f03005a

    .line 44
    .restart local v1    # "cardResource":I
    goto :goto_1

    .line 29
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method
