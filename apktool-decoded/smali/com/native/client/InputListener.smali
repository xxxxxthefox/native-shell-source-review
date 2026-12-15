.class public Lcom/native/client/InputListener;
.super Ljava/lang/Object;
.source "InputListener.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;
.implements Lcom/native/client/RotationGestureDetector$OnRotationGestureListener;
.implements Lcom/native/client/ScaleGestureDetector$OnScaleGestureListener;
.implements Landroid/hardware/SensorEventListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/native/client/InputListener$PollingMessageHandler;,
        Lcom/native/client/InputListener$GestureListener;,
        Lcom/native/client/InputListener$TouchInfo;
    }
.end annotation


# static fields
.field private static final CHECK_ELAPSED_TIME:J = 0xbb8L

.field private static final MESSAGE_STOP:I = 0xc9

.field private static final MESSAGE_TEST_FOR_DISCONNECT:I = 0x65


# instance fields
.field private final eulerAnglesVector:[F

.field private final gravity:[F

.field private final linear_acceleration:[F

.field private mAccelerometer:Landroid/hardware/Sensor;

.field private mActivePointers:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray",
            "<",
            "Lcom/native/client/InputListener$TouchInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mActivityGlViewRef:Lcom/native/client/ActivityGlView;

.field private final mDefaultHandler:Landroid/os/Handler;

.field private final mDevices:Landroid/util/SparseArray;

.field private mDisplayDensity:F

.field private mGestureDetector:Landroid/view/GestureDetector;

.field private mGestureListener:Lcom/native/client/InputListener$GestureListener;

.field private mGyroscope:Landroid/hardware/Sensor;

.field private mHasTouchscreen:Z

.field private mInputManager:Landroid/hardware/input/InputManager;

.field private mLoggedTouchDown:Z

.field private mLoggedTouchFinish:Z

.field private mLoggedTouchMove:Z

.field private mRotationDetector:Lcom/native/client/RotationGestureDetector;

.field private mScaleDetector:Lcom/native/client/ScaleGestureDetector;

.field private mSensorManager:Landroid/hardware/SensorManager;

.field private mSurfaceView:Landroid/view/SurfaceView;

.field private mUserRequested:Z

.field private final rotationMatrix:[F

.field private final rotationQuaternion:[F


# direct methods
.method public constructor <init>(Lcom/native/client/ActivityGlView;Landroid/view/SurfaceView;)V
    .locals 4
    .param p1, "glView"    # Lcom/native/client/ActivityGlView;
    .param p2, "surfaceView"    # Landroid/view/SurfaceView;

    .prologue
    const/4 v1, 0x3

    const/4 v3, 0x1

    const/4 v2, 0x0

    .line 114
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 84
    iput-object v2, p0, Lcom/native/client/InputListener;->mSurfaceView:Landroid/view/SurfaceView;

    .line 85
    const/4 v0, 0x0

    iput v0, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    .line 86
    iput-boolean v3, p0, Lcom/native/client/InputListener;->mHasTouchscreen:Z

    .line 87
    iput-object v2, p0, Lcom/native/client/InputListener;->mGestureDetector:Landroid/view/GestureDetector;

    .line 88
    iput-object v2, p0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    .line 89
    iput-object v2, p0, Lcom/native/client/InputListener;->mRotationDetector:Lcom/native/client/RotationGestureDetector;

    .line 90
    iput-object v2, p0, Lcom/native/client/InputListener;->mScaleDetector:Lcom/native/client/ScaleGestureDetector;

    .line 91
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    .line 92
    iput-object v2, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    .line 93
    iput-object v2, p0, Lcom/native/client/InputListener;->mAccelerometer:Landroid/hardware/Sensor;

    .line 94
    iput-object v2, p0, Lcom/native/client/InputListener;->mGyroscope:Landroid/hardware/Sensor;

    .line 95
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/native/client/InputListener;->mUserRequested:Z

    .line 97
    const/4 v0, 0x4

    new-array v0, v0, [F

    iput-object v0, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    .line 98
    const/16 v0, 0x9

    new-array v0, v0, [F

    iput-object v0, p0, Lcom/native/client/InputListener;->rotationMatrix:[F

    .line 99
    new-array v0, v1, [F

    iput-object v0, p0, Lcom/native/client/InputListener;->eulerAnglesVector:[F

    .line 101
    new-array v0, v1, [F

    iput-object v0, p0, Lcom/native/client/InputListener;->gravity:[F

    .line 102
    new-array v0, v1, [F

    iput-object v0, p0, Lcom/native/client/InputListener;->linear_acceleration:[F

    .line 104
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/native/client/InputListener;->mDevices:Landroid/util/SparseArray;

    .line 105
    new-instance v0, Lcom/native/client/InputListener$PollingMessageHandler;

    invoke-direct {v0, p0, p0}, Lcom/native/client/InputListener$PollingMessageHandler;-><init>(Lcom/native/client/InputListener;Lcom/native/client/InputListener;)V

    iput-object v0, p0, Lcom/native/client/InputListener;->mDefaultHandler:Landroid/os/Handler;

    .line 115
    iput-object p2, p0, Lcom/native/client/InputListener;->mSurfaceView:Landroid/view/SurfaceView;

    .line 116
    iput-object p1, p0, Lcom/native/client/InputListener;->mActivityGlViewRef:Lcom/native/client/ActivityGlView;

    .line 117
    invoke-virtual {p1}, Lcom/native/client/ActivityGlView;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    .line 118
    invoke-virtual {p1}, Lcom/native/client/ActivityGlView;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.touchscreen"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/native/client/InputListener;->mHasTouchscreen:Z

    .line 120
    iget-boolean v0, p0, Lcom/native/client/InputListener;->mHasTouchscreen:Z

    if-eqz v0, :cond_0

    .line 122
    new-instance v0, Lcom/native/client/InputListener$GestureListener;

    invoke-direct {v0, p0, v2}, Lcom/native/client/InputListener$GestureListener;-><init>(Lcom/native/client/InputListener;Lcom/native/client/InputListener$1;)V

    iput-object v0, p0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    .line 123
    new-instance v0, Landroid/view/GestureDetector;

    iget-object v1, p0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    invoke-direct {v0, p1, v1}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v0, p0, Lcom/native/client/InputListener;->mGestureDetector:Landroid/view/GestureDetector;

    .line 124
    new-instance v0, Lcom/native/client/RotationGestureDetector;

    invoke-direct {v0, p0}, Lcom/native/client/RotationGestureDetector;-><init>(Lcom/native/client/RotationGestureDetector$OnRotationGestureListener;)V

    iput-object v0, p0, Lcom/native/client/InputListener;->mRotationDetector:Lcom/native/client/RotationGestureDetector;

    .line 125
    new-instance v0, Lcom/native/client/ScaleGestureDetector;

    invoke-direct {v0, p0}, Lcom/native/client/ScaleGestureDetector;-><init>(Lcom/native/client/ScaleGestureDetector$OnScaleGestureListener;)V

    iput-object v0, p0, Lcom/native/client/InputListener;->mScaleDetector:Lcom/native/client/ScaleGestureDetector;

    .line 129
    :cond_0
    invoke-direct {p0, p2}, Lcom/native/client/InputListener;->setupControllerInput(Landroid/view/SurfaceView;)V

    .line 131
    invoke-virtual {p1}, Lcom/native/client/ActivityGlView;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "sensor"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    .line 133
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x13

    if-lt v0, v1, :cond_1

    .line 135
    invoke-virtual {p1}, Lcom/native/client/ActivityGlView;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "input"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/input/InputManager;

    iput-object v0, p0, Lcom/native/client/InputListener;->mInputManager:Landroid/hardware/input/InputManager;

    .line 138
    :cond_1
    iget-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/InputListener;->mAccelerometer:Landroid/hardware/Sensor;

    .line 139
    iget-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    const/16 v1, 0xb

    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    iput-object v0, p0, Lcom/native/client/InputListener;->mGyroscope:Landroid/hardware/Sensor;

    .line 141
    iget-object v0, p0, Lcom/native/client/InputListener;->mGyroscope:Landroid/hardware/Sensor;

    if-eqz v0, :cond_2

    .line 143
    invoke-static {v3}, Lcom/native/client/InputListener;->nativeSetGyroscopeEnabled(Z)V

    .line 146
    :cond_2
    iget-object v0, p0, Lcom/native/client/InputListener;->mAccelerometer:Landroid/hardware/Sensor;

    if-eqz v0, :cond_3

    .line 148
    invoke-static {v3}, Lcom/native/client/InputListener;->nativeSetAccelerometerEnabled(Z)V

    .line 150
    :cond_3
    return-void
.end method

.method static synthetic access$100(Lcom/native/client/InputListener;I)V
    .locals 0
    .param p0, "x0"    # Lcom/native/client/InputListener;
    .param p1, "x1"    # I

    .prologue
    .line 34
    invoke-direct {p0, p1}, Lcom/native/client/InputListener;->checkForControllerConnection(I)V

    return-void
.end method

.method static synthetic access$200(III)V
    .locals 0
    .param p0, "x0"    # I
    .param p1, "x1"    # I
    .param p2, "x2"    # I

    .prologue
    .line 34
    invoke-static {p0, p1, p2}, Lcom/native/client/InputListener;->nativeGamepadButtonEvent(III)V

    return-void
.end method

.method static synthetic access$300(IIFFF)V
    .locals 0
    .param p0, "x0"    # I
    .param p1, "x1"    # I
    .param p2, "x2"    # F
    .param p3, "x3"    # F
    .param p4, "x4"    # F

    .prologue
    .line 34
    invoke-static {p0, p1, p2, p3, p4}, Lcom/native/client/InputListener;->nativeGamepadAxisEvent(IIFFF)V

    return-void
.end method

.method static synthetic access$400(Lcom/native/client/InputListener;)F
    .locals 1
    .param p0, "x0"    # Lcom/native/client/InputListener;

    .prologue
    .line 34
    iget v0, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    return v0
.end method

.method static synthetic access$500(II)V
    .locals 0
    .param p0, "x0"    # I
    .param p1, "x1"    # I

    .prologue
    .line 34
    invoke-static {p0, p1}, Lcom/native/client/InputListener;->nativePassTapGesture(II)V

    return-void
.end method

.method static synthetic access$600(IIIFFF)V
    .locals 0
    .param p0, "x0"    # I
    .param p1, "x1"    # I
    .param p2, "x2"    # I
    .param p3, "x3"    # F
    .param p4, "x4"    # F
    .param p5, "x5"    # F

    .prologue
    .line 34
    invoke-static/range {p0 .. p5}, Lcom/native/client/InputListener;->nativePassPanGesture(IIIFFF)V

    return-void
.end method

.method static synthetic access$700(III)V
    .locals 0
    .param p0, "x0"    # I
    .param p1, "x1"    # I
    .param p2, "x2"    # I

    .prologue
    .line 34
    invoke-static {p0, p1, p2}, Lcom/native/client/InputListener;->nativePassLongPressGesture(III)V

    return-void
.end method

.method static synthetic access$800(Lcom/native/client/InputListener;)Landroid/util/SparseArray;
    .locals 1
    .param p0, "x0"    # Lcom/native/client/InputListener;

    .prologue
    .line 34
    iget-object v0, p0, Lcom/native/client/InputListener;->mDevices:Landroid/util/SparseArray;

    return-object v0
.end method

.method static synthetic access$900(I)V
    .locals 0
    .param p0, "x0"    # I

    .prologue
    .line 34
    invoke-static {p0}, Lcom/native/client/InputListener;->nativeGamepadDisconnectEvent(I)V

    return-void
.end method

.method public static adjustAccelOrientation(I[F)[F
    .locals 9
    .param p0, "displayRotation"    # I
    .param p1, "eventValues"    # [F

    .prologue
    const/4 v8, 0x3

    const/4 v7, 0x1

    const/4 v6, 0x0

    const/4 v5, 0x2

    const/4 v4, 0x4

    .line 820
    new-array v0, v8, [F

    .line 822
    .local v0, "adjustedValues":[F
    new-array v2, v4, [[I

    new-array v3, v4, [I

    fill-array-data v3, :array_0

    aput-object v3, v2, v6

    new-array v3, v4, [I

    fill-array-data v3, :array_1

    aput-object v3, v2, v7

    new-array v3, v4, [I

    fill-array-data v3, :array_2

    aput-object v3, v2, v5

    new-array v3, v4, [I

    fill-array-data v3, :array_3

    aput-object v3, v2, v8

    .line 828
    .local v2, "axisSwap":[[I
    aget-object v1, v2, p0

    .line 829
    .local v1, "as":[I
    aget v3, v1, v6

    int-to-float v3, v3

    aget v4, v1, v5

    aget v4, p1, v4

    mul-float/2addr v3, v4

    aput v3, v0, v6

    .line 830
    aget v3, v1, v7

    int-to-float v3, v3

    aget v4, v1, v8

    aget v4, p1, v4

    mul-float/2addr v3, v4

    aput v3, v0, v7

    .line 831
    aget v3, p1, v5

    aput v3, v0, v5

    .line 833
    return-object v0

    .line 822
    :array_0
    .array-data 4
        0x1
        -0x1
        0x0
        0x1
    .end array-data

    :array_1
    .array-data 4
        -0x1
        -0x1
        0x1
        0x0
    .end array-data

    :array_2
    .array-data 4
        -0x1
        0x1
        0x0
        0x1
    .end array-data

    :array_3
    .array-data 4
        0x1
        0x1
        0x1
        0x0
    .end array-data
.end method

.method private checkForControllerConnection(I)V
    .locals 4
    .param p1, "deviceId"    # I

    .prologue
    .line 187
    iget-object v3, p0, Lcom/native/client/InputListener;->mDevices:Landroid/util/SparseArray;

    invoke-virtual {v3, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [J

    move-object v2, v3

    check-cast v2, [J

    .line 188
    .local v2, "timeArray":[J
    if-nez v2, :cond_0

    .line 190
    const/4 v3, 0x1

    new-array v2, v3, [J

    .line 191
    iget-object v3, p0, Lcom/native/client/InputListener;->mDevices:Landroid/util/SparseArray;

    invoke-virtual {v3, p1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 193
    invoke-direct {p0, p1}, Lcom/native/client/InputListener;->setGamepadSupportedKeys(I)V

    .line 194
    invoke-static {p1}, Lcom/native/client/InputListener;->nativeGamepadConnectEvent(I)V

    .line 196
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    .line 197
    .local v0, "time":J
    const/4 v3, 0x0

    aput-wide v0, v2, v3

    .line 198
    return-void
.end method

.method private getSupportedControllerActions(I)[Z
    .locals 9
    .param p1, "deviceId"    # I

    .prologue
    const/16 v8, 0x13

    const/16 v5, 0xe

    const/4 v7, 0x1

    .line 277
    new-array v2, v5, [Z

    .line 279
    .local v2, "keySupported":[Z
    new-array v4, v5, [I

    .line 281
    .local v4, "keys":[I
    const/4 v5, 0x0

    const/16 v6, 0x60

    aput v6, v4, v5

    .line 282
    const/16 v5, 0x61

    aput v5, v4, v7

    .line 283
    const/4 v5, 0x2

    const/16 v6, 0x63

    aput v6, v4, v5

    .line 284
    const/4 v5, 0x3

    const/16 v6, 0x64

    aput v6, v4, v5

    .line 286
    const/4 v5, 0x4

    aput v8, v4, v5

    .line 287
    const/4 v5, 0x5

    const/16 v6, 0x14

    aput v6, v4, v5

    .line 288
    const/4 v5, 0x6

    const/16 v6, 0x15

    aput v6, v4, v5

    .line 289
    const/4 v5, 0x7

    const/16 v6, 0x16

    aput v6, v4, v5

    .line 291
    const/16 v5, 0x8

    const/16 v6, 0x67

    aput v6, v4, v5

    .line 292
    const/16 v5, 0x9

    const/16 v6, 0x66

    aput v6, v4, v5

    .line 293
    const/16 v5, 0xa

    const/16 v6, 0x6a

    aput v6, v4, v5

    .line 294
    const/16 v5, 0xb

    const/16 v6, 0x6b

    aput v6, v4, v5

    .line 296
    const/16 v5, 0xc

    const/16 v6, 0x6d

    aput v6, v4, v5

    .line 297
    const/16 v5, 0xd

    const/16 v6, 0x6c

    aput v6, v4, v5

    .line 299
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v5, v8, :cond_0

    .line 301
    iget-object v5, p0, Lcom/native/client/InputListener;->mInputManager:Landroid/hardware/input/InputManager;

    invoke-virtual {v5, p1}, Landroid/hardware/input/InputManager;->getInputDevice(I)Landroid/view/InputDevice;

    move-result-object v0

    .line 302
    .local v0, "device":Landroid/view/InputDevice;
    invoke-virtual {v0, v4}, Landroid/view/InputDevice;->hasKeys([I)[Z

    move-result-object v2

    move-object v3, v2

    .line 314
    .end local v0    # "device":Landroid/view/InputDevice;
    .end local v2    # "keySupported":[Z
    .local v3, "keySupported":[Z
    :goto_0
    return-object v3

    .line 308
    .end local v3    # "keySupported":[Z
    .restart local v2    # "keySupported":[Z
    :cond_0
    const/4 v1, 0x0

    .local v1, "i":I
    :goto_1
    array-length v5, v2

    if-ge v1, v5, :cond_1

    .line 310
    aput-boolean v7, v2, v1

    .line 308
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    move-object v3, v2

    .line 314
    .end local v2    # "keySupported":[Z
    .restart local v3    # "keySupported":[Z
    goto :goto_0
.end method

.method private logTouchDispatch(ILandroid/view/MotionEvent;Z)V
    .locals 4
    .param p1, "action"    # I
    .param p2, "event"    # Landroid/view/MotionEvent;
    .param p3, "nativeForwarded"    # Z

    .prologue
    const/4 v3, 0x3

    const/4 v2, 0x1

    .line 642
    invoke-static {}, Lcom/native/client/StartupDiagnostics;->isEnabled()Z

    move-result v1

    if-nez v1, :cond_1

    .line 664
    :cond_0
    :goto_0
    return-void

    .line 646
    :cond_1
    if-nez p1, :cond_2

    iget-boolean v1, p0, Lcom/native/client/InputListener;->mLoggedTouchDown:Z

    if-nez v1, :cond_2

    .line 647
    iput-boolean v2, p0, Lcom/native/client/InputListener;->mLoggedTouchDown:Z

    .line 648
    const-string v0, "ACTION_DOWN"

    .line 659
    .local v0, "actionName":Ljava/lang/String;
    :goto_1
    const-string v1, "TOUCH_INPUT"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "android="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", pointers="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 660
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", active="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    .line 661
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", nativeForwarded="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", surfaceState="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 663
    invoke-static {}, Lcom/native/client/ActivityGlView;->getSurfaceState()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 659
    invoke-static {v1, v2}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 649
    .end local v0    # "actionName":Ljava/lang/String;
    :cond_2
    const/4 v1, 0x2

    if-ne p1, v1, :cond_3

    iget-boolean v1, p0, Lcom/native/client/InputListener;->mLoggedTouchMove:Z

    if-nez v1, :cond_3

    .line 650
    iput-boolean v2, p0, Lcom/native/client/InputListener;->mLoggedTouchMove:Z

    .line 651
    const-string v0, "ACTION_MOVE"

    .restart local v0    # "actionName":Ljava/lang/String;
    goto :goto_1

    .line 652
    .end local v0    # "actionName":Ljava/lang/String;
    :cond_3
    if-eq p1, v2, :cond_4

    const/4 v1, 0x6

    if-eq p1, v1, :cond_4

    if-ne p1, v3, :cond_0

    :cond_4
    iget-boolean v1, p0, Lcom/native/client/InputListener;->mLoggedTouchFinish:Z

    if-nez v1, :cond_0

    .line 654
    iput-boolean v2, p0, Lcom/native/client/InputListener;->mLoggedTouchFinish:Z

    .line 655
    if-ne p1, v3, :cond_5

    const-string v0, "ACTION_CANCEL"

    .restart local v0    # "actionName":Ljava/lang/String;
    :goto_2
    goto :goto_1

    .end local v0    # "actionName":Ljava/lang/String;
    :cond_5
    const-string v0, "ACTION_UP"

    goto :goto_2
.end method

.method private static native nativeGamepadAxisEvent(IIFFF)V
.end method

.method private static native nativeGamepadButtonEvent(III)V
.end method

.method private static native nativeGamepadConnectEvent(I)V
.end method

.method private static native nativeGamepadDisconnectEvent(I)V
.end method

.method private static native nativePassAccelerometerChange(FFF)V
.end method

.method private static native nativePassGravityChange(FFF)V
.end method

.method private static native nativePassGyroscopeChange(FFFFFFF)V
.end method

.method private static native nativePassInput(IIIIII)V
.end method

.method private static native nativePassLongPressGesture(III)V
.end method

.method private static native nativePassPanGesture(IIIFFF)V
.end method

.method private static native nativePassPinchGesture(IFFIIII)V
.end method

.method private static native nativePassRotateGesture(IFFIIII)V
.end method

.method private static native nativePassSwipeGesture(II)V
.end method

.method private static native nativePassTapGesture(II)V
.end method

.method private static native nativeSetAccelerometerEnabled(Z)V
.end method

.method private static native nativeSetGamepadSupportedKey(IIZ)V
.end method

.method private static native nativeSetGyroscopeEnabled(Z)V
.end method

.method private setGamepadSupportedKeys(I)V
    .locals 12
    .param p1, "deviceId"    # I

    .prologue
    .line 202
    invoke-direct {p0, p1}, Lcom/native/client/InputListener;->getSupportedControllerActions(I)[Z

    move-result-object v6

    .line 203
    .local v6, "supportedKeys":[Z
    invoke-static {p1}, Landroid/view/InputDevice;->getDevice(I)Landroid/view/InputDevice;

    move-result-object v9

    invoke-virtual {v9}, Landroid/view/InputDevice;->getMotionRanges()Ljava/util/List;

    move-result-object v4

    .line 205
    .local v4, "motionRangesSupported":Ljava/util/List;, "Ljava/util/List<Landroid/view/InputDevice$MotionRange;>;"
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 207
    .local v7, "supportedThings":Ljava/util/HashMap;, "Ljava/util/HashMap<Ljava/lang/Integer;Ljava/lang/Boolean;>;"
    const/4 v0, 0x0

    .local v0, "i":I
    :goto_0
    const/16 v9, 0xe

    if-ge v0, v9, :cond_1

    .line 209
    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 210
    .local v2, "keyCode":Ljava/lang/Integer;
    packed-switch v0, :pswitch_data_0

    .line 231
    :goto_1
    array-length v9, v6

    if-ge v0, v9, :cond_0

    .line 233
    aget-boolean v9, v6, v0

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-virtual {v7, v2, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 212
    :pswitch_0
    const/16 v9, 0x60

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 213
    :pswitch_1
    const/16 v9, 0x61

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 214
    :pswitch_2
    const/16 v9, 0x63

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 215
    :pswitch_3
    const/16 v9, 0x64

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 217
    :pswitch_4
    const/16 v9, 0x13

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 218
    :pswitch_5
    const/16 v9, 0x14

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 219
    :pswitch_6
    const/16 v9, 0x15

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 220
    :pswitch_7
    const/16 v9, 0x16

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 222
    :pswitch_8
    const/16 v9, 0x67

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 223
    :pswitch_9
    const/16 v9, 0x66

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 224
    :pswitch_a
    const/16 v9, 0x6a

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 225
    :pswitch_b
    const/16 v9, 0x6b

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 227
    :pswitch_c
    const/16 v9, 0x6d

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 228
    :pswitch_d
    const/16 v9, 0x6c

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 237
    :cond_0
    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-virtual {v7, v2, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 241
    .end local v2    # "keyCode":Ljava/lang/Integer;
    :cond_1
    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    const/4 v9, 0x1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    const/16 v9, 0xb

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    const/16 v9, 0xe

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    const/16 v9, 0x17

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    const/16 v9, 0x16

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    const/16 v9, 0x11

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    const/16 v9, 0x12

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    const/16 v9, 0xf

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    const/16 v9, 0x10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/InputDevice$MotionRange;

    .line 258
    .local v3, "motionRange":Landroid/view/InputDevice$MotionRange;
    invoke-virtual {v3}, Landroid/view/InputDevice$MotionRange;->getAxis()I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v11, 0x1

    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v7, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 261
    .end local v3    # "motionRange":Landroid/view/InputDevice$MotionRange;
    :cond_2
    invoke-virtual {v7}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 262
    .local v1, "it":Ljava/util/Iterator;
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    .line 264
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .line 266
    .local v5, "pairs":Ljava/util/Map$Entry;
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 267
    .restart local v2    # "keyCode":Ljava/lang/Integer;
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    .line 269
    .local v8, "supportsKeyCode":Ljava/lang/Boolean;
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-static {p1, v9, v10}, Lcom/native/client/InputListener;->nativeSetGamepadSupportedKey(IIZ)V

    .line 271
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_4

    .line 273
    .end local v2    # "keyCode":Ljava/lang/Integer;
    .end local v5    # "pairs":Ljava/util/Map$Entry;
    .end local v8    # "supportsKeyCode":Ljava/lang/Boolean;
    :cond_3
    return-void

    .line 210
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_8
        :pswitch_9
        :pswitch_a
        :pswitch_b
        :pswitch_c
        :pswitch_d
    .end packed-switch
.end method

.method private setupControllerInput(Landroid/view/SurfaceView;)V
    .locals 4
    .param p1, "surfaceView"    # Landroid/view/SurfaceView;

    .prologue
    .line 320
    iget-object v0, p0, Lcom/native/client/InputListener;->mDefaultHandler:Landroid/os/Handler;

    const/16 v1, 0x65

    const-wide/16 v2, 0xbb8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 323
    new-instance v0, Lcom/native/client/InputListener$1;

    invoke-direct {v0, p0}, Lcom/native/client/InputListener$1;-><init>(Lcom/native/client/InputListener;)V

    invoke-virtual {p1, v0}, Landroid/view/SurfaceView;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 387
    new-instance v0, Lcom/native/client/InputListener$2;

    invoke-direct {v0, p0}, Lcom/native/client/InputListener$2;-><init>(Lcom/native/client/InputListener;)V

    invoke-virtual {p1, v0}, Landroid/view/SurfaceView;->setOnGenericMotionListener(Landroid/view/View$OnGenericMotionListener;)V

    .line 496
    return-void
.end method


# virtual methods
.method public OnRotation(Lcom/native/client/RotationGestureDetector;)V
    .locals 9
    .param p1, "rotationDetector"    # Lcom/native/client/RotationGestureDetector;

    .prologue
    .line 799
    invoke-virtual {p1}, Lcom/native/client/RotationGestureDetector;->getAngle()F

    move-result v1

    .line 800
    .local v1, "angle":F
    invoke-virtual {p1}, Lcom/native/client/RotationGestureDetector;->getState()I

    move-result v0

    .line 801
    .local v0, "state":I
    invoke-virtual {p1}, Lcom/native/client/RotationGestureDetector;->getPoint1()Landroid/graphics/Point;

    move-result-object v7

    .line 802
    .local v7, "point1":Landroid/graphics/Point;
    invoke-virtual {p1}, Lcom/native/client/RotationGestureDetector;->getPoint2()Landroid/graphics/Point;

    move-result-object v8

    .line 804
    .local v8, "point2":Landroid/graphics/Point;
    const/4 v2, 0x0

    iget v3, v7, Landroid/graphics/Point;->x:I

    iget v4, v7, Landroid/graphics/Point;->y:I

    iget v5, v8, Landroid/graphics/Point;->x:I

    iget v6, v8, Landroid/graphics/Point;->y:I

    invoke-static/range {v0 .. v6}, Lcom/native/client/InputListener;->nativePassRotateGesture(IFFIIII)V

    .line 806
    return-void
.end method

.method public OnScale(Lcom/native/client/ScaleGestureDetector;)V
    .locals 10
    .param p1, "scaleDetector"    # Lcom/native/client/ScaleGestureDetector;

    .prologue
    .line 810
    invoke-virtual {p1}, Lcom/native/client/ScaleGestureDetector;->getPoint1()Landroid/graphics/Point;

    move-result-object v7

    .line 811
    .local v7, "point1":Landroid/graphics/Point;
    invoke-virtual {p1}, Lcom/native/client/ScaleGestureDetector;->getPoint2()Landroid/graphics/Point;

    move-result-object v8

    .line 812
    .local v8, "point2":Landroid/graphics/Point;
    invoke-virtual {p1}, Lcom/native/client/ScaleGestureDetector;->getScale()F

    move-result v1

    .line 813
    .local v1, "scale":F
    invoke-virtual {p1}, Lcom/native/client/ScaleGestureDetector;->getState()I

    move-result v0

    .line 814
    .local v0, "state":I
    const/4 v2, 0x0

    iget v3, v7, Landroid/graphics/Point;->x:I

    int-to-float v3, v3

    iget v4, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v3, v4

    float-to-int v3, v3

    iget v4, v7, Landroid/graphics/Point;->y:I

    int-to-float v4, v4

    iget v5, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v4, v5

    float-to-int v4, v4

    iget v5, v8, Landroid/graphics/Point;->x:I

    int-to-float v5, v5

    iget v6, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v5, v5

    iget v6, v8, Landroid/graphics/Point;->y:I

    int-to-float v6, v6

    iget v9, p0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v6, v9

    float-to-int v6, v6

    invoke-static/range {v0 .. v6}, Lcom/native/client/InputListener;->nativePassPinchGesture(IFFIIII)V

    .line 816
    return-void
.end method

.method public onAccuracyChanged(Landroid/hardware/Sensor;I)V
    .locals 0
    .param p1, "sensor"    # Landroid/hardware/Sensor;
    .param p2, "accuracy"    # I

    .prologue
    .line 883
    return-void
.end method

.method public onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 14
    .param p1, "event"    # Landroid/hardware/SensorEvent;

    .prologue
    const v6, 0x3f4ccccd    # 0.8f

    const v3, 0x3e4ccccc    # 0.19999999f

    const/4 v5, 0x2

    const/4 v4, 0x0

    const/4 v13, 0x1

    .line 839
    iget-object v0, p0, Lcom/native/client/InputListener;->mActivityGlViewRef:Lcom/native/client/ActivityGlView;

    invoke-virtual {v0}, Lcom/native/client/ActivityGlView;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v8

    .line 840
    .local v8, "display":Landroid/view/Display;
    invoke-virtual {v8}, Landroid/view/Display;->getRotation()I

    move-result v11

    .line 842
    .local v11, "rotationOrientation":I
    iget-object v0, p1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    invoke-virtual {v0}, Landroid/hardware/Sensor;->getType()I

    move-result v0

    const/16 v1, 0xb

    if-ne v0, v1, :cond_1

    .line 844
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    invoke-static {v11, v0}, Lcom/native/client/InputListener;->adjustAccelOrientation(I[F)[F

    move-result-object v12

    .line 846
    .local v12, "values_trans":[F
    iget-object v0, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    invoke-static {v0, v12}, Landroid/hardware/SensorManager;->getQuaternionFromVector([F[F)V

    .line 847
    iget-object v0, p0, Lcom/native/client/InputListener;->rotationMatrix:[F

    iget-object v1, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    invoke-static {v0, v1}, Landroid/hardware/SensorManager;->getRotationMatrixFromVector([F[F)V

    .line 848
    iget-object v0, p0, Lcom/native/client/InputListener;->rotationMatrix:[F

    iget-object v1, p0, Lcom/native/client/InputListener;->eulerAnglesVector:[F

    invoke-static {v0, v1}, Landroid/hardware/SensorManager;->getOrientation([F[F)[F

    .line 851
    iget-object v0, p0, Lcom/native/client/InputListener;->eulerAnglesVector:[F

    aget v0, v0, v4

    iget-object v1, p0, Lcom/native/client/InputListener;->eulerAnglesVector:[F

    aget v1, v1, v13

    iget-object v2, p0, Lcom/native/client/InputListener;->eulerAnglesVector:[F

    aget v2, v2, v5

    iget-object v3, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    aget v3, v3, v4

    iget-object v4, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    aget v4, v4, v5

    iget-object v5, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    const/4 v6, 0x3

    aget v5, v5, v6

    iget-object v6, p0, Lcom/native/client/InputListener;->rotationQuaternion:[F

    aget v6, v6, v13

    invoke-static/range {v0 .. v6}, Lcom/native/client/InputListener;->nativePassGyroscopeChange(FFFFFFF)V

    .line 879
    .end local v12    # "values_trans":[F
    :cond_0
    :goto_0
    return-void

    .line 853
    :cond_1
    iget-object v0, p1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    invoke-virtual {v0}, Landroid/hardware/Sensor;->getType()I

    move-result v0

    if-ne v0, v13, :cond_0

    .line 860
    const v7, 0x3f4ccccd    # 0.8f

    .line 863
    .local v7, "alpha":F
    iget-object v0, p0, Lcom/native/client/InputListener;->gravity:[F

    iget-object v1, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v1, v1, v4

    mul-float/2addr v1, v6

    iget-object v2, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v2, v2, v4

    mul-float/2addr v2, v3

    add-float/2addr v1, v2

    aput v1, v0, v4

    .line 864
    iget-object v0, p0, Lcom/native/client/InputListener;->gravity:[F

    iget-object v1, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v1, v1, v13

    mul-float/2addr v1, v6

    iget-object v2, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v2, v2, v13

    mul-float/2addr v2, v3

    add-float/2addr v1, v2

    aput v1, v0, v13

    .line 865
    iget-object v0, p0, Lcom/native/client/InputListener;->gravity:[F

    iget-object v1, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v1, v1, v5

    mul-float/2addr v1, v6

    iget-object v2, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v2, v2, v5

    mul-float/2addr v2, v3

    add-float/2addr v1, v2

    aput v1, v0, v5

    .line 868
    iget-object v0, p0, Lcom/native/client/InputListener;->linear_acceleration:[F

    iget-object v1, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v1, v1, v4

    iget-object v2, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v2, v2, v4

    sub-float/2addr v1, v2

    aput v1, v0, v4

    .line 869
    iget-object v0, p0, Lcom/native/client/InputListener;->linear_acceleration:[F

    iget-object v1, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v1, v1, v13

    iget-object v2, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v2, v2, v13

    sub-float/2addr v1, v2

    aput v1, v0, v13

    .line 870
    iget-object v0, p0, Lcom/native/client/InputListener;->linear_acceleration:[F

    iget-object v1, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v1, v1, v5

    iget-object v2, p0, Lcom/native/client/InputListener;->gravity:[F

    aget v2, v2, v5

    sub-float/2addr v1, v2

    aput v1, v0, v5

    .line 872
    iget-object v0, p0, Lcom/native/client/InputListener;->linear_acceleration:[F

    invoke-static {v11, v0}, Lcom/native/client/InputListener;->adjustAccelOrientation(I[F)[F

    move-result-object v10

    .line 873
    .local v10, "linear_acceleration_trans":[F
    iget-object v0, p0, Lcom/native/client/InputListener;->gravity:[F

    invoke-static {v11, v0}, Lcom/native/client/InputListener;->adjustAccelOrientation(I[F)[F

    move-result-object v9

    .line 876
    .local v9, "gravity_trans":[F
    aget v0, v10, v13

    neg-float v0, v0

    aget v1, v10, v5

    aget v2, v10, v4

    invoke-static {v0, v1, v2}, Lcom/native/client/InputListener;->nativePassAccelerometerChange(FFF)V

    .line 877
    aget v0, v9, v13

    neg-float v0, v0

    aget v1, v9, v5

    neg-float v1, v1

    aget v2, v9, v4

    invoke-static {v0, v1, v2}, Lcom/native/client/InputListener;->nativePassGravityChange(FFF)V

    goto/16 :goto_0
.end method

.method public onSwipeBottom()V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 786
    invoke-static {v0, v0}, Lcom/native/client/InputListener;->nativePassSwipeGesture(II)V

    .line 787
    return-void
.end method

.method public onSwipeLeft()V
    .locals 2

    .prologue
    .line 790
    const/4 v0, 0x2

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/InputListener;->nativePassSwipeGesture(II)V

    .line 791
    return-void
.end method

.method public onSwipeRight()V
    .locals 2

    .prologue
    .line 782
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/InputListener;->nativePassSwipeGesture(II)V

    .line 783
    return-void
.end method

.method public onSwipeTop()V
    .locals 2

    .prologue
    .line 794
    const/4 v0, 0x3

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/native/client/InputListener;->nativePassSwipeGesture(II)V

    .line 795
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 28
    .param p1, "view"    # Landroid/view/View;
    .param p2, "event"    # Landroid/view/MotionEvent;

    .prologue
    .line 499
    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/native/client/InputListener;->mHasTouchscreen:Z

    if-nez v5, :cond_0

    .line 500
    const/4 v5, 0x0

    .line 638
    :goto_0
    return v5

    .line 503
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v25

    .line 506
    .local v25, "pointerIndex":I
    move-object/from16 v0, p2

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v24

    .line 509
    .local v24, "pointerId":I
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v20

    .line 510
    .local v20, "maskedAction":I
    const/16 v22, 0x0

    .line 512
    .local v22, "nativeInputForwarded":Z
    packed-switch v20, :pswitch_data_0

    .line 589
    :cond_1
    :goto_1
    :pswitch_0
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 591
    .local v15, "idsToRemove":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    move-result v27

    .local v27, "size":I
    const/4 v14, 0x0

    .local v14, "i":I
    :goto_2
    move/from16 v0, v27

    if-ge v14, v0, :cond_d

    .line 592
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5, v14}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    .line 593
    .local v4, "touchId":I
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5, v14}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lcom/native/client/InputListener$TouchInfo;

    .line 594
    .local v23, "point":Lcom/native/client/InputListener$TouchInfo;
    const/16 v26, 0x1

    .line 596
    .local v26, "processEvent":Z
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getEventType()I

    move-result v5

    const/4 v6, 0x2

    if-ne v5, v6, :cond_a

    .line 597
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v15, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 609
    :cond_2
    :goto_3
    if-eqz v26, :cond_c

    .line 610
    invoke-static {}, Lcom/native/client/ActivityGlView;->getSurfaceState()I

    move-result v5

    const/4 v6, 0x2

    if-ne v5, v6, :cond_c

    .line 611
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v5}, Landroid/view/SurfaceView;->getWidth()I

    move-result v5

    int-to-float v5, v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v8, v5

    .line 612
    .local v8, "width":I
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mSurfaceView:Landroid/view/SurfaceView;

    invoke-virtual {v5}, Landroid/view/SurfaceView;->getHeight()I

    move-result v5

    int-to-float v5, v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v9, v5

    .line 614
    .local v9, "height":I
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v5

    move-object/from16 v0, v23

    iput v5, v0, Lcom/native/client/InputListener$TouchInfo;->lastX:I

    .line 615
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v5

    move-object/from16 v0, v23

    iput v5, v0, Lcom/native/client/InputListener$TouchInfo;->lastY:I

    .line 617
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v5

    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v6

    .line 618
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getEventType()I

    move-result v7

    .line 617
    invoke-static/range {v4 .. v9}, Lcom/native/client/InputListener;->nativePassInput(IIIIII)V

    .line 619
    const/16 v22, 0x1

    .line 591
    .end local v8    # "width":I
    .end local v9    # "height":I
    :cond_3
    :goto_4
    add-int/lit8 v14, v14, 0x1

    goto :goto_2

    .line 516
    .end local v4    # "touchId":I
    .end local v14    # "i":I
    .end local v15    # "idsToRemove":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    .end local v23    # "point":Lcom/native/client/InputListener$TouchInfo;
    .end local v26    # "processEvent":Z
    .end local v27    # "size":I
    :pswitch_1
    new-instance v16, Lcom/native/client/InputListener$TouchInfo;

    move-object/from16 v0, v16

    move-object/from16 v1, p0

    invoke-direct {v0, v1}, Lcom/native/client/InputListener$TouchInfo;-><init>(Lcom/native/client/InputListener;)V

    .line 517
    .local v16, "info":Lcom/native/client/InputListener$TouchInfo;
    move-object/from16 v0, p2

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v5, v5

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setX(I)V

    .line 518
    move-object/from16 v0, p2

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v5, v5

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setY(I)V

    .line 519
    const/4 v5, 0x0

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setEventType(I)V

    .line 520
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    move/from16 v0, v24

    move-object/from16 v1, v16

    invoke-virtual {v5, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_1

    .line 525
    .end local v16    # "info":Lcom/native/client/InputListener$TouchInfo;
    :pswitch_2
    const/16 v18, 0x0

    .local v18, "j":I
    :goto_5
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    move-result v5

    move/from16 v0, v18

    if-ge v0, v5, :cond_1

    .line 527
    :try_start_0
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    move/from16 v0, v18

    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    .line 528
    .restart local v4    # "touchId":I
    move-object/from16 v0, p2

    invoke-virtual {v0, v4}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v21

    .line 530
    .local v21, "movePointerIndex":I
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/native/client/InputListener$TouchInfo;

    .line 531
    .restart local v16    # "info":Lcom/native/client/InputListener$TouchInfo;
    move-object/from16 v0, p2

    move/from16 v1, v21

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v5, v5

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setX(I)V

    .line 532
    move-object/from16 v0, p2

    move/from16 v1, v21

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v5, v5

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setY(I)V

    .line 533
    const/4 v5, 0x1

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setEventType(I)V

    .line 535
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    if-ne v4, v5, :cond_4

    .line 536
    const/4 v5, 0x1

    invoke-virtual/range {v16 .. v16}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v6

    invoke-virtual/range {v16 .. v16}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v7

    invoke-static {v5, v6, v7}, Lcom/native/client/InputListener;->nativePassLongPressGesture(III)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 525
    .end local v4    # "touchId":I
    .end local v16    # "info":Lcom/native/client/InputListener$TouchInfo;
    .end local v21    # "movePointerIndex":I
    :cond_4
    :goto_6
    add-int/lit8 v18, v18, 0x1

    goto :goto_5

    .line 545
    .end local v18    # "j":I
    :pswitch_3
    const/4 v14, 0x0

    .restart local v14    # "i":I
    :goto_7
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    move-result v5

    if-ge v14, v5, :cond_6

    .line 546
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5, v14}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v11

    .line 547
    .local v11, "canceledPointerId":I
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual {v5, v14}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/native/client/InputListener$TouchInfo;

    .line 548
    .local v10, "canceledInfo":Lcom/native/client/InputListener$TouchInfo;
    if-eqz v10, :cond_5

    .line 549
    const/4 v5, 0x2

    invoke-virtual {v10, v5}, Lcom/native/client/InputListener$TouchInfo;->setEventType(I)V

    .line 550
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    if-ne v11, v5, :cond_5

    .line 551
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    const/4 v6, -0x1

    iput v6, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    .line 552
    const/4 v5, 0x2

    invoke-virtual {v10}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v6

    invoke-virtual {v10}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v7

    invoke-static {v5, v6, v7}, Lcom/native/client/InputListener;->nativePassLongPressGesture(III)V

    .line 545
    :cond_5
    add-int/lit8 v14, v14, 0x1

    goto :goto_7

    .line 556
    .end local v10    # "canceledInfo":Lcom/native/client/InputListener$TouchInfo;
    .end local v11    # "canceledPointerId":I
    :cond_6
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    const/4 v6, -0x1

    if-eq v5, v6, :cond_1

    .line 557
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    invoke-virtual {v5}, Lcom/native/client/InputListener$GestureListener;->endPanGesture()V

    goto/16 :goto_1

    .line 564
    .end local v14    # "i":I
    :pswitch_4
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    move/from16 v0, v24

    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/native/client/InputListener$TouchInfo;

    .line 566
    .restart local v16    # "info":Lcom/native/client/InputListener$TouchInfo;
    invoke-static {}, Lcom/native/client/AndroidAppSettings;->EnableInputListenerActivePointerNullFix()Z

    move-result v5

    if-eqz v5, :cond_8

    if-nez v16, :cond_8

    .line 568
    move-object/from16 v0, p2

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v12, v5

    .line 569
    .local v12, "ex":I
    move-object/from16 v0, p2

    move/from16 v1, v25

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    move-object/from16 v0, p0

    iget v6, v0, Lcom/native/client/InputListener;->mDisplayDensity:F

    div-float/2addr v5, v6

    float-to-int v13, v5

    .line 570
    .local v13, "ey":I
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    move/from16 v0, v24

    if-ne v0, v5, :cond_7

    .line 571
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    const/4 v6, -0x1

    iput v6, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    .line 572
    const/4 v5, 0x2

    invoke-static {v5, v12, v13}, Lcom/native/client/InputListener;->nativePassLongPressGesture(III)V

    goto/16 :goto_1

    .line 573
    :cond_7
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    move/from16 v0, v24

    if-ne v0, v5, :cond_1

    .line 574
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    invoke-virtual {v5}, Lcom/native/client/InputListener$GestureListener;->endPanGesture()V

    goto/16 :goto_1

    .line 577
    .end local v12    # "ex":I
    .end local v13    # "ey":I
    :cond_8
    const/4 v5, 0x2

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/native/client/InputListener$TouchInfo;->setEventType(I)V

    .line 578
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    move/from16 v0, v24

    if-ne v0, v5, :cond_9

    .line 579
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    const/4 v6, -0x1

    iput v6, v5, Lcom/native/client/InputListener$GestureListener;->longPressEventId:I

    .line 580
    const/4 v5, 0x2

    invoke-virtual/range {v16 .. v16}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v6

    invoke-virtual/range {v16 .. v16}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v7

    invoke-static {v5, v6, v7}, Lcom/native/client/InputListener;->nativePassLongPressGesture(III)V

    goto/16 :goto_1

    .line 581
    :cond_9
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    iget v5, v5, Lcom/native/client/InputListener$GestureListener;->panEventId:I

    move/from16 v0, v24

    if-ne v0, v5, :cond_1

    .line 582
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureListener:Lcom/native/client/InputListener$GestureListener;

    invoke-virtual {v5}, Lcom/native/client/InputListener$GestureListener;->endPanGesture()V

    goto/16 :goto_1

    .line 598
    .end local v16    # "info":Lcom/native/client/InputListener$TouchInfo;
    .restart local v4    # "touchId":I
    .restart local v14    # "i":I
    .restart local v15    # "idsToRemove":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    .restart local v23    # "point":Lcom/native/client/InputListener$TouchInfo;
    .restart local v26    # "processEvent":Z
    .restart local v27    # "size":I
    :cond_a
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getEventType()I

    move-result v5

    move-object/from16 v0, v23

    iget v6, v0, Lcom/native/client/InputListener$TouchInfo;->lastEventType:I

    if-ne v5, v6, :cond_b

    .line 599
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v5

    move-object/from16 v0, v23

    iget v6, v0, Lcom/native/client/InputListener$TouchInfo;->lastX:I

    if-ne v5, v6, :cond_2

    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v5

    move-object/from16 v0, v23

    iget v6, v0, Lcom/native/client/InputListener$TouchInfo;->lastY:I

    if-ne v5, v6, :cond_2

    .line 601
    const/16 v26, 0x0

    goto/16 :goto_3

    .line 603
    :cond_b
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getEventType()I

    move-result v5

    const/4 v6, 0x1

    if-ne v5, v6, :cond_2

    move-object/from16 v0, v23

    iget v5, v0, Lcom/native/client/InputListener$TouchInfo;->lastEventType:I

    if-nez v5, :cond_2

    .line 604
    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getX()I

    move-result v5

    move-object/from16 v0, v23

    iget v6, v0, Lcom/native/client/InputListener$TouchInfo;->lastX:I

    if-ne v5, v6, :cond_2

    invoke-virtual/range {v23 .. v23}, Lcom/native/client/InputListener$TouchInfo;->getY()I

    move-result v5

    move-object/from16 v0, v23

    iget v6, v0, Lcom/native/client/InputListener$TouchInfo;->lastY:I

    if-ne v5, v6, :cond_2

    .line 605
    const/16 v26, 0x0

    goto/16 :goto_3

    .line 620
    :cond_c
    invoke-static {}, Lcom/native/client/ActivityGlView;->getSurfaceState()I

    move-result v5

    const/4 v6, 0x2

    if-eq v5, v6, :cond_3

    .line 621
    const-string v5, "InputListener"

    const-string v6, "nativePassInput not ready or already passed event"

    invoke-static {v5, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_4

    .line 626
    .end local v4    # "touchId":I
    .end local v23    # "point":Lcom/native/client/InputListener$TouchInfo;
    .end local v26    # "processEvent":Z
    :cond_d
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v17

    .local v17, "iter":Ljava/util/Iterator;, "Ljava/util/Iterator<Ljava/lang/Integer;>;"
    :goto_8
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_e

    .line 627
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Ljava/lang/Integer;

    .line 628
    .local v19, "key":Ljava/lang/Integer;
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mActivePointers:Landroid/util/SparseArray;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/util/SparseArray;->remove(I)V

    goto :goto_8

    .line 631
    .end local v19    # "key":Ljava/lang/Integer;
    :cond_e
    move-object/from16 v0, p0

    move/from16 v1, v20

    move-object/from16 v2, p2

    move/from16 v3, v22

    invoke-direct {v0, v1, v2, v3}, Lcom/native/client/InputListener;->logTouchDispatch(ILandroid/view/MotionEvent;Z)V

    .line 634
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mScaleDetector:Lcom/native/client/ScaleGestureDetector;

    move-object/from16 v0, p2

    invoke-virtual {v5, v0}, Lcom/native/client/ScaleGestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 635
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mGestureDetector:Landroid/view/GestureDetector;

    move-object/from16 v0, p2

    invoke-virtual {v5, v0}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 636
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/native/client/InputListener;->mRotationDetector:Lcom/native/client/RotationGestureDetector;

    move-object/from16 v0, p2

    invoke-virtual {v5, v0}, Lcom/native/client/RotationGestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 638
    const/4 v5, 0x1

    goto/16 :goto_0

    .line 538
    .end local v14    # "i":I
    .end local v15    # "idsToRemove":Ljava/util/List;, "Ljava/util/List<Ljava/lang/Integer;>;"
    .end local v17    # "iter":Ljava/util/Iterator;, "Ljava/util/Iterator<Ljava/lang/Integer;>;"
    .end local v27    # "size":I
    .restart local v18    # "j":I
    :catch_0
    move-exception v5

    goto/16 :goto_6

    .line 512
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_4
        :pswitch_2
        :pswitch_3
        :pswitch_0
        :pswitch_1
        :pswitch_4
    .end packed-switch
.end method

.method public startControllerListening()V
    .locals 4

    .prologue
    .line 165
    iget-object v0, p0, Lcom/native/client/InputListener;->mDefaultHandler:Landroid/os/Handler;

    const/16 v1, 0x65

    const-wide/16 v2, 0xbb8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 167
    return-void
.end method

.method public startSensorListening(Z)V
    .locals 3
    .param p1, "userRequested"    # Z

    .prologue
    const/4 v2, 0x1

    .line 171
    iget-boolean v0, p0, Lcom/native/client/InputListener;->mUserRequested:Z

    if-nez v0, :cond_0

    .line 173
    iput-boolean p1, p0, Lcom/native/client/InputListener;->mUserRequested:Z

    .line 176
    :cond_0
    iget-boolean v0, p0, Lcom/native/client/InputListener;->mUserRequested:Z

    if-eqz v0, :cond_1

    .line 178
    iget-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    iget-object v1, p0, Lcom/native/client/InputListener;->mGyroscope:Landroid/hardware/Sensor;

    invoke-virtual {v0, p0, v1, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    .line 179
    iget-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    iget-object v1, p0, Lcom/native/client/InputListener;->mAccelerometer:Landroid/hardware/Sensor;

    invoke-virtual {v0, p0, v1, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    .line 181
    :cond_1
    return-void
.end method

.method public stopControllerListening()V
    .locals 4

    .prologue
    .line 159
    iget-object v0, p0, Lcom/native/client/InputListener;->mDefaultHandler:Landroid/os/Handler;

    const/16 v1, 0xc9

    const-wide/16 v2, 0xbb8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 161
    return-void
.end method

.method public stopSensorListening()V
    .locals 1

    .prologue
    .line 154
    iget-object v0, p0, Lcom/native/client/InputListener;->mSensorManager:Landroid/hardware/SensorManager;

    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 155
    return-void
.end method
