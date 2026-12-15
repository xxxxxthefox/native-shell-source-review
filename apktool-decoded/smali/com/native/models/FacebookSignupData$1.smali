.class final Lcom/native/models/FacebookSignupData$1;
.super Ljava/lang/Object;
.source "FacebookSignupData.java"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/models/FacebookSignupData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator",
        "<",
        "Lcom/native/models/FacebookSignupData;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Lcom/native/models/FacebookSignupData;
    .locals 1
    .param p1, "in"    # Landroid/os/Parcel;

    .prologue
    .line 63
    new-instance v0, Lcom/native/models/FacebookSignupData;

    invoke-direct {v0, p1}, Lcom/native/models/FacebookSignupData;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 60
    invoke-virtual {p0, p1}, Lcom/native/models/FacebookSignupData$1;->createFromParcel(Landroid/os/Parcel;)Lcom/native/models/FacebookSignupData;

    move-result-object v0

    return-object v0
.end method

.method public newArray(I)[Lcom/native/models/FacebookSignupData;
    .locals 1
    .param p1, "size"    # I

    .prologue
    .line 68
    new-array v0, p1, [Lcom/native/models/FacebookSignupData;

    return-object v0
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 60
    invoke-virtual {p0, p1}, Lcom/native/models/FacebookSignupData$1;->newArray(I)[Lcom/native/models/FacebookSignupData;

    move-result-object v0

    return-object v0
.end method
