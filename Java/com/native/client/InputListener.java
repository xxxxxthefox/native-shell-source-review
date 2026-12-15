package com.native.client;

import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.GestureDetector;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class InputListener implements View.OnTouchListener, RotationGestureDetector.OnRotationGestureListener, ScaleGestureDetector.OnScaleGestureListener, SensorEventListener {
    private static final long CHECK_ELAPSED_TIME = 3000;
    private static final int MESSAGE_STOP = 201;
    private static final int MESSAGE_TEST_FOR_DISCONNECT = 101;
    private Sensor mAccelerometer;
    private ActivityGlView mActivityGlViewRef;
    private float mDisplayDensity;
    private GestureDetector mGestureDetector;
    private GestureListener mGestureListener;
    private Sensor mGyroscope;
    private boolean mHasTouchscreen;
    private InputManager mInputManager;
    private boolean mLoggedTouchDown;
    private boolean mLoggedTouchFinish;
    private boolean mLoggedTouchMove;
    private RotationGestureDetector mRotationDetector;
    private ScaleGestureDetector mScaleDetector;
    private SensorManager mSensorManager;
    private SurfaceView mSurfaceView;
    private SparseArray<TouchInfo> mActivePointers = new SparseArray<>();
    private boolean mUserRequested = false;
    private final float[] rotationQuaternion = new float[4];
    private final float[] rotationMatrix = new float[9];
    private final float[] eulerAnglesVector = new float[3];
    private final float[] gravity = new float[3];
    private final float[] linear_acceleration = new float[3];
    private final SparseArray mDevices = new SparseArray();
    private final Handler mDefaultHandler = new PollingMessageHandler(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeGamepadAxisEvent(int i, int i2, float f, float f2, float f3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeGamepadButtonEvent(int i, int i2, int i3);

    private static native void nativeGamepadConnectEvent(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeGamepadDisconnectEvent(int i);

    private static native void nativePassAccelerometerChange(float f, float f2, float f3);

    private static native void nativePassGravityChange(float f, float f2, float f3);

    private static native void nativePassGyroscopeChange(float f, float f2, float f3, float f4, float f5, float f6, float f7);

    private static native void nativePassInput(int i, int i2, int i3, int i4, int i5, int i6);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativePassLongPressGesture(int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativePassPanGesture(int i, int i2, int i3, float f, float f2, float f3);

    private static native void nativePassPinchGesture(int i, float f, float f2, int i2, int i3, int i4, int i5);

    private static native void nativePassRotateGesture(int i, float f, float f2, int i2, int i3, int i4, int i5);

    private static native void nativePassSwipeGesture(int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativePassTapGesture(int i, int i2);

    private static native void nativeSetAccelerometerEnabled(boolean z);

    private static native void nativeSetGamepadSupportedKey(int i, int i2, boolean z);

    private static native void nativeSetGyroscopeEnabled(boolean z);

    class TouchInfo {
        private int eventType;
        int lastEventType;
        int lastX;
        int lastY;
        private int x;
        private int y;

        TouchInfo() {
        }

        public int getX() {
            return this.x;
        }

        public void setX(int X) {
            this.lastX = this.x;
            this.x = X;
        }

        public int getY() {
            return this.y;
        }

        public void setY(int Y) {
            this.lastY = this.y;
            this.y = Y;
        }

        public int getEventType() {
            return this.eventType;
        }

        public void setEventType(int newEventType) {
            this.lastEventType = this.eventType;
            this.eventType = newEventType;
        }
    }

    public InputListener(ActivityGlView glView, SurfaceView surfaceView) {
        this.mSurfaceView = null;
        this.mDisplayDensity = 0.0f;
        this.mHasTouchscreen = true;
        this.mGestureDetector = null;
        this.mGestureListener = null;
        this.mRotationDetector = null;
        this.mScaleDetector = null;
        this.mSensorManager = null;
        this.mAccelerometer = null;
        this.mGyroscope = null;
        this.mSurfaceView = surfaceView;
        this.mActivityGlViewRef = glView;
        this.mDisplayDensity = glView.getResources().getDisplayMetrics().density;
        this.mHasTouchscreen = glView.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        if (this.mHasTouchscreen) {
            this.mGestureListener = new GestureListener();
            this.mGestureDetector = new GestureDetector(glView, this.mGestureListener);
            this.mRotationDetector = new RotationGestureDetector(this);
            this.mScaleDetector = new ScaleGestureDetector(this);
        }
        setupControllerInput(surfaceView);
        this.mSensorManager = (SensorManager) glView.getBaseContext().getSystemService("sensor");
        if (Build.VERSION.SDK_INT >= 19) {
            this.mInputManager = (InputManager) glView.getBaseContext().getSystemService("input");
        }
        this.mAccelerometer = this.mSensorManager.getDefaultSensor(1);
        this.mGyroscope = this.mSensorManager.getDefaultSensor(11);
        if (this.mGyroscope != null) {
            nativeSetGyroscopeEnabled(true);
        }
        if (this.mAccelerometer != null) {
            nativeSetAccelerometerEnabled(true);
        }
    }

    public void stopSensorListening() {
        this.mSensorManager.unregisterListener(this);
    }

    public void stopControllerListening() {
        this.mDefaultHandler.sendEmptyMessageDelayed(MESSAGE_STOP, CHECK_ELAPSED_TIME);
    }

    public void startControllerListening() {
        this.mDefaultHandler.sendEmptyMessageDelayed(101, CHECK_ELAPSED_TIME);
    }

    public void startSensorListening(boolean userRequested) {
        if (!this.mUserRequested) {
            this.mUserRequested = userRequested;
        }
        if (this.mUserRequested) {
            this.mSensorManager.registerListener(this, this.mGyroscope, 1);
            this.mSensorManager.registerListener(this, this.mAccelerometer, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForControllerConnection(int deviceId) {
        long[] timeArray = (long[]) this.mDevices.get(deviceId);
        if (timeArray == null) {
            timeArray = new long[1];
            this.mDevices.put(deviceId, timeArray);
            setGamepadSupportedKeys(deviceId);
            nativeGamepadConnectEvent(deviceId);
        }
        long time = SystemClock.elapsedRealtime();
        timeArray[0] = time;
    }

    private void setGamepadSupportedKeys(int deviceId) {
        boolean[] supportedKeys = getSupportedControllerActions(deviceId);
        List<InputDevice.MotionRange> motionRangesSupported = InputDevice.getDevice(deviceId).getMotionRanges();
        HashMap<Integer, Boolean> supportedThings = new HashMap<>();
        for (int i = 0; i < 14; i++) {
            int keyCode = 0;
            switch (i) {
                case 0:
                    keyCode = 96;
                    break;
                case 1:
                    keyCode = 97;
                    break;
                case 2:
                    keyCode = 99;
                    break;
                case 3:
                    keyCode = 100;
                    break;
                case 4:
                    keyCode = 19;
                    break;
                case 5:
                    keyCode = 20;
                    break;
                case 6:
                    keyCode = 21;
                    break;
                case 7:
                    keyCode = 22;
                    break;
                case 8:
                    keyCode = 103;
                    break;
                case 9:
                    keyCode = 102;
                    break;
                case 10:
                    keyCode = 106;
                    break;
                case 11:
                    keyCode = 107;
                    break;
                case 12:
                    keyCode = 109;
                    break;
                case 13:
                    keyCode = 108;
                    break;
            }
            if (i < supportedKeys.length) {
                supportedThings.put(keyCode, Boolean.valueOf(supportedKeys[i]));
            } else {
                supportedThings.put(keyCode, false);
            }
        }
        supportedThings.put(0, false);
        supportedThings.put(1, false);
        supportedThings.put(11, false);
        supportedThings.put(14, false);
        supportedThings.put(23, false);
        supportedThings.put(22, false);
        supportedThings.put(17, false);
        supportedThings.put(18, false);
        supportedThings.put(15, false);
        supportedThings.put(16, false);
        for (InputDevice.MotionRange motionRange : motionRangesSupported) {
            supportedThings.put(Integer.valueOf(motionRange.getAxis()), true);
        }
        Iterator<Map.Entry<Integer, Boolean>> it = supportedThings.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Boolean> next = it.next();
            Integer keyCode2 = next.getKey();
            Boolean supportsKeyCode = next.getValue();
            nativeSetGamepadSupportedKey(deviceId, keyCode2.intValue(), supportsKeyCode.booleanValue());
            it.remove();
        }
    }

    private boolean[] getSupportedControllerActions(int deviceId) {
        boolean[] keySupported = new boolean[14];
        int[] keys = {96, 97, 99, 100, 19, 20, 21, 22, 103, 102, 106, 107, 109, 108};
        if (Build.VERSION.SDK_INT >= 19) {
            InputDevice device = this.mInputManager.getInputDevice(deviceId);
            return device.hasKeys(keys);
        }
        for (int i = 0; i < keySupported.length; i++) {
            keySupported[i] = true;
        }
        return keySupported;
    }

    private void setupControllerInput(SurfaceView surfaceView) {
        this.mDefaultHandler.sendEmptyMessageDelayed(101, CHECK_ELAPSED_TIME);
        surfaceView.setOnKeyListener(new View.OnKeyListener() { // from class: com.native.client.InputListener.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                boolean handled = false;
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 96:
                    case 97:
                    case 99:
                    case 100:
                    case 102:
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                        break;
                    case 82:
                        InputDevice inputDevice = event.getDevice();
                        boolean isGamepad = (inputDevice.getSources() & 16778257) == 16778257;
                        if (isGamepad && Build.VERSION.SDK_INT >= 19) {
                            int[] keys = {108};
                            boolean[] zArr = new boolean[1];
                            boolean[] keySupported = inputDevice.hasKeys(keys);
                            if (!keySupported[0]) {
                                keyCode = 108;
                            }
                        }
                        if (keyCode == 82) {
                            return false;
                        }
                        break;
                    default:
                        return handled;
                }
                handled = true;
                int buttonState = 0;
                if (event.getAction() == 0) {
                    buttonState = 1;
                }
                int deviceId = event.getDeviceId();
                InputListener.this.checkForControllerConnection(deviceId);
                InputListener.nativeGamepadButtonEvent(deviceId, keyCode, buttonState);
                return handled;
            }
        });
        surfaceView.setOnGenericMotionListener(new View.OnGenericMotionListener() { // from class: com.native.client.InputListener.2
            float[] axisValues = new float[8];

            private float getCenteredAxis(MotionEvent event, InputDevice device, int axis, int historyPos) {
                InputDevice.MotionRange range = device.getMotionRange(axis, event.getSource());
                if (range != null) {
                    float flat = range.getFlat();
                    float value = historyPos < 0 ? event.getAxisValue(axis) : event.getHistoricalAxisValue(axis, historyPos);
                    if (Math.abs(value) > flat) {
                        return value;
                    }
                }
                return 0.0f;
            }

            private void processJoystickInput(MotionEvent event, int historyPos) {
                InputDevice mInputDevice = event.getDevice();
                this.axisValues[0] = getCenteredAxis(event, mInputDevice, 0, historyPos);
                this.axisValues[1] = getCenteredAxis(event, mInputDevice, 1, historyPos);
                this.axisValues[2] = getCenteredAxis(event, mInputDevice, 11, historyPos);
                this.axisValues[3] = getCenteredAxis(event, mInputDevice, 14, historyPos);
                float lTriggerValue = getCenteredAxis(event, mInputDevice, 17, historyPos);
                float brakeValue = getCenteredAxis(event, mInputDevice, 23, historyPos);
                this.axisValues[4] = Math.max(lTriggerValue, brakeValue);
                float rTriggerValue = getCenteredAxis(event, mInputDevice, 18, historyPos);
                float gasValue = getCenteredAxis(event, mInputDevice, 22, historyPos);
                this.axisValues[5] = Math.max(rTriggerValue, gasValue);
                this.axisValues[6] = getCenteredAxis(event, mInputDevice, 15, historyPos);
                this.axisValues[7] = getCenteredAxis(event, mInputDevice, 16, historyPos);
            }

            @Override // android.view.View.OnGenericMotionListener
            public boolean onGenericMotion(View v, MotionEvent event) {
                if (event.getSource() != 1025 && event.getSource() != 16777232) {
                    return false;
                }
                int historySize = event.getHistorySize();
                for (int i = 0; i < historySize; i++) {
                    processJoystickInput(event, i);
                }
                processJoystickInput(event, -1);
                int deviceId = event.getDeviceId();
                InputListener.this.checkForControllerConnection(deviceId);
                for (int i2 = 0; i2 < this.axisValues.length; i2++) {
                    switch (i2) {
                        case 0:
                            InputListener.nativeGamepadAxisEvent(deviceId, 0, this.axisValues[0], -this.axisValues[1], 0.0f);
                            break;
                        case 1:
                            InputListener.nativeGamepadAxisEvent(deviceId, 1, this.axisValues[0], -this.axisValues[1], 0.0f);
                            break;
                        case 2:
                            InputListener.nativeGamepadAxisEvent(deviceId, 11, this.axisValues[2], -this.axisValues[3], 0.0f);
                            break;
                        case 3:
                            InputListener.nativeGamepadAxisEvent(deviceId, 14, this.axisValues[2], -this.axisValues[3], 0.0f);
                            break;
                        case 4:
                            InputListener.nativeGamepadAxisEvent(deviceId, 17, 0.0f, 0.0f, this.axisValues[4]);
                            break;
                        case 5:
                            InputListener.nativeGamepadAxisEvent(deviceId, 18, 0.0f, 0.0f, this.axisValues[5]);
                            break;
                        case 6:
                            InputListener.nativeGamepadAxisEvent(deviceId, 15, 0.0f, 0.0f, this.axisValues[6]);
                            break;
                        case 7:
                            InputListener.nativeGamepadAxisEvent(deviceId, 16, 0.0f, 0.0f, -this.axisValues[7]);
                            break;
                    }
                }
                return true;
            }
        });
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) throws Throwable {
        if (!this.mHasTouchscreen) {
            return false;
        }
        int pointerIndex = event.getActionIndex();
        int pointerId = event.getPointerId(pointerIndex);
        int maskedAction = event.getActionMasked();
        boolean nativeInputForwarded = false;
        switch (maskedAction) {
            case 0:
            case 5:
                TouchInfo info = new TouchInfo();
                info.setX((int) (event.getX(pointerIndex) / this.mDisplayDensity));
                info.setY((int) (event.getY(pointerIndex) / this.mDisplayDensity));
                info.setEventType(0);
                this.mActivePointers.put(pointerId, info);
                break;
            case 1:
            case 6:
                TouchInfo info2 = this.mActivePointers.get(pointerId);
                if (AndroidAppSettings.EnableInputListenerActivePointerNullFix() && info2 == null) {
                    int ex = (int) (event.getX(pointerIndex) / this.mDisplayDensity);
                    int ey = (int) (event.getY(pointerIndex) / this.mDisplayDensity);
                    if (pointerId == this.mGestureListener.longPressEventId) {
                        this.mGestureListener.longPressEventId = -1;
                        nativePassLongPressGesture(2, ex, ey);
                    } else if (pointerId == this.mGestureListener.panEventId) {
                        this.mGestureListener.endPanGesture();
                    }
                } else {
                    info2.setEventType(2);
                    if (pointerId == this.mGestureListener.longPressEventId) {
                        this.mGestureListener.longPressEventId = -1;
                        nativePassLongPressGesture(2, info2.getX(), info2.getY());
                    } else if (pointerId == this.mGestureListener.panEventId) {
                        this.mGestureListener.endPanGesture();
                    }
                }
                break;
            case 2:
                for (int j = 0; j < this.mActivePointers.size(); j++) {
                    try {
                        int touchId = this.mActivePointers.keyAt(j);
                        int movePointerIndex = event.findPointerIndex(touchId);
                        TouchInfo info3 = this.mActivePointers.get(touchId);
                        info3.setX((int) (event.getX(movePointerIndex) / this.mDisplayDensity));
                        info3.setY((int) (event.getY(movePointerIndex) / this.mDisplayDensity));
                        info3.setEventType(1);
                        if (touchId == this.mGestureListener.longPressEventId) {
                            nativePassLongPressGesture(1, info3.getX(), info3.getY());
                        }
                    } catch (IllegalArgumentException e) {
                    }
                }
                break;
            case 3:
                for (int i = 0; i < this.mActivePointers.size(); i++) {
                    int canceledPointerId = this.mActivePointers.keyAt(i);
                    TouchInfo canceledInfo = this.mActivePointers.valueAt(i);
                    if (canceledInfo != null) {
                        canceledInfo.setEventType(2);
                        if (canceledPointerId == this.mGestureListener.longPressEventId) {
                            this.mGestureListener.longPressEventId = -1;
                            nativePassLongPressGesture(2, canceledInfo.getX(), canceledInfo.getY());
                        }
                    }
                }
                if (this.mGestureListener.panEventId != -1) {
                    this.mGestureListener.endPanGesture();
                }
                break;
        }
        List<Integer> idsToRemove = new ArrayList<>();
        int size = this.mActivePointers.size();
        for (int i2 = 0; i2 < size; i2++) {
            int touchId2 = this.mActivePointers.keyAt(i2);
            TouchInfo point = this.mActivePointers.valueAt(i2);
            boolean processEvent = true;
            if (point.getEventType() == 2) {
                idsToRemove.add(Integer.valueOf(touchId2));
            } else if (point.getEventType() == point.lastEventType) {
                if (point.getX() == point.lastX && point.getY() == point.lastY) {
                    processEvent = false;
                }
            } else if (point.getEventType() == 1 && point.lastEventType == 0 && point.getX() == point.lastX && point.getY() == point.lastY) {
                processEvent = false;
            }
            if (processEvent && ActivityGlView.getSurfaceState() == 2) {
                int width = (int) (this.mSurfaceView.getWidth() / this.mDisplayDensity);
                int height = (int) (this.mSurfaceView.getHeight() / this.mDisplayDensity);
                point.lastX = point.getX();
                point.lastY = point.getY();
                nativePassInput(touchId2, point.getX(), point.getY(), point.getEventType(), width, height);
                nativeInputForwarded = true;
            } else if (ActivityGlView.getSurfaceState() != 2) {
                Log.w("InputListener", "nativePassInput not ready or already passed event");
            }
        }
        for (Integer key : idsToRemove) {
            this.mActivePointers.remove(key.intValue());
        }
        logTouchDispatch(maskedAction, event, nativeInputForwarded);
        this.mScaleDetector.onTouchEvent(event);
        this.mGestureDetector.onTouchEvent(event);
        this.mRotationDetector.onTouchEvent(event);
        return true;
    }

    private void logTouchDispatch(int action, MotionEvent event, boolean nativeForwarded) throws Throwable {
        String actionName;
        if (StartupDiagnostics.isEnabled()) {
            if (action == 0 && !this.mLoggedTouchDown) {
                this.mLoggedTouchDown = true;
                actionName = "ACTION_DOWN";
            } else if (action == 2 && !this.mLoggedTouchMove) {
                this.mLoggedTouchMove = true;
                actionName = "ACTION_MOVE";
            } else if ((action == 1 || action == 6 || action == 3) && !this.mLoggedTouchFinish) {
                this.mLoggedTouchFinish = true;
                actionName = action == 3 ? "ACTION_CANCEL" : "ACTION_UP";
            } else {
                return;
            }
            StartupDiagnostics.record("TOUCH_INPUT", "android=" + actionName + ", pointers=" + event.getPointerCount() + ", active=" + this.mActivePointers.size() + ", nativeForwarded=" + nativeForwarded + ", surfaceState=" + ActivityGlView.getSurfaceState());
        }
    }

    private final class GestureListener implements GestureDetector.OnGestureListener {
        private static final int SWIPE_THRESHOLD = 100;
        private static final int SWIPE_VELOCITY_THRESHOLD = 100;
        public int longPressEventId;
        public int panEventId;
        private int xCurrPanPos;
        private int xPanTranslation;
        private int yCurrPanPos;
        private int yPanTranslation;

        private GestureListener() {
            this.longPressEventId = -1;
            this.panEventId = -1;
            this.xCurrPanPos = 0;
            this.yCurrPanPos = 0;
            this.xPanTranslation = 0;
            this.yPanTranslation = 0;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            try {
                float diffY = e2.getY() - e1.getY();
                float diffX = e2.getX() - e1.getX();
                if (Math.abs(diffX) > Math.abs(diffY)) {
                    if (Math.abs(diffX) > 100.0f && Math.abs(velocityX) > 100.0f) {
                        if (diffX > 0.0f) {
                            InputListener.this.onSwipeRight();
                        } else {
                            InputListener.this.onSwipeLeft();
                        }
                    }
                } else if (Math.abs(diffY) > 100.0f && Math.abs(velocityY) > 100.0f) {
                    if (diffY > 0.0f) {
                        InputListener.this.onSwipeBottom();
                    } else {
                        InputListener.this.onSwipeTop();
                    }
                }
                return false;
            } catch (Exception exception) {
                exception.printStackTrace();
                return false;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            int xPos = (int) (e.getX() / InputListener.this.mDisplayDensity);
            int yPos = (int) (e.getY() / InputListener.this.mDisplayDensity);
            InputListener.nativePassTapGesture(xPos, yPos);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            boolean isNewEvent = false;
            if (this.panEventId == -1) {
                isNewEvent = true;
            }
            int pointerIndex = e2.getActionIndex();
            this.panEventId = e2.getPointerId(pointerIndex);
            this.xCurrPanPos = (int) (e2.getX() / InputListener.this.mDisplayDensity);
            this.yCurrPanPos = (int) (e2.getY() / InputListener.this.mDisplayDensity);
            int xInitPos = (int) (e1.getX() / InputListener.this.mDisplayDensity);
            int yInitPos = (int) (e1.getY() / InputListener.this.mDisplayDensity);
            this.xPanTranslation = this.xCurrPanPos - xInitPos;
            this.yPanTranslation = this.yCurrPanPos - yInitPos;
            if (isNewEvent) {
                InputListener.nativePassPanGesture(0, this.xCurrPanPos, this.yCurrPanPos, this.xPanTranslation, this.yPanTranslation, 0.0f);
            } else {
                InputListener.nativePassPanGesture(1, this.xCurrPanPos, this.yCurrPanPos, this.xPanTranslation, this.yPanTranslation, 0.0f);
            }
            return true;
        }

        public void endPanGesture() {
            this.panEventId = -1;
            InputListener.nativePassPanGesture(2, this.xCurrPanPos, this.yCurrPanPos, this.xPanTranslation, this.yPanTranslation, 0.0f);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e) {
            int pointerIndex = e.getActionIndex();
            this.longPressEventId = e.getPointerId(pointerIndex);
            int xPos = (int) (e.getX() / InputListener.this.mDisplayDensity);
            int yPos = (int) (e.getY() / InputListener.this.mDisplayDensity);
            InputListener.nativePassLongPressGesture(0, xPos, yPos);
        }
    }

    public void onSwipeRight() {
        nativePassSwipeGesture(0, 1);
    }

    public void onSwipeBottom() {
        nativePassSwipeGesture(1, 1);
    }

    public void onSwipeLeft() {
        nativePassSwipeGesture(2, 1);
    }

    public void onSwipeTop() {
        nativePassSwipeGesture(3, 1);
    }

    @Override // com.native.client.RotationGestureDetector.OnRotationGestureListener
    public void OnRotation(RotationGestureDetector rotationDetector) {
        float angle = rotationDetector.getAngle();
        int state = rotationDetector.getState();
        Point point1 = rotationDetector.getPoint1();
        Point point2 = rotationDetector.getPoint2();
        nativePassRotateGesture(state, angle, 0.0f, point1.x, point1.y, point2.x, point2.y);
    }

    @Override // com.native.client.ScaleGestureDetector.OnScaleGestureListener
    public void OnScale(ScaleGestureDetector scaleDetector) {
        Point point1 = scaleDetector.getPoint1();
        Point point2 = scaleDetector.getPoint2();
        float scale = scaleDetector.getScale();
        int state = scaleDetector.getState();
        nativePassPinchGesture(state, scale, 0.0f, (int) (point1.x / this.mDisplayDensity), (int) (point1.y / this.mDisplayDensity), (int) (point2.x / this.mDisplayDensity), (int) (point2.y / this.mDisplayDensity));
    }

    public static float[] adjustAccelOrientation(int displayRotation, float[] eventValues) {
        int[][] axisSwap = {new int[]{1, -1, 0, 1}, new int[]{-1, -1, 1, 0}, new int[]{-1, 1, 0, 1}, new int[]{1, 1, 1, 0}};
        int[] as = axisSwap[displayRotation];
        float[] adjustedValues = {as[0] * eventValues[as[2]], as[1] * eventValues[as[3]], eventValues[2]};
        return adjustedValues;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Display display = ((WindowManager) this.mActivityGlViewRef.getBaseContext().getSystemService("window")).getDefaultDisplay();
        int rotationOrientation = display.getRotation();
        if (event.sensor.getType() == 11) {
            float[] values_trans = adjustAccelOrientation(rotationOrientation, event.values);
            SensorManager.getQuaternionFromVector(this.rotationQuaternion, values_trans);
            SensorManager.getRotationMatrixFromVector(this.rotationMatrix, this.rotationQuaternion);
            SensorManager.getOrientation(this.rotationMatrix, this.eulerAnglesVector);
            nativePassGyroscopeChange(this.eulerAnglesVector[0], this.eulerAnglesVector[1], this.eulerAnglesVector[2], this.rotationQuaternion[0], this.rotationQuaternion[2], this.rotationQuaternion[3], this.rotationQuaternion[1]);
            return;
        }
        if (event.sensor.getType() == 1) {
            this.gravity[0] = (this.gravity[0] * 0.8f) + (event.values[0] * 0.19999999f);
            this.gravity[1] = (this.gravity[1] * 0.8f) + (event.values[1] * 0.19999999f);
            this.gravity[2] = (this.gravity[2] * 0.8f) + (event.values[2] * 0.19999999f);
            this.linear_acceleration[0] = event.values[0] - this.gravity[0];
            this.linear_acceleration[1] = event.values[1] - this.gravity[1];
            this.linear_acceleration[2] = event.values[2] - this.gravity[2];
            float[] linear_acceleration_trans = adjustAccelOrientation(rotationOrientation, this.linear_acceleration);
            float[] gravity_trans = adjustAccelOrientation(rotationOrientation, this.gravity);
            nativePassAccelerometerChange(-linear_acceleration_trans[1], linear_acceleration_trans[2], linear_acceleration_trans[0]);
            nativePassGravityChange(-gravity_trans[1], -gravity_trans[2], gravity_trans[0]);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    class PollingMessageHandler extends Handler {
        private final WeakReference mInputListener;

        PollingMessageHandler(InputListener im) {
            this.mInputListener = new WeakReference(im);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 101:
                    InputListener imv = (InputListener) this.mInputListener.get();
                    if (imv != null) {
                        long time = SystemClock.elapsedRealtime();
                        int size = imv.mDevices.size();
                        for (int i = 0; i < size; i++) {
                            long[] lastContact = (long[]) imv.mDevices.valueAt(i);
                            if (lastContact != null && time - lastContact[0] > InputListener.CHECK_ELAPSED_TIME) {
                                int id = imv.mDevices.keyAt(i);
                                if (InputDevice.getDevice(id) == null) {
                                    InputListener.nativeGamepadDisconnectEvent(id);
                                    imv.mDevices.remove(id);
                                } else {
                                    lastContact[0] = time;
                                }
                            }
                        }
                        sendEmptyMessageDelayed(101, InputListener.CHECK_ELAPSED_TIME);
                    }
                    break;
            }
        }
    }
}
