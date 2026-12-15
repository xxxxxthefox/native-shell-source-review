package com.flurry.sdk;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class lc extends jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Context> f413a;
    public lb b;
    public a c;
    public long d;

    public enum a {
        CREATE,
        SESSION_ID_CREATED,
        START,
        END,
        FINALIZE
    }

    public lc() {
        super("com.flurry.android.sdk.FlurrySessionEvent");
    }
}
