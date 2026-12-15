package com.native.client;

import android.app.AlertDialog;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.drive.DriveFile;
import com.native.client.http.HttpAgent;
import com.native.client.managers.SessionManager;
import com.native.ima.FragmentVideo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.fmod.FMOD;

/* JADX INFO: loaded from: classes.dex */
public class ActivityGlView extends NativeActivity implements SurfaceHolder.Callback {
    public static final boolean ALLOW_SAME_PROCESS_DEBUGGING = false;
    private static final int SHOW_VIDEO_AD_REQUEST = 1;
    public static final int SURFACE_CREATED = 2;
    public static final int SURFACE_DESTROYED = 4;
    public static final int SURFACE_INVALID = -1;
    public static final int SURFACE_NOT_READY = 0;
    public static final int SURFACE_READY_NOT_CREATED = 1;
    public static final int SURFACE_READY_TO_DESTROY = 3;
    private static final String TAG = "ActivityGlView";
    private int mStartupJoinRequestType;
    private int mStartupPlaceId;
    private int mStartupUserId;
    private static ActivityGlView mSingleton = null;
    private static FragmentManager mFragmentManager = null;
    private RbxKeyboard mGlEditTextView = null;
    private SurfaceView mSurfaceView = null;
    private boolean mDifferentProcess = false;
    private boolean mOfflineDemo = false;
    private boolean mNativeLibrariesLoaded = false;
    private boolean mFmodInitialized = false;
    private boolean mStartupAborted = false;
    private boolean mActivityResumed = false;
    private boolean mSurfaceReady = false;
    private boolean mAssetPreparationStarted = false;
    private boolean mAssetsPrepared = false;
    private boolean mGameStartAttempted = false;
    private boolean mDiagnosticsEnabled = false;
    private String mPreparedAssetPath = null;
    private String mPendingStartupError = null;
    private String mStartupAccessCode = "";
    private String mStartupGameId = "";
    private String mStartupLocalPlacePath = "";
    private String mStartupLocalModelPath = "";
    private String mStartupLocalPlayerName = "Player";
    private int mStartupLocalAvatarPreset = 0;
    private Handler mUIThreadHandler = null;
    private long mCurrentTextBox = 0;
    private long mMTBFStartTimeMilliseconds = 0;
    private boolean mAlreadyCreated = false;
    private boolean mAlreadyDestroyed = false;
    private boolean mAllowPauseResume = true;
    private boolean mPausedForDialog = false;
    private InputListener mInputListener = null;
    private TextView mDiagnosticsOverlayText = null;
    private final Runnable mDiagnosticsOverlayUpdater = new Runnable() { // from class: com.native.client.ActivityGlView.1
        @Override // java.lang.Runnable
        public void run() {
            if (ActivityGlView.this.mDiagnosticsEnabled && ActivityGlView.this.mDiagnosticsOverlayText != null && !ActivityGlView.this.isFinishing()) {
                ActivityGlView.this.mDiagnosticsOverlayText.setText(StartupDiagnostics.getLatestLiveStatus(ActivityGlView.this));
                if (ActivityGlView.this.mUIThreadHandler != null && ActivityGlView.this.mActivityResumed) {
                    ActivityGlView.this.mUIThreadHandler.postDelayed(this, 1000L);
                }
            }
        }
    };
    private int mSurfaceState = -1;
    private final Runnable runnerExit = new Runnable() { // from class: com.native.client.ActivityGlView.2
        @Override // java.lang.Runnable
        public void run() {
            ActivityGlView.exitGameSilent();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeCallMessagesFromMainThread();

    private static native void nativeHandleBackPressed();

    private static native void nativeInGamePurchaseFinished(boolean z, long j, String str);

    private static native void nativeOnLowMemory();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativePassText(long j, String str, boolean z, int i);

    private static native void nativeReleaseFocus(long j);

    private static native void nativeSetDiagnosticsEnabled(boolean z);

    private static native void nativeShutDownGraphics(Surface surface);

    private static native boolean nativeStartGame(Surface surface, int i, int i2, String str, String str2, int i3, String str3, String str4, float f, boolean z, String str5, String str6, String str7, String str8, String str9, int i4, String str10);

    private static native boolean nativeStartUpGraphics(Surface surface, float f, String str);

    private static native void nativeStopGame();

    private static native void nativeVideoAdFinished(boolean z);

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityDonut, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Throwable {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "ActivityGlView onCreate()");
        SessionManager.mCurrentActivity = this;
        Intent incomingIntent = getIntent();
        this.mOfflineDemo = incomingIntent != null && incomingIntent.getBooleanExtra("native_offline_demo", false);
        this.mDiagnosticsEnabled = incomingIntent != null && incomingIntent.getBooleanExtra("native_diagnostics_enabled", false);
        this.mStartupLocalPlayerName = incomingIntent == null ? null : incomingIntent.getStringExtra("native_local_player_name");
        if (this.mStartupLocalPlayerName == null || this.mStartupLocalPlayerName.trim().length() == 0) {
            this.mStartupLocalPlayerName = "Player";
        }
        this.mStartupLocalAvatarPreset = incomingIntent == null ? 0 : incomingIntent.getIntExtra("native_local_avatar_preset", 0);
        StartupDiagnostics.attach(this, this.mDiagnosticsEnabled);
        StartupDiagnostics.record("GL_ACTIVITY", "onCreate; offline=" + this.mOfflineDemo + ", diagnosticCapture=" + this.mDiagnosticsEnabled + ", process=" + Process.myPid());
        if (incomingIntent == null) {
            Log.e(TAG, "Launching GL Activity without Intent.");
            StartupDiagnostics.record("GL_ACTIVITY", "لا توجد بيانات Intent؛ أُوقف بدء المحرك.");
            finish();
            return;
        }
        setRequestedOrientation(6);
        int launcherPid = incomingIntent.getIntExtra("native_launcher_pid", -1);
        boolean launcherDebuggerAttached = incomingIntent.getBooleanExtra("native_launcher_debugger_attached", false);
        int myPid = Process.myPid();
        this.mDifferentProcess = myPid != launcherPid;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(launcherPid);
        objArr[1] = launcherDebuggerAttached ? "attached" : "none";
        String msg = Utils.format("Incoming Intent ActivityGlView Pid:%d Debuger:%s", objArr);
        Log.i(TAG, msg);
        if (launcherDebuggerAttached && this.mDifferentProcess) {
            Log.w(TAG, "ActivityGlView waiting for debugger");
            Debug.waitForDebugger();
        }
        if (mSingleton != null) {
            Log.e(TAG, "*** Trying to Create twice. ***");
            finish();
            return;
        }
        mSingleton = this;
        if (!this.mDifferentProcess) {
            Log.e(TAG, "ActivityGlView launched in same process.");
            finish();
            return;
        }
        if (this.mOfflineDemo) {
            boolean allowNoAudioGraphicsTest = incomingIntent.getBooleanExtra("native_allow_no_audio_graphics_test", false);
            String runtimeProblem = OfflineSampleLauncher.getRuntimeProblem(this, allowNoAudioGraphicsTest);
            if (runtimeProblem != null) {
                abortStartup(runtimeProblem);
                return;
            }
        }
        this.mUIThreadHandler = new Handler(Looper.getMainLooper());
        if (!this.mOfflineDemo) {
            doCrashGuardSetup();
        }
        try {
            StartupDiagnostics.record("NATIVE_LIBRARIES", "بدء تحميل مكتبات FMOD وNative الأصلية.");
            try {
                System.loadLibrary("fmod");
                StartupDiagnostics.record("NATIVE_LIBRARIES", "تم تحميل libfmod.so.");
            } catch (UnsatisfiedLinkError e) {
                Log.i(TAG, "Release FMOD library unavailable; trying the logging build: " + e.getMessage());
                StartupDiagnostics.record("NATIVE_LIBRARIES", "تعذّر تحميل libfmod.so؛ تجربة libfmodL.so: " + e.getMessage());
                System.loadLibrary("fmodL");
                StartupDiagnostics.record("NATIVE_LIBRARIES", "تم تحميل libfmodL.so.");
            }
            System.loadLibrary("native");
            this.mNativeLibrariesLoaded = true;
            StartupDiagnostics.record("NATIVE_LIBRARIES", "تم تحميل libnative.so.");
            nativeSetDiagnosticsEnabled(this.mDiagnosticsEnabled);
            NativeApplication app = (NativeApplication) getApplication();
            if (app.checkShowCriticalError()) {
                Log.e(TAG, "Trying to create GLView after critcal error.");
                return;
            }
            setContentView(R.layout.activity_glview);
            if (!this.mOfflineDemo) {
                HttpAgent.onCreate(this);
            }
            StartupDiagnostics.record("NATIVE_SETTINGS", "بدء تهيئة إعدادات المحرك وFastLog؛ cache=" + getCacheDir().getAbsolutePath());
            NativeSettings.updateNativeSettings();
            StartupDiagnostics.record("NATIVE_SETTINGS", "اكتملت تهيئة إعدادات المحرك وFastLog.");
            this.mGlEditTextView = (RbxKeyboard) findViewById(R.id.gl_edit_text);
            initGlEditTextView();
            this.mSurfaceView = (SurfaceView) findViewById(R.id.surfaceview);
            this.mSurfaceState = 0;
            addDiagnosticsOverlay();
            initSurfaceView();
            try {
                StartupDiagnostics.record("FMOD", "بدء تهيئة واجهة FMOD في Java.");
                FMOD.init(this);
                this.mFmodInitialized = true;
                StartupDiagnostics.record("FMOD", "اكتملت تهيئة واجهة FMOD في Java.");
                mFragmentManager = getFragmentManager();
            } catch (LinkageError e2) {
                Log.e(TAG, "FMOD Java initialization failed", e2);
                StartupDiagnostics.recordException("FMOD_JAVA_LINKAGE_FAILED", e2);
                abortStartup("تعذّرت تهيئة مكتبة FMOD: " + e2.getLocalizedMessage());
            } catch (RuntimeException e3) {
                Log.e(TAG, "FMOD Java initialization failed", e3);
                StartupDiagnostics.recordException("FMOD_JAVA_INIT_FAILED", e3);
                abortStartup("تعذّرت تهيئة مكتبة FMOD: " + e3.getLocalizedMessage());
            }
        } catch (UnsatisfiedLinkError e4) {
            Log.e(TAG, "Unable to load native game libraries", e4);
            StartupDiagnostics.recordException("NATIVE_LIBRARY_LOAD_FAILED", e4);
            abortStartup("تعذّر تحميل مكتبات المحرك: " + e4.getLocalizedMessage());
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() throws Throwable {
        StartupDiagnostics.record("GL_ACTIVITY", "onDestroy; startupAborted=" + this.mStartupAborted + ", surfaceState=" + this.mSurfaceState + ", gameStartAttempted=" + this.mGameStartAttempted);
        if (this.mAlreadyDestroyed) {
            Log.e(TAG, "*** Trying to Destroy twice. ***");
            return;
        }
        this.mAlreadyDestroyed = true;
        if (!this.mOfflineDemo) {
            doCrashGuardTeardown(true);
        }
        if (this.mFmodInitialized) {
            try {
                FMOD.close();
            } catch (LinkageError e) {
                Log.w(TAG, "FMOD close failed", e);
            }
        }
        if (!this.mNativeLibrariesLoaded) {
            if (mSingleton == this) {
                mSingleton = null;
            }
            super.onDestroy();
        } else {
            if (!this.mOfflineDemo) {
                GoogleAnalytics.getInstance(getBaseContext()).dispatchLocalHits();
            }
            if (this.mDifferentProcess) {
                System.exit(0);
            } else {
                super.onDestroy();
            }
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Log.i(TAG, "onStart");
        if (this.mNativeLibrariesLoaded && !this.mStartupAborted) {
            NativeSettings.enableNDKProfiler(true);
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mActivityResumed = false;
        if (this.mNativeLibrariesLoaded && !this.mStartupAborted) {
            NativeSettings.enableNDKProfiler(false);
            if (this.mAllowPauseResume && !this.mPausedForDialog) {
                this.mUIThreadHandler.postDelayed(this.runnerExit, 30000L);
            }
            if (this.mSurfaceState < 2) {
                this.mSurfaceState = 4;
            } else if (this.mSurfaceState == 2 && !allowPauseResume()) {
                this.mSurfaceState = 3;
            }
            if (this.mInputListener != null) {
                this.mInputListener.stopSensorListening();
            }
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        SessionManager.mCurrentActivity = this;
        this.mActivityResumed = true;
        StartupDiagnostics.attach(this, this.mDiagnosticsEnabled);
        if (this.mPendingStartupError != null) {
            String message = this.mPendingStartupError;
            this.mPendingStartupError = null;
            showStartupError(message);
        } else if (this.mNativeLibrariesLoaded && !this.mStartupAborted) {
            if (!this.mOfflineDemo) {
                Utils.sendAnalyticsScreen(TAG);
                HttpAgent.onResume();
            }
            this.mUIThreadHandler.removeCallbacks(this.runnerExit);
            if (this.mInputListener != null) {
                this.mInputListener.startSensorListening(false);
            }
            if (this.mDiagnosticsEnabled && this.mUIThreadHandler != null) {
                this.mUIThreadHandler.removeCallbacks(this.mDiagnosticsOverlayUpdater);
                this.mUIThreadHandler.post(this.mDiagnosticsOverlayUpdater);
            }
            tryStartGameIfReady();
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.mActivityResumed = false;
        if (this.mUIThreadHandler != null) {
            this.mUIThreadHandler.removeCallbacks(this.mDiagnosticsOverlayUpdater);
        }
        super.onPause();
        if (this.mNativeLibrariesLoaded && !this.mStartupAborted && !this.mOfflineDemo) {
            HttpAgent.onPause(getCacheDir(), null);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.mNativeLibrariesLoaded || this.mStartupAborted) {
            finish();
        } else {
            nativeHandleBackPressed();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        if (this.mNativeLibrariesLoaded && !this.mStartupAborted && this.mSurfaceState == 2) {
            nativeOnLowMemory();
        }
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Log.w(TAG, "onNewIntent called");
        super.onNewIntent(intent);
    }

    @Override // com.native.client.NativeActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (data != null) {
                nativeVideoAdFinished(data.getBooleanExtra("shown", false));
            } else {
                nativeVideoAdFinished(false);
            }
            mSingleton.mPausedForDialog = false;
        }
    }

    protected boolean allowPauseResume() {
        return this.mAllowPauseResume || this.mPausedForDialog;
    }

    private void initGlEditTextView() {
        this.mGlEditTextView.setVisibility(8);
        this.mGlEditTextView.setImeOptions(DriveFile.MODE_READ_ONLY);
        this.mGlEditTextView.setSingleLine(true);
        this.mGlEditTextView.setText("");
        this.mGlEditTextView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.native.client.ActivityGlView.3
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 6 && actionId != 5) {
                    return false;
                }
                String text = v.getText().toString();
                if (ActivityGlView.this.mSurfaceState == 2) {
                    ActivityGlView.nativePassText(ActivityGlView.this.mCurrentTextBox, text, true, v.getSelectionStart());
                } else {
                    Log.w(ActivityGlView.TAG, "nativePassText not ready");
                }
                ActivityGlView.this.mGlEditTextView.setCurrentTextBox(0L);
                v.setVisibility(8);
                InputMethodManager imm = (InputMethodManager) ActivityGlView.this.mSurfaceView.getContext().getSystemService("input_method");
                imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                return true;
            }
        });
        this.mGlEditTextView.addTextChangedListener(new TextWatcher() { // from class: com.native.client.ActivityGlView.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (ActivityGlView.this.mSurfaceState == 2) {
                    ActivityGlView.nativePassText(ActivityGlView.this.mCurrentTextBox, s.toString(), false, start + count);
                } else {
                    Log.w(ActivityGlView.TAG, "nativePassText not ready");
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }
        });
    }

    public static int getSurfaceState() {
        return mSingleton.mSurfaceState;
    }

    private void addDiagnosticsOverlay() throws Throwable {
        if (this.mDiagnosticsEnabled && this.mSurfaceView != null) {
            View content = findViewById(R.id.activity_glview);
            if (!(content instanceof FrameLayout)) {
                StartupDiagnostics.record("DIAGNOSTICS_OVERLAY", "تعذّر إنشاء اللوحة: حاوية GL ليست FrameLayout.");
                return;
            }
            this.mDiagnosticsOverlayText = new TextView(this);
            this.mDiagnosticsOverlayText.setTextColor(-1);
            this.mDiagnosticsOverlayText.setTextSize(10.0f);
            this.mDiagnosticsOverlayText.setTypeface(Typeface.MONOSPACE);
            int padding = diagnosticsDp(7);
            this.mDiagnosticsOverlayText.setPadding(padding, padding, padding, padding);
            GradientDrawable background = new GradientDrawable();
            background.setColor(Color.argb(205, 12, 24, 36));
            background.setCornerRadius(diagnosticsDp(6));
            this.mDiagnosticsOverlayText.setBackgroundDrawable(background);
            this.mDiagnosticsOverlayText.setText(StartupDiagnostics.getLatestLiveStatus(this));
            this.mDiagnosticsOverlayText.setClickable(false);
            this.mDiagnosticsOverlayText.setFocusable(false);
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-2, -2, 51);
            params.setMargins(diagnosticsDp(8), diagnosticsDp(8), diagnosticsDp(8), 0);
            ((FrameLayout) content).addView(this.mDiagnosticsOverlayText, params);
            StartupDiagnostics.record("DIAGNOSTICS_OVERLAY", "تم إنشاء لوحة الحالة الحية داخل اللعبة.");
        }
    }

    private int diagnosticsDp(int value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void initSurfaceView() {
        if (Build.MODEL.equals("SM-T230NU")) {
            ViewGroup.LayoutParams lp = this.mSurfaceView.getLayoutParams();
            lp.width = 1280;
            lp.height = 800;
            this.mSurfaceView.setLayoutParams(lp);
            this.mSurfaceView.getHolder().setFixedSize(960, 600);
        }
        this.mSurfaceView.setFocusable(true);
        this.mSurfaceView.setFocusableInTouchMode(true);
        this.mSurfaceView.getHolder().addCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int w, int h) throws Throwable {
        StartupDiagnostics.record("SURFACE", "surfaceChanged format=" + format + ", size=" + w + "x" + h);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) throws Throwable {
        this.mSurfaceReady = true;
        StartupDiagnostics.record("SURFACE", "surfaceCreated; valid=" + holder.getSurface().isValid() + ", size=" + this.mSurfaceView.getWidth() + "x" + this.mSurfaceView.getHeight() + ", state=" + this.mSurfaceState);
        if (this.mSurfaceState == 0 || this.mSurfaceState == 4 || this.mSurfaceState == 1) {
            this.mSurfaceState = 1;
            startGame();
            tryStartGameIfReady();
        } else if (allowPauseResume() && this.mSurfaceState == 2) {
            DisplayMetrics metrics = getResources().getDisplayMetrics();
            Log.w(TAG, "*** nativeStartUpGraphics ***");
            Surface surface = this.mSurfaceView.getHolder().getSurface();
            if (!nativeStartUpGraphics(surface, metrics.density, Build.MODEL)) {
                StartupDiagnostics.record("RENDERER_RESUME", "nativeStartUpGraphics returned false.");
                this.mSurfaceState = 4;
                abortStartup("تعذّرت استعادة سطح الرسوميات؛ أوقف التطبيق العرض بدل إبقاء شاشة سوداء.");
                return;
            }
            StartupDiagnostics.record("RENDERER_RESUME", "اكتملت إعادة تهيئة الرسوميات.");
        }
        this.mPausedForDialog = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) throws Throwable {
        this.mSurfaceReady = false;
        NativeApplication app = (NativeApplication) getApplication();
        if (app.checkShowCriticalError()) {
            Log.e(TAG, "Trying to shut down GL surface after critcal error.");
            return;
        }
        if (this.mSurfaceState == 0 || this.mSurfaceState == 1 || this.mSurfaceState == 4) {
            StartupDiagnostics.record("SURFACE", "surfaceDestroyed قبل إنشاء المحرك؛ سيتم انتظار سطح صالح.");
            this.mSurfaceState = 4;
            return;
        }
        if (this.mSurfaceState == 2 || this.mSurfaceState == 3) {
            if (allowPauseResume()) {
                Log.w(TAG, "*** nativeShutDownGraphics ***");
                StartupDiagnostics.record("RENDERER_PAUSE", "استدعاء nativeShutDownGraphics.");
                nativeShutDownGraphics(this.mSurfaceView.getHolder().getSurface());
            } else {
                Log.i(TAG, ">>> Calling nativeStopGame");
                nativeStopGame();
                Log.i(TAG, "<<< Returned from nativeStopGame");
                this.mSurfaceState = 4;
            }
        }
    }

    protected void startGame() throws Throwable {
        if (!this.mAssetPreparationStarted && !this.mStartupAborted && !this.mAlreadyDestroyed && !isFinishing()) {
            NativeApplication app = (NativeApplication) getApplication();
            if (app.checkShowCriticalError()) {
                Log.e(TAG, "Trying to create GL surface after critcal error.");
                abortStartup("أوقف التطبيق تهيئة المحرك بسبب خطأ حرج سابق.");
                return;
            }
            Intent intent = getIntent();
            if (intent == null) {
                abortStartup("تعذّر بدء اللعبة: بيانات التشغيل غير موجودة.");
                return;
            }
            int placeId = intent.getIntExtra("native_placeId", 0);
            int userId = intent.getIntExtra("native_userId", 0);
            String accessCode = intent.getStringExtra("native_accessCode");
            String gameId = intent.getStringExtra("native_gameId");
            String localPlacePath = intent.getStringExtra("native_local_place_path");
            String localModelPath = intent.getStringExtra("native_local_model_path");
            int joinRequestType = intent.getIntExtra("native_joinRequestType", -1);
            if (accessCode == null) {
                accessCode = "";
            }
            if (gameId == null) {
                gameId = "";
            }
            if (localPlacePath == null) {
                localPlacePath = "";
            }
            if (localModelPath == null) {
                localModelPath = "";
            }
            Log.i(TAG, "Starting place " + placeId + " with local path " + localPlacePath + " and local model " + localModelPath);
            StartupDiagnostics.record("GAME_START", "بدأ تجهيز المحرك؛ placeId=" + placeId + ", joinRequestType=" + joinRequestType + ", localPlace=" + localPlacePath + ", localModel=" + localModelPath);
            this.mStartupPlaceId = placeId;
            this.mStartupUserId = userId;
            this.mStartupAccessCode = accessCode;
            this.mStartupGameId = gameId;
            this.mStartupLocalPlacePath = localPlacePath;
            this.mStartupLocalModelPath = localModelPath;
            this.mStartupJoinRequestType = joinRequestType;
            this.mAssetPreparationStarted = true;
            final Context applicationContext = getApplicationContext();
            final String requestedLocalPlacePath = localPlacePath;
            final String requestedLocalModelPath = localModelPath;
            try {
                new Thread(new Runnable() { // from class: com.native.client.ActivityGlView.5
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        String assetPath = null;
                        String error = null;
                        try {
                            StartupDiagnostics.record("ASSETS", "بدء التحقق من OBB وفك أصول المحرك.");
                            assetPath = XAPKManager.unpackAssets(applicationContext);
                            if (assetPath == null || assetPath.length() == 0 || !new File(assetPath).isDirectory()) {
                                error = "تعذّر فك أصول المحرك من ملف OBB أو التحقق منها؛ لن يبدأ العرض على شاشة سوداء.";
                                StartupDiagnostics.record("ASSETS", "فشل فك الأصول أو لم يوجد مجلد content.");
                            } else if (requestedLocalPlacePath.length() > 0) {
                                File localPlaceFile = new File(requestedLocalPlacePath);
                                String localPlaceName = localPlaceFile.getName().toLowerCase(Locale.US);
                                boolean supportedLocalPlace = localPlaceName.endsWith(".rbxl") || localPlaceName.endsWith(".rbxlx");
                                StartupDiagnostics.record("ASSETS", "تم تجهيز أصول المحرك في " + assetPath + "; local sample exists=" + localPlaceFile.isFile() + ", readable=" + localPlaceFile.canRead() + ", bytes=" + (localPlaceFile.isFile() ? localPlaceFile.length() : 0L));
                                if (!localPlaceFile.isFile() || !localPlaceFile.canRead() || !supportedLocalPlace || localPlaceFile.length() <= 0 || localPlaceFile.length() > OfflineSampleLauncher.MAX_LOCAL_PLACE_BYTES) {
                                    error = "اختر ملف مكان \u200e.rbxl أو \u200e.rbxlx غير فارغ وأقل من 128 ميغابايت.";
                                }
                            } else {
                                StartupDiagnostics.record("ASSETS", "تم تجهيز أصول المحرك في " + assetPath);
                            }
                            if (error == null && requestedLocalModelPath.length() > 0) {
                                File localModelFile = new File(requestedLocalModelPath);
                                StartupDiagnostics.record("ASSETS", "التحقق من نموذج RBXM المحلي: exists=" + localModelFile.isFile() + ", readable=" + localModelFile.canRead() + ", bytes=" + (localModelFile.isFile() ? localModelFile.length() : 0L));
                                if (!localModelFile.isFile() || !localModelFile.canRead() || !localModelFile.getName().toLowerCase(Locale.US).endsWith(".rbxm")) {
                                    error = "ملف النموذج المحلي \u200e.rbxm غير موجود أو غير قابل للقراءة.";
                                }
                            }
                        } catch (Exception e) {
                            Log.e(ActivityGlView.TAG, "Asset preparation failed", e);
                            StartupDiagnostics.recordException("ASSET_PREPARATION_FAILED", e);
                            error = "تعذّر تجهيز أصول اللعبة: " + e.getLocalizedMessage();
                        }
                        final String preparedPath = assetPath;
                        final String preparationError = error;
                        if (ActivityGlView.this.mUIThreadHandler != null) {
                            ActivityGlView.this.mUIThreadHandler.post(new Runnable() { // from class: com.native.client.ActivityGlView.5.1
                                @Override // java.lang.Runnable
                                public void run() throws Throwable {
                                    if (!ActivityGlView.this.mAlreadyDestroyed && !ActivityGlView.this.isFinishing()) {
                                        if (preparationError != null) {
                                            ActivityGlView.this.abortStartup(preparationError);
                                            return;
                                        }
                                        ActivityGlView.this.mPreparedAssetPath = preparedPath;
                                        ActivityGlView.this.mAssetsPrepared = true;
                                        StartupDiagnostics.record("ASSETS", "اكتمل تجهيز الأصول؛ متابعة انتظار surface والنشاط.");
                                        ActivityGlView.this.tryStartGameIfReady();
                                    }
                                }
                            });
                        }
                    }
                }, "Native-AssetPreparation").start();
            } catch (RuntimeException e) {
                Log.e(TAG, "Unable to start asset preparation worker", e);
                StartupDiagnostics.recordException("ASSET_WORKER_START_FAILED", e);
                abortStartup("تعذّر بدء تجهيز أصول اللعبة في الخلفية. أعد تشغيل اللعبة وحاول مجددًا.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryStartGameIfReady() throws Throwable {
        if (!this.mGameStartAttempted && this.mAssetsPrepared && this.mSurfaceReady && this.mActivityResumed && !this.mStartupAborted && !this.mAlreadyDestroyed && !isFinishing() && this.mSurfaceState == 4 && this.mSurfaceView != null) {
            Surface currentSurface = this.mSurfaceView.getHolder().getSurface();
            if (currentSurface != null && currentSurface.isValid()) {
                this.mSurfaceState = 1;
            } else {
                this.mSurfaceReady = false;
            }
        }
        if (!this.mGameStartAttempted && this.mAssetsPrepared && this.mSurfaceReady && this.mActivityResumed && !this.mStartupAborted && !this.mAlreadyDestroyed && !isFinishing() && this.mSurfaceState == 1 && this.mSurfaceView != null) {
            Surface surface = this.mSurfaceView.getHolder().getSurface();
            if (surface == null || !surface.isValid()) {
                this.mSurfaceReady = false;
                this.mSurfaceState = 4;
                return;
            }
            this.mGameStartAttempted = true;
            DisplayMetrics metrics = getResources().getDisplayMetrics();
            StartupDiagnostics.record("NATIVE_GAME_START", "استدعاء nativeStartGame؛ assets=" + this.mPreparedAssetPath + ", surface=" + surface.isValid() + ", density=" + metrics.density);
            boolean started = nativeStartGame(surface, this.mStartupPlaceId, this.mStartupUserId, this.mStartupAccessCode, this.mStartupGameId, this.mStartupJoinRequestType, this.mPreparedAssetPath, this.mStartupLocalPlacePath, metrics.density, getPackageManager().hasSystemFeature("android.hardware.touchscreen"), "" + Build.VERSION.SDK_INT, Devices.getDeviceName(), NativeSettings.version(), Build.MODEL, this.mStartupLocalPlayerName, this.mStartupLocalAvatarPreset, this.mStartupLocalModelPath);
            StartupDiagnostics.record("NATIVE_GAME_START", "nativeStartGame returned " + started);
            if (!started) {
                abortStartup("لم يتمكن المحرك من إنشاء اللعبة أو سياق الرسوميات.");
                return;
            }
            this.mSurfaceState = 2;
            this.mInputListener = new InputListener(this, this.mSurfaceView);
            this.mSurfaceView.setOnTouchListener(this.mInputListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void abortStartup(String message) throws Throwable {
        this.mStartupAborted = true;
        Log.e(TAG, message);
        StartupDiagnostics.record("STARTUP_ABORTED", message);
        if (!isFinishing() && !this.mAlreadyDestroyed) {
            if (!this.mActivityResumed) {
                this.mPendingStartupError = message;
            } else {
                showStartupError(message);
            }
        }
    }

    private void showStartupError(String message) {
        if (!isFinishing() && !this.mAlreadyDestroyed) {
            new AlertDialog.Builder(this).setTitle("تعذّر بدء المحرك").setMessage(message).setCancelable(false).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityGlView.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    ActivityGlView.this.finish();
                }
            }).show();
        }
    }

    private void doCrashGuardSetup() {
        Utils.doCrashGuardCheck(false);
        this.mMTBFStartTimeMilliseconds = System.currentTimeMillis();
        doCrashGuardUpdate(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCrashGuardUpdate(boolean firstTime) {
        if (this.mMTBFStartTimeMilliseconds != 0) {
            long endTimeMilliseconds = System.currentTimeMillis();
            long milliseconds = endTimeMilliseconds - this.mMTBFStartTimeMilliseconds;
            if (milliseconds < 1) {
                milliseconds = 1;
            }
            char[] millisecondsChar = Long.toString(milliseconds).toCharArray();
            try {
                FileOutputStream fos = openFileOutput(Utils.CRASH_GUARD, 0);
                for (char c : millisecondsChar) {
                    fos.write((byte) c);
                }
                fos.flush();
                fos.getFD().sync();
                fos.close();
                if (firstTime) {
                    Utils.sendAnalytics(Utils.CRASH_GUARD_CHANNEL, "CreateOK");
                }
                this.mUIThreadHandler.postDelayed(new Runnable() { // from class: com.native.client.ActivityGlView.7
                    @Override // java.lang.Runnable
                    public void run() {
                        ActivityGlView.this.doCrashGuardUpdate(false);
                    }
                }, 1000L);
            } catch (IOException e) {
                Utils.sendAnalytics(Utils.CRASH_GUARD_CHANNEL, "FailedCreate");
            }
        }
    }

    private void doCrashGuardTeardown(boolean onDestroy) {
        try {
            FileOutputStream fos = openFileOutput(Utils.CRASH_GUARD_OK, 0);
            fos.write(120);
            fos.flush();
            fos.getFD().sync();
            fos.close();
        } catch (IOException e) {
        }
        this.mMTBFStartTimeMilliseconds = 0L;
    }

    public static void releaseFocus(long textBoxInFocus) {
        if (mSingleton.mSurfaceState != 2) {
            Log.w(TAG, "releaseFocus() called unexpectedly: " + mSingleton.mSurfaceState);
        } else {
            nativeReleaseFocus(textBoxInFocus);
        }
    }

    public static void sendAppEvent(final boolean blockUntilSent) throws InterruptedException {
        final CountDownLatch appEventSentSignal = blockUntilSent ? new CountDownLatch(1) : null;
        mSingleton.mUIThreadHandler.postAtFrontOfQueue(new Runnable() { // from class: com.native.client.ActivityGlView.8
            @Override // java.lang.Runnable
            public void run() {
                ActivityGlView.nativeCallMessagesFromMainThread();
                if (blockUntilSent) {
                    appEventSentSignal.countDown();
                }
            }
        });
        if (blockUntilSent) {
            appEventSentSignal.await();
        }
    }

    public static void postAppEvent() {
        mSingleton.mUIThreadHandler.postAtFrontOfQueue(new Runnable() { // from class: com.native.client.ActivityGlView.9
            @Override // java.lang.Runnable
            public void run() {
                ActivityGlView.nativeCallMessagesFromMainThread();
            }
        });
    }

    public static void showGoogleAd(String url) {
        mSingleton.mPausedForDialog = true;
        Runnable showAdRunnable = new showGoogleAdRunner(mFragmentManager, url);
        mSingleton.mUIThreadHandler.post(showAdRunnable);
    }

    public static class showGoogleAdRunner implements Runnable {
        FragmentManager fm;
        String mUrl;

        public showGoogleAdRunner(FragmentManager f, String url) {
            this.fm = f;
            this.mUrl = url;
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentTransaction ft = this.fm.beginTransaction();
            FragmentVideo fv = new FragmentVideo();
            Bundle args = new Bundle();
            args.putString("GoogleUrl", this.mUrl);
            fv.setArguments(args);
            ft.add(R.id.activity_glview, fv, "dialog_ad");
            ft.commit();
            ActivityGlView.mSingleton.mSurfaceView.setVisibility(8);
        }
    }

    public static void removeGoogleAd() {
        mSingleton.mPausedForDialog = false;
        Runnable removeAdRunnable = new removeGoogleAdRunner(mFragmentManager);
        mSingleton.mUIThreadHandler.post(removeAdRunnable);
    }

    public static class removeGoogleAdRunner implements Runnable {
        FragmentManager fm;

        public removeGoogleAdRunner(FragmentManager f) {
            this.fm = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment frag = this.fm.findFragmentByTag("dialog_ad");
            if (frag != null) {
                this.fm.beginTransaction().remove(frag).commit();
                ActivityGlView.mSingleton.mSurfaceView.setVisibility(0);
            }
        }
    }

    public static class showEditText implements Runnable {
        String param;

        public showEditText(String parameter) {
            this.param = parameter;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityGlView.mSingleton.mGlEditTextView.setVisibility(0);
            CharSequence charText = this.param;
            ActivityGlView.mSingleton.mGlEditTextView.setText(charText);
            ActivityGlView.mSingleton.mGlEditTextView.requestFocus();
            InputMethodManager imm = (InputMethodManager) ActivityGlView.mSingleton.mSurfaceView.getContext().getSystemService("input_method");
            imm.showSoftInput(ActivityGlView.mSingleton.mGlEditTextView, 2);
        }
    }

    public static void showKeyboard(long textBox, String textFromTextBox) {
        mSingleton.mCurrentTextBox = textBox;
        mSingleton.mGlEditTextView.setCurrentTextBox(textBox);
        Runnable showKeyBoardRunnable = new showEditText(textFromTextBox);
        mSingleton.mUIThreadHandler.post(showKeyBoardRunnable);
    }

    private static class runnableHideKeyboard implements Runnable {
        private runnableHideKeyboard() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager imm = (InputMethodManager) ActivityGlView.mSingleton.mSurfaceView.getContext().getSystemService("input_method");
            imm.hideSoftInputFromWindow(ActivityGlView.mSingleton.mGlEditTextView.getWindowToken(), 0);
            ActivityGlView.mSingleton.mGlEditTextView.setVisibility(8);
        }
    }

    public static void hideKeyboard() {
        mSingleton.mCurrentTextBox = 0L;
        mSingleton.mGlEditTextView.setCurrentTextBox(0L);
        Runnable hideKeyboardRunnable = new runnableHideKeyboard();
        mSingleton.mUIThreadHandler.post(hideKeyboardRunnable);
    }

    public static void listenToMotionEvents(String motionType) {
        mSingleton.mInputListener.startSensorListening(true);
    }

    public static void showAdColonyAd() {
        Intent intent = new Intent(mSingleton, (Class<?>) ActivityAdColony.class);
        mSingleton.mPausedForDialog = true;
        mSingleton.startActivityForResult(intent, 1);
    }

    public static void promptNativePurchase(long player, String productId, String username) {
        mSingleton.mStoreMgr.doInAppPurchaseForProduct(mSingleton, productId, username, player);
    }

    public static void inGamePurchaseFinished(boolean success, long player, String productId) {
        if (mSingleton != null && mSingleton.mSurfaceState == 2) {
            nativeInGamePurchaseFinished(success, player, productId);
        }
    }

    public static void exitGame() {
        mSingleton.mUIThreadHandler.post(new Runnable() { // from class: com.native.client.ActivityGlView.10
            @Override // java.lang.Runnable
            public void run() {
                SessionManager.getInstance().requestUserInfoUpdate();
            }
        });
        mSingleton.finish();
    }

    private static Runnable createRunnable(final String name) {
        return new Runnable() { // from class: com.native.client.ActivityGlView.11
            @Override // java.lang.Runnable
            public void run() {
                int androidId = ActivityGlView.mSingleton.getResources().getIdentifier(name, "string", ActivityGlView.mSingleton.getPackageName());
                AlertDialog dialog = new AlertDialog.Builder(ActivityGlView.mSingleton).setMessage(androidId).setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: com.native.client.ActivityGlView.11.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog2, int which) {
                        dialog2.dismiss();
                        ActivityGlView.mSingleton.finish();
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.native.client.ActivityGlView.11.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog2) {
                        dialog2.dismiss();
                        ActivityGlView.mSingleton.finish();
                    }
                }).create();
                dialog.show();
            }
        };
    }

    public static void exitGameWithError(String errorResId) {
        mSingleton.mUIThreadHandler.post(createRunnable(errorResId));
    }

    public static void exitGameSilent() {
        SharedPreferences.Editor editor = NativeSettings.mKeyValues.edit();
        editor.putBoolean("returningFromExitGameSilent", true);
        editor.apply();
        editor.commit();
        mSingleton.finish();
    }

    public static String getApiUrl() {
        return NativeSettings.baseUrlAPI();
    }
}
