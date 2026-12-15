.class Lcom/native/client/ActivityOfflineDemo$11;
.super Ljava/lang/Object;
.source "ActivityOfflineDemo.java"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityOfflineDemo;->showSettings()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityOfflineDemo;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityOfflineDemo;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 267
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$11;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2
    .param p1, "button"    # Landroid/widget/CompoundButton;
    .param p2, "checked"    # Z

    .prologue
    .line 269
    iget-object v0, p0, Lcom/native/client/ActivityOfflineDemo$11;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v0}, Lcom/native/client/ActivityOfflineDemo;->access$000(Lcom/native/client/ActivityOfflineDemo;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "diagnostics_enabled"

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 270
    return-void
.end method
