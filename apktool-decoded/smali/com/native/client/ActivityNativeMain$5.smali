.class Lcom/native/client/ActivityNativeMain$5;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Landroid/widget/TabHost$TabContentFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->createTabIndicator(Ljava/lang/String;II)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityNativeMain;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityNativeMain;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityNativeMain;

    .prologue
    .line 419
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$5;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createTabContent(Ljava/lang/String;)Landroid/view/View;
    .locals 2
    .param p1, "s"    # Ljava/lang/String;

    .prologue
    .line 423
    new-instance v0, Landroid/view/View;

    iget-object v1, p0, Lcom/native/client/ActivityNativeMain$5;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    return-object v0
.end method
