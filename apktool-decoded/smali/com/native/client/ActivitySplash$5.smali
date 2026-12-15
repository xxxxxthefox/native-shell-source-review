.class Lcom/native/client/ActivitySplash$5;
.super Ljava/lang/Object;
.source "ActivitySplash.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivitySplash;->hideOrShowGigya()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivitySplash;


# direct methods
.method constructor <init>(Lcom/native/client/ActivitySplash;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivitySplash;

    .prologue
    .line 222
    iput-object p1, p0, Lcom/native/client/ActivitySplash$5;->this$0:Lcom/native/client/ActivitySplash;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "v"    # Landroid/view/View;

    .prologue
    .line 225
    invoke-static {}, Lcom/native/client/SocialManager;->getInstance()Lcom/native/client/SocialManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/native/client/SocialManager;->facebookLoginStart()V

    .line 226
    return-void
.end method
