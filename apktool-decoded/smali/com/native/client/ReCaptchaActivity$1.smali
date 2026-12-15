.class Lcom/native/client/ReCaptchaActivity$1;
.super Ljava/lang/Object;
.source "ReCaptchaActivity.java"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ReCaptchaActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ReCaptchaActivity;


# direct methods
.method constructor <init>(Lcom/native/client/ReCaptchaActivity;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ReCaptchaActivity;

    .prologue
    .line 78
    iput-object p1, p0, Lcom/native/client/ReCaptchaActivity$1;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 1
    .param p1, "v"    # Landroid/widget/TextView;
    .param p2, "actionId"    # I
    .param p3, "event"    # Landroid/view/KeyEvent;

    .prologue
    .line 81
    const/4 v0, 0x4

    if-ne p2, v0, :cond_0

    .line 82
    iget-object v0, p0, Lcom/native/client/ReCaptchaActivity$1;->this$0:Lcom/native/client/ReCaptchaActivity;

    invoke-static {v0}, Lcom/native/client/ReCaptchaActivity;->access$000(Lcom/native/client/ReCaptchaActivity;)V

    .line 83
    const/4 v0, 0x1

    .line 85
    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
