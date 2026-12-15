package com.native.client;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class OfflineOpenSLAudio {
    private static final boolean AVAILABLE;
    private static final String TAG = "OfflineOpenSLAudio";

    private static native int nativePlayTestTone(int i, int i2);

    private static native void nativeStop();

    static {
        boolean loaded;
        try {
            System.loadLibrary("offlineaudio");
            loaded = true;
        } catch (UnsatisfiedLinkError error) {
            Log.w(TAG, "OpenSL ES test library is not packaged", error);
            loaded = false;
        }
        AVAILABLE = loaded;
    }

    private OfflineOpenSLAudio() {
    }

    static boolean isAvailable() {
        return AVAILABLE;
    }

    static int playTestTone() {
        if (AVAILABLE) {
            return nativePlayTestTone(440, 500);
        }
        return -1;
    }

    static void stop() {
        if (AVAILABLE) {
            nativeStop();
        }
    }
}
