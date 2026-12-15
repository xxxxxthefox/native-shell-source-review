package com.native.client;

import android.app.Application;
import android.content.Context;
import android.support.multidex.MultiDex;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class NativeApplication extends Application {
    private static String TAG = "native.app";
    static WeakReference<NativeApplication> mInstance = null;
    static String mCriticalError = null;
    WeakReference<NativeActivity> mCurrentActivity = null;
    boolean mGooglePlayServicesAvailable = false;
    private Tracker mAndroidTracker = null;

    public NativeApplication() {
        mInstance = new WeakReference<>(this);
    }

    public static NativeApplication getInstance() {
        if (mInstance != null) {
            return mInstance.get();
        }
        return null;
    }

    public NativeActivity getCurrentActivity() {
        if (this.mCurrentActivity == null) {
            return null;
        }
        return this.mCurrentActivity.get();
    }

    public void setCurrentActivity(NativeActivity activity) {
        this.mCurrentActivity = new WeakReference<>(activity);
    }

    public void setCriticalErrorOccured(String msg) {
        mCriticalError = msg;
        Log.e(TAG, "************************************************************");
        Log.e(TAG, "***  CriticalError: " + mCriticalError);
        Log.e(TAG, "************************************************************");
        throw new RuntimeException(msg);
    }

    public boolean checkShowCriticalError() {
        if (mCriticalError != null) {
            Log.e(TAG, "***  CriticalError: " + mCriticalError);
        }
        return mCriticalError != null;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            NativeSettings.initConfig(getApplicationContext());
        } catch (IOException e) {
            setCriticalErrorOccured(e.getMessage());
        }
        int res = GooglePlayServicesUtil.isGooglePlayServicesAvailable(this);
        if (res != 0) {
            Log.w(TAG, "isGooglePlayServicesAvailable: No");
        } else {
            this.mGooglePlayServicesAvailable = true;
        }
        String ua = NativeSettings.userAgent();
        Log.i(TAG, ua);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    protected boolean isGooglePlayServicesAvailable() {
        return this.mGooglePlayServicesAvailable;
    }

    synchronized Tracker getAndroidTracker() {
        if (this.mAndroidTracker == null) {
            GoogleAnalytics analytics = GoogleAnalytics.getInstance(this);
            this.mAndroidTracker = analytics.newTracker(R.xml.android_tracker);
            this.mAndroidTracker.setSampleRate(5.0d);
        }
        return this.mAndroidTracker;
    }

    static void logTrimMemory(String TAG2, int level) {
        switch (level) {
            case 20:
                Log.w(TAG2, "TRIM_MEMORY_UI_HIDDEN");
                break;
            case 40:
                Log.w(TAG2, "TRIM_MEMORY_BACKGROUND");
                break;
            case 60:
                Log.w(TAG2, "TRIM_MEMORY_MODERATE");
                break;
            case 80:
                Log.w(TAG2, "TRIM_MEMORY_COMPLETE");
                break;
        }
    }
}
