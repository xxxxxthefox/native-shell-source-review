.class Lcom/native/client/components/RbxGenderPicker$2;
.super Ljava/lang/Object;
.source "RbxGenderPicker.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/components/RbxGenderPicker;->init(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/components/RbxGenderPicker;


# direct methods
.method constructor <init>(Lcom/native/client/components/RbxGenderPicker;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/components/RbxGenderPicker;

    .prologue
    .line 50
    iput-object p1, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3
    .param p1, "v"    # Landroid/view/View;

    .prologue
    const/4 v2, 0x1

    .line 53
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0}, Lcom/native/client/components/RbxGenderPicker;->access$100(Lcom/native/client/components/RbxGenderPicker;)I

    move-result v0

    if-eq v0, v2, :cond_0

    .line 54
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0}, Lcom/native/client/components/RbxGenderPicker;->access$200(Lcom/native/client/components/RbxGenderPicker;)Landroid/widget/ImageView;

    move-result-object v0

    const v1, 0x7f02009c

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 55
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0}, Lcom/native/client/components/RbxGenderPicker;->access$300(Lcom/native/client/components/RbxGenderPicker;)Landroid/widget/ImageView;

    move-result-object v0

    const v1, 0x7f020092

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 56
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0, v2}, Lcom/native/client/components/RbxGenderPicker;->access$102(Lcom/native/client/components/RbxGenderPicker;I)I

    .line 58
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0}, Lcom/native/client/components/RbxGenderPicker;->access$400(Lcom/native/client/components/RbxGenderPicker;)Landroid/widget/LinearLayout;

    move-result-object v0

    const v1, 0x7f0200cd

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 61
    :goto_0
    return-void

    .line 60
    :cond_0
    iget-object v0, p0, Lcom/native/client/components/RbxGenderPicker$2;->this$0:Lcom/native/client/components/RbxGenderPicker;

    invoke-static {v0}, Lcom/native/client/components/RbxGenderPicker;->access$000(Lcom/native/client/components/RbxGenderPicker;)V

    goto :goto_0
.end method
