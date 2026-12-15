.class Landroid/lib/recaptcha/ReCaptcha$1;
.super Landroid/os/Handler;
.source "ReCaptcha.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroid/lib/recaptcha/ReCaptcha;->showChallengeAsync(Ljava/lang/String;Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Landroid/lib/recaptcha/ReCaptcha;

.field final synthetic val$listener:Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;


# direct methods
.method constructor <init>(Landroid/lib/recaptcha/ReCaptcha;Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;)V
    .locals 0
    .param p1, "this$0"    # Landroid/lib/recaptcha/ReCaptcha;

    .prologue
    .line 711
    iput-object p1, p0, Landroid/lib/recaptcha/ReCaptcha$1;->this$0:Landroid/lib/recaptcha/ReCaptcha;

    iput-object p2, p0, Landroid/lib/recaptcha/ReCaptcha$1;->val$listener:Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5
    .param p1, "message"    # Landroid/os/Message;

    .prologue
    const/4 v2, 0x1

    .line 717
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    .line 719
    .local v0, "bitmap":Landroid/graphics/Bitmap;
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    mul-int/lit8 v3, v3, 0x2

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    mul-int/lit8 v4, v4, 0x2

    invoke-static {v0, v3, v4, v2}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v1

    .line 723
    .local v1, "scaled":Landroid/graphics/Bitmap;
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 727
    iget-object v3, p0, Landroid/lib/recaptcha/ReCaptcha$1;->this$0:Landroid/lib/recaptcha/ReCaptcha;

    invoke-virtual {v3, v1}, Landroid/lib/recaptcha/ReCaptcha;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 731
    iget-object v3, p0, Landroid/lib/recaptcha/ReCaptcha$1;->val$listener:Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;

    if-eqz v3, :cond_0

    .line 733
    iget-object v3, p0, Landroid/lib/recaptcha/ReCaptcha$1;->val$listener:Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;

    iget-object v4, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    if-eqz v4, :cond_1

    :goto_0
    iget-object v4, p0, Landroid/lib/recaptcha/ReCaptcha$1;->this$0:Landroid/lib/recaptcha/ReCaptcha;

    invoke-static {v4}, Landroid/lib/recaptcha/ReCaptcha;->access$000(Landroid/lib/recaptcha/ReCaptcha;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v2, v4}, Landroid/lib/recaptcha/ReCaptcha$OnShowChallengeListener;->onChallengeShown(ZLjava/lang/String;)V

    .line 737
    :cond_0
    return-void

    .line 733
    :cond_1
    const/4 v2, 0x0

    goto :goto_0
.end method
