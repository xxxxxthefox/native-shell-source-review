package com.flurry.sdk;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class jr extends jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f340a;
    public a b;

    public enum a {
        kCreated,
        kDestroyed,
        kPaused,
        kResumed,
        kStarted,
        kStopped,
        kSaveState
    }

    public jr() {
        super("com.flurry.android.sdk.ActivityLifecycleEvent");
    }
}
