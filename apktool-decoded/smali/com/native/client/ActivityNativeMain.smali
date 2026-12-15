.class public Lcom/native/client/ActivityNativeMain;
.super Lcom/native/client/NativeActivity;
.source "ActivityNativeMain.java"

# interfaces
.implements Lcom/native/client/managers/NotificationManager$Observer;
.implements Landroid/widget/TabHost$OnTabChangeListener;


# static fields
.field private static final MENU_OPEN_LOCAL_PLACE:I = 0x1fbf

.field private static final OPEN_LOCAL_PLACE_REQUEST:I = 0x1fbe

.field private static ctx:Ljava/lang/String;

.field public static latestMorePage:Ljava/lang/String;


# instance fields
.field private TAG:Ljava/lang/String;

.field private mActiveTab:I

.field private mColorAnimation:Landroid/animation/ValueAnimator;

.field private mHasFinishedSetup:Z

.field private mHideSearchIcon:Z

.field private mIsForeground:Z

.field private mLogoutMenuItem:Landroid/view/MenuItem;

.field private mMenu:Landroid/view/Menu;

.field private mMoreCurrentColor:Ljava/lang/Integer;

.field private mMoreCurrentHeader:Ljava/lang/String;

.field private mMoreIconOffId:I

.field private mMoreIconOnId:I

.field private mPrevColor:Ljava/lang/Integer;

.field mRobuxBalanceTextView:Landroid/widget/TextView;

.field private mSearchMenuItem:Landroid/view/MenuItem;

.field private mTabContents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList",
            "<",
            "Landroid/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private mTabHost:Lcom/native/client/ReclickableTabHost;

.field private mTabRequestedByUser:I

.field mTicketsBalanceTextView:Landroid/widget/TextView;

.field private mToolbar:Landroid/support/v7/widget/Toolbar;

.field private mUseSpecificIcons:Z

.field sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 86
    const-string v0, "nativeMain"

    sput-object v0, Lcom/native/client/ActivityNativeMain;->ctx:Ljava/lang/String;

    .line 87
    const-string v0, ""

    sput-object v0, Lcom/native/client/ActivityNativeMain;->latestMorePage:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    const/4 v2, 0x0

    const/4 v1, 0x0

    .line 57
    invoke-direct {p0}, Lcom/native/client/NativeActivity;-><init>()V

    .line 59
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mRobuxBalanceTextView:Landroid/widget/TextView;

    .line 60
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTicketsBalanceTextView:Landroid/widget/TextView;

    .line 62
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    .line 63
    const/4 v0, -0x1

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    .line 64
    iput v2, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    .line 65
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    .line 66
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    .line 67
    iput-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mHideSearchIcon:Z

    .line 69
    const-string v0, "ActivityNativeMain"

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->TAG:Ljava/lang/String;

    .line 70
    iput-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mIsForeground:Z

    .line 74
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mSearchMenuItem:Landroid/view/MenuItem;

    .line 75
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mLogoutMenuItem:Landroid/view/MenuItem;

    .line 77
    iput-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    .line 78
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    .line 80
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    .line 82
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentHeader:Ljava/lang/String;

    .line 83
    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentColor:Ljava/lang/Integer;

    .line 85
    iput-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mHasFinishedSetup:Z

    .line 89
    const v0, 0x7f02009f

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    const v0, 0x7f0200a1

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    .line 242
    new-instance v0, Lcom/native/client/ActivityNativeMain$3;

    invoke-direct {v0, p0}, Lcom/native/client/ActivityNativeMain$3;-><init>(Lcom/native/client/ActivityNativeMain;)V

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;

    return-void
.end method

.method static synthetic access$002(Lcom/native/client/ActivityNativeMain;I)I
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;
    .param p1, "x1"    # I

    .prologue
    .line 57
    iput p1, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    return p1
.end method

.method static synthetic access$1000()Ljava/lang/String;
    .locals 1

    .prologue
    .line 57
    sget-object v0, Lcom/native/client/ActivityNativeMain;->ctx:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$102(Lcom/native/client/ActivityNativeMain;I)I
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;
    .param p1, "x1"    # I

    .prologue
    .line 57
    iput p1, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    return p1
.end method

.method static synthetic access$1100(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->hideKeyboardNoView()V

    return-void
.end method

.method static synthetic access$1200(Lcom/native/client/ActivityNativeMain;)Landroid/view/Menu;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    return-object v0
.end method

.method static synthetic access$200(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->updateIcons()V

    return-void
.end method

.method static synthetic access$300(Lcom/native/client/ActivityNativeMain;)Ljava/lang/String;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$400(Lcom/native/client/ActivityNativeMain;)Z
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    iget-boolean v0, p0, Lcom/native/client/ActivityNativeMain;->mIsForeground:Z

    return v0
.end method

.method static synthetic access$500(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->showRobuxDialog()V

    return-void
.end method

.method static synthetic access$600(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->showBuildersClubDialog()V

    return-void
.end method

.method static synthetic access$700(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->showLogoutDialog()V

    return-void
.end method

.method static synthetic access$800(Lcom/native/client/ActivityNativeMain;)Landroid/support/v7/widget/Toolbar;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    return-object v0
.end method

.method static synthetic access$900(Lcom/native/client/ActivityNativeMain;)Ljava/lang/Integer;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 57
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    return-object v0
.end method

.method static synthetic access$902(Lcom/native/client/ActivityNativeMain;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityNativeMain;
    .param p1, "x1"    # Ljava/lang/Integer;

    .prologue
    .line 57
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    return-object p1
.end method

.method private addBCButton()V
    .locals 5

    .prologue
    .line 935
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    .line 936
    .local v0, "inflater":Landroid/view/MenuInflater;
    const v3, 0x7f100001

    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-virtual {v0, v3, v4}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 938
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v4, 0x7f0f017e

    invoke-interface {v3, v4}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v1

    .line 939
    .local v1, "ticketsItem":Landroid/view/MenuItem;
    invoke-static {v1}, Landroid/support/v4/view/MenuItemCompat;->getActionView(Landroid/view/MenuItem;)Landroid/view/View;

    move-result-object v2

    .line 940
    .local v2, "tickets_button":Landroid/view/View;
    new-instance v3, Lcom/native/client/ActivityNativeMain$10;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$10;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 946
    return-void
.end method

.method private addLogoutButton()V
    .locals 5

    .prologue
    const v4, 0x7f0f017f

    .line 949
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-interface {v2, v4}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v2

    if-nez v2, :cond_0

    .line 951
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    .line 952
    .local v0, "inflater":Landroid/view/MenuInflater;
    const v2, 0x7f100002

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-virtual {v0, v2, v3}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 953
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-interface {v2, v4}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v2

    iput-object v2, p0, Lcom/native/client/ActivityNativeMain;->mLogoutMenuItem:Landroid/view/MenuItem;

    .line 955
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mLogoutMenuItem:Landroid/view/MenuItem;

    invoke-static {v2}, Landroid/support/v4/view/MenuItemCompat;->getActionView(Landroid/view/MenuItem;)Landroid/view/View;

    move-result-object v1

    .line 956
    .local v1, "logout_button":Landroid/view/View;
    new-instance v2, Lcom/native/client/ActivityNativeMain$11;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityNativeMain$11;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 963
    .end local v0    # "inflater":Landroid/view/MenuInflater;
    .end local v1    # "logout_button":Landroid/view/View;
    :cond_0
    return-void
.end method

.method private addRobuxButton()V
    .locals 6

    .prologue
    .line 917
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    .line 918
    .local v0, "inflater":Landroid/view/MenuInflater;
    const v3, 0x7f100003

    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-virtual {v0, v3, v4}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 920
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v4, 0x7f0f017d

    invoke-interface {v3, v4}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v1

    .line 921
    .local v1, "robuxItem":Landroid/view/MenuItem;
    invoke-static {v1}, Landroid/support/v4/view/MenuItemCompat;->getActionView(Landroid/view/MenuItem;)Landroid/view/View;

    move-result-object v2

    .line 922
    .local v2, "robux_button":Landroid/view/View;
    new-instance v3, Lcom/native/client/ActivityNativeMain$9;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$9;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 930
    const v3, 0x7f0f00b5

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iput-object v3, p0, Lcom/native/client/ActivityNativeMain;->mRobuxBalanceTextView:Landroid/widget/TextView;

    .line 931
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mRobuxBalanceTextView:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, ""

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v5

    invoke-virtual {v5}, Lcom/native/client/managers/SessionManager;->getRobuxBalance()I

    move-result v5

    invoke-static {v5}, Lcom/native/client/Utils;->formatRobuxBalance(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 932
    return-void
.end method

.method private changeSearchButton(I)V
    .locals 12
    .param p1, "type"    # I

    .prologue
    .line 1029
    iget-object v10, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    if-eqz v10, :cond_1

    .line 1031
    const/4 v2, -0x1

    .line 1032
    .local v2, "notification":I
    const/4 v8, -0x1

    .line 1034
    .local v8, "stringId":I
    const/4 v10, 0x1

    if-ne p1, v10, :cond_2

    .line 1035
    const/16 v2, 0x66

    .line 1036
    const v8, 0x7f080102

    .line 1045
    :cond_0
    :goto_0
    const/4 v10, -0x1

    if-eq v2, v10, :cond_4

    const/4 v10, -0x1

    if-eq v8, v10, :cond_4

    .line 1046
    move v1, v2

    .line 1047
    .local v1, "id":I
    move v0, p1

    .line 1048
    .local v0, "fType":I
    iget-object v10, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v11, 0x7f0f017c

    invoke-interface {v10, v11}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v4

    .line 1049
    .local v4, "searchItem":Landroid/view/MenuItem;
    invoke-static {v4}, Landroid/support/v4/view/MenuItemCompat;->getActionView(Landroid/view/MenuItem;)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/support/v7/widget/SearchView;

    .line 1050
    .local v7, "searchView":Landroid/support/v7/widget/SearchView;
    const/4 v10, 0x0

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->setVisibility(I)V

    .line 1051
    iget-object v10, p0, Lcom/native/client/ActivityNativeMain;->mSearchMenuItem:Landroid/view/MenuItem;

    const/4 v11, 0x1

    invoke-interface {v10, v11}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 1052
    const/4 v10, 0x0

    iput-boolean v10, p0, Lcom/native/client/ActivityNativeMain;->mHideSearchIcon:Z

    .line 1055
    const v10, 0x7f0f0080

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/ImageView;

    .line 1056
    .local v9, "v":Landroid/widget/ImageView;
    const v10, 0x7f0200a6

    invoke-virtual {v9, v10}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 1058
    new-instance v10, Lcom/native/client/ActivityNativeMain$14;

    invoke-direct {v10, p0, v0}, Lcom/native/client/ActivityNativeMain$14;-><init>(Lcom/native/client/ActivityNativeMain;I)V

    invoke-virtual {v9, v10}, Landroid/widget/ImageView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 1080
    const v10, 0x7f0f0084

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/EditText;

    .line 1081
    .local v6, "searchText":Landroid/widget/EditText;
    const/4 v10, -0x1

    invoke-virtual {v6, v10}, Landroid/widget/EditText;->setTextColor(I)V

    .line 1082
    const/4 v10, -0x1

    invoke-virtual {v6, v10}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 1085
    const v10, 0x7f0f0083

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->findViewById(I)Landroid/view/View;

    move-result-object v5

    .line 1087
    .local v5, "searchPlate":Landroid/view/View;
    const v10, 0x7f0200ec

    invoke-virtual {v5, v10}, Landroid/view/View;->setBackgroundResource(I)V

    .line 1090
    const v10, 0x7f0f0085

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageView;

    .line 1091
    .local v3, "searchCloseView":Landroid/widget/ImageView;
    const v10, 0x7f02008e

    invoke-virtual {v3, v10}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 1093
    new-instance v10, Lcom/native/client/ActivityNativeMain$15;

    invoke-direct {v10, p0, v0}, Lcom/native/client/ActivityNativeMain$15;-><init>(Lcom/native/client/ActivityNativeMain;I)V

    invoke-virtual {v3, v10}, Landroid/widget/ImageView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 1114
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 1115
    new-instance v10, Lcom/native/client/ActivityNativeMain$16;

    invoke-direct {v10, p0, v1}, Lcom/native/client/ActivityNativeMain$16;-><init>(Lcom/native/client/ActivityNativeMain;I)V

    invoke-virtual {v7, v10}, Landroid/support/v7/widget/SearchView;->setOnQueryTextListener(Landroid/support/v7/widget/SearchView$OnQueryTextListener;)V

    .line 1130
    new-instance v10, Lcom/native/client/ActivityNativeMain$17;

    invoke-direct {v10, p0}, Lcom/native/client/ActivityNativeMain$17;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-virtual {v6, v10}, Landroid/widget/EditText;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 1148
    .end local v0    # "fType":I
    .end local v1    # "id":I
    .end local v2    # "notification":I
    .end local v3    # "searchCloseView":Landroid/widget/ImageView;
    .end local v4    # "searchItem":Landroid/view/MenuItem;
    .end local v5    # "searchPlate":Landroid/view/View;
    .end local v6    # "searchText":Landroid/widget/EditText;
    .end local v7    # "searchView":Landroid/support/v7/widget/SearchView;
    .end local v8    # "stringId":I
    .end local v9    # "v":Landroid/widget/ImageView;
    :cond_1
    :goto_1
    return-void

    .line 1037
    .restart local v2    # "notification":I
    .restart local v8    # "stringId":I
    :cond_2
    const/4 v10, 0x2

    if-ne p1, v10, :cond_3

    .line 1038
    const/16 v2, 0x68

    .line 1039
    const v8, 0x7f080101

    goto/16 :goto_0

    .line 1040
    :cond_3
    const/4 v10, 0x3

    if-ne p1, v10, :cond_0

    .line 1041
    const/16 v2, 0x69

    .line 1042
    const v8, 0x7f080100

    goto/16 :goto_0

    .line 1145
    :cond_4
    iget-object v10, p0, Lcom/native/client/ActivityNativeMain;->TAG:Ljava/lang/String;

    const-string v11, "ERROR: Unknown type in changeSearchButton."

    invoke-static {v10, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1
.end method

.method private closeOpenFrags()Z
    .locals 4

    .prologue
    const/4 v3, 0x1

    .line 1230
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    .line 1231
    .local v0, "fm":Landroid/app/FragmentManager;
    const-string v2, "signup_window"

    invoke-virtual {v0, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    .line 1232
    .local v1, "frag":Landroid/app/Fragment;
    if-eqz v1, :cond_0

    move-object v2, v1

    .line 1233
    check-cast v2, Lcom/native/client/FragmentSignUp;

    invoke-virtual {v2}, Lcom/native/client/FragmentSignUp;->closeDialog()V

    move v2, v3

    .line 1255
    :goto_0
    return v2

    .line 1237
    :cond_0
    const-string v2, "change_email_window"

    invoke-virtual {v0, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    .line 1238
    if-eqz v1, :cond_1

    move-object v2, v1

    .line 1239
    check-cast v2, Lcom/native/client/FragmentChangeEmail;

    invoke-virtual {v2}, Lcom/native/client/FragmentChangeEmail;->closeDialog()V

    move v2, v3

    .line 1240
    goto :goto_0

    .line 1243
    :cond_1
    const-string v2, "change_password_window"

    invoke-virtual {v0, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    .line 1244
    if-eqz v1, :cond_2

    move-object v2, v1

    .line 1245
    check-cast v2, Lcom/native/client/FragmentChangePassword;

    invoke-virtual {v2}, Lcom/native/client/FragmentChangePassword;->closeDialog()V

    move v2, v3

    .line 1246
    goto :goto_0

    .line 1249
    :cond_2
    const-string v2, "settings_window"

    invoke-virtual {v0, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    .line 1250
    if-eqz v1, :cond_3

    move-object v2, v1

    .line 1251
    check-cast v2, Lcom/native/client/FragmentSettings;

    invoke-virtual {v2}, Lcom/native/client/FragmentSettings;->closeDialog()V

    move v2, v3

    .line 1252
    goto :goto_0

    .line 1255
    :cond_3
    const/4 v2, 0x0

    goto :goto_0
.end method

.method private createGuestTabs()V
    .locals 8

    .prologue
    const v7, 0x7f0800cc

    const v6, 0x7f08009f

    const v5, 0x7f02009d

    const v4, 0x7f020094

    .line 328
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->HOME:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Home"

    const v2, 0x7f0800b4

    const v3, 0x7f020098

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 329
    invoke-static {}, Lcom/native/client/NativeSettings;->gamesUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Games"

    const v2, 0x7f0800a7

    const v3, 0x7f020096

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 330
    const-string v0, "GamesUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->gamesUrlBroken()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 331
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 332
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->FRIENDS:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Friends"

    invoke-direct {p0, v0, v1, v6, v4}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 333
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MESSAGES:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Messages"

    const v2, 0x7f0800cb

    invoke-direct {p0, v0, v1, v2, v5}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 334
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MORE:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "More"

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-direct {p0, v0, v1, v7, v2}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 342
    :goto_0
    return-void

    .line 337
    :cond_0
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->CATALOG:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Catalog"

    const v2, 0x7f080068

    const v3, 0x7f02008c

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 338
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->FRIENDS:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Friends"

    invoke-direct {p0, v0, v1, v6, v4}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 339
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MESSAGES:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "Messages"

    const v2, 0x7f0800ca

    invoke-direct {p0, v0, v1, v2, v5}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    .line 340
    sget-object v0, Lcom/native/client/FragmentValuePage$PAGE;->MORE:Lcom/native/client/FragmentValuePage$PAGE;

    const-string v1, "More"

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-direct {p0, v0, v1, v7, v2}, Lcom/native/client/ActivityNativeMain;->createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V

    goto :goto_0
.end method

.method private createLocalWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 4
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "tag"    # Ljava/lang/String;
    .param p3, "title_id"    # I
    .param p4, "icon_id"    # I

    .prologue
    .line 388
    new-instance v1, Lcom/native/client/NativeWebFragment;

    invoke-direct {v1}, Lcom/native/client/NativeWebFragment;-><init>()V

    .line 389
    .local v1, "fragment":Lcom/native/client/NativeWebFragment;
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 390
    .local v0, "args":Landroid/os/Bundle;
    const-string v2, "enablePullToRefresh"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 391
    invoke-virtual {v1, v0}, Lcom/native/client/NativeWebFragment;->setArguments(Landroid/os/Bundle;)V

    .line 392
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 394
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "file:///android_asset/html/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/native/client/NativeWebFragment;->setDefaultUrl(Ljava/lang/String;)V

    .line 395
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "file:///android_asset/html/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    .line 398
    invoke-direct {p0, p2, p3, p4}, Lcom/native/client/ActivityNativeMain;->createTabIndicator(Ljava/lang/String;II)Landroid/view/View;

    .line 399
    return-void
.end method

.method private createLoggedInTabs()V
    .locals 8

    .prologue
    const v7, 0x7f0800cc

    const v6, 0x7f08009f

    const v5, 0x7f02009d

    const v4, 0x7f020094

    .line 346
    invoke-static {}, Lcom/native/client/NativeSettings;->homeUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Home"

    const v2, 0x7f0800b4

    const v3, 0x7f020098

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 347
    invoke-static {}, Lcom/native/client/NativeSettings;->gamesUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Games"

    const v2, 0x7f0800a7

    const v3, 0x7f020096

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 348
    const-string v0, "GamesUrl"

    invoke-static {}, Lcom/native/client/NativeSettings;->gamesUrlBroken()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/native/client/Utils;->sendAnalytics(Ljava/lang/String;Ljava/lang/String;)V

    .line 350
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 351
    invoke-static {}, Lcom/native/client/NativeSettings;->friendsUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Friends"

    invoke-direct {p0, v0, v1, v6, v4}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 352
    invoke-static {}, Lcom/native/client/NativeSettings;->messagesUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Messages"

    const v2, 0x7f0800cb

    invoke-direct {p0, v0, v1, v2, v5}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 353
    const-string v0, "more_phone.html"

    const-string v1, "More"

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-direct {p0, v0, v1, v7, v2}, Lcom/native/client/ActivityNativeMain;->createLocalWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 361
    :goto_0
    return-void

    .line 356
    :cond_0
    invoke-static {}, Lcom/native/client/NativeSettings;->catalogUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Catalog"

    const v2, 0x7f080068

    const v3, 0x7f02008c

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 357
    invoke-static {}, Lcom/native/client/NativeSettings;->friendsUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Friends"

    invoke-direct {p0, v0, v1, v6, v4}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 358
    invoke-static {}, Lcom/native/client/NativeSettings;->messagesUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Messages"

    const v2, 0x7f0800ca

    invoke-direct {p0, v0, v1, v2, v5}, Lcom/native/client/ActivityNativeMain;->createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    .line 359
    const-string v0, "more.html"

    const-string v1, "More"

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-direct {p0, v0, v1, v7, v2}, Lcom/native/client/ActivityNativeMain;->createLocalWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_0
.end method

.method private createTabIndicator(Ljava/lang/String;II)Landroid/view/View;
    .locals 8
    .param p1, "tag"    # Ljava/lang/String;
    .param p2, "title_id"    # I
    .param p3, "icon_id"    # I

    .prologue
    .line 404
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v4

    const v5, 0x7f03007b

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-virtual {v4, v5, v6, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 406
    .local v0, "button":Landroid/view/View;
    const v4, 0x1020006

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    .line 407
    .local v1, "icon":Landroid/widget/ImageView;
    invoke-virtual {v1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 409
    const v4, 0x1020016

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    .line 410
    .local v3, "textView":Landroid/widget/TextView;
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(I)V

    .line 413
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    float-to-double v4, v4

    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    cmpg-double v4, v4, v6

    if-gez v4, :cond_0

    .line 414
    const/4 v4, 0x2

    const/high16 v5, 0x41000000    # 8.0f

    invoke-virtual {v3, v4, v5}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 417
    :cond_0
    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v4, p1}, Lcom/native/client/ReclickableTabHost;->newTabSpec(Ljava/lang/String;)Landroid/widget/TabHost$TabSpec;

    move-result-object v4

    .line 418
    invoke-virtual {v4, v0}, Landroid/widget/TabHost$TabSpec;->setIndicator(Landroid/view/View;)Landroid/widget/TabHost$TabSpec;

    move-result-object v4

    new-instance v5, Lcom/native/client/ActivityNativeMain$5;

    invoke-direct {v5, p0}, Lcom/native/client/ActivityNativeMain$5;-><init>(Lcom/native/client/ActivityNativeMain;)V

    .line 419
    invoke-virtual {v4, v5}, Landroid/widget/TabHost$TabSpec;->setContent(Landroid/widget/TabHost$TabContentFactory;)Landroid/widget/TabHost$TabSpec;

    move-result-object v2

    .line 427
    .local v2, "spec":Landroid/widget/TabHost$TabSpec;
    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v4, v2}, Lcom/native/client/ReclickableTabHost;->addTab(Landroid/widget/TabHost$TabSpec;)V

    .line 429
    return-object v0
.end method

.method private createValueSectionTab(Lcom/native/client/FragmentValuePage$PAGE;Ljava/lang/String;II)V
    .locals 3
    .param p1, "page"    # Lcom/native/client/FragmentValuePage$PAGE;
    .param p2, "tag"    # Ljava/lang/String;
    .param p3, "title_id"    # I
    .param p4, "icon_id"    # I

    .prologue
    .line 377
    new-instance v1, Lcom/native/client/FragmentValuePage;

    invoke-direct {v1}, Lcom/native/client/FragmentValuePage;-><init>()V

    .line 378
    .local v1, "fragment":Lcom/native/client/FragmentValuePage;
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 379
    .local v0, "args":Landroid/os/Bundle;
    const-string v2, "page"

    invoke-virtual {v0, v2, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 380
    invoke-virtual {v1, v0}, Lcom/native/client/FragmentValuePage;->setArguments(Landroid/os/Bundle;)V

    .line 381
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    invoke-direct {p0, p2, p3, p4}, Lcom/native/client/ActivityNativeMain;->createTabIndicator(Ljava/lang/String;II)Landroid/view/View;

    .line 385
    return-void
.end method

.method private createWebSectionTab(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 3
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "tag"    # Ljava/lang/String;
    .param p3, "title_id"    # I
    .param p4, "icon_id"    # I

    .prologue
    .line 366
    new-instance v0, Lcom/native/client/NativeWebFragment;

    invoke-direct {v0}, Lcom/native/client/NativeWebFragment;-><init>()V

    .line 367
    .local v0, "fragment":Lcom/native/client/NativeWebFragment;
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 369
    invoke-virtual {v0, p1}, Lcom/native/client/NativeWebFragment;->setDefaultUrl(Ljava/lang/String;)V

    .line 370
    invoke-virtual {v0, p1}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    .line 373
    invoke-direct {p0, p2, p3, p4}, Lcom/native/client/ActivityNativeMain;->createTabIndicator(Ljava/lang/String;II)Landroid/view/View;

    move-result-object v1

    .line 374
    .local v1, "indicator":Landroid/view/View;
    return-void
.end method

.method private fireButtonClick(Ljava/lang/String;)V
    .locals 2
    .param p1, "buttonName"    # Ljava/lang/String;

    .prologue
    .line 1405
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->getCurrentTabName()Ljava/lang/String;

    move-result-object v0

    .line 1406
    .local v0, "cstm":Ljava/lang/String;
    sget-object v1, Lcom/native/client/ActivityNativeMain;->ctx:Ljava/lang/String;

    invoke-static {v1, p1, v0}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1407
    return-void
.end method

.method private getCurrentTabName()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1410
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v3}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v1

    .line 1411
    .local v1, "currentTab":I
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    .line 1412
    .local v2, "isPhone":Z
    const-string v0, ""

    .line 1413
    .local v0, "cstm":Ljava/lang/String;
    packed-switch v1, :pswitch_data_0

    .line 1444
    :goto_0
    const-string v3, "tabMore"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, Lcom/native/client/ActivityNativeMain;->latestMorePage:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    .line 1445
    sget-object v0, Lcom/native/client/ActivityNativeMain;->latestMorePage:Ljava/lang/String;

    .line 1447
    :cond_0
    return-object v0

    .line 1415
    :pswitch_0
    const-string v0, "tabHome"

    .line 1416
    goto :goto_0

    .line 1418
    :pswitch_1
    const-string v0, "tabGames"

    .line 1419
    goto :goto_0

    .line 1421
    :pswitch_2
    if-eqz v2, :cond_1

    .line 1422
    const-string v0, "tabFriends"

    goto :goto_0

    .line 1424
    :cond_1
    const-string v0, "tabCatalog"

    .line 1425
    goto :goto_0

    .line 1427
    :pswitch_3
    if-eqz v2, :cond_2

    .line 1428
    const-string v0, "tabMessages"

    goto :goto_0

    .line 1430
    :cond_2
    const-string v0, "tabFriends"

    .line 1431
    goto :goto_0

    .line 1433
    :pswitch_4
    if-eqz v2, :cond_3

    .line 1434
    const-string v0, "tabMore"

    goto :goto_0

    .line 1436
    :cond_3
    const-string v0, "tabMessages"

    .line 1437
    goto :goto_0

    .line 1439
    :pswitch_5
    const-string v0, "tabMore"

    goto :goto_0

    .line 1413
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private hideKeyboard()V
    .locals 4

    .prologue
    .line 1195
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 1196
    .local v1, "viewWithFocus":Landroid/view/View;
    if-eqz v1, :cond_0

    .line 1197
    const-string v2, "input_method"

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 1198
    .local v0, "inputManager":Landroid/view/inputmethod/InputMethodManager;
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v2

    const/4 v3, 0x2

    invoke-virtual {v0, v2, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 1200
    .end local v0    # "inputManager":Landroid/view/inputmethod/InputMethodManager;
    :cond_0
    return-void
.end method

.method private hideKeyboardNoView()V
    .locals 3

    .prologue
    .line 1203
    const-string v1, "input_method"

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityNativeMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 1204
    .local v0, "inputManager":Landroid/view/inputmethod/InputMethodManager;
    const v1, 0x1020002

    invoke-virtual {p0, v1}, Lcom/native/client/ActivityNativeMain;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 1205
    return-void
.end method

.method private launchActivityStart()V
    .locals 3

    .prologue
    .line 1259
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->finish()V

    .line 1260
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/native/client/ActivityStart;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1261
    .local v0, "intent":Landroid/content/Intent;
    const-string v1, "returningFromNativeMain"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 1262
    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->startActivity(Landroid/content/Intent;)V

    .line 1263
    return-void
.end method

.method private launchGame(Landroid/os/Bundle;)V
    .locals 10
    .param p1, "params"    # Landroid/os/Bundle;

    .prologue
    const/4 v8, 0x1

    const/4 v9, 0x0

    .line 649
    sput-boolean v8, Lcom/native/client/NativeSettings;->dontReloadMorePage:Z

    .line 651
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v2

    .line 652
    .local v2, "pid":I
    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z

    move-result v0

    .line 654
    .local v0, "debuggerAttached":Z
    const-string v4, "placeId"

    invoke-virtual {p1, v4, v9}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v3

    .line 657
    .local v3, "placeId":I
    iget-object v5, p0, Lcom/native/client/ActivityNativeMain;->TAG:Ljava/lang/String;

    const-string v6, "Launching PlaceId:%s Pid:%d Debuger:%s"

    const/4 v4, 0x3

    new-array v7, v4, [Ljava/lang/Object;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v7, v9

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v7, v8

    const/4 v8, 0x2

    if-eqz v0, :cond_0

    const-string v4, "attached"

    :goto_0
    aput-object v4, v7, v8

    invoke-static {v6, v7}, Lcom/native/client/Utils;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 658
    new-instance v1, Landroid/content/Intent;

    const-class v4, Lcom/native/client/ActivityGlView;

    invoke-direct {v1, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 659
    .local v1, "intent":Landroid/content/Intent;
    const/high16 v4, 0x14000000

    invoke-virtual {v1, v4}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 662
    const-string v4, "native_placeId"

    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 663
    const-string v4, "native_userId"

    const-string v5, "userId"

    invoke-virtual {p1, v5, v9}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 664
    const-string v4, "native_accessCode"

    const-string v5, "accessCode"

    const-string v6, ""

    invoke-virtual {p1, v5, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 665
    const-string v4, "native_gameId"

    const-string v5, "gameId"

    const-string v6, ""

    invoke-virtual {p1, v5, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 666
    const-string v4, "native_joinRequestType"

    const-string v5, "requestType"

    const/4 v6, -0x1

    invoke-virtual {p1, v5, v6}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 667
    const-string v4, "native_local_place_path"

    const-string v5, "localPlacePath"

    const-string v6, ""

    invoke-virtual {p1, v5, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 669
    const-string v4, "native_launcher_pid"

    invoke-virtual {v1, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 670
    const-string v4, "native_launcher_debugger_attached"

    invoke-virtual {v1, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 672
    invoke-virtual {p0, v1}, Lcom/native/client/ActivityNativeMain;->startActivity(Landroid/content/Intent;)V

    .line 673
    return-void

    .line 657
    .end local v1    # "intent":Landroid/content/Intent;
    :cond_0
    const-string v4, "none"

    goto :goto_0
.end method

.method private launchOnStartupRequests()V
    .locals 4

    .prologue
    .line 170
    new-instance v1, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->accountNotificationsUrl()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/native/client/ActivityNativeMain$1;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$1;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-direct {v1, v2, v3}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 189
    .local v1, "notificationsRequest":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v1}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 191
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 192
    new-instance v0, Lcom/native/client/http/RbxHttpGetRequest;

    invoke-static {}, Lcom/native/client/NativeSettings;->userHasPasswordUrl()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/native/client/ActivityNativeMain$2;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$2;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-direct {v0, v2, v3}, Lcom/native/client/http/RbxHttpGetRequest;-><init>(Ljava/lang/String;Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 206
    .local v0, "hasPasswordRequest":Lcom/native/client/http/RbxHttpGetRequest;
    invoke-virtual {v0}, Lcom/native/client/http/RbxHttpGetRequest;->execute()V

    .line 208
    .end local v0    # "hasPasswordRequest":Lcom/native/client/http/RbxHttpGetRequest;
    :cond_0
    return-void
.end method

.method private onFacebookConnectionUpdate()V
    .locals 3

    .prologue
    .line 1382
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "settings_window"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 1383
    .local v0, "frag":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    .line 1384
    check-cast v0, Lcom/native/client/FragmentSettings;

    .end local v0    # "frag":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/FragmentSettings;->updateFacebookButton()V

    .line 1386
    :cond_0
    return-void
.end method

.method private onFacebookConnectionUpdateStart(Ljava/lang/String;)V
    .locals 3
    .param p1, "message"    # Ljava/lang/String;

    .prologue
    .line 1389
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "settings_window"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 1390
    .local v0, "frag":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    .line 1391
    check-cast v0, Lcom/native/client/FragmentSettings;

    .end local v0    # "frag":Landroid/app/Fragment;
    invoke-virtual {v0, p1}, Lcom/native/client/FragmentSettings;->showSpinner(Ljava/lang/String;)V

    .line 1393
    :cond_0
    return-void
.end method

.method private onFacebookConnectionUpdateStop()V
    .locals 3

    .prologue
    .line 1396
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "settings_window"

    invoke-virtual {v1, v2}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 1397
    .local v0, "frag":Landroid/app/Fragment;
    if-eqz v0, :cond_0

    .line 1398
    check-cast v0, Lcom/native/client/FragmentSettings;

    .end local v0    # "frag":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/FragmentSettings;->closeSpinner()V

    .line 1400
    :cond_0
    return-void
.end method

.method private resetMenuButtons(ZZZZ)V
    .locals 4
    .param p1, "showRobux"    # Z
    .param p2, "showBC"    # Z
    .param p3, "showSearch"    # Z
    .param p4, "showLogout"    # Z

    .prologue
    const v3, 0x7f0f017c

    .line 891
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    if-eqz v1, :cond_3

    .line 893
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v2, 0x7f0f017f

    invoke-interface {v1, v2}, Landroid/view/Menu;->removeItem(I)V

    .line 894
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v2, 0x7f0f017d

    invoke-interface {v1, v2}, Landroid/view/Menu;->removeItem(I)V

    .line 895
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-interface {v1, v3}, Landroid/view/Menu;->removeItem(I)V

    .line 896
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v2, 0x7f0f017e

    invoke-interface {v1, v2}, Landroid/view/Menu;->removeItem(I)V

    .line 898
    const/4 v0, 0x0

    .line 900
    .local v0, "inflater":Landroid/view/MenuInflater;
    if-eqz p3, :cond_0

    .line 902
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    .line 903
    const v1, 0x7f100004

    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-virtual {v0, v1, v2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 904
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    invoke-interface {v1, v3}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mSearchMenuItem:Landroid/view/MenuItem;

    .line 907
    :cond_0
    if-eqz p1, :cond_1

    .line 908
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->addRobuxButton()V

    .line 909
    :cond_1
    if-eqz p2, :cond_2

    .line 910
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->addBCButton()V

    .line 911
    :cond_2
    if-eqz p4, :cond_3

    .line 912
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->addLogoutButton()V

    .line 914
    .end local v0    # "inflater":Landroid/view/MenuInflater;
    :cond_3
    return-void
.end method

.method private resetPrevTab()V
    .locals 6

    .prologue
    const v5, 0x7f02009d

    const v4, 0x7f020094

    .line 1152
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v2

    iget v3, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    invoke-virtual {v2, v3}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    const v3, 0x1020006

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 1153
    .local v0, "icon":Landroid/widget/ImageView;
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v2

    iget v3, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    invoke-virtual {v2, v3}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    const v3, 0x1020016

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 1154
    .local v1, "title":Landroid/widget/TextView;
    const-string v2, "#000000"

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1155
    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    packed-switch v2, :pswitch_data_0

    .line 1185
    :goto_0
    return-void

    .line 1158
    :pswitch_0
    const v2, 0x7f020098

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1161
    :pswitch_1
    const v2, 0x7f020096

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1164
    :pswitch_2
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 1165
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1167
    :cond_0
    const v2, 0x7f02008c

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1170
    :pswitch_3
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 1171
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1173
    :cond_1
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1176
    :pswitch_4
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 1177
    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1179
    :cond_2
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1182
    :pswitch_5
    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    .line 1155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private setActiveTabOptions(I)V
    .locals 9
    .param p1, "currentTab"    # I

    .prologue
    const v8, 0x7f0e000b

    const v7, 0x7f0200e7

    const v6, 0x7f0e0001

    const/4 v5, 0x0

    const/4 v4, 0x1

    .line 758
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x1020006

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 759
    .local v0, "icon":Landroid/widget/ImageView;
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x1020016

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 761
    .local v1, "title":Landroid/widget/TextView;
    packed-switch p1, :pswitch_data_0

    .line 887
    :goto_0
    return-void

    .line 764
    :pswitch_0
    const v2, 0x7f020099

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 765
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0003

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 766
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0200e8

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 767
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Home"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 768
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_0

    const v2, 0x7f020098

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 770
    :cond_0
    invoke-direct {p0, v4, v4, v4, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 771
    invoke-direct {p0, v4}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    .line 773
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0003

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto :goto_0

    .line 777
    :pswitch_1
    const v2, 0x7f020097

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 778
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 779
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0200e9

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 780
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Games"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 781
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_1

    const v2, 0x7f020096

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 783
    :cond_1
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 784
    invoke-direct {p0, v4, v4, v4, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 788
    :goto_1
    const/4 v2, 0x2

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    .line 790
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 786
    :cond_2
    invoke-direct {p0, v5, v5, v4, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    goto :goto_1

    .line 794
    :pswitch_2
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 796
    const v2, 0x7f020095

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 797
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 798
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 799
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Friends"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 800
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_3

    const v2, 0x7f020094

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 802
    :cond_3
    invoke-direct {p0, v4, v4, v5, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 804
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 808
    :cond_4
    const v2, 0x7f02008d

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 809
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 810
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0200e9

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 811
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Catalog"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 812
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_5

    const v2, 0x7f02008c

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 814
    :cond_5
    invoke-direct {p0, v4, v4, v4, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 815
    const/4 v2, 0x3

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    .line 817
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 822
    :pswitch_3
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_7

    .line 824
    const v2, 0x7f02009e

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 825
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 826
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 827
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Messages"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 828
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_6

    const v2, 0x7f02009d

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 830
    :cond_6
    invoke-direct {p0, v4, v4, v5, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 832
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 836
    :cond_7
    const v2, 0x7f020095

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 837
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 838
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 839
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Friends"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 840
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_8

    const v2, 0x7f020094

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 842
    :cond_8
    invoke-direct {p0, v4, v4, v5, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 844
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 849
    :pswitch_4
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v2

    if-eqz v2, :cond_a

    .line 851
    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 852
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0020

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 853
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0200e6

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 854
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentHeader:Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 855
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_9

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 857
    :cond_9
    invoke-direct {p0, v4, v4, v5, v4}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 858
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentColor:Ljava/lang/Integer;

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 862
    :cond_a
    const v2, 0x7f02009e

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 863
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 864
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 865
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    const-string v3, "Messages"

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 866
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_b

    const v2, 0x7f02009d

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 868
    :cond_b
    invoke-direct {p0, v4, v4, v5, v5}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 870
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 874
    :pswitch_5
    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 875
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0020

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 876
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v2}, Lcom/native/client/ReclickableTabHost;->getCurrentTabView()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0200e6

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 877
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentHeader:Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 878
    iget-boolean v2, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v2, :cond_c

    iget v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 880
    :cond_c
    invoke-direct {p0, v4, v4, v5, v4}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 881
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentColor:Ljava/lang/Integer;

    invoke-virtual {p0, v2}, Lcom/native/client/ActivityNativeMain;->startNewTransition(Ljava/lang/Integer;)V

    goto/16 :goto_0

    .line 761
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
    .end packed-switch
.end method

.method private setTabIndicators()V
    .locals 8

    .prologue
    const v7, 0x7f0200e9

    const v6, 0x7f0200e6

    const/4 v5, 0x4

    const/4 v4, 0x2

    const v3, 0x7f0200e7

    .line 521
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 522
    .local v0, "tab":Landroid/view/View;
    const v1, 0x7f0200e8

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 524
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 525
    invoke-virtual {v0, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 527
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 529
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 530
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 538
    :goto_0
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 539
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 541
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 542
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    invoke-virtual {v1, v5}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 543
    invoke-virtual {v0, v6}, Landroid/view/View;->setBackgroundResource(I)V

    .line 553
    :goto_1
    return-void

    .line 534
    :cond_0
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 535
    invoke-virtual {v0, v7}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_0

    .line 547
    :cond_1
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    invoke-virtual {v1, v5}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 548
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 550
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v1}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v1

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 551
    invoke-virtual {v0, v6}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_1
.end method

.method private setToolbarIcon(I)V
    .locals 8
    .param p1, "res"    # I

    .prologue
    const/4 v7, 0x0

    .line 1459
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    .line 1460
    .local v3, "logo":Landroid/graphics/drawable/Drawable;
    iget-object v5, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {v5, v3}, Landroid/support/v7/widget/Toolbar;->setLogo(Landroid/graphics/drawable/Drawable;)V

    .line 1461
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    iget-object v5, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {v5}, Landroid/support/v7/widget/Toolbar;->getChildCount()I

    move-result v5

    if-ge v1, v5, :cond_0

    .line 1462
    iget-object v5, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {v5, v1}, Landroid/support/v7/widget/Toolbar;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 1463
    .local v0, "child":Landroid/view/View;
    if-eqz v0, :cond_1

    .line 1464
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-class v6, Landroid/widget/ImageView;

    if-ne v5, v6, :cond_1

    move-object v2, v0

    .line 1465
    check-cast v2, Landroid/widget/ImageView;

    .line 1466
    .local v2, "iv2":Landroid/widget/ImageView;
    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    if-ne v5, v3, :cond_1

    .line 1467
    const/high16 v5, 0x40a00000    # 5.0f

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v5, v6

    float-to-int v4, v5

    .line 1468
    .local v4, "padding":I
    invoke-virtual {v2, v7, v4, v7, v4}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 1474
    .end local v0    # "child":Landroid/view/View;
    .end local v2    # "iv2":Landroid/widget/ImageView;
    .end local v4    # "padding":I
    :cond_0
    return-void

    .line 1461
    .restart local v0    # "child":Landroid/view/View;
    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method private setToolbarTitleTextColor(I)V
    .locals 5
    .param p1, "color"    # I

    .prologue
    .line 1481
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_0
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {v3}, Landroid/support/v7/widget/Toolbar;->getChildCount()I

    move-result v3

    if-ge v1, v3, :cond_1

    .line 1482
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {v3, v1}, Landroid/support/v7/widget/Toolbar;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 1483
    .local v0, "child":Landroid/view/View;
    if-eqz v0, :cond_0

    .line 1484
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-class v4, Landroid/widget/TextView;

    if-ne v3, v4, :cond_0

    move-object v2, v0

    .line 1485
    check-cast v2, Landroid/widget/TextView;

    .line 1486
    .local v2, "tv":Landroid/widget/TextView;
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1481
    .end local v2    # "tv":Landroid/widget/TextView;
    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 1490
    .end local v0    # "child":Landroid/view/View;
    :cond_1
    return-void
.end method

.method private showBuildersClubDialog()V
    .locals 8

    .prologue
    const/4 v7, 0x1

    .line 617
    new-instance v2, Lcom/native/client/NativeWebFragment;

    invoke-direct {v2}, Lcom/native/client/NativeWebFragment;-><init>()V

    .line 619
    .local v2, "fragment":Lcom/native/client/NativeWebFragment;
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 620
    .local v1, "args":Landroid/os/Bundle;
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v4

    invoke-virtual {v4}, Landroid/support/v7/app/ActionBar;->getHeight()I

    move-result v0

    .line 621
    .local v0, "abHeight":I
    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v4}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v4

    invoke-virtual {v4}, Landroid/widget/TabWidget;->getHeight()I

    move-result v3

    .line 622
    .local v3, "tabHeight":I
    const-string v4, "showBC"

    invoke-virtual {v1, v4, v7}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 623
    const-string v4, "dialogHeight"

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    add-int v6, v0, v3

    sub-int/2addr v5, v6

    invoke-virtual {v1, v4, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 624
    invoke-virtual {v2, v1}, Lcom/native/client/NativeWebFragment;->setArguments(Landroid/os/Bundle;)V

    .line 626
    invoke-static {}, Lcom/native/client/NativeSettings;->buildersClubOnlyUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    .line 627
    invoke-virtual {v2}, Lcom/native/client/NativeWebFragment;->getTheme()I

    move-result v4

    invoke-virtual {v2, v7, v4}, Lcom/native/client/NativeWebFragment;->setStyle(II)V

    .line 628
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    const-string v5, "dialog"

    invoke-virtual {v2, v4, v5}, Lcom/native/client/NativeWebFragment;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    .line 630
    const-string v4, "buildersClub"

    invoke-direct {p0, v4}, Lcom/native/client/ActivityNativeMain;->fireButtonClick(Ljava/lang/String;)V

    .line 631
    return-void
.end method

.method private showLogoutDialog()V
    .locals 4

    .prologue
    .line 569
    const-string v1, "logout"

    invoke-static {v1}, Lcom/native/client/RbxAnalytics;->fireScreenLoaded(Ljava/lang/String;)V

    .line 571
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v2, 0x7f0800c7

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const v2, 0x7f0800c8

    new-instance v3, Lcom/native/client/ActivityNativeMain$8;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$8;-><init>(Lcom/native/client/ActivityNativeMain;)V

    .line 572
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const/high16 v2, 0x1040000

    new-instance v3, Lcom/native/client/ActivityNativeMain$7;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityNativeMain$7;-><init>(Lcom/native/client/ActivityNativeMain;)V

    .line 580
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    new-instance v2, Lcom/native/client/ActivityNativeMain$6;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityNativeMain$6;-><init>(Lcom/native/client/ActivityNativeMain;)V

    .line 587
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 594
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 595
    .local v0, "dialog":Landroid/app/AlertDialog;
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    .line 596
    return-void
.end method

.method private showRobuxDialog()V
    .locals 7

    .prologue
    .line 600
    new-instance v2, Lcom/native/client/NativeWebFragment;

    invoke-direct {v2}, Lcom/native/client/NativeWebFragment;-><init>()V

    .line 602
    .local v2, "fragment":Lcom/native/client/NativeWebFragment;
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 603
    .local v1, "args":Landroid/os/Bundle;
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v4

    invoke-virtual {v4}, Landroid/support/v7/app/ActionBar;->getHeight()I

    move-result v0

    .line 604
    .local v0, "abHeight":I
    iget-object v4, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v4}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v4

    invoke-virtual {v4}, Landroid/widget/TabWidget;->getHeight()I

    move-result v3

    .line 605
    .local v3, "tabHeight":I
    const-string v4, "showRobux"

    const/4 v5, 0x1

    invoke-virtual {v1, v4, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 606
    const-string v4, "dialogHeight"

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    add-int v6, v0, v3

    sub-int/2addr v5, v6

    invoke-virtual {v1, v4, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 608
    invoke-virtual {v2, v1}, Lcom/native/client/NativeWebFragment;->setArguments(Landroid/os/Bundle;)V

    .line 609
    invoke-static {}, Lcom/native/client/NativeSettings;->robuxOnlyUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    .line 610
    const/4 v4, 0x0

    const v5, 0x7f0b0131

    invoke-virtual {v2, v4, v5}, Lcom/native/client/NativeWebFragment;->setStyle(II)V

    .line 611
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v4

    const-string v5, "dialog"

    invoke-virtual {v2, v4, v5}, Lcom/native/client/NativeWebFragment;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    .line 613
    const-string v4, "robux"

    invoke-direct {p0, v4}, Lcom/native/client/ActivityNativeMain;->fireButtonClick(Ljava/lang/String;)V

    .line 614
    return-void
.end method

.method private showSignupDialog()V
    .locals 5

    .prologue
    .line 557
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 558
    .local v0, "args":Landroid/os/Bundle;
    const-string v3, "isActivityMain"

    const/4 v4, 0x1

    invoke-virtual {v0, v3, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 559
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v3

    invoke-virtual {v3}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v2

    .line 560
    .local v2, "ft":Landroid/app/FragmentTransaction;
    const/high16 v3, 0x7f050000

    const v4, 0x7f050004

    invoke-virtual {v2, v3, v4}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 561
    new-instance v1, Lcom/native/client/FragmentSignUp;

    invoke-direct {v1}, Lcom/native/client/FragmentSignUp;-><init>()V

    .line 562
    .local v1, "fragment":Lcom/native/client/FragmentSignUp;
    invoke-virtual {v1, v0}, Lcom/native/client/FragmentSignUp;->setArguments(Landroid/os/Bundle;)V

    .line 563
    invoke-static {p0}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v3

    const-string v4, "signup_window"

    invoke-virtual {v2, v3, v1, v4}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 564
    invoke-virtual {v2}, Landroid/app/FragmentTransaction;->commit()I

    .line 565
    return-void
.end method

.method private updateIcons()V
    .locals 4

    .prologue
    .line 219
    const/4 v0, 0x0

    .local v0, "iconId":I
    const/4 v2, 0x0

    .line 221
    .local v2, "tabId":I
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v2, 0x4

    .line 224
    :goto_0
    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v3}, Lcom/native/client/ReclickableTabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 225
    .local v1, "tab":Landroid/view/View;
    iget v3, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    if-ne v3, v2, :cond_1

    iget v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    .line 227
    :goto_1
    const v3, 0x1020006

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageView;

    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 228
    return-void

    .line 222
    .end local v1    # "tab":Landroid/view/View;
    :cond_0
    const/4 v2, 0x5

    goto :goto_0

    .line 225
    .restart local v1    # "tab":Landroid/view/View;
    :cond_1
    iget v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    goto :goto_1
.end method

.method private updateTabsStatus()V
    .locals 2

    .prologue
    .line 434
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 435
    iget v0, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    if-lez v0, :cond_0

    .line 436
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    iget v1, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    invoke-virtual {v0, v1}, Lcom/native/client/ReclickableTabHost;->setCurrentTab(I)V

    .line 437
    const/4 v0, -0x1

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    .line 444
    :cond_0
    :goto_0
    return-void

    .line 440
    :cond_1
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v0

    if-nez v0, :cond_0

    .line 441
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/native/client/ReclickableTabHost;->setCurrentTab(I)V

    goto :goto_0
.end method


# virtual methods
.method public clearSettingsNotification()V
    .locals 2

    .prologue
    .line 231
    invoke-static {}, Lcom/native/client/NativeSettings;->isEmailNotificationEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/native/client/NativeSettings;->isPasswordNotificationEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    .line 232
    const v0, 0x7f02009f

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOffId:I

    .line 233
    const v0, 0x7f0200a1

    iput v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreIconOnId:I

    .line 235
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->updateIcons()V

    .line 238
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget v1, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/native/client/NativeWebFragment;

    invoke-virtual {v0}, Lcom/native/client/NativeWebFragment;->getJavascriptInterface()Lcom/native/client/WebviewInterface;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/WebviewInterface;->clearSettingsNotification()V

    .line 240
    :cond_0
    return-void
.end method

.method public getTabContents()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList",
            "<",
            "Landroid/app/Fragment;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1452
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    return-object v0
.end method

.method public handleNotification(ILandroid/os/Bundle;)V
    .locals 10
    .param p1, "notificationId"    # I
    .param p2, "userParam"    # Landroid/os/Bundle;

    .prologue
    .line 1268
    sparse-switch p1, :sswitch_data_0

    .line 1379
    :cond_0
    :goto_0
    return-void

    .line 1270
    :sswitch_0
    invoke-direct {p0, p2}, Lcom/native/client/ActivityNativeMain;->launchGame(Landroid/os/Bundle;)V

    goto :goto_0

    .line 1275
    :sswitch_1
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->hideKeyboard()V

    .line 1277
    const-string v7, "query"

    invoke-virtual {p2, v7}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 1278
    .local v3, "query":Ljava/lang/String;
    invoke-static {v3}, Lcom/native/client/NativeSettings;->searchUsersUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 1280
    .local v5, "url":Ljava/lang/String;
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget-object v8, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v8}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/native/client/NativeWebFragment;

    .line 1281
    .local v6, "webView":Lcom/native/client/NativeWebFragment;
    invoke-virtual {v6, v5}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    goto :goto_0

    .line 1287
    .end local v3    # "query":Ljava/lang/String;
    .end local v5    # "url":Ljava/lang/String;
    .end local v6    # "webView":Lcom/native/client/NativeWebFragment;
    :sswitch_2
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->hideKeyboard()V

    .line 1289
    const-string v7, "query"

    invoke-virtual {p2, v7}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 1290
    .restart local v3    # "query":Ljava/lang/String;
    invoke-static {v3}, Lcom/native/client/NativeSettings;->searchGamesUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 1292
    .restart local v5    # "url":Ljava/lang/String;
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget-object v8, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v8}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/native/client/NativeWebFragment;

    .line 1293
    .restart local v6    # "webView":Lcom/native/client/NativeWebFragment;
    invoke-virtual {v6, v5}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    goto :goto_0

    .line 1299
    .end local v3    # "query":Ljava/lang/String;
    .end local v5    # "url":Ljava/lang/String;
    .end local v6    # "webView":Lcom/native/client/NativeWebFragment;
    :sswitch_3
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->hideKeyboard()V

    .line 1301
    const-string v7, "query"

    invoke-virtual {p2, v7}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 1302
    .restart local v3    # "query":Ljava/lang/String;
    invoke-static {v3}, Lcom/native/client/NativeSettings;->searchCatalogUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 1304
    .restart local v5    # "url":Ljava/lang/String;
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget-object v8, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v8}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/native/client/NativeWebFragment;

    .line 1305
    .restart local v6    # "webView":Lcom/native/client/NativeWebFragment;
    invoke-virtual {v6, v5}, Lcom/native/client/NativeWebFragment;->loadURL(Ljava/lang/String;)V

    goto :goto_0

    .line 1312
    .end local v3    # "query":Ljava/lang/String;
    .end local v5    # "url":Ljava/lang/String;
    .end local v6    # "webView":Lcom/native/client/NativeWebFragment;
    :sswitch_4
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    .line 1313
    .local v2, "m":Landroid/app/FragmentManager;
    const-string v7, "signup_window"

    invoke-virtual {v2, v7}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    .line 1314
    .local v0, "f":Landroid/app/Fragment;
    if-eqz v0, :cond_1

    .line 1315
    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v7

    invoke-virtual {v7, v0}, Landroid/app/FragmentTransaction;->remove(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    move-result-object v7

    invoke-virtual {v7}, Landroid/app/FragmentTransaction;->commit()I

    .line 1317
    :cond_1
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->updateTabsStatus()V

    goto :goto_0

    .line 1322
    .end local v0    # "f":Landroid/app/Fragment;
    .end local v2    # "m":Landroid/app/FragmentManager;
    :sswitch_5
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v7

    const-string v8, "login_window"

    invoke-virtual {v7, v8}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    check-cast v1, Lcom/native/client/FragmentLogin;

    .line 1323
    .local v1, "login":Lcom/native/client/FragmentLogin;
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/native/client/FragmentLogin;->isVisible()Z

    move-result v7

    if-nez v7, :cond_3

    .line 1325
    :cond_2
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->launchActivityStart()V

    goto/16 :goto_0

    .line 1332
    .end local v1    # "login":Lcom/native/client/FragmentLogin;
    :cond_3
    :sswitch_6
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v4

    .line 1334
    .local v4, "sm":Lcom/native/client/managers/SessionManager;
    invoke-virtual {v4}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v7

    if-eqz v7, :cond_0

    .line 1335
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v7

    invoke-virtual {v7}, Landroid/support/v7/app/ActionBar;->show()V

    .line 1337
    if-eqz v4, :cond_0

    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mRobuxBalanceTextView:Landroid/widget/TextView;

    if-eqz v7, :cond_0

    .line 1338
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mRobuxBalanceTextView:Landroid/widget/TextView;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, ""

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v4}, Lcom/native/client/managers/SessionManager;->getRobuxBalance()I

    move-result v9

    invoke-static {v9}, Lcom/native/client/Utils;->formatRobuxBalance(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_0

    .line 1347
    .end local v4    # "sm":Lcom/native/client/managers/SessionManager;
    :sswitch_7
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->onLoginCaptchaSolved()V

    goto/16 :goto_0

    .line 1351
    :sswitch_8
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdate()V

    .line 1352
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStop()V

    goto/16 :goto_0

    .line 1356
    :sswitch_9
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdate()V

    .line 1357
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStop()V

    goto/16 :goto_0

    .line 1361
    :sswitch_a
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdate()V

    goto/16 :goto_0

    .line 1365
    :sswitch_b
    const-string v7, "Connecting..."

    invoke-direct {p0, v7}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStart(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 1368
    :sswitch_c
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStop()V

    goto/16 :goto_0

    .line 1371
    :sswitch_d
    const-string v7, "Disconnecting..."

    invoke-direct {p0, v7}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStart(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 1374
    :sswitch_e
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->onFacebookConnectionUpdateStop()V

    goto/16 :goto_0

    .line 1268
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_4
        0x2 -> :sswitch_5
        0x3 -> :sswitch_6
        0x6 -> :sswitch_7
        0xa -> :sswitch_8
        0xb -> :sswitch_9
        0xc -> :sswitch_a
        0xd -> :sswitch_b
        0xe -> :sswitch_d
        0xf -> :sswitch_c
        0x10 -> :sswitch_e
        0x65 -> :sswitch_0
        0x66 -> :sswitch_1
        0x67 -> :sswitch_7
        0x68 -> :sswitch_2
        0x69 -> :sswitch_3
    .end sparse-switch
.end method

.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 16
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    .line 479
    invoke-super/range {p0 .. p3}, Lcom/native/client/NativeActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 480
    const/16 v11, 0x1fbe

    move/from16 v0, p1

    if-ne v0, v11, :cond_0

    const/4 v11, -0x1

    move/from16 v0, p2

    if-ne v0, v11, :cond_0

    if-nez p3, :cond_1

    .line 518
    :cond_0
    :goto_0
    return-void

    .line 483
    :cond_1
    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v9

    .line 484
    .local v9, "source":Landroid/net/Uri;
    if-eqz v9, :cond_0

    .line 487
    new-instance v10, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityNativeMain;->getCacheDir()Ljava/io/File;

    move-result-object v11

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "local-place-"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    invoke-virtual {v12, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v12

    const-string v13, ".rbxl"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v10, v11, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 488
    .local v10, "target":Ljava/io/File;
    const/4 v5, 0x0

    .line 489
    .local v5, "input":Ljava/io/InputStream;
    const/4 v6, 0x0

    .line 491
    .local v6, "output":Ljava/io/FileOutputStream;
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityNativeMain;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v11

    invoke-virtual {v11, v9}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v5

    .line 492
    if-nez v5, :cond_3

    .line 493
    new-instance v11, Ljava/io/IOException;

    const-string v12, "The selected file could not be opened"

    invoke-direct {v11, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v11
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 510
    :catch_0
    move-exception v4

    .line 511
    .local v4, "e":Ljava/io/IOException;
    :goto_1
    :try_start_1
    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    .line 512
    move-object/from16 v0, p0

    iget-object v11, v0, Lcom/native/client/ActivityNativeMain;->TAG:Ljava/lang/String;

    const-string v12, "Could not copy selected local place"

    invoke-static {v11, v12, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 513
    const-string v11, "Could not read the selected place file."

    invoke-static {v11}, Lcom/native/client/Utils;->alert(Ljava/lang/String;)Landroid/app/AlertDialog;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 515
    if-eqz v5, :cond_2

    :try_start_2
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5

    .line 516
    :cond_2
    :goto_2
    if-eqz v6, :cond_0

    :try_start_3
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_0

    :catch_1
    move-exception v11

    goto :goto_0

    .line 494
    .end local v4    # "e":Ljava/io/IOException;
    :cond_3
    :try_start_4
    new-instance v7, Ljava/io/FileOutputStream;

    invoke-direct {v7, v10}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 495
    .end local v6    # "output":Ljava/io/FileOutputStream;
    .local v7, "output":Ljava/io/FileOutputStream;
    const/16 v11, 0x2000

    :try_start_5
    new-array v2, v11, [B

    .line 497
    .local v2, "buffer":[B
    :goto_3
    invoke-virtual {v5, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    .local v3, "count":I
    const/4 v11, -0x1

    if-eq v3, v11, :cond_4

    .line 498
    const/4 v11, 0x0

    invoke-virtual {v7, v2, v11, v3}, Ljava/io/FileOutputStream;->write([BII)V

    goto :goto_3

    .line 510
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catch_2
    move-exception v4

    move-object v6, v7

    .end local v7    # "output":Ljava/io/FileOutputStream;
    .restart local v6    # "output":Ljava/io/FileOutputStream;
    goto :goto_1

    .line 499
    .end local v6    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v7    # "output":Ljava/io/FileOutputStream;
    :cond_4
    invoke-virtual {v7}, Ljava/io/FileOutputStream;->flush()V

    .line 500
    invoke-virtual {v7}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 501
    const/4 v6, 0x0

    .line 502
    .end local v7    # "output":Ljava/io/FileOutputStream;
    .restart local v6    # "output":Ljava/io/FileOutputStream;
    :try_start_6
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 503
    const/4 v5, 0x0

    .line 505
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 506
    .local v8, "params":Landroid/os/Bundle;
    const-string v11, "placeId"

    const/4 v12, 0x0

    invoke-virtual {v8, v11, v12}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 507
    const-string v11, "requestType"

    const/4 v12, -0x1

    invoke-virtual {v8, v11, v12}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 508
    const-string v11, "localPlacePath"

    invoke-virtual {v10}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v8, v11, v12}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 509
    move-object/from16 v0, p0

    invoke-direct {v0, v8}, Lcom/native/client/ActivityNativeMain;->launchGame(Landroid/os/Bundle;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 515
    if-eqz v5, :cond_5

    :try_start_7
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 516
    :cond_5
    :goto_4
    if-eqz v6, :cond_0

    :try_start_8
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3

    goto/16 :goto_0

    :catch_3
    move-exception v11

    goto/16 :goto_0

    .line 515
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    .end local v8    # "params":Landroid/os/Bundle;
    :catchall_0
    move-exception v11

    :goto_5
    if-eqz v5, :cond_6

    :try_start_9
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6

    .line 516
    :cond_6
    :goto_6
    if-eqz v6, :cond_7

    :try_start_a
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_7

    .line 517
    :cond_7
    :goto_7
    throw v11

    .line 515
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v8    # "params":Landroid/os/Bundle;
    :catch_4
    move-exception v11

    goto :goto_4

    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    .end local v8    # "params":Landroid/os/Bundle;
    .restart local v4    # "e":Ljava/io/IOException;
    :catch_5
    move-exception v11

    goto :goto_2

    .end local v4    # "e":Ljava/io/IOException;
    :catch_6
    move-exception v12

    goto :goto_6

    .line 516
    :catch_7
    move-exception v12

    goto :goto_7

    .line 515
    .end local v6    # "output":Ljava/io/FileOutputStream;
    .restart local v7    # "output":Ljava/io/FileOutputStream;
    :catchall_1
    move-exception v11

    move-object v6, v7

    .end local v7    # "output":Ljava/io/FileOutputStream;
    .restart local v6    # "output":Ljava/io/FileOutputStream;
    goto :goto_5
.end method

.method public onBackPressed()V
    .locals 4

    .prologue
    .line 1210
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->closeOpenFrags()Z

    move-result v2

    if-nez v2, :cond_1

    .line 1211
    iget-object v2, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v3}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Fragment;

    .line 1212
    .local v0, "currentFrag":Landroid/app/Fragment;
    const/4 v1, 0x1

    .line 1213
    .local v1, "promptLogOut":Z
    instance-of v2, v0, Lcom/native/client/NativeWebFragment;

    if-eqz v2, :cond_0

    .line 1214
    check-cast v0, Lcom/native/client/NativeWebFragment;

    .end local v0    # "currentFrag":Landroid/app/Fragment;
    invoke-virtual {v0}, Lcom/native/client/NativeWebFragment;->goBack()Z

    move-result v2

    if-nez v2, :cond_2

    const/4 v2, 0x1

    :goto_0
    and-int/2addr v1, v2

    .line 1216
    :cond_0
    if-eqz v1, :cond_1

    .line 1217
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v2

    if-nez v2, :cond_3

    .line 1218
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->launchActivityStart()V

    .line 1223
    .end local v1    # "promptLogOut":Z
    :cond_1
    :goto_1
    return-void

    .line 1214
    .restart local v1    # "promptLogOut":Z
    :cond_2
    const/4 v2, 0x0

    goto :goto_0

    .line 1220
    :cond_3
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->showLogoutDialog()V

    goto :goto_1
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    const/4 v4, 0x0

    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 96
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onCreate(Landroid/os/Bundle;)V

    .line 98
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 102
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->willStartLogin()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 103
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/SessionManager;->retryLogin(Lcom/native/client/NativeActivity;)V

    .line 105
    :cond_0
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->wereSettingsLoaded()Z

    move-result v0

    if-nez v0, :cond_1

    .line 106
    invoke-static {v4}, Lcom/native/client/AndroidAppSettings;->fetchFromServer(Lcom/native/client/AndroidAppSettings$FetchSettingsCallback;)Lcom/native/client/http/RbxHttpGetRequest;

    .line 109
    :cond_1
    invoke-static {}, Lcom/native/client/NativeSettings;->isPhone()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 110
    const v0, 0x7f03001e

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->setContentView(I)V

    .line 114
    :goto_0
    const v0, 0x7f0f0099

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/support/v7/widget/Toolbar;

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    .line 115
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mToolbar:Landroid/support/v7/widget/Toolbar;

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->setSupportActionBar(Landroid/support/v7/widget/Toolbar;)V

    .line 117
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->launchOnStartupRequests()V

    .line 119
    const v0, 0x1020012

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/native/client/ReclickableTabHost;

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    .line 120
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0, p0}, Lcom/native/client/ReclickableTabHost;->setActivityRef(Lcom/native/client/ActivityNativeMain;)V

    .line 121
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0, p0}, Lcom/native/client/ReclickableTabHost;->setOnTabChangedListener(Landroid/widget/TabHost$OnTabChangeListener;)V

    .line 122
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0}, Lcom/native/client/ReclickableTabHost;->setup()V

    .line 125
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableValuePages()Z

    move-result v0

    if-nez v0, :cond_4

    .line 126
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->createLoggedInTabs()V

    .line 130
    :goto_1
    const-string v0, "More"

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentHeader:Ljava/lang/String;

    .line 131
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0e0020

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentColor:Ljava/lang/Integer;

    .line 134
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/support/v7/app/ActionBar;->setDisplayShowHomeEnabled(Z)V

    .line 135
    const v0, 0x7f020085

    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 136
    iget-boolean v0, p0, Lcom/native/client/ActivityNativeMain;->mUseSpecificIcons:Z

    if-eqz v0, :cond_2

    const v0, 0x7f020098

    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->setToolbarIcon(I)V

    .line 137
    :cond_2
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v0

    const-string v1, "Home"

    invoke-virtual {v0, v1}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 140
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0e0093

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->setToolbarTitleTextColor(I)V

    .line 141
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0e000b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    .line 143
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 145
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0, v2}, Lcom/native/client/ReclickableTabHost;->setCurrentTab(I)V

    .line 146
    iput v2, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    .line 158
    :goto_2
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->updateTabsStatus()V

    .line 159
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->setTabIndicators()V

    .line 161
    iput-boolean v3, p0, Lcom/native/client/ActivityNativeMain;->mHasFinishedSetup:Z

    .line 163
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0}, Lcom/native/client/ReclickableTabHost;->getCurrentTabTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->onTabChanged(Ljava/lang/String;)V

    .line 166
    invoke-static {p0, v4}, Lcom/native/client/WelcomeAnimation;->start(Landroid/app/Activity;Lcom/native/client/WelcomeAnimationListener;)V

    .line 167
    return-void

    .line 112
    :cond_3
    const v0, 0x7f03001d

    invoke-virtual {p0, v0}, Lcom/native/client/ActivityNativeMain;->setContentView(I)V

    goto/16 :goto_0

    .line 128
    :cond_4
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->createGuestTabs()V

    goto/16 :goto_1

    .line 150
    :cond_5
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v0, v3}, Lcom/native/client/ReclickableTabHost;->setCurrentTab(I)V

    .line 151
    iput v3, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    .line 153
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v0

    const v1, 0x7f0800a7

    invoke-virtual {v0, v1}, Landroid/support/v7/app/ActionBar;->setTitle(I)V

    .line 154
    invoke-direct {p0, v2, v2, v3, v2}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 155
    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    goto :goto_2
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 3
    .param p1, "menu"    # Landroid/view/Menu;

    .prologue
    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 450
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    .line 451
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 452
    invoke-direct {p0, v1, v1, v1, v2}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 453
    invoke-direct {p0, v1}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    .line 459
    :goto_0
    const/16 v0, 0x1fbf

    const-string v1, "Open local place file"

    invoke-interface {p1, v2, v0, v2, v1}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 460
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onCreateOptionsMenu(Landroid/view/Menu;)Z

    move-result v0

    return v0

    .line 456
    :cond_0
    invoke-direct {p0, v2, v2, v1, v2}, Lcom/native/client/ActivityNativeMain;->resetMenuButtons(ZZZZ)V

    .line 457
    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->changeSearchButton(I)V

    goto :goto_0
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4
    .param p1, "item"    # Landroid/view/MenuItem;

    .prologue
    const/4 v2, 0x1

    .line 465
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v1

    const/16 v3, 0x1fbf

    if-ne v1, v3, :cond_1

    .line 466
    new-instance v0, Landroid/content/Intent;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x13

    if-lt v1, v3, :cond_0

    const-string v1, "android.intent.action.OPEN_DOCUMENT"

    :goto_0
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 468
    .local v0, "picker":Landroid/content/Intent;
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 469
    const-string v1, "*/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 470
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 471
    const/16 v1, 0x1fbe

    invoke-virtual {p0, v0, v1}, Lcom/native/client/ActivityNativeMain;->startActivityForResult(Landroid/content/Intent;I)V

    move v1, v2

    .line 474
    .end local v0    # "picker":Landroid/content/Intent;
    :goto_1
    return v1

    .line 466
    :cond_0
    const-string v1, "android.intent.action.GET_CONTENT"

    goto :goto_0

    .line 474
    :cond_1
    invoke-super {p0, p1}, Lcom/native/client/NativeActivity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result v1

    goto :goto_1
.end method

.method protected onPause()V
    .locals 1

    .prologue
    .line 316
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onPause()V

    .line 318
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/native/client/managers/NotificationManager;->removerObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 321
    invoke-static {}, Lcom/jirbo/adcolony/AdColony;->pause()V

    .line 323
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/ActivityNativeMain;->mIsForeground:Z

    .line 324
    return-void
.end method

.method protected onResume()V
    .locals 11

    .prologue
    const/4 v10, 0x0

    .line 254
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onResume()V

    .line 255
    invoke-static {p0}, Lcom/native/client/UpgradeCheckHelper;->checkForUpdate(Lcom/native/client/NativeActivity;)V

    .line 256
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v6

    invoke-virtual {v6}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v6

    if-eqz v6, :cond_0

    .line 258
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v6

    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->sessionCheckHandler:Lcom/native/client/http/OnRbxHttpRequestFinished;

    invoke-virtual {v6, v7}, Lcom/native/client/managers/SessionManager;->doSessionCheck(Lcom/native/client/http/OnRbxHttpRequestFinished;)V

    .line 260
    :cond_0
    invoke-static {}, Lcom/native/client/managers/NotificationManager;->getInstance()Lcom/native/client/managers/NotificationManager;

    move-result-object v6

    invoke-virtual {v6, p0}, Lcom/native/client/managers/NotificationManager;->addObserver(Lcom/native/client/managers/NotificationManager$Observer;)V

    .line 262
    sput-object p0, Lcom/native/client/managers/SessionManager;->mCurrentActivity:Lcom/native/client/NativeActivity;

    .line 266
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getCacheDir()Ljava/io/File;

    move-result-object v6

    invoke-static {}, Lcom/native/client/NativeSettings;->exceptionReasonFilename()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v0, v6, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 267
    .local v0, "file":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 269
    invoke-virtual {v0}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/native/client/Utils;->readTextFile(Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    .line 270
    .local v3, "lines":Ljava/util/List;, "Ljava/util/List<Ljava/lang/String;>;"
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 271
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Lcom/native/client/Utils;->alertUnexpectedError(Ljava/lang/String;)Landroid/app/AlertDialog;

    .line 275
    .end local v3    # "lines":Ljava/util/List;, "Ljava/util/List<Ljava/lang/String;>;"
    :cond_1
    invoke-static {p0}, Lcom/native/client/Utils;->onRateMeMaybe(Landroid/app/Activity;)V

    .line 278
    invoke-static {p0}, Lcom/jirbo/adcolony/AdColony;->resume(Landroid/app/Activity;)V

    .line 282
    const/4 v6, 0x1

    iput-boolean v6, p0, Lcom/native/client/ActivityNativeMain;->mIsForeground:Z

    .line 284
    new-instance v1, Landroid/os/Handler;

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-direct {v1, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 285
    .local v1, "handler":Landroid/os/Handler;
    new-instance v6, Lcom/native/client/ActivityNativeMain$4;

    invoke-direct {v6, p0}, Lcom/native/client/ActivityNativeMain$4;-><init>(Lcom/native/client/ActivityNativeMain;)V

    const-wide/16 v8, 0x7d0

    invoke-virtual {v1, v6, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 294
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getIntent()Landroid/content/Intent;

    move-result-object v2

    .line 296
    .local v2, "incomingIntent":Landroid/content/Intent;
    if-eqz v2, :cond_2

    const-string v6, "launchWithProtocol"

    invoke-virtual {v2, v6, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_2

    const-string v6, "native_placeid"

    invoke-virtual {v2, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_2

    .line 298
    const/4 v5, 0x0

    .line 300
    .local v5, "placeId":I
    :try_start_0
    const-string v6, "native_placeid"

    invoke-virtual {v2, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-result v5

    .line 303
    if-lez v5, :cond_2

    .line 304
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 305
    .local v4, "params":Landroid/os/Bundle;
    const-string v6, "placeId"

    invoke-virtual {v4, v6, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 306
    const-string v6, "requestType"

    invoke-virtual {v4, v6, v10}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 307
    invoke-direct {p0, v4}, Lcom/native/client/ActivityNativeMain;->launchGame(Landroid/os/Bundle;)V

    .line 311
    .end local v4    # "params":Landroid/os/Bundle;
    .end local v5    # "placeId":I
    :cond_2
    return-void

    .line 303
    .restart local v5    # "placeId":I
    :catchall_0
    move-exception v6

    if-lez v5, :cond_3

    .line 304
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 305
    .restart local v4    # "params":Landroid/os/Bundle;
    const-string v7, "placeId"

    invoke-virtual {v4, v7, v5}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 306
    const-string v7, "requestType"

    invoke-virtual {v4, v7, v10}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 307
    invoke-direct {p0, v4}, Lcom/native/client/ActivityNativeMain;->launchGame(Landroid/os/Bundle;)V

    .line 309
    .end local v4    # "params":Landroid/os/Bundle;
    :cond_3
    throw v6
.end method

.method protected onStart()V
    .locals 1

    .prologue
    .line 212
    invoke-super {p0}, Lcom/native/client/NativeActivity;->onStart()V

    .line 213
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    sput-object v0, Lcom/native/client/Utils;->mDeviceDisplayMetrics:Landroid/util/DisplayMetrics;

    .line 214
    return-void
.end method

.method public onTabChanged(Ljava/lang/String;)V
    .locals 10
    .param p1, "s"    # Ljava/lang/String;

    .prologue
    const v9, 0x7f0f009a

    const/4 v8, 0x1

    .line 677
    invoke-static {}, Lcom/native/client/managers/SessionManager;->getInstance()Lcom/native/client/managers/SessionManager;

    move-result-object v4

    .line 684
    .local v4, "sm":Lcom/native/client/managers/SessionManager;
    iget-boolean v7, p0, Lcom/native/client/ActivityNativeMain;->mHasFinishedSetup:Z

    if-nez v7, :cond_0

    .line 755
    :goto_0
    return-void

    .line 688
    :cond_0
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v7

    if-eq v7, v8, :cond_1

    invoke-virtual {v4}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v7

    if-nez v7, :cond_1

    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableValuePages()Z

    move-result v7

    if-nez v7, :cond_1

    .line 690
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v7

    iput v7, p0, Lcom/native/client/ActivityNativeMain;->mTabRequestedByUser:I

    .line 692
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->showSignupDialog()V

    .line 694
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7, v8}, Lcom/native/client/ReclickableTabHost;->setCurrentTab(I)V

    .line 695
    iput v8, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    .line 754
    :goto_1
    sget-object v8, Lcom/native/client/ActivityNativeMain;->ctx:Ljava/lang/String;

    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->getCurrentTabName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4}, Lcom/native/client/managers/SessionManager;->getIsLoggedIn()Z

    move-result v7

    if-eqz v7, :cond_6

    const-string v7, "isLoggedIn"

    :goto_2
    invoke-static {v8, v9, v7}, Lcom/native/client/RbxAnalytics;->fireButtonClick(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 697
    :cond_1
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->resetPrevTab()V

    .line 700
    invoke-direct {p0}, Lcom/native/client/ActivityNativeMain;->hideKeyboardNoView()V

    .line 701
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    if-eqz v7, :cond_2

    .line 703
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mMenu:Landroid/view/Menu;

    const v8, 0x7f0f017c

    invoke-interface {v7, v8}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v3

    .line 704
    .local v3, "searchMenuItem":Landroid/view/MenuItem;
    if-eqz v3, :cond_2

    .line 706
    invoke-static {v3}, Landroid/support/v4/view/MenuItemCompat;->getActionView(Landroid/view/MenuItem;)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/support/v7/widget/SearchView;

    .line 708
    .local v5, "sv":Landroid/support/v7/widget/SearchView;
    invoke-virtual {v5}, Landroid/support/v7/widget/SearchView;->onActionViewCollapsed()V

    .line 713
    .end local v3    # "searchMenuItem":Landroid/view/MenuItem;
    .end local v5    # "sv":Landroid/support/v7/widget/SearchView;
    :cond_2
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableValuePages()Z

    move-result v7

    if-eqz v7, :cond_4

    .line 714
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v7

    invoke-virtual {v7}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v6

    .line 715
    .local v6, "transaction":Landroid/app/FragmentTransaction;
    const v7, 0x7f050002

    const v8, 0x7f050005

    invoke-virtual {v6, v7, v8}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 716
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget v8, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/Fragment;

    .line 718
    .local v2, "oldFragment":Landroid/app/Fragment;
    invoke-virtual {v6, v2}, Landroid/app/FragmentTransaction;->hide(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 720
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v0

    .line 721
    .local v0, "currentTab":I
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/Fragment;

    .line 722
    .local v1, "newFragment":Landroid/app/Fragment;
    invoke-virtual {v1}, Landroid/app/Fragment;->isAdded()Z

    move-result v7

    if-nez v7, :cond_3

    .line 723
    invoke-virtual {v6, v9, v1}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 728
    :goto_3
    invoke-virtual {v6}, Landroid/app/FragmentTransaction;->commit()I

    .line 730
    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->setActiveTabOptions(I)V

    .line 732
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v7

    iput v7, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    goto :goto_1

    .line 725
    :cond_3
    invoke-virtual {v6, v1}, Landroid/app/FragmentTransaction;->show(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    goto :goto_3

    .line 736
    .end local v0    # "currentTab":I
    .end local v1    # "newFragment":Landroid/app/Fragment;
    .end local v2    # "oldFragment":Landroid/app/Fragment;
    .end local v6    # "transaction":Landroid/app/FragmentTransaction;
    :cond_4
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v7

    invoke-virtual {v7}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v6

    .line 738
    .restart local v6    # "transaction":Landroid/app/FragmentTransaction;
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    iget v8, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/Fragment;

    .line 739
    .restart local v2    # "oldFragment":Landroid/app/Fragment;
    invoke-virtual {v6, v2}, Landroid/app/FragmentTransaction;->hide(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 741
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v0

    .line 742
    .restart local v0    # "currentTab":I
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabContents:Ljava/util/ArrayList;

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/Fragment;

    .line 743
    .restart local v1    # "newFragment":Landroid/app/Fragment;
    invoke-virtual {v1}, Landroid/app/Fragment;->isAdded()Z

    move-result v7

    if-nez v7, :cond_5

    .line 744
    invoke-virtual {v6, v9, v1}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 746
    :cond_5
    invoke-virtual {v6, v1}, Landroid/app/FragmentTransaction;->show(Landroid/app/Fragment;)Landroid/app/FragmentTransaction;

    .line 747
    invoke-virtual {v6}, Landroid/app/FragmentTransaction;->commit()I

    .line 749
    invoke-direct {p0, v0}, Lcom/native/client/ActivityNativeMain;->setActiveTabOptions(I)V

    .line 751
    iget-object v7, p0, Lcom/native/client/ActivityNativeMain;->mTabHost:Lcom/native/client/ReclickableTabHost;

    invoke-virtual {v7}, Lcom/native/client/ReclickableTabHost;->getCurrentTab()I

    move-result v7

    iput v7, p0, Lcom/native/client/ActivityNativeMain;->mActiveTab:I

    goto/16 :goto_1

    .line 754
    .end local v0    # "currentTab":I
    .end local v1    # "newFragment":Landroid/app/Fragment;
    .end local v2    # "oldFragment":Landroid/app/Fragment;
    .end local v6    # "transaction":Landroid/app/FragmentTransaction;
    :cond_6
    const-string v7, "isGuest"

    goto/16 :goto_2
.end method

.method public showSettingsDialog()V
    .locals 4

    .prologue
    .line 634
    const-string v2, "settings"

    invoke-direct {p0, v2}, Lcom/native/client/ActivityNativeMain;->fireButtonClick(Ljava/lang/String;)V

    .line 636
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableFacebookAuth()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 637
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lcom/native/client/SocialManager;->facebookGetUserInfoStart(Lcom/native/client/OnRbxGetUserInfo;)V

    .line 639
    :cond_0
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    .line 640
    .local v1, "ft":Landroid/app/FragmentTransaction;
    const/high16 v2, 0x7f050000

    const v3, 0x7f050004

    invoke-virtual {v1, v2, v3}, Landroid/app/FragmentTransaction;->setCustomAnimations(II)Landroid/app/FragmentTransaction;

    .line 641
    new-instance v0, Lcom/native/client/FragmentSettings;

    invoke-direct {v0}, Lcom/native/client/FragmentSettings;-><init>()V

    .line 642
    .local v0, "fragment":Lcom/native/client/FragmentSettings;
    invoke-static {p0}, Lcom/native/client/Utils;->getCurrentActivityId(Landroid/app/Activity;)I

    move-result v2

    const-string v3, "settings_window"

    invoke-virtual {v1, v2, v0, v3}, Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 643
    invoke-virtual {v1}, Landroid/app/FragmentTransaction;->commit()I

    .line 644
    return-void
.end method

.method public startNewTransition(Ljava/lang/Integer;)V
    .locals 7
    .param p1, "newColor"    # Ljava/lang/Integer;

    .prologue
    const/4 v6, 0x2

    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 966
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 967
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 969
    :cond_0
    const/4 v0, 0x0

    .line 970
    .local v0, "duration":I
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    invoke-virtual {p1, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 972
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0001

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    if-ne v1, v2, :cond_2

    .line 973
    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    new-array v2, v6, [Ljava/lang/Object;

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    aput-object v3, v2, v4

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e0005

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v2, v5

    invoke-static {v1, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    .line 979
    :cond_1
    :goto_0
    const/16 v0, 0x15e

    .line 987
    :goto_1
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    new-instance v2, Lcom/native/client/ActivityNativeMain$12;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityNativeMain$12;-><init>(Lcom/native/client/ActivityNativeMain;)V

    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 997
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    new-instance v2, Lcom/native/client/ActivityNativeMain$13;

    invoke-direct {v2, p0, p1}, Lcom/native/client/ActivityNativeMain$13;-><init>(Lcom/native/client/ActivityNativeMain;Ljava/lang/Integer;)V

    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 1024
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    int-to-long v2, v0

    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 1025
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 1026
    return-void

    .line 974
    :cond_2
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e000b

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    if-ne v1, v2, :cond_3

    .line 975
    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    new-array v2, v6, [Ljava/lang/Object;

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    aput-object v3, v2, v4

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e000e

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v2, v5

    invoke-static {v1, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    goto :goto_0

    .line 976
    :cond_3
    iget-object v1, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0e0020

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    if-ne v1, v2, :cond_1

    .line 977
    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    new-array v2, v6, [Ljava/lang/Object;

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    aput-object v3, v2, v4

    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0e0006

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v2, v5

    invoke-static {v1, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    goto/16 :goto_0

    .line 983
    :cond_4
    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    new-array v2, v6, [Ljava/lang/Object;

    iget-object v3, p0, Lcom/native/client/ActivityNativeMain;->mPrevColor:Ljava/lang/Integer;

    aput-object v3, v2, v4

    aput-object p1, v2, v5

    invoke-static {v1, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, p0, Lcom/native/client/ActivityNativeMain;->mColorAnimation:Landroid/animation/ValueAnimator;

    .line 984
    const/16 v0, 0x2bc

    goto/16 :goto_1
.end method

.method public updateMoreProperties(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 1
    .param p1, "newTitle"    # Ljava/lang/String;
    .param p2, "newColor"    # Ljava/lang/Integer;

    .prologue
    .line 1188
    iput-object p2, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentColor:Ljava/lang/Integer;

    .line 1189
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain;->mMoreCurrentHeader:Ljava/lang/String;

    .line 1190
    invoke-virtual {p0}, Lcom/native/client/ActivityNativeMain;->getSupportActionBar()Landroid/support/v7/app/ActionBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/support/v7/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 1191
    return-void
.end method
