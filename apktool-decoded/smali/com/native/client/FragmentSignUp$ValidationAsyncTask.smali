.class Lcom/native/client/FragmentSignUp$ValidationAsyncTask;
.super Landroid/os/AsyncTask;
.source "FragmentSignUp.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/FragmentSignUp;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "ValidationAsyncTask"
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
.field mJson:Lorg/json/JSONObject;

.field mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

.field mPasswordLocal:Ljava/lang/String;

.field mResponse:Ljava/lang/String;

.field mUsernameLocal:Ljava/lang/String;

.field final synthetic this$0:Lcom/native/client/FragmentSignUp;


# direct methods
.method constructor <init>(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$ValidationOp;)V
    .locals 6
    .param p1, "this$0"    # Lcom/native/client/FragmentSignUp;
    .param p2, "op"    # Lcom/native/client/FragmentSignUp$ValidationOp;

    .prologue
    const/4 v5, 0x1

    const/4 v3, 0x0

    .line 691
    iput-object p1, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 685
    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;

    .line 686
    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mPasswordLocal:Ljava/lang/String;

    .line 687
    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    .line 688
    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    .line 692
    iput-object p2, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

    .line 693
    const-string v2, ""

    .line 694
    .local v2, "field":Ljava/lang/String;
    const-string v1, "NotUTF8"

    .line 696
    .local v1, "error":Ljava/lang/String;
    :try_start_0
    const-string v2, "username"

    .line 697
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "UTF-8"

    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 705
    :try_start_1
    const-string v2, "password"

    .line 706
    invoke-static {p1}, Lcom/native/client/FragmentSignUp;->access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "UTF-8"

    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mPasswordLocal:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_1

    .line 712
    :goto_0
    return-void

    .line 698
    :catch_0
    move-exception v0

    .line 699
    .local v0, "e":Ljava/io/UnsupportedEncodingException;
    const-string v3, "Username contains invalid characters."

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 700
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2, v1, v5}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_0

    .line 707
    .end local v0    # "e":Ljava/io/UnsupportedEncodingException;
    :catch_1
    move-exception v0

    .line 708
    .restart local v0    # "e":Ljava/io/UnsupportedEncodingException;
    const-string v3, "Password contains invalid characters"

    invoke-static {v3}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 709
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2, v1, v5}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_0
.end method


# virtual methods
.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 682
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->doInBackground([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method protected varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 7
    .param p1, "arg0"    # [Ljava/lang/Void;

    .prologue
    const/4 v6, 0x0

    .line 716
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

    sget-object v4, Lcom/native/client/FragmentSignUp$ValidationOp;->USERNAME:Lcom/native/client/FragmentSignUp$ValidationOp;

    if-ne v3, v4, :cond_1

    const-string v2, "username"

    .line 717
    .local v2, "field":Ljava/lang/String;
    :goto_0
    const-string v1, ""

    .line 718
    .local v1, "error":Ljava/lang/String;
    sget-object v3, Lcom/native/client/FragmentSignUp$14;->$SwitchMap$com$native$client$FragmentSignUp$ValidationOp:[I

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

    invoke-virtual {v4}, Lcom/native/client/FragmentSignUp$ValidationOp;->ordinal()I

    move-result v4

    aget v3, v3, v4

    packed-switch v3, :pswitch_data_0

    .line 735
    :goto_1
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    if-eqz v3, :cond_4

    .line 738
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 746
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    .line 747
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {v3, v2, v1, v4}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 750
    :cond_0
    return-object v6

    .line 716
    .end local v1    # "error":Ljava/lang/String;
    .end local v2    # "field":Ljava/lang/String;
    :cond_1
    const-string v2, "password"

    goto :goto_0

    .line 721
    .restart local v1    # "error":Ljava/lang/String;
    .restart local v2    # "field":Ljava/lang/String;
    :pswitch_0
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 722
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;

    invoke-static {v3}, Lcom/native/client/NativeSettings;->usernameCheckUrlXBOX(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6, v6}, Lcom/native/client/http/HttpAgent;->readUrlToString(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    goto :goto_1

    .line 724
    :cond_2
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;

    invoke-static {v3}, Lcom/native/client/NativeSettings;->usernameCheckUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6, v6}, Lcom/native/client/http/HttpAgent;->readUrlToString(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    goto :goto_1

    .line 728
    :pswitch_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 729
    iget-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mPasswordLocal:Ljava/lang/String;

    invoke-static {v3, v4}, Lcom/native/client/NativeSettings;->passwordCheckUrlXBOX(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6, v6}, Lcom/native/client/http/HttpAgent;->readUrlToString(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    goto :goto_1

    .line 731
    :cond_3
    invoke-static {}, Lcom/native/client/NativeSettings;->passwordCheckUrl()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mUsernameLocal:Ljava/lang/String;

    iget-object v5, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mPasswordLocal:Ljava/lang/String;

    invoke-static {v4, v5}, Lcom/native/client/NativeSettings;->passwordCheckUrlArgs(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4, v6}, Lcom/native/client/http/HttpAgent;->readUrlToString(Ljava/lang/String;Ljava/lang/String;[Lcom/native/client/http/HttpAgent$HttpHeader;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    goto :goto_1

    .line 739
    :catch_0
    move-exception v0

    .line 740
    .local v0, "e":Lorg/json/JSONException;
    const-string v1, "ValidationJSONException"

    .line 741
    goto :goto_2

    .line 744
    .end local v0    # "e":Lorg/json/JSONException;
    :cond_4
    const-string v1, "NoResponse"

    goto :goto_2

    .line 718
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 682
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->onPostExecute(Ljava/lang/Void;)V

    return-void
.end method

.method protected onPostExecute(Ljava/lang/Void;)V
    .locals 11
    .param p1, "result"    # Ljava/lang/Void;

    .prologue
    const/4 v10, 0x1

    .line 755
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 757
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

    sget-object v7, Lcom/native/client/FragmentSignUp$ValidationOp;->USERNAME:Lcom/native/client/FragmentSignUp$ValidationOp;

    if-ne v6, v7, :cond_0

    const-string v3, "username"

    .line 758
    .local v3, "field":Ljava/lang/String;
    :goto_0
    const-string v1, ""

    .line 760
    .local v1, "error":Ljava/lang/String;
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-virtual {v6}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v6

    if-nez v6, :cond_1

    .line 762
    const-string v1, "WindowClosed"

    .line 763
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v3, v1, v10}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 852
    :goto_1
    return-void

    .line 757
    .end local v1    # "error":Ljava/lang/String;
    .end local v3    # "field":Ljava/lang/String;
    :cond_0
    const-string v3, "password"

    goto :goto_0

    .line 767
    .restart local v1    # "error":Ljava/lang/String;
    .restart local v3    # "field":Ljava/lang/String;
    :cond_1
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mResponse:Ljava/lang/String;

    if-nez v6, :cond_4

    .line 769
    invoke-static {}, Lcom/native/client/Utils;->alertIfNetworkNotConnected()Z

    move-result v6

    if-nez v6, :cond_2

    .line 771
    const-string v6, "ValidationAsyncTask cannot get response"

    invoke-static {v6}, Lcom/native/client/Utils;->sendUnexpectedError(Ljava/lang/String;)V

    .line 772
    const v6, 0x7f080084

    invoke-static {v6}, Lcom/native/client/Utils;->alertExclusively(I)Landroid/app/AlertDialog;

    .line 774
    :cond_2
    const-string v1, "NoResponse"

    .line 781
    :cond_3
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_5

    .line 782
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v3, v1, v10}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_1

    .line 775
    :cond_4
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    if-nez v6, :cond_3

    .line 777
    const-string v6, "ValidationAsyncTask cannot parse JSON #1"

    invoke-static {v6}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 778
    const-string v1, "JSONParseFailure"

    goto :goto_2

    .line 787
    :cond_5
    :try_start_0
    sget-object v6, Lcom/native/client/FragmentSignUp$14;->$SwitchMap$com$native$client$FragmentSignUp$ValidationOp:[I

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mOp:Lcom/native/client/FragmentSignUp$ValidationOp;

    invoke-virtual {v7}, Lcom/native/client/FragmentSignUp$ValidationOp;->ordinal()I

    move-result v7

    aget v6, v6, v7
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    packed-switch v6, :pswitch_data_0

    .line 848
    :goto_3
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_d

    .line 849
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v3, v10}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_1

    .line 790
    :pswitch_0
    :try_start_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v6

    if-eqz v6, :cond_8

    .line 791
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "IsValid"

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v5

    .line 792
    .local v5, "isUsernameValid":Z
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "ErrorMessage"

    const-string v8, ""

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 793
    .local v2, "errorMessage":Ljava/lang/String;
    if-eqz v5, :cond_6

    .line 794
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1402(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;

    .line 795
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$2400(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    .line 843
    .end local v2    # "errorMessage":Ljava/lang/String;
    .end local v5    # "isUsernameValid":Z
    :catch_0
    move-exception v0

    .line 844
    .local v0, "e":Lorg/json/JSONException;
    const-string v6, "ValidationAsyncTask cannot parse JSON #2"

    invoke-static {v6}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 845
    const-string v1, "JSONReadFailure"

    goto :goto_3

    .line 798
    .end local v0    # "e":Lorg/json/JSONException;
    .restart local v2    # "errorMessage":Ljava/lang/String;
    .restart local v5    # "isUsernameValid":Z
    :cond_6
    :try_start_2
    const-string v6, "already in use"

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_7

    .line 799
    new-instance v6, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {v6, v7}, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;)V

    const/4 v7, 0x0

    new-array v7, v7, [Ljava/lang/Void;

    invoke-virtual {v6, v7}, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 806
    :goto_4
    const-string v1, "UsernameInvalidWeb"

    goto :goto_3

    .line 803
    :cond_7
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v6}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v6

    const-string v7, ""

    invoke-virtual {v6, v7}, Lcom/native/client/components/RbxEditText;->setTextBoxText(Ljava/lang/String;)V

    .line 804
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    const v8, 0x7f08013a

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V

    goto :goto_4

    .line 809
    .end local v2    # "errorMessage":Ljava/lang/String;
    .end local v5    # "isUsernameValid":Z
    :cond_8
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "data"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v6

    if-eqz v6, :cond_9

    .line 810
    new-instance v6, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-direct {v6, v7}, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;)V

    const/4 v7, 0x0

    new-array v7, v7, [Ljava/lang/Void;

    invoke-virtual {v6, v7}, Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 811
    const-string v1, "UsernameInvalidWeb"

    goto/16 :goto_3

    .line 813
    :cond_9
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1402(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;

    .line 814
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$2400(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    goto/16 :goto_3

    .line 819
    :pswitch_1
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v6

    if-eqz v6, :cond_b

    .line 820
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "IsValid"

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    .line 821
    .local v4, "isPasswordValid":Z
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "ErrorMessage"

    const-string v8, ""

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 822
    .restart local v2    # "errorMessage":Ljava/lang/String;
    if-eqz v4, :cond_a

    .line 823
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1602(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;

    .line 824
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$2400(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    goto/16 :goto_3

    .line 826
    :cond_a
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1602(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;

    .line 827
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    invoke-static {v6, v7, v2}, Lcom/native/client/FragmentSignUp;->access$2500(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 828
    move-object v1, v2

    goto/16 :goto_3

    .line 831
    .end local v2    # "errorMessage":Ljava/lang/String;
    .end local v4    # "isPasswordValid":Z
    :cond_b
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "success"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v6

    if-eq v6, v10, :cond_c

    .line 833
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    iget-object v8, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v9, "error"

    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$2500(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 834
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1602(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;

    .line 835
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->mJson:Lorg/json/JSONObject;

    const-string v7, "error"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto/16 :goto_3

    .line 837
    :cond_c
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    iget-object v7, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    invoke-static {v7}, Lcom/native/client/FragmentSignUp;->access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v6, v7, v8}, Lcom/native/client/FragmentSignUp;->access$2400(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 838
    iget-object v6, p0, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->this$0:Lcom/native/client/FragmentSignUp;

    sget-object v7, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    invoke-static {v6, v7}, Lcom/native/client/FragmentSignUp;->access$1602(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    goto/16 :goto_3

    .line 851
    :cond_d
    invoke-static {}, Lcom/native/client/FragmentSignUp;->access$800()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v3, v1, v10}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    goto/16 :goto_1

    .line 787
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
