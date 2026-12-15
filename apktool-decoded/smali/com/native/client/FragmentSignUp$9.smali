.class Lcom/native/client/FragmentSignUp$9;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Lcom/native/client/components/OnRbxDateChanged;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentSignUp;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentSignUp;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 263
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$9;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dateChanged(II)V
    .locals 1
    .param p1, "field"    # I
    .param p2, "newValue"    # I

    .prologue
    .line 266
    packed-switch p1, :pswitch_data_0

    .line 277
    :goto_0
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$9;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v0}, Lcom/native/client/FragmentSignUp;->onDateSet()V

    .line 278
    return-void

    .line 268
    :pswitch_0
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$9;->this$0:Lcom/native/client/FragmentSignUp;

    iput p2, v0, Lcom/native/client/FragmentSignUp;->mDay:I

    goto :goto_0

    .line 271
    :pswitch_1
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$9;->this$0:Lcom/native/client/FragmentSignUp;

    iput p2, v0, Lcom/native/client/FragmentSignUp;->mMonth:I

    goto :goto_0

    .line 274
    :pswitch_2
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$9;->this$0:Lcom/native/client/FragmentSignUp;

    iput p2, v0, Lcom/native/client/FragmentSignUp;->mYear:I

    goto :goto_0

    .line 266
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method
