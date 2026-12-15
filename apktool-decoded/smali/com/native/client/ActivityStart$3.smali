.class Lcom/native/client/ActivityStart$3;
.super Ljava/lang/Object;
.source "ActivityStart.java"

# interfaces
.implements Lcom/native/client/WelcomeAnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityStart;->onPlayNowButtonClicked()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityStart;

.field final synthetic val$actRef:Landroid/app/Activity;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityStart;Landroid/app/Activity;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityStart;

    .prologue
    .line 323
    iput-object p1, p0, Lcom/native/client/ActivityStart$3;->this$0:Lcom/native/client/ActivityStart;

    iput-object p2, p0, Lcom/native/client/ActivityStart$3;->val$actRef:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationFinished()V
    .locals 3

    .prologue
    .line 326
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/native/client/ActivityStart$3;->val$actRef:Landroid/app/Activity;

    const-class v2, Lcom/native/client/ActivityNativeMain;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 327
    .local v0, "intent":Landroid/content/Intent;
    const/high16 v1, 0x10000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 328
    iget-object v1, p0, Lcom/native/client/ActivityStart$3;->this$0:Lcom/native/client/ActivityStart;

    invoke-virtual {v1, v0}, Lcom/native/client/ActivityStart;->startActivity(Landroid/content/Intent;)V

    .line 329
    return-void
.end method
