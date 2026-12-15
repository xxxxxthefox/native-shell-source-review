.class Lcom/native/client/FragmentSignUp$13;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentSignUp;->onSignUpClicked(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentSignUp;

.field final synthetic val$mUIThreadHandler:Landroid/os/Handler;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;Landroid/os/Handler;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 437
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iput-object p2, p0, Lcom/native/client/FragmentSignUp$13;->val$mUIThreadHandler:Landroid/os/Handler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .prologue
    const/4 v5, 0x1

    .line 440
    const-string v0, ""

    .line 441
    .local v0, "error":Ljava/lang/String;
    const-string v1, ""

    .line 442
    .local v1, "field":Ljava/lang/String;
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 443
    const-string v0, "Empty"

    .line 444
    const-string v1, "username"

    .line 445
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f080116

    invoke-static {v2, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 448
    :cond_0
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 449
    const-string v0, "Empty"

    .line 450
    const-string v1, "password"

    .line 451
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f080115

    invoke-static {v2, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 455
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    .line 456
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1, v0, v5}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 457
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1300(Lcom/native/client/FragmentSignUp;)V

    .line 494
    :goto_0
    return-void

    .line 461
    :cond_2
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v2, v5}, Lcom/native/client/FragmentSignUp;->doPasswordVerifyValidation(Z)V

    .line 462
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v2}, Lcom/native/client/FragmentSignUp;->doEmailValidation()V

    .line 463
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v2}, Lcom/native/client/FragmentSignUp;->doBirthdayValidation()V

    .line 465
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1400(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;

    move-result-object v2

    sget-object v3, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    if-ne v2, v3, :cond_3

    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 466
    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1500(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;

    move-result-object v2

    sget-object v3, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    if-ne v2, v3, :cond_3

    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 467
    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1600(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;

    move-result-object v2

    sget-object v3, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    if-ne v2, v3, :cond_3

    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 468
    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1700(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;

    move-result-object v2

    sget-object v3, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    if-ne v2, v3, :cond_3

    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 469
    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1800(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;

    move-result-object v2

    sget-object v3, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    if-ne v2, v3, :cond_4

    .line 470
    :cond_3
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v2}, Lcom/native/client/FragmentSignUp;->access$1300(Lcom/native/client/FragmentSignUp;)V

    goto :goto_0

    .line 473
    :cond_4
    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13;->val$mUIThreadHandler:Landroid/os/Handler;

    new-instance v3, Lcom/native/client/FragmentSignUp$13$1;

    invoke-direct {v3, p0}, Lcom/native/client/FragmentSignUp$13$1;-><init>(Lcom/native/client/FragmentSignUp$13;)V

    const-wide/16 v4, 0x3e8

    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0
.end method
