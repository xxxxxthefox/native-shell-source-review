.class Lcom/native/client/FragmentSignUp$13$1;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/FragmentSignUp$13;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/native/client/FragmentSignUp$13;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp$13;)V
    .locals 0
    .param p1, "this$1"    # Lcom/native/client/FragmentSignUp$13;

    .prologue
    .line 473
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    .prologue
    const/4 v9, 0x0

    .line 476
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v0, v0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$1900(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxProgressButton;

    move-result-object v0

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v2, 0x7f0800f7

    invoke-virtual {v0, v1, v2}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 477
    iget-object v0, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v0, v0, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v0, v2, v3}, Lcom/native/client/FragmentSignUp;->access$2002(Lcom/native/client/FragmentSignUp;J)J

    .line 478
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 479
    new-instance v0, Lcom/native/client/signup/SignUpApiTask;

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v1, v1, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 480
    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$2100(Lcom/native/client/FragmentSignUp;)I

    move-result v1

    iget-object v2, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v2, v2, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iget v2, v2, Lcom/native/client/FragmentSignUp;->mYear:I

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v3, v3, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iget v3, v3, Lcom/native/client/FragmentSignUp;->mMonth:I

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v4, v4, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    iget v4, v4, Lcom/native/client/FragmentSignUp;->mDay:I

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v5, v5, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 484
    invoke-static {v5}, Lcom/native/client/FragmentSignUp;->access$2200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v6, v6, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 485
    invoke-static {v6}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v7, v7, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 486
    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v8, v8, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    .line 487
    invoke-static {v8}, Lcom/native/client/FragmentSignUp;->access$2300(Lcom/native/client/FragmentSignUp;)Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    move-result-object v8

    invoke-direct/range {v0 .. v8}, Lcom/native/client/signup/SignUpApiTask;-><init>(IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;)V

    new-array v1, v9, [Ljava/lang/Void;

    invoke-virtual {v0, v1}, Lcom/native/client/signup/SignUpApiTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 492
    :goto_0
    return-void

    .line 490
    :cond_0
    new-instance v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$13$1;->this$1:Lcom/native/client/FragmentSignUp$13;

    iget-object v1, v1, Lcom/native/client/FragmentSignUp$13;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {v0, v1}, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;)V

    new-array v1, v9, [Ljava/lang/Void;

    invoke-virtual {v0, v1}, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto :goto_0
.end method
