.class public abstract Lcom/native/client/signup/SignUpAsyncTask;
.super Landroid/os/AsyncTask;
.source "SignUpAsyncTask.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Lcom/native/client/signup/SignUpResult;",
        ">;"
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "native.signup"


# instance fields
.field protected day:I

.field protected email:Ljava/lang/String;

.field protected gender:I

.field protected listener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

.field protected month:I

.field protected password:Ljava/lang/String;

.field private s1:Ljava/lang/String;

.field private s10:Ljava/lang/String;

.field private s2:Ljava/lang/String;

.field private s3:Ljava/lang/String;

.field private s4:Ljava/lang/String;

.field private s5:Ljava/lang/String;

.field private s6:Ljava/lang/String;

.field private s7:Ljava/lang/String;

.field private s8:Ljava/lang/String;

.field private s9:Ljava/lang/String;

.field private final useRbxUserToken:Z

.field protected username:Ljava/lang/String;

.field protected year:I


# direct methods
.method public constructor <init>(IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;)V
    .locals 2
    .param p1, "gender"    # I
    .param p2, "year"    # I
    .param p3, "month"    # I
    .param p4, "day"    # I
    .param p5, "email"    # Ljava/lang/String;
    .param p6, "username"    # Ljava/lang/String;
    .param p7, "password"    # Ljava/lang/String;
    .param p8, "listener"    # Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    .prologue
    const/4 v1, 0x0

    .line 50
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 26
    const-string v0, "Z^#q"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s3:Ljava/lang/String;

    .line 27
    const-string v0, "Fu.*mJ"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s1:Ljava/lang/String;

    .line 28
    const-string v0, "l%=f~RIW"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s4:Ljava/lang/String;

    .line 29
    const-string v0, "L65HQ,v?K"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s2:Ljava/lang/String;

    .line 30
    const-string v0, "hC39$"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s5:Ljava/lang/String;

    .line 31
    const-string v0, "qb@Wl"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s7:Ljava/lang/String;

    .line 32
    const-string v0, "Av=M"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s8:Ljava/lang/String;

    .line 33
    const-string v0, "B7YpO"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s10:Ljava/lang/String;

    .line 34
    const-string v0, "jEda0J~i"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s6:Ljava/lang/String;

    .line 35
    const-string v0, "HZmfcyG9,F"

    iput-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->s9:Ljava/lang/String;

    .line 37
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->useRbxUserToken:Z

    .line 39
    iput-object v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->username:Ljava/lang/String;

    .line 40
    iput-object v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->password:Ljava/lang/String;

    .line 41
    const/4 v0, 0x0

    iput v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->gender:I

    .line 45
    iput-object v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->email:Ljava/lang/String;

    .line 51
    iput-object p8, p0, Lcom/native/client/signup/SignUpAsyncTask;->listener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    .line 53
    iput-object p6, p0, Lcom/native/client/signup/SignUpAsyncTask;->username:Ljava/lang/String;

    .line 54
    iput-object p7, p0, Lcom/native/client/signup/SignUpAsyncTask;->password:Ljava/lang/String;

    .line 55
    iput p1, p0, Lcom/native/client/signup/SignUpAsyncTask;->gender:I

    .line 56
    iput p2, p0, Lcom/native/client/signup/SignUpAsyncTask;->year:I

    .line 57
    iput p3, p0, Lcom/native/client/signup/SignUpAsyncTask;->month:I

    .line 58
    iput p4, p0, Lcom/native/client/signup/SignUpAsyncTask;->day:I

    .line 59
    iput-object p5, p0, Lcom/native/client/signup/SignUpAsyncTask;->email:Ljava/lang/String;

    .line 60
    return-void
.end method

.method private computeHash(Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .param p1, "input"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .prologue
    .line 160
    const-string v4, "SHA-256"

    invoke-static {v4}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v1

    .line 161
    .local v1, "digest":Ljava/security/MessageDigest;
    invoke-virtual {v1}, Ljava/security/MessageDigest;->reset()V

    .line 163
    const-string v4, "UTF-8"

    invoke-virtual {p1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v0

    .line 164
    .local v0, "byteData":[B
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 166
    .local v3, "sb":Ljava/lang/StringBuffer;
    const/4 v2, 0x0

    .local v2, "i":I
    :goto_0
    array-length v4, v0

    if-ge v2, v4, :cond_0

    .line 167
    aget-byte v4, v0, v2

    and-int/lit16 v4, v4, 0xff

    add-int/lit16 v4, v4, 0x100

    const/16 v5, 0x10

    invoke-static {v4, v5}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 166
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 169
    :cond_0
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    return-object v4
.end method


# virtual methods
.method protected varargs doInBackground([Ljava/lang/Void;)Lcom/native/client/signup/SignUpResult;
    .locals 8
    .param p1, "arg0"    # [Ljava/lang/Void;

    .prologue
    .line 69
    :try_start_0
    iget-object v6, p0, Lcom/native/client/signup/SignUpAsyncTask;->username:Ljava/lang/String;

    const-string v7, "UTF-8"

    invoke-static {v6, v7}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v3

    .line 78
    .local v3, "lUsername":Ljava/lang/String;
    :try_start_1
    iget-object v6, p0, Lcom/native/client/signup/SignUpAsyncTask;->password:Ljava/lang/String;

    const-string v7, "UTF-8"

    invoke-static {v6, v7}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_1

    move-result-object v2

    .line 86
    .local v2, "lPassword":Ljava/lang/String;
    invoke-virtual {p0, v3}, Lcom/native/client/signup/SignUpAsyncTask;->getHeaderList(Ljava/lang/String;)[Lcom/native/client/http/HttpAgent$HttpHeader;

    move-result-object v1

    .line 88
    .local v1, "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    invoke-virtual {p0, v3, v2, v1}, Lcom/native/client/signup/SignUpAsyncTask;->doSignupRequest(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Lcom/native/client/signup/SignUpResult;

    move-result-object v4

    .local v4, "result":Lcom/native/client/signup/SignUpResult;
    move-object v5, v4

    .line 90
    .end local v1    # "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    .end local v2    # "lPassword":Ljava/lang/String;
    .end local v3    # "lUsername":Ljava/lang/String;
    .end local v4    # "result":Lcom/native/client/signup/SignUpResult;
    .local v5, "result":Ljava/lang/Object;
    :goto_0
    return-object v5

    .line 70
    .end local v5    # "result":Ljava/lang/Object;
    :catch_0
    move-exception v0

    .line 72
    .local v0, "e":Ljava/io/UnsupportedEncodingException;
    new-instance v4, Lcom/native/client/signup/SignUpResult;

    invoke-direct {v4}, Lcom/native/client/signup/SignUpResult;-><init>()V

    .line 73
    .restart local v4    # "result":Lcom/native/client/signup/SignUpResult;
    iget-object v6, v4, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    const-string v7, "UsernameContainsInvalidCharacters"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v5, v4

    .line 74
    .restart local v5    # "result":Ljava/lang/Object;
    goto :goto_0

    .line 79
    .end local v0    # "e":Ljava/io/UnsupportedEncodingException;
    .end local v4    # "result":Lcom/native/client/signup/SignUpResult;
    .end local v5    # "result":Ljava/lang/Object;
    .restart local v3    # "lUsername":Ljava/lang/String;
    :catch_1
    move-exception v0

    .line 81
    .restart local v0    # "e":Ljava/io/UnsupportedEncodingException;
    new-instance v4, Lcom/native/client/signup/SignUpResult;

    invoke-direct {v4}, Lcom/native/client/signup/SignUpResult;-><init>()V

    .line 82
    .restart local v4    # "result":Lcom/native/client/signup/SignUpResult;
    iget-object v6, v4, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    const-string v7, "PasswordInvalid"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v5, v4

    .line 83
    .restart local v5    # "result":Ljava/lang/Object;
    goto :goto_0
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 17
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/signup/SignUpAsyncTask;->doInBackground([Ljava/lang/Void;)Lcom/native/client/signup/SignUpResult;

    move-result-object v0

    return-object v0
.end method

.method protected abstract doSignupRequest(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Lcom/native/client/signup/SignUpResult;
.end method

.method protected getDateOfBirthParamValue()Ljava/lang/String;
    .locals 5

    .prologue
    .line 111
    iget v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->month:I

    add-int/lit8 v0, v1, 0x1

    .line 112
    .local v0, "adjustedMonth":I
    const-string v1, "%d/%d/%d"

    const/4 v2, 0x3

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x1

    iget v4, p0, Lcom/native/client/signup/SignUpAsyncTask;->day:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x2

    iget v4, p0, Lcom/native/client/signup/SignUpAsyncTask;->year:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, v3

    invoke-static {v1, v2}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method

.method protected getGenderParamValue()Ljava/lang/String;
    .locals 3

    .prologue
    .line 116
    const-string v0, "Unknown"

    .line 117
    .local v0, "gender":Ljava/lang/String;
    iget v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->gender:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    .line 118
    const-string v0, "Male"

    .line 123
    :cond_0
    :goto_0
    return-object v0

    .line 120
    :cond_1
    iget v1, p0, Lcom/native/client/signup/SignUpAsyncTask;->gender:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    .line 121
    const-string v0, "Female"

    goto :goto_0
.end method

.method protected getHeaderList(Ljava/lang/String;)[Lcom/native/client/http/HttpAgent$HttpHeader;
    .locals 6
    .param p1, "username"    # Ljava/lang/String;

    .prologue
    .line 128
    const/4 v2, 0x0

    .line 129
    .local v2, "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    const/4 v0, 0x0

    .line 136
    .local v0, "hash":Ljava/lang/String;
    :try_start_0
    invoke-static {}, Lcom/native/client/NativeSettings;->isTestSite()Z

    move-result v4

    if-eqz v4, :cond_1

    .line 137
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s6:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s7:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s8:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s9:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s10:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 141
    .local v3, "s":Ljava/lang/String;
    :goto_0
    invoke-direct {p0, v3}, Lcom/native/client/signup/SignUpAsyncTask;->computeHash(Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v0

    .line 146
    .end local v3    # "s":Ljava/lang/String;
    :goto_1
    if-eqz v0, :cond_0

    .line 147
    new-instance v1, Lcom/native/client/http/HttpAgent$HttpHeader;

    invoke-direct {v1}, Lcom/native/client/http/HttpAgent$HttpHeader;-><init>()V

    .line 148
    .local v1, "header":Lcom/native/client/http/HttpAgent$HttpHeader;
    const-string v4, "X-RBXUSER-TOKEN"

    iput-object v4, v1, Lcom/native/client/http/HttpAgent$HttpHeader;->header:Ljava/lang/String;

    .line 149
    iput-object v0, v1, Lcom/native/client/http/HttpAgent$HttpHeader;->value:Ljava/lang/String;

    .line 151
    const/4 v4, 0x1

    new-array v2, v4, [Lcom/native/client/http/HttpAgent$HttpHeader;

    .line 152
    const/4 v4, 0x0

    aput-object v1, v2, v4

    .line 156
    .end local v1    # "header":Lcom/native/client/http/HttpAgent$HttpHeader;
    :cond_0
    return-object v2

    .line 139
    :cond_1
    :try_start_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s1:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s2:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s3:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s4:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, p0, Lcom/native/client/signup/SignUpAsyncTask;->s5:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move-result-object v3

    .restart local v3    # "s":Ljava/lang/String;
    goto :goto_0

    .line 142
    .end local v3    # "s":Ljava/lang/String;
    :catch_0
    move-exception v4

    goto :goto_1
.end method

.method protected onPostExecute(Lcom/native/client/signup/SignUpResult;)V
    .locals 1
    .param p1, "result"    # Lcom/native/client/signup/SignUpResult;

    .prologue
    .line 97
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 99
    iget-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->listener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    if-eqz v0, :cond_0

    .line 100
    invoke-virtual {p1}, Lcom/native/client/signup/SignUpResult;->isOk()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 101
    iget-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->listener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    invoke-interface {v0, p1}, Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;->onSignUpPostExecuteSuccess(Lcom/native/client/signup/SignUpResult;)V

    .line 107
    :cond_0
    :goto_0
    return-void

    .line 104
    :cond_1
    iget-object v0, p0, Lcom/native/client/signup/SignUpAsyncTask;->listener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    invoke-interface {v0, p1}, Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;->onSignUpPostExecuteFailed(Lcom/native/client/signup/SignUpResult;)V

    goto :goto_0
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 17
    check-cast p1, Lcom/native/client/signup/SignUpResult;

    invoke-virtual {p0, p1}, Lcom/native/client/signup/SignUpAsyncTask;->onPostExecute(Lcom/native/client/signup/SignUpResult;)V

    return-void
.end method
