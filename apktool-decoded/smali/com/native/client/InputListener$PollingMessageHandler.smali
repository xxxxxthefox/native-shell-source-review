.class Lcom/native/client/InputListener$PollingMessageHandler;
.super Landroid/os/Handler;
.source "InputListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/native/client/InputListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "PollingMessageHandler"
.end annotation


# instance fields
.field private final mInputListener:Ljava/lang/ref/WeakReference;

.field final synthetic this$0:Lcom/native/client/InputListener;


# direct methods
.method constructor <init>(Lcom/native/client/InputListener;Lcom/native/client/InputListener;)V
    .locals 1
    .param p1, "this$0"    # Lcom/native/client/InputListener;
    .param p2, "im"    # Lcom/native/client/InputListener;

    .prologue
    .line 925
    iput-object p1, p0, Lcom/native/client/InputListener$PollingMessageHandler;->this$0:Lcom/native/client/InputListener;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 926
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/native/client/InputListener$PollingMessageHandler;->mInputListener:Ljava/lang/ref/WeakReference;

    .line 927
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 14
    .param p1, "msg"    # Landroid/os/Message;

    .prologue
    const-wide/16 v12, 0xbb8

    const/4 v10, 0x0

    .line 932
    iget v5, p1, Landroid/os/Message;->what:I

    packed-switch v5, :pswitch_data_0

    .line 967
    :cond_0
    :goto_0
    return-void

    .line 935
    :pswitch_0
    iget-object v5, p0, Lcom/native/client/InputListener$PollingMessageHandler;->mInputListener:Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/native/client/InputListener;

    .line 936
    .local v2, "imv":Lcom/native/client/InputListener;
    if-eqz v2, :cond_0

    .line 938
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    .line 939
    .local v6, "time":J
    invoke-static {v2}, Lcom/native/client/InputListener;->access$800(Lcom/native/client/InputListener;)Landroid/util/SparseArray;

    move-result-object v5

    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    move-result v4

    .line 940
    .local v4, "size":I
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_1
    if-ge v0, v4, :cond_3

    .line 942
    invoke-static {v2}, Lcom/native/client/InputListener;->access$800(Lcom/native/client/InputListener;)Landroid/util/SparseArray;

    move-result-object v5

    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [J

    move-object v3, v5

    check-cast v3, [J

    .line 943
    .local v3, "lastContact":[J
    if-eqz v3, :cond_1

    .line 945
    aget-wide v8, v3, v10

    sub-long v8, v6, v8

    cmp-long v5, v8, v12

    if-lez v5, :cond_1

    .line 949
    invoke-static {v2}, Lcom/native/client/InputListener;->access$800(Lcom/native/client/InputListener;)Landroid/util/SparseArray;

    move-result-object v5

    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v1

    .line 950
    .local v1, "id":I
    invoke-static {v1}, Landroid/view/InputDevice;->getDevice(I)Landroid/view/InputDevice;

    move-result-object v5

    if-nez v5, :cond_2

    .line 952
    invoke-static {v1}, Lcom/native/client/InputListener;->access$900(I)V

    .line 953
    invoke-static {v2}, Lcom/native/client/InputListener;->access$800(Lcom/native/client/InputListener;)Landroid/util/SparseArray;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 940
    .end local v1    # "id":I
    :cond_1
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 957
    .restart local v1    # "id":I
    :cond_2
    aput-wide v6, v3, v10

    goto :goto_2

    .line 962
    .end local v1    # "id":I
    .end local v3    # "lastContact":[J
    :cond_3
    const/16 v5, 0x65

    invoke-virtual {p0, v5, v12, v13}, Lcom/native/client/InputListener$PollingMessageHandler;->sendEmptyMessageDelayed(IJ)Z

    goto :goto_0

    .line 932
    nop

    :pswitch_data_0
    .packed-switch 0x65
        :pswitch_0
    .end packed-switch
.end method
