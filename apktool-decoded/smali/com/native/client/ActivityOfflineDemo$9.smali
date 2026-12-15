.class Lcom/native/client/ActivityOfflineDemo$9;
.super Ljava/lang/Object;
.source "ActivityOfflineDemo.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/native/client/ActivityOfflineDemo;->showProfile()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/native/client/ActivityOfflineDemo;

.field final synthetic val$avatarSpinner:Landroid/widget/Spinner;

.field final synthetic val$nameField:Landroid/widget/EditText;


# direct methods
.method constructor <init>(Lcom/native/client/ActivityOfflineDemo;Landroid/widget/EditText;Landroid/widget/Spinner;)V
    .locals 0
    .param p1, "this$0"    # Lcom/native/client/ActivityOfflineDemo;

    .prologue
    .line 224
    iput-object p1, p0, Lcom/native/client/ActivityOfflineDemo$9;->this$0:Lcom/native/client/ActivityOfflineDemo;

    iput-object p2, p0, Lcom/native/client/ActivityOfflineDemo$9;->val$nameField:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/native/client/ActivityOfflineDemo$9;->val$avatarSpinner:Landroid/widget/Spinner;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5
    .param p1, "view"    # Landroid/view/View;

    .prologue
    .line 226
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$9;->val$nameField:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 227
    .local v0, "name":Ljava/lang/String;
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    .line 228
    const-string v0, "Player"

    .line 230
    :cond_0
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$9;->val$avatarSpinner:Landroid/widget/Spinner;

    invoke-virtual {v2}, Landroid/widget/Spinner;->getSelectedItemPosition()I

    move-result v1

    .line 231
    .local v1, "preset":I
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$9;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v2}, Lcom/native/client/ActivityOfflineDemo;->access$000(Lcom/native/client/ActivityOfflineDemo;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "player_name"

    .line 232
    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "avatar_preset"

    .line 233
    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 234
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 235
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$9;->this$0:Lcom/native/client/ActivityOfflineDemo;

    const-string v3, "\u062a\u0645 \u062d\u0641\u0638 \u0627\u0644\u0645\u0644\u0641 \u0639\u0644\u0649 \u0647\u0630\u0627 \u0627\u0644\u062c\u0647\u0627\u0632"

    const/4 v4, 0x0

    invoke-static {v2, v3, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    .line 236
    iget-object v2, p0, Lcom/native/client/ActivityOfflineDemo$9;->this$0:Lcom/native/client/ActivityOfflineDemo;

    invoke-static {v2}, Lcom/native/client/ActivityOfflineDemo;->access$500(Lcom/native/client/ActivityOfflineDemo;)V

    .line 237
    return-void
.end method
