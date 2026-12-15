.class Lcom/native/client/ActivityNativeMain$11;
.super Ljava/lang/Object;
.source "ActivityNativeMain.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityNativeMain;->addLogoutButton()V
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
    .line 956
    iput-object p1, p0, Lcom/native/client/ActivityNativeMain$11;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 959
    iget-object v0, p0, Lcom/native/client/ActivityNativeMain$11;->this$0:Lcom/native/client/ActivityNativeMain;

    invoke-static {v0}, Lcom/native/client/ActivityNativeMain;->access$700(Lcom/native/client/ActivityNativeMain;)V

    .line 960
    return-void
.end method
