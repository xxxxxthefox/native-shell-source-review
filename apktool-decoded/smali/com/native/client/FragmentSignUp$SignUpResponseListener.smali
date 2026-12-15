.class Lcom/native/client/FragmentSignUp$SignUpResponseListener;
.super Ljava/lang/Object;
.source "FragmentSignUp.java"

# interfaces
.implements Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/FragmentSignUp;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "SignUpResponseListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/FragmentSignUp;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 935
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method protected fireSignupFailure(Lcom/native/client/signup/SignUpResult;)V
    .locals 10
    .param p1, "result"    # Lcom/native/client/signup/SignUpResult;

    .prologue
    .line 1026
    const-string v0, "native.signup"

    const-string v1, "FSU.fireSignupFailure()"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1027
    const-string v0, "native.signup"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "     status:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p1, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1028
    const-string v0, "native.signup"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "     action:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1029
    const-string v0, "native.signup"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "     url:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p1, Lcom/native/client/signup/SignUpResult;->url:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1030
    const-string v0, "native.signup"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "     code:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p1, Lcom/native/client/signup/SignUpResult;->code:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1031
    const-string v0, "native.signup"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "     message:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p1, Lcom/native/client/signup/SignUpResult;->message:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1033
    iget-object v1, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    iget v2, p1, Lcom/native/client/signup/SignUpResult;->code:I

    iget-object v3, p1, Lcom/native/client/signup/SignUpResult;->url:Ljava/lang/String;

    iget-object v4, p1, Lcom/native/client/signup/SignUpResult;->message:Ljava/lang/String;

    iget-object v0, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    .line 1038
    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v5

    .line 1039
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-object v0, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v0}, Lcom/native/client/FragmentSignUp;->access$2000(Lcom/native/client/FragmentSignUp;)J

    move-result-wide v8

    sub-long/2addr v6, v8

    .line 1033
    invoke-static/range {v1 .. v7}, Lcom/native/client/managers/RbxReportingManager;->fireSignupFailure(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 1040
    return-void
.end method

.method public onSignUpPostExecuteFailed(Lcom/native/client/signup/SignUpResult;)V
    .locals 6
    .param p1, "result"    # Lcom/native/client/signup/SignUpResult;

    .prologue
    const/4 v4, 0x0

    .line 953
    if-nez p1, :cond_0

    .line 955
    const-string v3, "Oops! Something went wrong."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 956
    new-instance p1, Lcom/native/client/signup/SignUpResult;

    .end local p1    # "result":Lcom/native/client/signup/SignUpResult;
    invoke-direct {p1}, Lcom/native/client/signup/SignUpResult;-><init>()V

    .line 957
    .restart local p1    # "result":Lcom/native/client/signup/SignUpResult;
    const-string v3, "FailureUnknownError"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    .line 1019
    :goto_0
    invoke-virtual {p0, p1}, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->fireSignupFailure(Lcom/native/client/signup/SignUpResult;)V

    .line 1021
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$1300(Lcom/native/client/FragmentSignUp;)V

    .line 1022
    return-void

    .line 959
    :cond_0
    iget-object v3, p1, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, p1, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_2

    .line 961
    :cond_1
    const-string v3, "Oops! Something went wrong."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 962
    const-string v3, "FailureUnknownError"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto :goto_0

    .line 966
    :cond_2
    iget-object v3, p1, Lcom/native/client/signup/SignUpResult;->status:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 967
    .local v2, "status":Ljava/lang/String;
    const-string v3, "UsernameTaken"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 968
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v4

    const v5, 0x7f08013e

    invoke-static {v3, v4, v5}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 969
    const-string v3, "FailureAlreadyTaken"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto :goto_0

    .line 971
    :cond_3
    const-string v3, "UsernameContainsInvalidCharacters"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 972
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v4

    const v5, 0x7f0800b6

    invoke-static {v3, v4, v5}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 973
    const-string v3, "FailureInvalidCharacters"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto :goto_0

    .line 975
    :cond_4
    const-string v3, "UsernameCannotContainSpaces"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    .line 976
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v4

    const v5, 0x7f080139

    invoke-static {v3, v4, v5}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 977
    const-string v3, "FailureContainsSpaces"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto :goto_0

    .line 979
    :cond_5
    const-string v3, "UsernameInvalid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    .line 980
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v4

    const v5, 0x7f08013b

    invoke-static {v3, v4, v5}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 981
    const-string v3, "FailureInvalidUsername"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 983
    :cond_6
    const-string v3, "BirthdayInvalid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    .line 985
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$2700(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxBirthdayPicker;

    move-result-object v3

    invoke-virtual {v3}, Lcom/native/client/components/RbxBirthdayPicker;->setError()V

    .line 986
    const-string v3, "FailureInvalidBirthday"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 988
    :cond_7
    const-string v3, "GenderInvalid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    .line 989
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$2800(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxGenderPicker;

    move-result-object v3

    invoke-virtual {v3}, Lcom/native/client/components/RbxGenderPicker;->setError()V

    .line 990
    const-string v3, "FailureInvalidGender"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 992
    :cond_8
    const-string v3, "PasswordInvalid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    .line 993
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v4

    const v5, 0x7f0800d7

    invoke-static {v3, v4, v5}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    .line 994
    const-string v3, "FailureInvalidPassword"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 996
    :cond_9
    const-string v3, "Captcha"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    .line 997
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v3}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v0

    .line 998
    .local v0, "context":Landroid/content/Context;
    if-eqz v0, :cond_a

    .line 999
    new-instance v1, Landroid/content/Intent;

    const-class v3, Lcom/native/client/ReCaptchaActivity;

    invoke-direct {v1, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1000
    .local v1, "intent":Landroid/content/Intent;
    const-string v3, "USERNAME_EXTRA"

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v4}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1001
    const-string v3, "ACTION_EXTRA"

    const/4 v4, 0x2

    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1002
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    const/16 v4, 0x3dd

    invoke-virtual {v3, v1, v4}, Lcom/native/client/FragmentSignUp;->startActivityForResult(Landroid/content/Intent;I)V

    .line 1004
    .end local v1    # "intent":Landroid/content/Intent;
    :cond_a
    const-string v3, "FailureAccountCreateFloodcheck"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 1006
    .end local v0    # "context":Landroid/content/Context;
    :cond_b
    const-string v3, "StatusJsonError"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    .line 1007
    const-string v3, "Bad response from server."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 1008
    const-string v3, "FailureJSONParse"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 1010
    :cond_c
    const-string v3, "StatusServerError"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    .line 1011
    const-string v3, "Server error."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 1012
    const-string v3, "FailureAccountCreateFloodcheck"

    iput-object v3, p1, Lcom/native/client/signup/SignUpResult;->reportingAction:Ljava/lang/String;

    goto/16 :goto_0

    .line 1015
    :cond_d
    const-string v3, "There was an error."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    goto/16 :goto_0
.end method

.method public onSignUpPostExecuteSuccess(Lcom/native/client/signup/SignUpResult;)V
    .locals 4
    .param p1, "result"    # Lcom/native/client/signup/SignUpResult;

    .prologue
    .line 939
    const/4 v0, 0x0

    .line 941
    .local v0, "json":Lorg/json/JSONObject;
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    iget-object v2, p1, Lcom/native/client/signup/SignUpResult;->message:Ljava/lang/String;

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .end local v0    # "json":Lorg/json/JSONObject;
    .local v1, "json":Lorg/json/JSONObject;
    move-object v0, v1

    .line 944
    .end local v1    # "json":Lorg/json/JSONObject;
    .restart local v0    # "json":Lorg/json/JSONObject;
    :goto_0
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v3}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/native/client/managers/SessionManager;->setUsername(Ljava/lang/String;)V

    .line 945
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/native/client/managers/SessionManager;->onLoginAfterApiLogin(Lorg/json/JSONObject;)Z

    .line 947
    iget v2, p1, Lcom/native/client/signup/SignUpResult;->code:I

    invoke-static {v2}, Lcom/native/client/managers/RbxReportingManager;->fireSignupSuccess(I)V

    .line 948
    return-void

    .line 942
    :catch_0
    move-exception v2

    goto :goto_0
.end method
