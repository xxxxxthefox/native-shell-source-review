.class Lcom/native/client/FragmentSettings$5;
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
    .line 105
    iput-object p1, p0, Lcom/native/client/FragmentSettings$5;->this$0:Lcom/native/client/FragmentSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 108
    iget-object v0, p0, Lcom/native/client/FragmentSettings$5;->this$0:Lcom/native/client/FragmentSettings;

    invoke-virtual {v0}, Lcom/native/client/FragmentSettings;->closeDialog()V

    .line 109
    return-void
.end method
