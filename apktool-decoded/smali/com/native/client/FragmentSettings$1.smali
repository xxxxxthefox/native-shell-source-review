.class Lcom/native/client/FragmentSettings$1;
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
    .line 53
    iput-object p1, p0, Lcom/native/client/FragmentSettings$1;->this$0:Lcom/native/client/FragmentSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 56
    return-void
.end method
