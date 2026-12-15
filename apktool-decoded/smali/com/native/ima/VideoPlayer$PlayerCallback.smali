.class public interface abstract Lcom/native/ima/VideoPlayer$PlayerCallback;
.super Ljava/lang/Object;
.source "VideoPlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/ima/VideoPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "PlayerCallback"
.end annotation


# virtual methods
.method public abstract onCompleted()V
.end method

.method public abstract onError()V
.end method

.method public abstract onPause()V
.end method

.method public abstract onPlay()V
.end method

.method public abstract onResume()V
.end method
