.class Lcom/native/client/FragmentSignUp$SignUpAsyncTask;
.super Landroid/os/AsyncTask;
.source "FragmentSignUp.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/FragmentSignUp;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "SignUpAsyncTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask",
        "<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field mCancel:Z

.field mDayLocal:I

.field mEmailLocal:Ljava/lang/String;

.field mGenderLocal:I

.field mJson:Lorg/json/JSONObject;

.field mMonthLocal:I

.field mPasswordLocal:Ljava/lang/String;

.field mResponse:Ljava/lang/String;

.field mStatus:Ljava/lang/String;

.field mUsernameLocal:Ljava/lang/String;

.field mYearLocal:I

.field startTime:J

.field final synthetic this$0:Lcom/native/client/FragmentSignUp;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;)V
    .locals 8
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    const/4 v4, 0x0

    const/4 v7, 0x1

    const/4 v6, 0x0

    .line 1069
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 1054
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1055
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mPasswordLocal:Ljava/lang/String;

    .line 1056
    iput v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mGenderLocal:I

    .line 1057
    const/16 v3, 0x7d0

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mYearLocal:I

    .line 1058
    iput v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mMonthLocal:I

    .line 1059
    iput v7, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mDayLocal:I

    .line 1060
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mEmailLocal:Ljava/lang/String;

    .line 1062
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    .line 1063
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mJson:Lorg/json/JSONObject;

    .line 1065
    iput-boolean v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mCancel:Z

    .line 1066
    const-wide/16 v4, 0x0

    iput-wide v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    .line 1070
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    .line 1071
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1072
    iput-object v6, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mPasswordLocal:Ljava/lang/String;

    .line 1073
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$2100(Lcom/native/client/FragmentSignUp;)I

    move-result v3

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mGenderLocal:I

    .line 1074
    iget v3, p1, Lcom/native/client/FragmentSignUp;->mYear:I

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mYearLocal:I

    .line 1075
    iget v3, p1, Lcom/native/client/FragmentSignUp;->mMonth:I

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mMonthLocal:I

    .line 1076
    iget v3, p1, Lcom/native/client/FragmentSignUp;->mDay:I

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mDayLocal:I

    .line 1077
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$2200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mEmailLocal:Ljava/lang/String;

    .line 1079
    iget v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mYearLocal:I

    rem-int/lit8 v3, v3, 0x4

    if-nez v3, :cond_0

    iget v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mMonthLocal:I

    if-ne v3, v7, :cond_0

    iget v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mDayLocal:I

    const/16 v4, 0x1d

    if-ne v3, v4, :cond_0

    .line 1080
    const/16 v3, 0x1c

    iput v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mDayLocal:I

    .line 1082
    :cond_0
    const-string v2, ""

    .line 1083
    .local v2, "field":Ljava/lang/String;
    const-string v1, "NotUTF8"

    .line 1085
    .local v1, "error":Ljava/lang/String;
    :try_start_0
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "UTF-8"

    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1093
    :goto_0
    :try_start_1
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "UTF-8"

    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mPasswordLocal:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1100
    :goto_1
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    .line 1101
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2, v1, v7}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1102
    :cond_1
    return-void

    .line 1086
    :catch_0
    move-exception v0

    .line 1087
    .local v0, "e":Ljava/io/UnsupportedEncodingException;
    const-string v3, "Username contains invalid characters."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 1088
    iput-boolean v7, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mCancel:Z

    .line 1089
    const-string v2, "username"

    goto :goto_0

    .line 1094
    .end local v0    # "e":Ljava/io/UnsupportedEncodingException;
    :catch_1
    move-exception v0

    .line 1095
    .restart local v0    # "e":Ljava/io/UnsupportedEncodingException;
    const-string v3, "Password contains invalid characters."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 1096
    const-string v2, "password"

    .line 1097
    iput-boolean v7, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mCancel:Z

    goto :goto_1
.end method


# virtual methods
.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1053
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->doInBackground([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method protected varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 20
    .param p1, "arg0"    # [Ljava/lang/Void;

    .prologue
    .line 1106
    move-object/from16 v0, p0

    iget-boolean v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mCancel:Z

    if-eqz v3, :cond_0

    const/4 v3, 0x0

    .line 1152
    :goto_0
    return-object v3

    .line 1108
    :cond_0
    const-string v11, "Unknown"

    .line 1109
    .local v11, "gender":Ljava/lang/String;
    move-object/from16 v0, p0

    iget v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mGenderLocal:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_3

    const-string v11, "Male"

    .line 1113
    :cond_1
    :goto_1
    move-object/from16 v0, p0

    iget v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mMonthLocal:I

    add-int/lit8 v15, v3, 0x1

    .line 1115
    .local v15, "month":I
    const-string v3, "%d/%d/%d"

    const/4 v4, 0x3

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    const/4 v5, 0x1

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mDayLocal:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    const/4 v5, 0x2

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mYearLocal:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    invoke-static {v3, v4}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 1116
    .local v2, "dateOfBirth":Ljava/lang/String;
    const/4 v3, 0x1

    new-array v14, v3, [Lcom/native/client/http/HttpAgent$HttpHeader;

    .line 1121
    .local v14, "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    :try_start_0
    invoke-static {}, Lcom/native/client/NativeSettings;->isTestSite()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 1122
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$2900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3000(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3100(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3300(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    .line 1126
    .local v16, "s":Ljava/lang/String;
    :goto_2
    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    move-object/from16 v0, v16

    invoke-static {v3, v0}, Lcom/native/client/FragmentSignUp;->access$3900(Lcom/native/client/FragmentSignUp;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 1127
    .local v12, "h":Ljava/lang/String;
    new-instance v13, Lcom/native/client/http/HttpAgent$HttpHeader;

    invoke-direct {v13}, Lcom/native/client/http/HttpAgent$HttpHeader;-><init>()V

    .line 1128
    .local v13, "header":Lcom/native/client/http/HttpAgent$HttpHeader;
    const-string v3, "X-RBXUSER-TOKEN"

    iput-object v3, v13, Lcom/native/client/http/HttpAgent$HttpHeader;->header:Ljava/lang/String;

    .line 1129
    iput-object v12, v13, Lcom/native/client/http/HttpAgent$HttpHeader;->value:Ljava/lang/String;

    .line 1130
    const/4 v3, 0x0

    aput-object v13, v14, v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 1137
    .end local v12    # "h":Ljava/lang/String;
    .end local v13    # "header":Lcom/native/client/http/HttpAgent$HttpHeader;
    .end local v16    # "s":Ljava/lang/String;
    :goto_3
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mPasswordLocal:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mEmailLocal:Ljava/lang/String;

    .line 1138
    invoke-static {v4, v5, v11, v2, v6}, Lcom/native/client/NativeSettings;->signUpUrlArgs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 1137
    invoke-static {v3, v4, v14}, Lcom/native/client/http/HttpAgent;->readUrlToString(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, p0

    iput-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    .line 1139
    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    if-eqz v3, :cond_2

    .line 1142
    :try_start_1
    new-instance v3, Lorg/json/JSONObject;

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, p0

    iput-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mJson:Lorg/json/JSONObject;

    .line 1143
    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v4, "Status"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, p0

    iput-object v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 1152
    :cond_2
    :goto_4
    const/4 v3, 0x0

    goto/16 :goto_0

    .line 1110
    .end local v2    # "dateOfBirth":Ljava/lang/String;
    .end local v14    # "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    .end local v15    # "month":I
    :cond_3
    move-object/from16 v0, p0

    iget v3, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mGenderLocal:I

    const/4 v4, 0x2

    if-ne v3, v4, :cond_1

    const-string v11, "Female"

    goto/16 :goto_1

    .line 1124
    .restart local v2    # "dateOfBirth":Ljava/lang/String;
    .restart local v14    # "headerList":[Lcom/native/client/http/HttpAgent$HttpHeader;
    .restart local v15    # "month":I
    :cond_4
    :try_start_2
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3400(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3500(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3600(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3700(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$3800(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    move-result-object v16

    .restart local v16    # "s":Ljava/lang/String;
    goto/16 :goto_2

    .line 1144
    .end local v16    # "s":Ljava/lang/String;
    :catch_0
    move-exception v10

    .line 1145
    .local v10, "e":Lorg/json/JSONException;
    const-string v3, "FailureJSONParse"

    const/4 v4, 0x0

    .line 1146
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1147
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    move-object/from16 v0, p0

    iget-wide v0, v0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    move-wide/from16 v18, v0

    sub-long v8, v8, v18

    .line 1145
    invoke-static/range {v3 .. v9}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_4

    .line 1133
    .end local v10    # "e":Lorg/json/JSONException;
    :catch_1
    move-exception v3

    goto/16 :goto_3
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1053
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->onPostExecute(Ljava/lang/Void;)V

    return-void
.end method

.method protected onPostExecute(Ljava/lang/Void;)V
    .locals 10
    .param p1, "result"    # Ljava/lang/Void;

    .prologue
    const/4 v2, 0x0

    .line 1157
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 1159
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v1}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v1

    if-nez v1, :cond_1

    .line 1161
    const-string v1, "TaskStillRunning"

    .line 1162
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1163
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1161
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1232
    :cond_0
    :goto_0
    return-void

    .line 1167
    :cond_1
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    if-nez v1, :cond_2

    .line 1169
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v1

    if-nez v1, :cond_0

    .line 1171
    const-string v1, "SignUpAsyncTask cannot get response"

    invoke-static {v1}, Lcom/native/client/Utils;->sendUnexpectedError(Ljava/lang/String;)V

    .line 1172
    const v1, 0x7f080084

    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 1173
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$1300(Lcom/native/client/FragmentSignUp;)V

    .line 1174
    const-string v1, "FailureNoResponse"

    .line 1175
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1176
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1174
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 1180
    :cond_2
    const/4 v0, 0x0

    .line 1181
    .local v0, "errorAlreadyReported":Z
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mJson:Lorg/json/JSONObject;

    if-eqz v1, :cond_3

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    if-nez v1, :cond_5

    .line 1182
    :cond_3
    const-string v1, "Unable to contact server. Please check your internet connection!"

    invoke-static {v1}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 1225
    :cond_4
    :goto_1
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$1300(Lcom/native/client/FragmentSignUp;)V

    .line 1226
    if-nez v0, :cond_0

    .line 1227
    const-string v1, "FailureUnknownError"

    .line 1228
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1229
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1227
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_0

    .line 1184
    :cond_5
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "OK"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 1185
    invoke-static {v2}, Lcom/native/client/managers/RbxReportingManager;->fireSignupSuccess(I)V

    .line 1186
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v1}, Lcom/native/client/FragmentSignUp;->access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v1}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v1

    check-cast v1, Lcom/native/client/NativeActivity;

    invoke-virtual {v2, v3, v4, v1}, Lcom/native/client/managers/SessionManager;->doLoginFromStart(Ljava/lang/String;Ljava/lang/String;Lcom/native/client/NativeActivity;)V

    goto/16 :goto_0

    .line 1189
    :cond_6
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "Already Taken"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 1190
    const-string v1, "FailureAlreadyTaken"

    .line 1191
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1192
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1190
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1193
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f08013e

    invoke-static {v1, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 1194
    const/4 v0, 0x1

    goto :goto_1

    .line 1196
    :cond_7
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "Invalid Characters Used"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 1197
    const-string v1, "FailureInvalidCharacters"

    .line 1198
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1199
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1197
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1200
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f0800b6

    invoke-static {v1, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 1201
    const/4 v0, 0x1

    goto/16 :goto_1

    .line 1203
    :cond_8
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "Username Cannot Contain Spaces"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 1204
    const-string v1, "FailureContainsSpaces"

    .line 1205
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1206
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1204
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1207
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f080139

    invoke-static {v1, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 1208
    const/4 v0, 0x1

    goto/16 :goto_1

    .line 1210
    :cond_9
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "AccountCreationFloodcheck"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 1211
    const-string v1, "FailureAccountCreateFloodcheck"

    .line 1212
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1213
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1211
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1214
    const v1, 0x7f080047

    invoke-static {v1}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 1215
    const/4 v0, 0x1

    goto/16 :goto_1

    .line 1216
    :cond_a
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mStatus:Ljava/lang/String;

    const-string v3, "Invalid username"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 1217
    const-string v1, "FailureInvalidUsername"

    .line 1218
    invoke-static {}, Lcom/native/client/NativeSettings;->signUpUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mResponse:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 1219
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->startTime:J

    sub-long/2addr v6, v8

    .line 1217
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1220
    iget-object v1, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v3

    const v4, 0x7f08013b

    invoke-static {v1, v3, v4}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 1221
    const/4 v0, 0x1

    goto/16 :goto_1
.end method
