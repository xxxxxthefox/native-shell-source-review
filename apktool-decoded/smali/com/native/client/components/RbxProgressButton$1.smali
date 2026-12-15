.class Lcom/native/client/components/RbxProgressButton$1;
.super Ljava/lang/Object;
.source "RbxProgressButton.java"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/components/RbxProgressButton;->animateToButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/components/RbxProgressButton;


# direct methods
.method constructor <init>(Lcom/native/client/components/RbxProgressButton;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/components/RbxProgressButton;

    .prologue
    .line 170
    iput-object p1, p0, Lcom/native/client/components/RbxProgressButton$1;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 2
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 178
    iget-object v0, p0, Lcom/native/client/components/RbxProgressButton$1;->this$0:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE;->BUTTON:Lcom/native/client/components/RbxProgressButton$STATE;

    invoke-static {v0, v1}, Lcom/native/client/components/RbxProgressButton;->access$002(Lcom/native/client/components/RbxProgressButton;Lcom/native/client/components/RbxProgressButton$STATE;)Lcom/native/client/components/RbxProgressButton$STATE;

    .line 179
    iget-object v0, p0, Lcom/native/client/components/RbxProgressButton$1;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-static {v0}, Lcom/native/client/components/RbxProgressButton;->access$100(Lcom/native/client/components/RbxProgressButton;)V

    .line 181
    iget-object v0, p0, Lcom/native/client/components/RbxProgressButton$1;->this$0:Lcom/native/client/components/RbxProgressButton;

    invoke-static {v0}, Lcom/native/client/components/RbxProgressButton;->access$200(Lcom/native/client/components/RbxProgressButton;)V

    .line 182
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 187
    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0
    .param p1, "animation"    # Landroid/view/animation/Animation;

    .prologue
    .line 174
    return-void
.end method
