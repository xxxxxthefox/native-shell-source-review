.class public Lcom/native/client/FragmentSignUp;
.super Landroid/app/DialogFragment;
.source "FragmentSignUp.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/FragmentSignUp$SignUpAsyncTask;,
        Lcom/native/client/FragmentSignUp$SignUpResponseListener;,
        Lcom/native/client/FragmentSignUp$UsernameSuggestionAsyncTask;,
        Lcom/native/client/FragmentSignUp$ValidationAsyncTask;,
        Lcom/native/client/FragmentSignUp$Validation;,
        Lcom/native/client/FragmentSignUp$ValidationOp;
    }
.end annotation


# static fields
.field public static final FRAGMENT_TAG:Ljava/lang/String; = "signup_window"

.field private static ctx:Ljava/lang/String;


# instance fields
.field private mAgreementTextView:Landroid/widget/TextView;

.field private mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

.field private mBirthdayValidation:Lcom/native/client/FragmentSignUp$Validation;

.field private mCancelButton:Lcom/native/client/components/RbxButton;

.field private mCardBackground:Landroid/widget/LinearLayout;

.field mDateSelected:Z

.field mDay:I

.field private mDialogWidth:I

.field private mEmail:Ljava/lang/String;

.field private mEmailEditText:Landroid/widget/EditText;

.field private mEmailField:Lcom/native/client/components/RbxEditText;

.field private mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

.field private mGender:I

.field private mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

.field private mIsCanceling:Z

.field private mLoginButton:Lcom/native/client/components/RbxButton;

.field mMonth:I

.field private mPassword:Ljava/lang/String;

.field private mPasswordEditText:Landroid/widget/EditText;

.field private mPasswordField:Lcom/native/client/components/RbxEditText;

.field private mPasswordValidation:Lcom/native/client/FragmentSignUp$Validation;

.field private mPasswordVerify:Ljava/lang/String;

.field private mPasswordVerifyEditText:Landroid/widget/EditText;

.field private mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

.field private mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

.field private mSignUpButton:Lcom/native/client/components/RbxProgressButton;

.field private mUsername:Ljava/lang/String;

.field private mUsernameEditText:Landroid/widget/EditText;

.field private mUsernameField:Lcom/native/client/components/RbxEditText;

.field private mUsernameValidation:Lcom/native/client/FragmentSignUp$Validation;

.field private mViewRef:Landroid/view/View;

.field mYear:I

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

.field private signUpApiListener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

.field private taskStartTime:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 109
    const-string v0, "signup"

    sput-object v0, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    const/4 v0, -0x1

    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 57
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    .line 62
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mCancelButton:Lcom/native/client/components/RbxButton;

    .line 63
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    .line 64
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    .line 65
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    .line 66
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPasswordEditText:Landroid/widget/EditText;

    .line 67
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    .line 68
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    .line 69
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    .line 70
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    .line 71
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    .line 72
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    .line 73
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    .line 74
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mAgreementTextView:Landroid/widget/TextView;

    .line 75
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mLoginButton:Lcom/native/client/components/RbxButton;

    .line 76
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mCardBackground:Landroid/widget/LinearLayout;

    .line 79
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    .line 80
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    .line 81
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerify:Ljava/lang/String;

    .line 82
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mEmail:Ljava/lang/String;

    .line 85
    iput v0, p0, Lcom/native/client/FragmentSignUp;->mYear:I

    iput v0, p0, Lcom/native/client/FragmentSignUp;->mMonth:I

    iput v0, p0, Lcom/native/client/FragmentSignUp;->mDay:I

    .line 86
    iput-boolean v2, p0, Lcom/native/client/FragmentSignUp;->mDateSelected:Z

    .line 88
    iput v2, p0, Lcom/native/client/FragmentSignUp;->mGender:I

    .line 89
    iput-boolean v2, p0, Lcom/native/client/FragmentSignUp;->mIsCanceling:Z

    .line 90
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 91
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 92
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 93
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 94
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 96
    const-string v0, "Z^#q"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s3:Ljava/lang/String;

    .line 97
    const-string v0, "Fu.*mJ"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s1:Ljava/lang/String;

    .line 98
    const-string v0, "l%=f~RIW"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s4:Ljava/lang/String;

    .line 99
    const-string v0, "L65HQ,v?K"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s2:Ljava/lang/String;

    .line 100
    const-string v0, "hC39$"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s5:Ljava/lang/String;

    .line 101
    const-string v0, "qb@Wl"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s7:Ljava/lang/String;

    .line 102
    const-string v0, "Av=M"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s8:Ljava/lang/String;

    .line 103
    const-string v0, "B7YpO"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s10:Ljava/lang/String;

    .line 104
    const-string v0, "jEda0J~i"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s6:Ljava/lang/String;

    .line 105
    const-string v0, "HZmfcyG9,F"

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->s9:Ljava/lang/String;

    .line 107
    iput v2, p0, Lcom/native/client/FragmentSignUp;->mDialogWidth:I

    .line 110
    iput-object v1, p0, Lcom/native/client/FragmentSignUp;->mViewRef:Landroid/view/View;

    .line 933
    new-instance v0, Lcom/native/client/FragmentSignUp$SignUpResponseListener;

    invoke-direct {v0, p0}, Lcom/native/client/FragmentSignUp$SignUpResponseListener;-><init>(Lcom/native/client/FragmentSignUp;)V

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->signUpApiListener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$100(Lcom/native/client/FragmentSignUp;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-boolean v0, p0, Lcom/native/client/FragmentSignUp;->mIsCanceling:Z

    return v0
.end method

.method static synthetic access$1000(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$102(Lcom/native/client/FragmentSignUp;Z)Z
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Z

    .prologue
    .line 57
    iput-boolean p1, p0, Lcom/native/client/FragmentSignUp;->mIsCanceling:Z

    return p1
.end method

.method static synthetic access$1100(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/components/RbxEditText;
    .param p2, "x2"    # I

    .prologue
    .line 57
    invoke-direct {p0, p1, p2}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    return-void
.end method

.method static synthetic access$1200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$1300(Lcom/native/client/FragmentSignUp;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/FragmentSignUp;->unlockFields()V

    return-void
.end method

.method static synthetic access$1400(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object v0
.end method

.method static synthetic access$1402(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/FragmentSignUp$Validation;

    .prologue
    .line 57
    iput-object p1, p0, Lcom/native/client/FragmentSignUp;->mUsernameValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object p1
.end method

.method static synthetic access$1500(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object v0
.end method

.method static synthetic access$1600(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object v0
.end method

.method static synthetic access$1602(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$Validation;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/FragmentSignUp$Validation;

    .prologue
    .line 57
    iput-object p1, p0, Lcom/native/client/FragmentSignUp;->mPasswordValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object p1
.end method

.method static synthetic access$1700(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object v0
.end method

.method static synthetic access$1800(Lcom/native/client/FragmentSignUp;)Lcom/native/client/FragmentSignUp$Validation;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    return-object v0
.end method

.method static synthetic access$1900(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxProgressButton;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$2000(Lcom/native/client/FragmentSignUp;)J
    .locals 2
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-wide v0, p0, Lcom/native/client/FragmentSignUp;->taskStartTime:J

    return-wide v0
.end method

.method static synthetic access$2002(Lcom/native/client/FragmentSignUp;J)J
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # J

    .prologue
    .line 57
    iput-wide p1, p0, Lcom/native/client/FragmentSignUp;->taskStartTime:J

    return-wide p1
.end method

.method static synthetic access$2100(Lcom/native/client/FragmentSignUp;)I
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget v0, p0, Lcom/native/client/FragmentSignUp;->mGender:I

    return v0
.end method

.method static synthetic access$2200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmail:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$2300(Lcom/native/client/FragmentSignUp;)Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->signUpApiListener:Lcom/native/client/signup/SignUpAsyncTask$SignUpAsyncTaskListener;

    return-object v0
.end method

.method static synthetic access$2400(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/components/RbxEditText;
    .param p2, "x2"    # Ljava/lang/String;

    .prologue
    .line 57
    invoke-direct {p0, p1, p2}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$2500(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/components/RbxEditText;
    .param p2, "x2"    # Ljava/lang/String;

    .prologue
    .line 57
    invoke-direct {p0, p1, p2}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$2600(Lcom/native/client/FragmentSignUp;Lcom/native/client/components/RbxEditText;I)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Lcom/native/client/components/RbxEditText;
    .param p2, "x2"    # I

    .prologue
    .line 57
    invoke-direct {p0, p1, p2}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;I)V

    return-void
.end method

.method static synthetic access$2700(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxBirthdayPicker;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    return-object v0
.end method

.method static synthetic access$2800(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxGenderPicker;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    return-object v0
.end method

.method static synthetic access$2900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s6:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$300(Lcom/native/client/FragmentSignUp;)Lcom/native/client/components/RbxEditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    return-object v0
.end method

.method static synthetic access$3000(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s7:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3100(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s8:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3200(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s9:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3300(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s10:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3400(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s1:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3500(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s2:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3600(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s3:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3700(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s4:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3800(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->s5:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$3900(Lcom/native/client/FragmentSignUp;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;
    .param p1, "x1"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .prologue
    .line 57
    invoke-direct {p0, p1}, Lcom/native/client/FragmentSignUp;->computeHash(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/FragmentSignUp;)Landroid/widget/EditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    return-object v0
.end method

.method static synthetic access$500(Lcom/native/client/FragmentSignUp;)Landroid/view/View;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mViewRef:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$600(Lcom/native/client/FragmentSignUp;)Landroid/widget/EditText;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    return-object v0
.end method

.method static synthetic access$700(Lcom/native/client/FragmentSignUp;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/FragmentSignUp;->switchToLogin()V

    return-void
.end method

.method static synthetic access$800()Ljava/lang/String;
    .locals 1

    .prologue
    .line 57
    sget-object v0, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$900(Lcom/native/client/FragmentSignUp;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/FragmentSignUp;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    return-object v0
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
    .line 344
    const-string v4, "SHA-256"

    invoke-static {v4}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v1

    .line 345
    .local v1, "digest":Ljava/security/MessageDigest;
    invoke-virtual {v1}, Ljava/security/MessageDigest;->reset()V

    .line 347
    const-string v4, "UTF-8"

    invoke-virtual {p1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v0

    .line 348
    .local v0, "byteData":[B
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 350
    .local v3, "sb":Ljava/lang/StringBuffer;
    const/4 v2, 0x0

    .local v2, "i":I
    :goto_0
    array-length v4, v0

    if-ge v2, v4, :cond_0

    .line 351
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

    .line 350
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 353
    :cond_0
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    return-object v4
.end method

.method private lockFields()V
    .locals 1

    .prologue
    .line 1276
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 1277
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 1278
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 1279
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->lock()V

    .line 1280
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    invoke-virtual {v0}, Lcom/native/client/components/RbxGenderPicker;->lock()V

    .line 1281
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    invoke-virtual {v0}, Lcom/native/client/components/RbxBirthdayPicker;->lock()V

    .line 1282
    return-void
.end method

.method private setFieldError(Lcom/native/client/components/RbxEditText;I)V
    .locals 0
    .param p1, "field"    # Lcom/native/client/components/RbxEditText;
    .param p2, "resId"    # I

    .prologue
    .line 407
    invoke-virtual {p1, p2}, Lcom/native/client/components/RbxEditText;->showErrorText(I)V

    .line 408
    return-void
.end method

.method private setFieldError(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V
    .locals 0
    .param p1, "field"    # Lcom/native/client/components/RbxEditText;
    .param p2, "error"    # Ljava/lang/String;

    .prologue
    .line 411
    invoke-virtual {p1, p2}, Lcom/native/client/components/RbxEditText;->showErrorText(Ljava/lang/String;)V

    .line 412
    return-void
.end method

.method private setFieldSuccess(Lcom/native/client/components/RbxEditText;I)V
    .locals 0
    .param p1, "field"    # Lcom/native/client/components/RbxEditText;
    .param p2, "resId"    # I

    .prologue
    .line 415
    invoke-virtual {p1, p2}, Lcom/native/client/components/RbxEditText;->showSuccessText(I)V

    .line 416
    return-void
.end method

.method private setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V
    .locals 0
    .param p1, "field"    # Lcom/native/client/components/RbxEditText;
    .param p2, "msg"    # Ljava/lang/String;

    .prologue
    .line 419
    invoke-virtual {p1, p2}, Lcom/native/client/components/RbxEditText;->showSuccessText(Ljava/lang/String;)V

    .line 420
    return-void
.end method

.method private switchToLogin()V
    .locals 4

    .prologue
    .line 332
    sget-object v2, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v3, "login"

    invoke-static {v2, v3}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 334
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 335
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const v2, 0x7f050001

    const v3, 0x7f050006

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 336
    new-instance v0, Lcom/native/client/FragmentLogin;

    invoke-direct {v0}, Lcom/native/client/FragmentLogin;-><init>()V

    .line 337
    .local v0, "fragment":Lcom/native/client/FragmentLogin;
    invoke-virtual {v1, p0}, Landroid/app/FragmentTransaction;->hide(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 338
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-static {v2}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "login_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->replace(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 339
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 340
    return-void
.end method

.method private unlockFields()V
    .locals 2

    .prologue
    .line 1285
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 1286
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 1287
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 1288
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 1289
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v0}, Lcom/native/client/components/RbxEditText;->unlock()V

    .line 1290
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    invoke-virtual {v0}, Lcom/native/client/components/RbxGenderPicker;->unlock()V

    .line 1291
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    invoke-virtual {v0}, Lcom/native/client/components/RbxBirthdayPicker;->unlock()V

    .line 1292
    return-void
.end method


# virtual methods
.method closeDialog()V
    .locals 3

    .prologue
    .line 1237
    iget-object v1, p0, Lcom/native/client/FragmentSignUp;->mViewRef:Landroid/view/View;

    invoke-static {v1}, Lcom/native/client/Utils;->hideKeyboard(Landroid/view/View;)V

    .line 1239
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v0

    .line 1240
    .local v0, "ft":Landroid/app/FragmentTransaction;
    const/high16 v1, 0x7f050000

    const v2, 0x7f050004

    invoke-virtual {v0, v1, v2}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 1241
    invoke-virtual {v0, p0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 1242
    invoke-virtual {v0}, Landroid/app/FragmentTransaction;->commit()I

    .line 1243
    return-void
.end method

.method public doBirthdayValidation()V
    .locals 4

    .prologue
    const/4 v1, -0x1

    .line 640
    iget v0, p0, Lcom/native/client/FragmentSignUp;->mYear:I

    if-eq v0, v1, :cond_1

    iget v0, p0, Lcom/native/client/FragmentSignUp;->mMonth:I

    if-eq v0, v1, :cond_1

    iget v0, p0, Lcom/native/client/FragmentSignUp;->mDay:I

    if-eq v0, v1, :cond_1

    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    :goto_0
    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 642
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayValidation:Lcom/native/client/FragmentSignUp$Validation;

    sget-object v1, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    if-eq v0, v1, :cond_0

    .line 643
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    invoke-virtual {v0}, Lcom/native/client/components/RbxBirthdayPicker;->setError()V

    .line 645
    sget-object v0, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v1, "birthday"

    const-string v2, "incomplete"

    const/4 v3, 0x1

    invoke-static {v0, v1, v2, v3}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 647
    :cond_0
    return-void

    .line 640
    :cond_1
    sget-object v0, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    goto :goto_0
.end method

.method public doEmailValidation()V
    .locals 7

    .prologue
    const/4 v6, 0x1

    .line 652
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getStringsFromUi()V

    .line 653
    const-string v0, "email"

    .line 654
    .local v0, "field":Ljava/lang/String;
    iget-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmail:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 656
    sget-object v4, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 658
    iget-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const v5, 0x7f080111

    invoke-direct {p0, v4, v5}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 659
    sget-object v4, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v5, "Empty"

    invoke-static {v4, v0, v5, v6}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 679
    :goto_0
    return-void

    .line 663
    :cond_0
    const-string v4, "[A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}"

    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    .line 664
    .local v3, "p":Ljava/util/regex/Pattern;
    iget-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmail:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    .line 666
    .local v1, "m":Ljava/util/regex/Matcher;
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v2

    .line 667
    .local v2, "matches":Z
    if-eqz v2, :cond_1

    sget-object v4, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    :goto_1
    iput-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 668
    if-nez v2, :cond_2

    .line 670
    sget-object v4, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v5, "EmailInvalid"

    invoke-static {v4, v0, v5, v6}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 672
    iget-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const v5, 0x7f080092

    invoke-direct {p0, v4, v5}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    goto :goto_0

    .line 667
    :cond_1
    sget-object v4, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    goto :goto_1

    .line 675
    :cond_2
    sget-object v4, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 676
    iget-object v4, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const/4 v5, 0x0

    invoke-direct {p0, v4, v5}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 677
    sget-object v4, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    invoke-static {v4, v0, v6}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Z)V

    goto :goto_0
.end method

.method public doPasswordVerifyValidation(Z)V
    .locals 6
    .param p1, "warn"    # Z

    .prologue
    const/4 v5, 0x0

    const v4, 0x7f08011b

    const v3, 0x7f080115

    .line 590
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getStringsFromUi()V

    .line 592
    const-string v1, "password"

    .line 593
    .local v1, "field":Ljava/lang/String;
    const-string v0, ""

    .line 594
    .local v0, "error":Ljava/lang/String;
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 595
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 596
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 597
    const-string v0, "Empty"

    .line 598
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 634
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    .line 635
    sget-object v2, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-static {v2, v1, v0, v3}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 636
    :cond_0
    return-void

    .line 599
    :cond_1
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerify:Ljava/lang/String;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 600
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v4}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 601
    const-string v0, "PasswordMismatch"

    .line 602
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    goto :goto_0

    .line 604
    :cond_2
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    const-string v3, ""

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 605
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    goto :goto_0

    .line 608
    :cond_3
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 609
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 610
    const-string v0, "Empty"

    goto :goto_0

    .line 611
    :cond_4
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerify:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    .line 612
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080117

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 613
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->BLANK:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 614
    const-string v0, "Empty"

    goto :goto_0

    .line 615
    :cond_5
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerify:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 616
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v5}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 617
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v5}, Lcom/native/client/FragmentSignUp;->setFieldSuccess(Lcom/native/client/components/RbxEditText;Ljava/lang/String;)V

    .line 618
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->VALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    goto :goto_0

    .line 619
    :cond_6
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x4

    if-ge v2, v3, :cond_7

    .line 620
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f08011a

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 621
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 622
    const-string v0, "TooShort"

    goto/16 :goto_0

    .line 623
    :cond_7
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x14

    if-le v2, v3, :cond_8

    .line 624
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080119

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 625
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 626
    const-string v0, "TooLong"

    goto/16 :goto_0

    .line 628
    :cond_8
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v4}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 629
    sget-object v2, Lcom/native/client/FragmentSignUp$Validation;->INVALID:Lcom/native/client/FragmentSignUp$Validation;

    iput-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyValidation:Lcom/native/client/FragmentSignUp$Validation;

    .line 630
    const-string v0, "PasswordMismatch"

    goto/16 :goto_0
.end method

.method public doValidationTask(Lcom/native/client/FragmentSignUp$ValidationOp;)V
    .locals 9
    .param p1, "op"    # Lcom/native/client/FragmentSignUp$ValidationOp;

    .prologue
    const v8, 0x7f080115

    const/16 v7, 0x5f

    const/16 v6, 0x14

    const/4 v5, 0x3

    const/4 v4, 0x0

    .line 511
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getStringsFromUi()V

    .line 512
    const-string v1, ""

    .line 513
    .local v1, "field":Ljava/lang/String;
    const-string v0, ""

    .line 514
    .local v0, "error":Ljava/lang/String;
    sget-object v2, Lcom/native/client/FragmentSignUp$14;->$SwitchMap$com$native$client$FragmentSignUp$ValidationOp:[I

    invoke-virtual {p1}, Lcom/native/client/FragmentSignUp$ValidationOp;->ordinal()I

    move-result v3

    aget v2, v2, v3

    packed-switch v2, :pswitch_data_0

    .line 583
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    .line 584
    sget-object v2, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-static {v2, v1, v0, v3}, Lcom/native/client/RbxAnalytics;->fireFormFieldValidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 585
    :cond_0
    return-void

    .line 517
    :pswitch_0
    const-string v1, "username"

    .line 518
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v2

    if-eqz v2, :cond_8

    .line 519
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 520
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080116

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 521
    const-string v0, "Empty"

    goto :goto_0

    .line 522
    :cond_1
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v2, v5, :cond_2

    .line 523
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080129

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 524
    const-string v0, "TooShort"

    goto :goto_0

    .line 525
    :cond_2
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-le v2, v6, :cond_3

    .line 526
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080128

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 527
    const-string v0, "TooLong"

    goto :goto_0

    .line 528
    :cond_3
    const-string v2, "([A-Z]|[a-z]|[0-9]|_)*"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    move-result v2

    if-nez v2, :cond_4

    .line 529
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080125

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 530
    const-string v0, "InvalidCharacters"

    goto :goto_0

    .line 531
    :cond_4
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-eq v2, v7, :cond_5

    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v2, v7, :cond_6

    .line 532
    :cond_5
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080127

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 533
    const-string v0, "InvalidFirstOrLastCharacter"

    goto/16 :goto_0

    .line 534
    :cond_6
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    const-string v3, "__"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 535
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080126

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 536
    const-string v0, "InvalidUsernameDoubleUnderscore"

    goto/16 :goto_0

    .line 538
    :cond_7
    new-instance v2, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;

    invoke-direct {v2, p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$ValidationOp;)V

    new-array v3, v4, [Ljava/lang/Void;

    invoke-virtual {v2, v3}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto/16 :goto_0

    .line 541
    :cond_8
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_9

    .line 542
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080116

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 543
    const-string v0, "Empty"

    goto/16 :goto_0

    .line 544
    :cond_9
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v2, v5, :cond_a

    .line 546
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f08011f

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 547
    const-string v0, "TooShort"

    goto/16 :goto_0

    .line 548
    :cond_a
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-le v2, v6, :cond_b

    .line 550
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f08011e

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 551
    const-string v0, "TooLong"

    goto/16 :goto_0

    .line 553
    :cond_b
    new-instance v2, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;

    invoke-direct {v2, p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$ValidationOp;)V

    new-array v3, v4, [Ljava/lang/Void;

    invoke-virtual {v2, v3}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto/16 :goto_0

    .line 558
    :pswitch_1
    const-string v1, "password"

    .line 559
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableXBOXSignupRules()Z

    move-result v2

    if-eqz v2, :cond_f

    .line 560
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_c

    .line 561
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v8}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 562
    const-string v0, "Empty"

    goto/16 :goto_0

    .line 563
    :cond_c
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 564
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080123

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 565
    const-string v0, "IsUsername"

    goto/16 :goto_0

    .line 566
    :cond_d
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x8

    if-ge v2, v3, :cond_e

    .line 567
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    const v3, 0x7f080124

    invoke-direct {p0, v2, v3}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 568
    const-string v0, "TooShort"

    goto/16 :goto_0

    .line 570
    :cond_e
    new-instance v2, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;

    invoke-direct {v2, p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$ValidationOp;)V

    new-array v3, v4, [Ljava/lang/Void;

    invoke-virtual {v2, v3}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto/16 :goto_0

    .line 573
    :cond_f
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_10

    .line 574
    new-instance v2, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;

    invoke-direct {v2, p0, p1}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;-><init>(Lcom/native/client/FragmentSignUp;Lcom/native/client/FragmentSignUp$ValidationOp;)V

    new-array v3, v4, [Ljava/lang/Void;

    invoke-virtual {v2, v3}, Lcom/native/client/FragmentSignUp$ValidationAsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto/16 :goto_0

    .line 576
    :cond_10
    iget-object v2, p0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-direct {p0, v2, v8}, Lcom/native/client/FragmentSignUp;->setFieldError(Lcom/native/client/components/RbxEditText;I)V

    .line 577
    const-string v0, "Empty"

    goto/16 :goto_0

    .line 514
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public getStringsFromUi()V
    .locals 1

    .prologue
    .line 502
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mUsername:Ljava/lang/String;

    .line 503
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordEditText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mPassword:Ljava/lang/String;

    .line 504
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mPasswordVerify:Ljava/lang/String;

    .line 505
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/FragmentSignUp;->mEmail:Ljava/lang/String;

    .line 506
    return-void
.end method

.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 1
    .param p1, "notificationId"    # I
    .param p2, "userParams"    # Landroid/os/Bundle;

    .prologue
    .line 1263
    packed-switch p1, :pswitch_data_0

    .line 1273
    :cond_0
    :goto_0
    return-void

    .line 1265
    :pswitch_0
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 1266
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->closeDialog()V

    goto :goto_0

    .line 1263
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    .line 1045
    invoke-super {p0, p1, p2, p3}, Landroid/app/DialogFragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 1046
    const/16 v0, 0x3dd

    if-ne p1, v0, :cond_0

    const/4 v0, -0x1

    if-ne p2, v0, :cond_0

    .line 1048
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/native/client/FragmentSignUp;->onSignUpClicked(Z)V

    .line 1050
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 119
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 121
    const/4 v0, 0x1

    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getTheme()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/native/client/FragmentSignUp;->setStyle(II)V

    .line 122
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 17
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 128
    const/4 v5, 0x0

    .line 131
    .local v5, "cardContents":Landroid/view/View;
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v13

    if-eqz v13, :cond_2

    const v6, 0x7f030056

    .line 133
    .local v6, "containerId":I
    :goto_0
    const v13, 0x7f030059

    const/4 v14, 0x0

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    invoke-virtual {v0, v13, v1, v14}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v12

    .line 134
    .local v12, "view":Landroid/view/View;
    const v13, 0x7f0f0149

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    check-cast v10, Landroid/widget/LinearLayout;

    .line 136
    .local v10, "swapContainer":Landroid/widget/LinearLayout;
    move-object/from16 v0, p1

    invoke-virtual {v0, v6, v10}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v4

    .line 138
    .local v4, "cardContainer":Landroid/view/View;
    const v13, 0x7f0f0148

    invoke-virtual {v4, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/LinearLayout;

    .line 139
    .local v7, "innerContainer":Landroid/widget/LinearLayout;
    const v13, 0x7f030055

    move-object/from16 v0, p1

    invoke-virtual {v0, v13, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v5

    .line 142
    const v13, 0x7f0f0131

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 143
    .local v3, "bg":Landroid/widget/LinearLayout;
    const/4 v13, 0x0

    invoke-virtual {v3, v13}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    const v13, 0x7f0f0145

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxButton;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mCancelButton:Lcom/native/client/components/RbxButton;

    .line 146
    const v13, 0x7f0f0134

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxEditText;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    .line 147
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v13}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v13

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    .line 148
    const v13, 0x7f0f0136

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxEditText;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    .line 149
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v13}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v13

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordEditText:Landroid/widget/EditText;

    .line 150
    const v13, 0x7f0f0138

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxEditText;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    .line 151
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v13}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v13

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    .line 152
    const v13, 0x7f0f0143

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxGenderPicker;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    .line 153
    const v13, 0x7f0f0144

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxBirthdayPicker;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    .line 154
    const v13, 0x7f0f013d

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxEditText;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    .line 155
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    invoke-virtual {v13}, Lcom/native/client/components/RbxEditText;->getTextBox()Landroid/widget/EditText;

    move-result-object v13

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    .line 156
    const v13, 0x7f0f0146

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxProgressButton;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    .line 157
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    const/4 v14, 0x0

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxProgressButton;->setVisibility(I)V

    .line 158
    const v13, 0x7f0f0140

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/TextView;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mAgreementTextView:Landroid/widget/TextView;

    .line 159
    const v13, 0x7f0f0142

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Lcom/native/client/components/RbxButton;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mLoginButton:Lcom/native/client/components/RbxButton;

    .line 160
    const v13, 0x7f0f0147

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/LinearLayout;

    move-object/from16 v0, p0

    iput-object v13, v0, Lcom/native/client/FragmentSignUp;->mCardBackground:Landroid/widget/LinearLayout;

    .line 162
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v13

    if-eqz v13, :cond_0

    .line 164
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const/16 v14, 0x8

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxEditText;->setVisibility(I)V

    .line 167
    :cond_0
    move-object/from16 v0, p0

    iput-object v12, v0, Lcom/native/client/FragmentSignUp;->mViewRef:Landroid/view/View;

    .line 170
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    invoke-virtual {v13}, Landroid/widget/EditText;->requestFocus()Z

    .line 171
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mViewRef:Landroid/view/View;

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    invoke-static {v13, v14}, Lcom/native/client/Utils;->showKeyboard(Landroid/view/View;Landroid/widget/EditText;)V

    .line 173
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    const/4 v14, 0x5

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 174
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameEditText:Landroid/widget/EditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$1;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$1;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 186
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mUsernameField:Lcom/native/client/components/RbxEditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$2;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$2;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 194
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordEditText:Landroid/widget/EditText;

    const/4 v14, 0x5

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 195
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordEditText:Landroid/widget/EditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$3;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$3;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 206
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordField:Lcom/native/client/components/RbxEditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$4;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$4;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 215
    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableLoginLogoutSignupWithApi()Z

    move-result v13

    if-eqz v13, :cond_3

    const/4 v13, 0x6

    :goto_1
    invoke-virtual {v14, v13}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 216
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyEditText:Landroid/widget/EditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$5;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$5;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 233
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mPasswordVerifyField:Lcom/native/client/components/RbxEditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$6;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$6;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 241
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    const/4 v14, 0x6

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setImeOptions(I)V

    .line 242
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$7;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$7;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Landroid/widget/EditText;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 255
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    new-instance v14, Lcom/native/client/FragmentSignUp$8;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$8;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxEditText;->setRbxFocusChangedListener(Lcom/native/client/components/OnRbxFocusChanged;)V

    .line 263
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    new-instance v14, Lcom/native/client/FragmentSignUp$9;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$9;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxBirthdayPicker;->setRbxDateChangedListener(Lcom/native/client/components/OnRbxDateChanged;)V

    .line 283
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mLoginButton:Lcom/native/client/components/RbxButton;

    new-instance v14, Lcom/native/client/FragmentSignUp$10;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$10;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 294
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mCancelButton:Lcom/native/client/components/RbxButton;

    new-instance v14, Lcom/native/client/FragmentSignUp$11;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$11;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 302
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    new-instance v14, Lcom/native/client/FragmentSignUp$12;

    move-object/from16 v0, p0

    invoke-direct {v14, v0}, Lcom/native/client/FragmentSignUp$12;-><init>(Lcom/native/client/FragmentSignUp;)V

    invoke-virtual {v13, v14}, Lcom/native/client/components/RbxProgressButton;->setOnRbxClickedListener(Lcom/native/client/components/OnRbxClicked;)V

    .line 308
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v13

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/native/client/FragmentSignUp;->mAgreementTextView:Landroid/widget/TextView;

    const v15, 0x7f080113

    move-object/from16 v0, p0

    invoke-virtual {v0, v15}, Lcom/native/client/FragmentSignUp;->getString(I)Ljava/lang/String;

    move-result-object v15

    invoke-static {v13, v14, v15}, Lcom/native/client/Utils;->makeTextViewHtml(Landroid/app/Activity;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 309
    move-object/from16 v0, p0

    iget-object v13, v0, Lcom/native/client/FragmentSignUp;->mAgreementTextView:Landroid/widget/TextView;

    const/4 v14, 0x0

    invoke-virtual {v13, v14}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 311
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/FragmentSignUp;->getArguments()Landroid/os/Bundle;

    move-result-object v2

    .line 312
    .local v2, "args":Landroid/os/Bundle;
    if-eqz v2, :cond_1

    .line 313
    const-string v13, "dialogWidth"

    const/4 v14, 0x0

    invoke-virtual {v2, v13, v14}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v13

    move-object/from16 v0, p0

    iput v13, v0, Lcom/native/client/FragmentSignUp;->mDialogWidth:I

    .line 314
    const-string v13, "isActivityMain"

    invoke-virtual {v2, v13}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_1

    .line 316
    const v13, 0x7f0f0147

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    .line 317
    .local v11, "tCont":Landroid/view/View;
    const v13, 0x7f0f0141

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/native/client/components/RbxTextView;

    .line 319
    .local v8, "signupText":Lcom/native/client/components/RbxTextView;
    invoke-virtual {v11}, Landroid/view/View;->getPaddingLeft()I

    move-result v13

    invoke-virtual {v11}, Landroid/view/View;->getPaddingTop()I

    move-result v14

    div-int/lit8 v14, v14, 0x2

    invoke-virtual {v11}, Landroid/view/View;->getPaddingRight()I

    move-result v15

    invoke-virtual {v11}, Landroid/view/View;->getPaddingBottom()I

    move-result v16

    move/from16 v0, v16

    invoke-virtual {v11, v13, v14, v15, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 321
    invoke-virtual {v8}, Lcom/native/client/components/RbxTextView;->getTextSize()F

    move-result v13

    const v14, 0x3f666666    # 0.9f

    mul-float v9, v13, v14

    .line 322
    .local v9, "size":F
    const/4 v13, 0x2

    invoke-static {v9}, Lcom/native/client/Utils;->pixelToDp(F)F

    move-result v14

    invoke-virtual {v8, v13, v14}, Lcom/native/client/components/RbxTextView;->setTextSize(IF)V

    .line 326
    .end local v8    # "signupText":Lcom/native/client/components/RbxTextView;
    .end local v9    # "size":F
    .end local v11    # "tCont":Landroid/view/View;
    :cond_1
    sget-object v13, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    invoke-static {v13}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 328
    return-object v12

    .line 131
    .end local v2    # "args":Landroid/os/Bundle;
    .end local v3    # "bg":Landroid/widget/LinearLayout;
    .end local v4    # "cardContainer":Landroid/view/View;
    .end local v6    # "containerId":I
    .end local v7    # "innerContainer":Landroid/widget/LinearLayout;
    .end local v10    # "swapContainer":Landroid/widget/LinearLayout;
    .end local v12    # "view":Landroid/view/View;
    :cond_2
    const v6, 0x7f030057

    goto/16 :goto_0

    .line 215
    .restart local v3    # "bg":Landroid/widget/LinearLayout;
    .restart local v4    # "cardContainer":Landroid/view/View;
    .restart local v6    # "containerId":I
    .restart local v7    # "innerContainer":Landroid/widget/LinearLayout;
    .restart local v10    # "swapContainer":Landroid/widget/LinearLayout;
    .restart local v12    # "view":Landroid/view/View;
    :cond_3
    const/4 v13, 0x5

    goto/16 :goto_1
.end method

.method public onDateSet()V
    .locals 12

    .prologue
    const/4 v8, -0x1

    .line 378
    iget v3, p0, Lcom/native/client/FragmentSignUp;->mYear:I

    if-eq v3, v8, :cond_0

    iget v3, p0, Lcom/native/client/FragmentSignUp;->mMonth:I

    if-eq v3, v8, :cond_0

    iget v3, p0, Lcom/native/client/FragmentSignUp;->mDay:I

    if-ne v3, v8, :cond_1

    .line 404
    :cond_0
    :goto_0
    return-void

    .line 383
    :cond_1
    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mBirthdayPicker:Lcom/native/client/components/RbxBirthdayPicker;

    invoke-virtual {v3}, Lcom/native/client/components/RbxBirthdayPicker;->clearError()V

    .line 386
    new-instance v0, Ljava/util/GregorianCalendar;

    iget v3, p0, Lcom/native/client/FragmentSignUp;->mYear:I

    iget v8, p0, Lcom/native/client/FragmentSignUp;->mMonth:I

    iget v9, p0, Lcom/native/client/FragmentSignUp;->mDay:I

    invoke-direct {v0, v3, v8, v9}, Ljava/util/GregorianCalendar;-><init>(III)V

    .line 387
    .local v0, "cal":Ljava/util/Calendar;
    const/4 v3, 0x0

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v8

    const v10, 0x80010

    invoke-static {v3, v8, v9, v10}, Landroid/text/format/DateUtils;->formatDateTime(Landroid/content/Context;JI)Ljava/lang/String;

    move-result-object v2

    .line 388
    .local v2, "date":Ljava/lang/String;
    const/4 v3, 0x1

    iput-boolean v3, p0, Lcom/native/client/FragmentSignUp;->mDateSelected:Z

    .line 392
    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 393
    .local v1, "d":Ljava/util/Date;
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v8

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v10

    sub-long/2addr v8, v10

    const-wide/16 v10, 0x3e8

    div-long v4, v8, v10

    .line 394
    .local v4, "diff":J
    const-wide/32 v6, 0x1e18558

    .line 395
    .local v6, "yearSec":J
    div-long v8, v4, v6

    const-wide/16 v10, 0xd

    cmp-long v3, v8, v10

    if-gez v3, :cond_2

    .line 397
    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const v8, 0x7f080094

    invoke-virtual {v3, v8}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    .line 398
    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const v8, 0x7f08011c

    invoke-virtual {v3, v8}, Lcom/native/client/components/RbxEditText;->setLongHintText(I)V

    .line 399
    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mEmailEditText:Landroid/widget/EditText;

    const-string v8, ""

    invoke-virtual {v3, v8}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 403
    :cond_2
    iget-object v3, p0, Lcom/native/client/FragmentSignUp;->mEmailField:Lcom/native/client/components/RbxEditText;

    const v8, 0x7f080095

    invoke-virtual {v3, v8}, Lcom/native/client/components/RbxEditText;->setHintText(I)V

    goto :goto_0
.end method

.method public onDestroy()V
    .locals 0

    .prologue
    .line 370
    invoke-super {p0}, Landroid/app/DialogFragment;->onDestroy()V

    .line 371
    return-void
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1, "dialog"    # Landroid/content/DialogInterface;

    .prologue
    .line 1246
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 1247
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-nez v0, :cond_0

    .line 1248
    sget-object v0, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v1, "close"

    invoke-static {v0, v1}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 1249
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .prologue
    .line 360
    invoke-super {p0}, Landroid/app/DialogFragment;->onResume()V

    .line 361
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 363
    const-string v0, "AboutScreen"

    invoke-static {v0}, Lcom/native/client/Utils;->sendAnalyticsScreen(Ljava/lang/String;)V

    .line 365
    :cond_0
    return-void
.end method

.method public onSignUpClicked(Z)V
    .locals 4
    .param p1, "isUserAction"    # Z

    .prologue
    .line 425
    if-eqz p1, :cond_0

    .line 426
    sget-object v1, Lcom/native/client/FragmentSignUp;->ctx:Ljava/lang/String;

    const-string v2, "submit"

    invoke-static {v1, v2}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    :cond_0
    invoke-virtual {p0}, Lcom/native/client/FragmentSignUp;->getStringsFromUi()V

    .line 430
    iget-object v1, p0, Lcom/native/client/FragmentSignUp;->mGenderPicker:Lcom/native/client/components/RbxGenderPicker;

    invoke-virtual {v1}, Lcom/native/client/components/RbxGenderPicker;->getValue()I

    move-result v1

    iput v1, p0, Lcom/native/client/FragmentSignUp;->mGender:I

    .line 432
    iget-object v1, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v2, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v3, 0x7f080120

    invoke-virtual {v1, v2, v3}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 433
    invoke-direct {p0}, Lcom/native/client/FragmentSignUp;->lockFields()V

    .line 435
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 437
    .local v0, "mUIThreadHandler":Landroid/os/Handler;
    new-instance v1, Lcom/native/client/FragmentSignUp$13;

    invoke-direct {v1, p0, v0}, Lcom/native/client/FragmentSignUp$13;-><init>(Lcom/native/client/FragmentSignUp;Landroid/os/Handler;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 497
    return-void
.end method

.method public showLoginActivity()V
    .locals 3

    .prologue
    .line 1252
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_PROGRESS:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    const v2, 0x7f0800be

    invoke-virtual {v0, v1, v2}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;I)V

    .line 1253
    return-void
.end method

.method public stopLoginActivity()V
    .locals 2

    .prologue
    .line 1256
    invoke-direct {p0}, Lcom/native/client/FragmentSignUp;->unlockFields()V

    .line 1257
    iget-object v0, p0, Lcom/native/client/FragmentSignUp;->mSignUpButton:Lcom/native/client/components/RbxProgressButton;

    sget-object v1, Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;->SHOW_BUTTON:Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;

    invoke-virtual {v0, v1}, Lcom/native/client/components/RbxProgressButton;->toggleState(Lcom/native/client/components/RbxProgressButton$STATE_COMMAND;)V

    .line 1258
    return-void
.end method
