.class public Lcom/native/client/ActivityOfflineDemo;
.super Landroid/app/Activity;
.source "ActivityOfflineDemo.java"


# static fields
.field private static final ACCENT:I

.field private static final AVATAR_NAMES:[Ljava/lang/String;

.field private static final BACKGROUND:I

.field public static final KEY_AVATAR_PRESET:Ljava/lang/String; = "avatar_preset"

.field public static final KEY_DIAGNOSTICS:Ljava/lang/String; = "diagnostics_enabled"

.field public static final KEY_PLAYER_NAME:Ljava/lang/String; = "player_name"

.field private static final MAX_RBXM_BYTES:J = 0x4000000L

.field private static final MUTED:I

.field private static final PANEL:I

.field public static final PREFERENCES_NAME:Ljava/lang/String; = "offline_local_profile"

.field private static final REQUEST_PICK_RBXL:I = 0x10dc

.field private static final REQUEST_PICK_RBXM:I = 0x10db

.field private static final TEXT:I


# instance fields
.field private currentPage:Ljava/lang/String;

.field private page:Landroid/widget/LinearLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const/16 v3, 0x22

    .line 43
    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "\u0623\u0632\u0631\u0642 \u0643\u0644\u0627\u0633\u064a\u0643\u064a"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "\u0623\u062d\u0645\u0631"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "\u0623\u062e\u0636\u0631"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "\u0628\u0646\u0641\u0633\u062c\u064a"

    aput-object v2, v0, v1

    sput-object v0, Lcom/native/client/ActivityOfflineDemo;->AVATAR_NAMES:[Ljava/lang/String;

    .line 46
    const/16 v0, 0x16

    const/16 v1, 0x1a

    invoke-static {v0, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v0

    sput v0, Lcom/native/client/ActivityOfflineDemo;->BACKGROUND:I

    .line 47
    const/16 v0, 0x28

    const/16 v1, 0x33

    invoke-static {v3, v0, v1}, Landroid/graphics/Color;->rgb(III)I

    move-result v0

    sput v0, Lcom/native/client/ActivityOfflineDemo;->PANEL:I

    .line 48
    const/16 v0, 0xe1

    const/16 v1, 0x2d

    const/16 v2, 0x2c

    invoke-static {v0, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v0

    sput v0, Lcom/native/client/ActivityOfflineDemo;->ACCENT:I

    .line 49
    const/16 v0, 0xf5

    const/16 v1, 0xf6

    const/16 v2, 0xf8

    invoke-static {v0, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v0

    sput v0, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    .line 50
    const/16 v0, 0xb7

    const/16 v1, 0xbe

    const/16 v2, 0xc9

    invoke-static {v0, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v0

    sput v0, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 34
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 53
    const-string v0, "home"

    iput-object v0, p0, Lcom/native/client/ActivityOfflineDemo;->currentPage:Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(Lcom/native/client/ActivityOfflineDemo;)Landroid/content/SharedPreferences;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->preferences()Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$100(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->openRbxmPicker()V

    return-void
.end method

.method static synthetic access$200(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->openRbxlPicker()V

    return-void
.end method

.method static synthetic access$300(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->showProfile()V

    return-void
.end method

.method static synthetic access$400(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->showSettings()V

    return-void
.end method

.method static synthetic access$500(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 34
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->showHome()V

    return-void
.end method

.method private addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V
    .locals 7
    .param p1, "label"    # Ljava/lang/String;
    .param p2, "primary"    # Z
    .param p3, "listener"    # Landroid/view/View$OnClickListener;

    .prologue
    const/16 v6, 0xe

    .line 94
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 95
    .local v1, "button":Landroid/widget/TextView;
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    sget v3, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 97
    const/high16 v3, 0x41880000    # 17.0f

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 98
    const/16 v3, 0x11

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 99
    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v1, v3, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 100
    invoke-direct {p0, v6}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v3

    invoke-direct {p0, v6}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v4

    invoke-direct {p0, v6}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v5

    invoke-direct {p0, v6}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v6

    invoke-virtual {v1, v3, v4, v5, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 101
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 102
    .local v0, "background":Landroid/graphics/drawable/GradientDrawable;
    if-eqz p2, :cond_0

    sget v3, Lcom/native/client/ActivityOfflineDemo;->ACCENT:I

    :goto_0
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 103
    const/16 v3, 0xa

    invoke-direct {p0, v3}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v0, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 104
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 105
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 108
    .local v2, "params":Landroid/widget/LinearLayout$LayoutParams;
    const/16 v3, 0x9

    invoke-direct {p0, v3}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 109
    iget-object v3, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    invoke-virtual {v3, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 110
    return-void

    .line 102
    .end local v2    # "params":Landroid/widget/LinearLayout$LayoutParams;
    :cond_0
    sget v3, Lcom/native/client/ActivityOfflineDemo;->PANEL:I

    goto :goto_0
.end method

.method private addCard(Landroid/view/View;)V
    .locals 6
    .param p1, "child"    # Landroid/view/View;

    .prologue
    const/16 v4, 0xe

    const/16 v5, 0xc

    .line 113
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 114
    .local v0, "background":Landroid/graphics/drawable/GradientDrawable;
    sget v2, Lcom/native/client/ActivityOfflineDemo;->PANEL:I

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 115
    const/16 v2, 0xa

    invoke-direct {p0, v2}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 116
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 117
    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v2

    invoke-direct {p0, v5}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v3

    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v4

    invoke-direct {p0, v5}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v5

    invoke-virtual {p1, v2, v3, v4, v5}, Landroid/view/View;->setPadding(IIII)V

    .line 118
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 120
    .local v1, "params":Landroid/widget/LinearLayout$LayoutParams;
    const/16 v2, 0x8

    invoke-direct {p0, v2}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 121
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    invoke-virtual {v2, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 122
    return-void
.end method

.method private addText(Ljava/lang/String;IIZ)V
    .locals 5
    .param p1, "value"    # Ljava/lang/String;
    .param p2, "size"    # I
    .param p3, "color"    # I
    .param p4, "bold"    # Z

    .prologue
    const/4 v4, 0x6

    const/4 v3, 0x0

    .line 80
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 81
    .local v0, "text":Landroid/widget/TextView;
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    int-to-float v1, p2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 83
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 84
    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 85
    if-eqz p4, :cond_0

    .line 86
    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 88
    :cond_0
    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v1

    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v2

    invoke-virtual {v0, v3, v1, v3, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 89
    iget-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    return-void
.end method

.method private avatarPreset()I
    .locals 4

    .prologue
    const/4 v1, 0x0

    .line 134
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->preferences()Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "avatar_preset"

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 135
    .local v0, "preset":I
    if-ltz v0, :cond_0

    sget-object v2, Lcom/native/client/ActivityOfflineDemo;->AVATAR_NAMES:[Ljava/lang/String;

    array-length v2, v2

    if-lt v0, v2, :cond_1

    :cond_0
    move v0, v1

    .end local v0    # "preset":I
    :cond_1
    return v0
.end method

.method private beginScreen(Ljava/lang/String;)V
    .locals 6
    .param p1, "pageName"    # Ljava/lang/String;

    .prologue
    const/16 v4, 0x16

    const/4 v2, 0x1

    .line 66
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo;->currentPage:Ljava/lang/String;

    .line 67
    new-instance v0, Landroid/widget/ScrollView;

    invoke-direct {v0, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 68
    .local v0, "scroll":Landroid/widget/ScrollView;
    invoke-virtual {v0, v2}, Landroid/widget/ScrollView;->setFillViewport(Z)V

    .line 69
    sget v1, Lcom/native/client/ActivityOfflineDemo;->BACKGROUND:I

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setBackgroundColor(I)V

    .line 71
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    .line 72
    iget-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 73
    iget-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v2

    const/16 v3, 0x14

    invoke-direct {p0, v3}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v3

    invoke-direct {p0, v4}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v4

    const/16 v5, 0x18

    invoke-direct {p0, v5}, Lcom/native/client/ActivityOfflineDemo;->dp(I)I

    move-result v5

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 74
    iget-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->page:Landroid/widget/LinearLayout;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 76
    invoke-virtual {p0, v0}, Lcom/native/client/ActivityOfflineDemo;->setContentView(Landroid/view/View;)V

    .line 77
    return-void
.end method

.method private copySelectedPlace(Landroid/net/Uri;)V
    .locals 18
    .param p1, "source"    # Landroid/net/Uri;

    .prologue
    .line 385
    invoke-direct/range {p0 .. p1}, Lcom/native/client/ActivityOfflineDemo;->getDocumentName(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v5

    .line 386
    .local v5, "displayName":Ljava/lang/String;
    if-nez v5, :cond_1

    .line 387
    const-string v13, "\u062a\u0639\u0630\u0651\u0631 \u0642\u0631\u0627\u0621\u0629 \u0627\u0633\u0645 \u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0645\u062d\u062f\u062f."

    const/16 v16, 0x1

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-static {v0, v13, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v13

    invoke-virtual {v13}, Landroid/widget/Toast;->show()V

    .line 450
    :cond_0
    :goto_0
    return-void

    .line 390
    :cond_1
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v5, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    .line 391
    .local v9, "lowerName":Ljava/lang/String;
    const-string v13, ".rbxlx"

    invoke-virtual {v9, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_2

    const-string v7, ".rbxlx"

    .line 393
    .local v7, "extension":Ljava/lang/String;
    :goto_1
    if-nez v7, :cond_4

    .line 394
    const-string v13, "\u0627\u062e\u062a\u0631 \u0645\u0643\u0627\u0646\u064b\u0627 \u0643\u0627\u0645\u0644\u064b\u0627 \u0628\u0627\u0645\u062a\u062f\u0627\u062f \u200e.rbxl \u0623\u0648 \u200e.rbxlx."

    const/16 v16, 0x1

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-static {v0, v13, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v13

    invoke-virtual {v13}, Landroid/widget/Toast;->show()V

    goto :goto_0

    .line 391
    .end local v7    # "extension":Ljava/lang/String;
    :cond_2
    const-string v13, ".rbxl"

    .line 392
    invoke-virtual {v9, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_3

    const-string v7, ".rbxl"

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    goto :goto_1

    .line 398
    .restart local v7    # "extension":Ljava/lang/String;
    :cond_4
    new-instance v4, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getFilesDir()Ljava/io/File;

    move-result-object v13

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "offline-selected-place"

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-direct {v4, v13, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 399
    .local v4, "destination":Ljava/io/File;
    new-instance v12, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getFilesDir()Ljava/io/File;

    move-result-object v13

    const-string v16, "offline-selected-place.tmp"

    move-object/from16 v0, v16

    invoke-direct {v12, v13, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 400
    .local v12, "temporary":Ljava/io/File;
    const/4 v8, 0x0

    .line 401
    .local v8, "input":Ljava/io/InputStream;
    const/4 v10, 0x0

    .line 402
    .local v10, "output":Ljava/io/FileOutputStream;
    const-wide/16 v14, 0x0

    .line 404
    .local v14, "total":J
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v13

    move-object/from16 v0, p1

    invoke-virtual {v13, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v8

    .line 405
    if-nez v8, :cond_6

    .line 406
    new-instance v13, Ljava/io/IOException;

    const-string v16, "The selected place could not be opened"

    move-object/from16 v0, v16

    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v13
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 439
    :catch_0
    move-exception v6

    .line 440
    .local v6, "error":Ljava/io/IOException;
    :goto_2
    :try_start_1
    invoke-virtual {v12}, Ljava/io/File;->delete()Z

    .line 441
    const-string v13, "\u062a\u0639\u0630\u0651\u0631\u062a \u0642\u0631\u0627\u0621\u0629 \u0627\u0644\u0645\u0643\u0627\u0646. \u0627\u0644\u062d\u062f \u0627\u0644\u0623\u0642\u0635\u0649 \u0644\u0644\u062d\u062c\u0645 128 \u0645\u064a\u063a\u0627\u0628\u0627\u064a\u062a."

    const/16 v16, 0x1

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-static {v0, v13, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v13

    invoke-virtual {v13}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 443
    if-eqz v8, :cond_5

    .line 444
    :try_start_2
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5

    .line 446
    :cond_5
    :goto_3
    if-eqz v10, :cond_0

    .line 447
    :try_start_3
    invoke-virtual {v10}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    goto/16 :goto_0

    :catch_1
    move-exception v13

    goto/16 :goto_0

    .line 408
    .end local v6    # "error":Ljava/io/IOException;
    :cond_6
    :try_start_4
    new-instance v11, Ljava/io/FileOutputStream;

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 409
    .end local v10    # "output":Ljava/io/FileOutputStream;
    .local v11, "output":Ljava/io/FileOutputStream;
    const/16 v13, 0x2000

    :try_start_5
    new-array v2, v13, [B

    .line 411
    .local v2, "buffer":[B
    :goto_4
    invoke-virtual {v8, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    .local v3, "count":I
    const/4 v13, -0x1

    if-eq v3, v13, :cond_a

    .line 412
    int-to-long v0, v3

    move-wide/from16 v16, v0

    add-long v14, v14, v16

    .line 413
    const-wide/32 v16, 0x8000000

    cmp-long v13, v14, v16

    if-lez v13, :cond_7

    .line 414
    new-instance v13, Ljava/io/IOException;

    const-string v16, "The selected place exceeds the 128 MB limit"

    move-object/from16 v0, v16

    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v13

    .line 439
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catch_2
    move-exception v6

    move-object v10, v11

    .end local v11    # "output":Ljava/io/FileOutputStream;
    .restart local v10    # "output":Ljava/io/FileOutputStream;
    goto :goto_2

    .line 416
    .end local v10    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v11    # "output":Ljava/io/FileOutputStream;
    :cond_7
    const/4 v13, 0x0

    invoke-virtual {v11, v2, v13, v3}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_4

    .line 443
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catchall_0
    move-exception v13

    move-object v10, v11

    .end local v11    # "output":Ljava/io/FileOutputStream;
    .restart local v10    # "output":Ljava/io/FileOutputStream;
    :goto_5
    if-eqz v8, :cond_8

    .line 444
    :try_start_6
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    .line 446
    :cond_8
    :goto_6
    if-eqz v10, :cond_9

    .line 447
    :try_start_7
    invoke-virtual {v10}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7

    .line 449
    :cond_9
    :goto_7
    throw v13

    .line 418
    .end local v10    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v11    # "output":Ljava/io/FileOutputStream;
    :cond_a
    const-wide/16 v16, 0x0

    cmp-long v13, v14, v16

    if-nez v13, :cond_b

    .line 419
    :try_start_8
    new-instance v13, Ljava/io/IOException;

    const-string v16, "The selected place is empty"

    move-object/from16 v0, v16

    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v13

    .line 421
    :cond_b
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->flush()V

    .line 422
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v13

    invoke-virtual {v13}, Ljava/io/FileDescriptor;->sync()V

    .line 423
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 424
    const/4 v10, 0x0

    .line 425
    .end local v11    # "output":Ljava/io/FileOutputStream;
    .restart local v10    # "output":Ljava/io/FileOutputStream;
    :try_start_9
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V

    .line 426
    const/4 v8, 0x0

    .line 427
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v13

    if-eqz v13, :cond_c

    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    move-result v13

    if-nez v13, :cond_c

    .line 428
    new-instance v13, Ljava/io/IOException;

    const-string v16, "Could not replace the previous local place"

    move-object/from16 v0, v16

    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v13

    .line 443
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catchall_1
    move-exception v13

    goto :goto_5

    .line 430
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    :cond_c
    invoke-virtual {v12, v4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v13

    if-nez v13, :cond_d

    .line 431
    new-instance v13, Ljava/io/IOException;

    const-string v16, "Could not save the selected local place"

    move-object/from16 v0, v16

    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v13

    .line 433
    :cond_d
    const-string v13, "\u0627\u062e\u062a\u0627\u0631 \u0627\u0644\u0645\u0633\u062a\u062e\u062f\u0645 \u062a\u062d\u0645\u064a\u0644 \u0645\u0643\u0627\u0646 RBXL \u0645\u062d\u0644\u064a \u0643\u0627\u0645\u0644"

    move-object/from16 v0, p0

    invoke-static {v0, v13}, Lcom/native/client/StartupDiagnostics;->beginSession(Landroid/content/Context;Ljava/lang/String;)V

    .line 434
    const-string v13, "LOCAL_PLACE_SELECTED"

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "name="

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    const-string v17, ", bytes="

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v16

    const-string v17, ", path="

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    .line 435
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v17

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    .line 434
    move-object/from16 v0, v16

    invoke-static {v13, v0}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 436
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v16, "\u062a\u0645 \u0627\u062e\u062a\u064a\u0627\u0631 \u0627\u0644\u0645\u0643\u0627\u0646: "

    move-object/from16 v0, v16

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    const/16 v16, 0x0

    move-object/from16 v0, p0

    move/from16 v1, v16

    invoke-static {v0, v13, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v13

    invoke-virtual {v13}, Landroid/widget/Toast;->show()V

    .line 438
    invoke-direct/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->preferences()Landroid/content/SharedPreferences;

    move-result-object v13

    const-string v16, "diagnostics_enabled"

    const/16 v17, 0x0

    move-object/from16 v0, v16

    move/from16 v1, v17

    invoke-interface {v13, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v13

    .line 437
    move-object/from16 v0, p0

    invoke-static {v0, v4, v13}, Lcom/native/client/OfflineSampleLauncher;->launchWithPlace(Landroid/app/Activity;Ljava/io/File;Z)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 443
    if-eqz v8, :cond_e

    .line 444
    :try_start_a
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4

    .line 446
    :cond_e
    :goto_8
    if-eqz v10, :cond_0

    .line 447
    :try_start_b
    invoke-virtual {v10}, Ljava/io/FileOutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_3

    goto/16 :goto_0

    :catch_3
    move-exception v13

    goto/16 :goto_0

    .line 444
    :catch_4
    move-exception v13

    goto :goto_8

    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    .restart local v6    # "error":Ljava/io/IOException;
    :catch_5
    move-exception v13

    goto/16 :goto_3

    .end local v6    # "error":Ljava/io/IOException;
    :catch_6
    move-exception v16

    goto/16 :goto_6

    .line 447
    :catch_7
    move-exception v16

    goto/16 :goto_7
.end method

.method private dp(I)I
    .locals 2
    .param p1, "value"    # I

    .prologue
    .line 125
    int-to-float v0, p1

    invoke-virtual {p0}, Lcom/native/client/ActivityOfflineDemo;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method private getDocumentName(Landroid/net/Uri;)Ljava/lang/String;
    .locals 10
    .param p1, "uri"    # Landroid/net/Uri;

    .prologue
    const/4 v9, 0x0

    .line 453
    const/4 v7, 0x0

    .line 455
    .local v7, "cursor":Landroid/database/Cursor;
    :try_start_0
    invoke-virtual {p0}, Lcom/native/client/ActivityOfflineDemo;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v3, "_display_name"

    aput-object v3, v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v7

    .line 456
    if-eqz v7, :cond_1

    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 457
    const-string v0, "_display_name"

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v6

    .line 458
    .local v6, "column":I
    if-ltz v6, :cond_1

    .line 459
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-result-object v0

    .line 464
    if-eqz v7, :cond_0

    .line 465
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 469
    .end local v6    # "column":I
    :cond_0
    :goto_0
    return-object v0

    .line 464
    :cond_1
    if-eqz v7, :cond_2

    .line 465
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 468
    :cond_2
    :goto_1
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v8

    .line 469
    .local v8, "segment":Ljava/lang/String;
    if-nez v8, :cond_4

    move-object v0, v9

    goto :goto_0

    .line 462
    .end local v8    # "segment":Ljava/lang/String;
    :catch_0
    move-exception v0

    .line 464
    if-eqz v7, :cond_2

    .line 465
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    goto :goto_1

    .line 464
    :catchall_0
    move-exception v0

    if-eqz v7, :cond_3

    .line 465
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 467
    :cond_3
    throw v0

    .line 469
    .restart local v8    # "segment":Ljava/lang/String;
    :cond_4
    invoke-static {v8}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0
.end method

.method private openRbxlPicker()V
    .locals 5

    .prologue
    const/4 v4, 0x1

    .line 302
    new-instance v1, Landroid/content/Intent;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x13

    if-lt v2, v3, :cond_0

    const-string v2, "android.intent.action.OPEN_DOCUMENT"

    :goto_0
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 304
    .local v1, "picker":Landroid/content/Intent;
    const-string v2, "android.intent.category.OPENABLE"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 305
    const-string v2, "*/*"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 306
    invoke-virtual {v1, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 308
    :try_start_0
    const-string v2, "\u0627\u062e\u062a\u0631 \u0645\u0643\u0627\u0646\u064b\u0627 \u0643\u0627\u0645\u0644\u064b\u0627 \u200e.rbxl \u0623\u0648 \u200e.rbxlx"

    invoke-static {v1, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    const/16 v3, 0x10dc

    invoke-virtual {p0, v2, v3}, Lcom/native/client/ActivityOfflineDemo;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 312
    :goto_1
    return-void

    .line 302
    .end local v1    # "picker":Landroid/content/Intent;
    :cond_0
    const-string v2, "android.intent.action.GET_CONTENT"

    goto :goto_0

    .line 309
    .restart local v1    # "picker":Landroid/content/Intent;
    :catch_0
    move-exception v0

    .line 310
    .local v0, "error":Landroid/content/ActivityNotFoundException;
    const-string v2, "\u0644\u0627 \u064a\u0648\u062c\u062f \u0645\u0646\u062a\u0642\u064a \u0645\u0644\u0641\u0627\u062a \u0645\u062a\u0627\u062d \u0639\u0644\u0649 \u0647\u0630\u0627 \u0627\u0644\u062c\u0647\u0627\u0632."

    invoke-static {p0, v2, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    goto :goto_1
.end method

.method private openRbxmPicker()V
    .locals 5

    .prologue
    const/4 v4, 0x1

    .line 289
    new-instance v1, Landroid/content/Intent;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x13

    if-lt v2, v3, :cond_0

    const-string v2, "android.intent.action.OPEN_DOCUMENT"

    :goto_0
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 291
    .local v1, "picker":Landroid/content/Intent;
    const-string v2, "android.intent.category.OPENABLE"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 292
    const-string v2, "*/*"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 293
    invoke-virtual {v1, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 295
    :try_start_0
    const-string v2, "\u0627\u062e\u062a\u0631 \u0645\u0644\u0641 \u0646\u0645\u0648\u0630\u062c \u200e.rbxm"

    invoke-static {v1, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    const/16 v3, 0x10db

    invoke-virtual {p0, v2, v3}, Lcom/native/client/ActivityOfflineDemo;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 299
    :goto_1
    return-void

    .line 289
    .end local v1    # "picker":Landroid/content/Intent;
    :cond_0
    const-string v2, "android.intent.action.GET_CONTENT"

    goto :goto_0

    .line 296
    .restart local v1    # "picker":Landroid/content/Intent;
    :catch_0
    move-exception v0

    .line 297
    .local v0, "error":Landroid/content/ActivityNotFoundException;
    const-string v2, "\u0644\u0627 \u064a\u0648\u062c\u062f \u0645\u0646\u062a\u0642\u064a \u0645\u0644\u0641\u0627\u062a \u0645\u062a\u0627\u062d \u0639\u0644\u0649 \u0647\u0630\u0627 \u0627\u0644\u062c\u0647\u0627\u0632."

    invoke-static {p0, v2, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    goto :goto_1
.end method

.method private playerName()Ljava/lang/String;
    .locals 4

    .prologue
    .line 129
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->preferences()Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "player_name"

    const-string v3, "Player"

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 130
    .local v0, "name":Ljava/lang/String;
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    const-string v1, "Player"

    :goto_0
    return-object v1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_0
.end method

.method private preferences()Landroid/content/SharedPreferences;
    .locals 2

    .prologue
    .line 62
    const-string v0, "offline_local_profile"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/native/client/ActivityOfflineDemo;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method private showHome()V
    .locals 6

    .prologue
    const/4 v5, 0x1

    const/4 v4, 0x0

    .line 139
    const-string v1, "home"

    invoke-direct {p0, v1}, Lcom/native/client/ActivityOfflineDemo;->beginScreen(Ljava/lang/String;)V

    .line 140
    const-string v1, "NATIVE"

    const/16 v2, 0x1e

    sget v3, Lcom/native/client/ActivityOfflineDemo;->ACCENT:I

    invoke-direct {p0, v1, v2, v3, v5}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 141
    const-string v1, "\u0633\u0627\u062d\u0629 \u0645\u062d\u0644\u064a\u0629"

    const/16 v2, 0x16

    sget v3, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v1, v2, v3, v5}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 142
    const-string v1, "\u0627\u0644\u0644\u0639\u0628 \u0648\u0627\u0644\u0645\u0644\u0641 \u0645\u062d\u0641\u0648\u0638\u0627\u0646 \u0639\u0644\u0649 \u0647\u0630\u0627 \u0627\u0644\u062c\u0647\u0627\u0632 \u0641\u0642\u0637. \u0644\u0627 \u064a\u0648\u062c\u062f \u062a\u0633\u062c\u064a\u0644 \u062f\u062e\u0648\u0644 \u0623\u0648 \u0625\u0646\u0634\u0627\u0621 \u062d\u0633\u0627\u0628 Native."

    const/16 v2, 0xf

    sget v3, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    invoke-direct {p0, v1, v2, v3, v4}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 145
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 146
    .local v0, "profileCard":Landroid/widget/TextView;
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\u0627\u0644\u0644\u0627\u0639\u0628 \u0627\u0644\u0645\u062d\u0644\u064a: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->playerName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n\u0627\u0644\u0645\u0638\u0647\u0631: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    sget-object v2, Lcom/native/client/ActivityOfflineDemo;->AVATAR_NAMES:[Ljava/lang/String;

    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->avatarPreset()I

    move-result v3

    aget-object v2, v2, v3

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    sget v1, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 148
    const/high16 v1, 0x41800000    # 16.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 149
    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 150
    invoke-direct {p0, v0}, Lcom/native/client/ActivityOfflineDemo;->addCard(Landroid/view/View;)V

    .line 152
    const-string v1, "\u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0633\u0627\u062d\u0629 \u0627\u0644\u0645\u062d\u0644\u064a\u0629"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$1;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$1;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v5, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 161
    const-string v1, "\u062a\u0634\u063a\u064a\u0644 \u0645\u0639 \u0627\u0644\u062a\u0634\u062e\u064a\u0635"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$2;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$2;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 166
    const-string v1, "\u0627\u062e\u062a\u064a\u0627\u0631 \u0646\u0645\u0648\u0630\u062c \u0645\u062d\u0644\u064a \u200e.rbxm \u0648\u0627\u0644\u0644\u0639\u0628 \u0628\u0647"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$3;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$3;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 171
    const-string v1, "\u0627\u062e\u062a\u064a\u0627\u0631 \u0645\u0643\u0627\u0646 \u0643\u0627\u0645\u0644 \u0645\u062d\u0644\u064a \u200e.rbxl"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$4;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$4;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v5, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 176
    const-string v1, "\u062a\u0634\u063a\u064a\u0644 \u0646\u0645\u0648\u0630\u062c \u0627\u0644\u0643\u0648\u0627\u0631\u062b \u0627\u0644\u0645\u0636\u0645\u0651\u0646 \u0645\u0639 \u0627\u0644\u062a\u0634\u062e\u064a\u0635"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$5;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$5;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 181
    const-string v1, "\u0645\u0644\u0641 \u0627\u0644\u0644\u0627\u0639\u0628 \u0648\u062a\u063a\u064a\u064a\u0631 \u0627\u0644\u0634\u062e\u0635\u064a\u0629"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$6;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$6;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 186
    const-string v1, "\u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0645\u062d\u0644\u064a\u0629"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$7;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$7;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 191
    const-string v1, "\u0633\u062c\u0644 \u0627\u0644\u062a\u0634\u063a\u064a\u0644"

    new-instance v2, Lcom/native/client/ActivityOfflineDemo$8;

    invoke-direct {v2, p0}, Lcom/native/client/ActivityOfflineDemo$8;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v1, v4, v2}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 196
    return-void
.end method

.method private showProfile()V
    .locals 9

    .prologue
    const/16 v8, 0x10

    const/4 v7, 0x0

    const/4 v6, 0x1

    .line 199
    const-string v3, "profile"

    invoke-direct {p0, v3}, Lcom/native/client/ActivityOfflineDemo;->beginScreen(Ljava/lang/String;)V

    .line 200
    const-string v3, "\u0645\u0644\u0641 \u0644\u0627\u0639\u0628 \u0645\u062d\u0644\u064a"

    const/16 v4, 0x19

    sget v5, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v3, v4, v5, v6}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 201
    const-string v3, "\u0647\u0630\u0627 \u0627\u0644\u0627\u0633\u0645 \u0648\u0627\u0644\u0645\u0638\u0647\u0631 \u0645\u062d\u0644\u064a\u0627\u0646 \u0648\u0644\u0627 \u064a\u0646\u0634\u0626\u0627\u0646 \u062d\u0633\u0627\u0628\u064b\u0627 \u0648\u0644\u0627 \u064a\u0637\u0644\u0628\u0627\u0646 \u0628\u064a\u0627\u0646\u0627\u062a Native."

    const/16 v4, 0xf

    sget v5, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    invoke-direct {p0, v3, v4, v5, v7}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 203
    const-string v3, "\u0627\u0633\u0645 \u0627\u0644\u0644\u0627\u0639\u0628"

    sget v4, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v3, v8, v4, v6}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 205
    new-instance v2, Landroid/widget/EditText;

    invoke-direct {v2, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 206
    .local v2, "nameField":Landroid/widget/EditText;
    invoke-virtual {v2, v6}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 207
    sget v3, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setTextColor(I)V

    .line 208
    sget v3, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 209
    const-string v3, "\u0627\u0643\u062a\u0628 \u0627\u0633\u0645\u064b\u0627 \u0645\u062d\u0644\u064a\u064b\u0627"

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 210
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->playerName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 211
    const/16 v3, 0x4001

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setInputType(I)V

    .line 212
    new-array v3, v6, [Landroid/text/InputFilter;

    new-instance v4, Landroid/text/InputFilter$LengthFilter;

    const/16 v5, 0x14

    invoke-direct {v4, v5}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    aput-object v4, v3, v7

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setFilters([Landroid/text/InputFilter;)V

    .line 213
    invoke-direct {p0, v2}, Lcom/native/client/ActivityOfflineDemo;->addCard(Landroid/view/View;)V

    .line 215
    const-string v3, "\u0627\u062e\u062a\u064a\u0627\u0631 \u0627\u0644\u0634\u062e\u0635\u064a\u0629"

    sget v4, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v3, v8, v4, v6}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 216
    new-instance v1, Landroid/widget/Spinner;

    invoke-direct {v1, p0}, Landroid/widget/Spinner;-><init>(Landroid/content/Context;)V

    .line 217
    .local v1, "avatarSpinner":Landroid/widget/Spinner;
    new-instance v0, Landroid/widget/ArrayAdapter;

    const v3, 0x1090008

    sget-object v4, Lcom/native/client/ActivityOfflineDemo;->AVATAR_NAMES:[Ljava/lang/String;

    invoke-direct {v0, p0, v3, v4}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    .line 219
    .local v0, "adapter":Landroid/widget/ArrayAdapter;, "Landroid/widget/ArrayAdapter<Ljava/lang/String;>;"
    const v3, 0x1090009

    invoke-virtual {v0, v3}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 220
    invoke-virtual {v1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 221
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->avatarPreset()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/widget/Spinner;->setSelection(I)V

    .line 222
    invoke-direct {p0, v1}, Lcom/native/client/ActivityOfflineDemo;->addCard(Landroid/view/View;)V

    .line 224
    const-string v3, "\u062d\u0641\u0638 \u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0645\u062d\u0644\u064a"

    new-instance v4, Lcom/native/client/ActivityOfflineDemo$9;

    invoke-direct {v4, p0, v2, v1}, Lcom/native/client/ActivityOfflineDemo$9;-><init>(Lcom/native/client/ActivityOfflineDemo;Landroid/widget/EditText;Landroid/widget/Spinner;)V

    invoke-direct {p0, v3, v6, v4}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 239
    const-string v3, "\u0631\u062c\u0648\u0639"

    new-instance v4, Lcom/native/client/ActivityOfflineDemo$10;

    invoke-direct {v4, p0}, Lcom/native/client/ActivityOfflineDemo$10;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v3, v7, v4}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 244
    return-void
.end method

.method private showSettings()V
    .locals 10

    .prologue
    const/16 v9, 0xf

    const/4 v8, 0x1

    const/4 v7, -0x2

    const/4 v6, 0x0

    .line 247
    const-string v3, "settings"

    invoke-direct {p0, v3}, Lcom/native/client/ActivityOfflineDemo;->beginScreen(Ljava/lang/String;)V

    .line 248
    const-string v3, "\u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0645\u062d\u0644\u064a\u0629"

    const/16 v4, 0x19

    sget v5, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v3, v4, v5, v8}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 249
    const-string v3, "\u0647\u0630\u0647 \u0627\u0644\u0646\u0633\u062e\u0629 \u0644\u0627 \u062a\u062a\u0635\u0644 \u0628\u062e\u0648\u0627\u062f\u0645 Native. \u062a\u0628\u0642\u0649 \u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0644\u0639\u0628 \u0641\u064a \u0645\u0644\u0641\u0627\u062a \u0627\u0644\u0644\u0639\u0628\u0629 \u0639\u0644\u0649 \u0627\u0644\u062c\u0647\u0627\u0632."

    sget v4, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    invoke-direct {p0, v3, v9, v4, v6}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 252
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 253
    .local v1, "diagnosticRow":Landroid/widget/LinearLayout;
    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 254
    const/16 v3, 0x10

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 255
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 256
    .local v0, "diagnosticLabel":Landroid/widget/TextView;
    const-string v3, "\u062a\u0641\u0639\u064a\u0644 \u0627\u0644\u062a\u0634\u062e\u064a\u0635 \u0639\u0646\u062f \u062a\u0634\u063a\u064a\u0644 \u0627\u0644\u0633\u0627\u062d\u0629"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 257
    sget v3, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 258
    const/high16 v3, 0x41700000    # 15.0f

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 259
    const/16 v3, 0x15

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 260
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v3, v6, v7, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v0, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 262
    new-instance v2, Landroid/widget/Switch;

    invoke-direct {v2, p0}, Landroid/widget/Switch;-><init>(Landroid/content/Context;)V

    .line 263
    .local v2, "diagnosticSwitch":Landroid/widget/Switch;
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->preferences()Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v4, "diagnostics_enabled"

    invoke-interface {v3, v4, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/Switch;->setChecked(Z)V

    .line 264
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 266
    invoke-direct {p0, v1}, Lcom/native/client/ActivityOfflineDemo;->addCard(Landroid/view/View;)V

    .line 267
    new-instance v3, Lcom/native/client/ActivityOfflineDemo$11;

    invoke-direct {v3, p0}, Lcom/native/client/ActivityOfflineDemo$11;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 273
    const-string v3, "\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0644\u0639\u0628 \u062f\u0627\u062e\u0644 \u0627\u0644\u0633\u0627\u062d\u0629"

    const/16 v4, 0x12

    sget v5, Lcom/native/client/ActivityOfflineDemo;->TEXT:I

    invoke-direct {p0, v3, v4, v5, v8}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 274
    const-string v3, "\u0645\u0646 \u0632\u0631 \u0627\u0644\u0642\u0627\u0626\u0645\u0629 \u0623\u0639\u0644\u0649 \u0627\u0644\u0634\u0627\u0634\u0629 \u0627\u0641\u062a\u062d Settings \u0644\u062a\u063a\u064a\u064a\u0631 \u0627\u0644\u0631\u0633\u0648\u0645\u0627\u062a \u0648\u0627\u0644\u0635\u0648\u062a \u0648\u0627\u0644\u0643\u0627\u0645\u064a\u0631\u0627 \u0648\u0627\u0644\u062a\u062d\u0643\u0645. \u0644\u0648\u062d\u0629 \u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0645\u062d\u0644\u064a\u0629 \u0645\u062d\u0645\u0651\u0644\u0629 \u0645\u0646 \u0645\u0644\u0641\u0627\u062a \u0627\u0644\u062d\u0632\u0645\u0629."

    sget v4, Lcom/native/client/ActivityOfflineDemo;->MUTED:I

    invoke-direct {p0, v3, v9, v4, v6}, Lcom/native/client/ActivityOfflineDemo;->addText(Ljava/lang/String;IIZ)V

    .line 276
    const-string v3, "\u0641\u062a\u062d \u0633\u062c\u0644 \u0627\u0644\u062a\u0634\u063a\u064a\u0644"

    new-instance v4, Lcom/native/client/ActivityOfflineDemo$12;

    invoke-direct {v4, p0}, Lcom/native/client/ActivityOfflineDemo$12;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v3, v6, v4}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 281
    const-string v3, "\u0631\u062c\u0648\u0639"

    new-instance v4, Lcom/native/client/ActivityOfflineDemo$13;

    invoke-direct {v4, p0}, Lcom/native/client/ActivityOfflineDemo$13;-><init>(Lcom/native/client/ActivityOfflineDemo;)V

    invoke-direct {p0, v3, v8, v4}, Lcom/native/client/ActivityOfflineDemo;->addButton(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)V

    .line 286
    return-void
.end method


# virtual methods
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 16
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .prologue
    .line 316
    invoke-super/range {p0 .. p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 317
    const/16 v14, 0x10dc

    move/from16 v0, p1

    if-ne v0, v14, :cond_1

    .line 318
    const/4 v14, -0x1

    move/from16 v0, p2

    if-ne v0, v14, :cond_0

    if-eqz p3, :cond_0

    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v14

    if-eqz v14, :cond_0

    .line 319
    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v14

    move-object/from16 v0, p0

    invoke-direct {v0, v14}, Lcom/native/client/ActivityOfflineDemo;->copySelectedPlace(Landroid/net/Uri;)V

    .line 382
    :cond_0
    :goto_0
    return-void

    .line 323
    :cond_1
    const/16 v14, 0x10db

    move/from16 v0, p1

    if-ne v0, v14, :cond_0

    const/4 v14, -0x1

    move/from16 v0, p2

    if-ne v0, v14, :cond_0

    if-eqz p3, :cond_0

    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v14

    if-eqz v14, :cond_0

    .line 327
    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v10

    .line 328
    .local v10, "source":Landroid/net/Uri;
    move-object/from16 v0, p0

    invoke-direct {v0, v10}, Lcom/native/client/ActivityOfflineDemo;->getDocumentName(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v5

    .line 329
    .local v5, "displayName":Ljava/lang/String;
    if-eqz v5, :cond_2

    sget-object v14, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v5, v14}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v14

    const-string v15, ".rbxm"

    invoke-virtual {v14, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v14

    if-nez v14, :cond_3

    .line 330
    :cond_2
    const-string v14, "\u0627\u062e\u062a\u0631 \u0645\u0644\u0641 \u0646\u0645\u0648\u0630\u062c \u0628\u0627\u0645\u062a\u062f\u0627\u062f \u200e.rbxm."

    const/4 v15, 0x1

    move-object/from16 v0, p0

    invoke-static {v0, v14, v15}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v14

    invoke-virtual {v14}, Landroid/widget/Toast;->show()V

    goto :goto_0

    .line 334
    :cond_3
    new-instance v4, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getFilesDir()Ljava/io/File;

    move-result-object v14

    const-string v15, "offline-selected-model.rbxm"

    invoke-direct {v4, v14, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 335
    .local v4, "destination":Ljava/io/File;
    new-instance v11, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getFilesDir()Ljava/io/File;

    move-result-object v14

    const-string v15, "offline-selected-model.tmp"

    invoke-direct {v11, v14, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 336
    .local v11, "temporary":Ljava/io/File;
    const/4 v7, 0x0

    .line 337
    .local v7, "input":Ljava/io/InputStream;
    const/4 v8, 0x0

    .line 338
    .local v8, "output":Ljava/io/FileOutputStream;
    const-wide/16 v12, 0x0

    .line 340
    .local v12, "total":J
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/native/client/ActivityOfflineDemo;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v14

    invoke-virtual {v14, v10}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v7

    .line 341
    if-nez v7, :cond_5

    .line 342
    new-instance v14, Ljava/io/IOException;

    const-string v15, "The selected model could not be opened"

    invoke-direct {v14, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v14
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 371
    :catch_0
    move-exception v6

    .line 372
    .local v6, "error":Ljava/io/IOException;
    :goto_1
    :try_start_1
    invoke-virtual {v11}, Ljava/io/File;->delete()Z

    .line 373
    const-string v14, "\u062a\u0639\u0630\u0651\u0631\u062a \u0642\u0631\u0627\u0621\u0629 \u0627\u0644\u0646\u0645\u0648\u0630\u062c. \u0627\u0644\u062d\u062f \u0627\u0644\u0623\u0642\u0635\u0649 \u0644\u0644\u062d\u062c\u0645 64 \u0645\u064a\u063a\u0627\u0628\u0627\u064a\u062a."

    const/4 v15, 0x1

    move-object/from16 v0, p0

    invoke-static {v0, v14, v15}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v14

    invoke-virtual {v14}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 375
    if-eqz v7, :cond_4

    .line 376
    :try_start_2
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5

    .line 378
    :cond_4
    :goto_2
    if-eqz v8, :cond_0

    .line 379
    :try_start_3
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    goto/16 :goto_0

    :catch_1
    move-exception v14

    goto/16 :goto_0

    .line 344
    .end local v6    # "error":Ljava/io/IOException;
    :cond_5
    :try_start_4
    new-instance v9, Ljava/io/FileOutputStream;

    const/4 v14, 0x0

    invoke-direct {v9, v11, v14}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 345
    .end local v8    # "output":Ljava/io/FileOutputStream;
    .local v9, "output":Ljava/io/FileOutputStream;
    const/16 v14, 0x2000

    :try_start_5
    new-array v2, v14, [B

    .line 347
    .local v2, "buffer":[B
    :goto_3
    invoke-virtual {v7, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    .local v3, "count":I
    const/4 v14, -0x1

    if-eq v3, v14, :cond_9

    .line 348
    int-to-long v14, v3

    add-long/2addr v12, v14

    .line 349
    const-wide/32 v14, 0x4000000

    cmp-long v14, v12, v14

    if-lez v14, :cond_6

    .line 350
    new-instance v14, Ljava/io/IOException;

    const-string v15, "The selected model exceeds the 64 MB limit"

    invoke-direct {v14, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v14

    .line 371
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catch_2
    move-exception v6

    move-object v8, v9

    .end local v9    # "output":Ljava/io/FileOutputStream;
    .restart local v8    # "output":Ljava/io/FileOutputStream;
    goto :goto_1

    .line 352
    .end local v8    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v9    # "output":Ljava/io/FileOutputStream;
    :cond_6
    const/4 v14, 0x0

    invoke-virtual {v9, v2, v14, v3}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_3

    .line 375
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catchall_0
    move-exception v14

    move-object v8, v9

    .end local v9    # "output":Ljava/io/FileOutputStream;
    .restart local v8    # "output":Ljava/io/FileOutputStream;
    :goto_4
    if-eqz v7, :cond_7

    .line 376
    :try_start_6
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    .line 378
    :cond_7
    :goto_5
    if-eqz v8, :cond_8

    .line 379
    :try_start_7
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7

    .line 381
    :cond_8
    :goto_6
    throw v14

    .line 354
    .end local v8    # "output":Ljava/io/FileOutputStream;
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    .restart local v9    # "output":Ljava/io/FileOutputStream;
    :cond_9
    const-wide/16 v14, 0x0

    cmp-long v14, v12, v14

    if-nez v14, :cond_a

    .line 355
    :try_start_8
    new-instance v14, Ljava/io/IOException;

    const-string v15, "The selected model is empty"

    invoke-direct {v14, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v14

    .line 357
    :cond_a
    invoke-virtual {v9}, Ljava/io/FileOutputStream;->flush()V

    .line 358
    invoke-virtual {v9}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v14

    invoke-virtual {v14}, Ljava/io/FileDescriptor;->sync()V

    .line 359
    invoke-virtual {v9}, Ljava/io/FileOutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 360
    const/4 v8, 0x0

    .line 361
    .end local v9    # "output":Ljava/io/FileOutputStream;
    .restart local v8    # "output":Ljava/io/FileOutputStream;
    :try_start_9
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V

    .line 362
    const/4 v7, 0x0

    .line 363
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v14

    if-eqz v14, :cond_b

    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    move-result v14

    if-nez v14, :cond_b

    .line 364
    new-instance v14, Ljava/io/IOException;

    const-string v15, "Could not replace the previous local model"

    invoke-direct {v14, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v14

    .line 375
    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    :catchall_1
    move-exception v14

    goto :goto_4

    .line 366
    .restart local v2    # "buffer":[B
    .restart local v3    # "count":I
    :cond_b
    invoke-virtual {v11, v4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v14

    if-nez v14, :cond_c

    .line 367
    new-instance v14, Ljava/io/IOException;

    const-string v15, "Could not save the selected local model"

    invoke-direct {v14, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v14

    .line 369
    :cond_c
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "\u062a\u0645 \u0627\u062e\u062a\u064a\u0627\u0631 \u0627\u0644\u0646\u0645\u0648\u0630\u062c: "

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v14

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x0

    move-object/from16 v0, p0

    invoke-static {v0, v14, v15}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v14

    invoke-virtual {v14}, Landroid/widget/Toast;->show()V

    .line 370
    move-object/from16 v0, p0

    invoke-static {v0, v4}, Lcom/native/client/OfflineSampleLauncher;->launchWithModel(Landroid/app/Activity;Ljava/io/File;)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 375
    if-eqz v7, :cond_d

    .line 376
    :try_start_a
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4

    .line 378
    :cond_d
    :goto_7
    if-eqz v8, :cond_0

    .line 379
    :try_start_b
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_3

    goto/16 :goto_0

    :catch_3
    move-exception v14

    goto/16 :goto_0

    .line 376
    :catch_4
    move-exception v14

    goto :goto_7

    .end local v2    # "buffer":[B
    .end local v3    # "count":I
    .restart local v6    # "error":Ljava/io/IOException;
    :catch_5
    move-exception v14

    goto/16 :goto_2

    .end local v6    # "error":Ljava/io/IOException;
    :catch_6
    move-exception v15

    goto/16 :goto_5

    .line 379
    :catch_7
    move-exception v15

    goto :goto_6
.end method

.method public onBackPressed()V
    .locals 2

    .prologue
    .line 474
    const-string v0, "home"

    iget-object v1, p0, Lcom/native/client/ActivityOfflineDemo;->currentPage:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 475
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->showHome()V

    .line 479
    :goto_0
    return-void

    .line 477
    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onBackPressed()V

    goto :goto_0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .prologue
    .line 57
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 58
    invoke-direct {p0}, Lcom/native/client/ActivityOfflineDemo;->showHome()V

    .line 59
    return-void
.end method
