.class public interface abstract Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;
.super Ljava/lang/Object;
.source "SignUpAsyncTask.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/signup/SignUpAsyncTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "SignUpAsyncTaskListener"
.end annotation


# virtual methods
.method public abstract onSignUpPostExecuteFailed(Lcom/native/client/signup/SignUpResult;)V
.end method

.method public abstract onSignUpPostExecuteSuccess(Lcom/native/client/signup/SignUpResult;)V
.end method
