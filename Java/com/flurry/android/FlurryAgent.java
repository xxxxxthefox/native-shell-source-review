package com.flurry.android;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.sdk.hi;
import com.flurry.sdk.jb;
import com.flurry.sdk.jo;
import com.flurry.sdk.jp;
import com.flurry.sdk.jq;
import com.flurry.sdk.jx;
import com.flurry.sdk.jy;
import com.flurry.sdk.kc;
import com.flurry.sdk.lc;
import com.flurry.sdk.ld;
import com.flurry.sdk.lg;
import com.flurry.sdk.lp;
import com.flurry.sdk.lw;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FlurryAgent {
    private static FlurryAgentListener b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f198a = FlurryAgent.class.getSimpleName();
    private static final jx<lc> c = new jx<lc>() { // from class: com.flurry.android.FlurryAgent.1
        @Override // com.flurry.sdk.jx
        public void a(final lc lcVar) {
            jo.a().a(new Runnable() { // from class: com.flurry.android.FlurryAgent.1.1
                @Override // java.lang.Runnable
                public void run() {
                    switch (AnonymousClass2.f200a[lcVar.c.ordinal()]) {
                        case 1:
                            if (FlurryAgent.b != null) {
                                FlurryAgent.b.onSessionStarted();
                            }
                            break;
                    }
                }
            });
        }
    };

    private FlurryAgent() {
    }

    public static int getAgentVersion() {
        return jp.a();
    }

    public static String getReleaseVersion() {
        return jp.f();
    }

    public static void setFlurryAgentListener(FlurryAgentListener flurryAgentListener) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (flurryAgentListener == null) {
            kc.b(f198a, "Listener cannot be null");
            jy.a().b("com.flurry.android.sdk.FlurrySessionEvent", c);
        } else {
            b = flurryAgentListener;
            jy.a().a("com.flurry.android.sdk.FlurrySessionEvent", c);
        }
    }

    /* JADX INFO: renamed from: com.flurry.android.FlurryAgent$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f200a = new int[lc.a.values().length];

        static {
            try {
                f200a[lc.a.SESSION_ID_CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    public static void setLogEnabled(boolean z) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (z) {
            kc.b();
        } else {
            kc.a();
        }
    }

    public static void setLogLevel(int i) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            kc.a(i);
        }
    }

    public static void setVersionName(String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (str == null) {
            kc.b(f198a, "String versionName passed to setVersionName was null.");
        } else {
            lg.a().a("VersionName", (Object) str);
        }
    }

    public static void setReportLocation(boolean z) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            lg.a().a("ReportLocation", (Object) Boolean.valueOf(z));
        }
    }

    public static void setLocation(float f, float f2) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        Location location = new Location("Explicit");
        location.setLatitude(f);
        location.setLongitude(f2);
        lg.a().a("ExplicitLocation", (Object) location);
    }

    public static void clearLocation() {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            lg.a().a("ExplicitLocation", (Object) null);
        }
    }

    public static void setContinueSessionMillis(long j) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (j < 5000) {
            kc.b(f198a, "Invalid time set for session resumption: " + j);
        } else {
            lg.a().a("ContinueSessionMillis", (Object) Long.valueOf(j));
        }
    }

    public static void setLogEvents(boolean z) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            lg.a().a("LogEvents", (Object) Boolean.valueOf(z));
        }
    }

    public static void setCaptureUncaughtExceptions(boolean z) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            lg.a().a("CaptureUncaughtExceptions", (Object) Boolean.valueOf(z));
        }
    }

    public static void addOrigin(String str, String str2) {
        addOrigin(str, str2, null);
    }

    public static void addOrigin(String str, String str2, Map<String, String> map) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("originName not specified");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("originVersion not specified");
        }
        try {
            jq.a().a(str, str2, map);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static void setPulseEnabled(boolean z) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        lg.a().a("ProtonEnabled", (Object) Boolean.valueOf(z));
        if (!z) {
            lg.a().a("analyticsEnabled", (Object) true);
        }
    }

    public static synchronized void init(Context context, String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("apiKey not specified");
            }
            try {
                lw.a();
                jo.a(context, str);
            } catch (Throwable th) {
                kc.a(f198a, "", th);
            }
        }
    }

    @Deprecated
    public static void onStartSession(Context context, String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Api key not specified");
        }
        if (jo.a() == null) {
            throw new IllegalStateException("Flurry SDK must be initialized before starting a session");
        }
        try {
            ld.a().b(context);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static void onStartSession(Context context) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        if (jo.a() == null) {
            throw new IllegalStateException("Flurry SDK must be initialized before starting a session");
        }
        try {
            ld.a().b(context);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static void onEndSession(Context context) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        if (jo.a() == null) {
            throw new IllegalStateException("Flurry SDK must be initialized before ending a session");
        }
        try {
            ld.a().c(context);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static boolean isSessionActive() {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return false;
        }
        try {
            return ld.a().f();
        } catch (Throwable th) {
            kc.a(f198a, "", th);
            return false;
        }
    }

    public static String getSessionId() {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return null;
        }
        try {
            return jb.a().c();
        } catch (Throwable th) {
            kc.a(f198a, "", th);
            return null;
        }
    }

    public static FlurryEventRecordStatus logEvent(String str) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return flurryEventRecordStatus;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        try {
            return hi.a().a(str);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to log event: " + str, th);
            return flurryEventRecordStatus;
        }
    }

    public static FlurryEventRecordStatus logEvent(String str, Map<String, String> map) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return flurryEventRecordStatus;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        if (map == null) {
            kc.b(f198a, "String parameters passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        try {
            return hi.a().a(str, map);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to log event: " + str, th);
            return flurryEventRecordStatus;
        }
    }

    public static FlurryEventRecordStatus logEvent(FlurrySyndicationEventName flurrySyndicationEventName, String str, Map<String, String> map) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return flurryEventRecordStatus;
        }
        if (flurrySyndicationEventName == null) {
            kc.b(f198a, "String eventName passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        if (TextUtils.isEmpty(str)) {
            kc.b(f198a, "String syndicationId passed to logEvent was null or empty.");
            return flurryEventRecordStatus;
        }
        if (map == null) {
            kc.b(f198a, "String parameters passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        try {
            return hi.a().a(flurrySyndicationEventName.toString(), str, map);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to log event: " + flurrySyndicationEventName.toString(), th);
            return flurryEventRecordStatus;
        }
    }

    public static FlurryEventRecordStatus logEvent(String str, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return flurryEventRecordStatus;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        try {
            return hi.a().a(str, z);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to log event: " + str, th);
            return flurryEventRecordStatus;
        }
    }

    public static FlurryEventRecordStatus logEvent(String str, Map<String, String> map, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return flurryEventRecordStatus;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        if (map == null) {
            kc.b(f198a, "String parameters passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        try {
            return hi.a().a(str, map, z);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to log event: " + str, th);
            return flurryEventRecordStatus;
        }
    }

    public static void endTimedEvent(String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to endTimedEvent was null.");
            return;
        }
        try {
            hi.a().b(str);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to signify the end of event: " + str, th);
        }
    }

    public static void endTimedEvent(String str, Map<String, String> map) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to endTimedEvent was null.");
            return;
        }
        if (map == null) {
            kc.b(f198a, "String eventId passed to endTimedEvent was null.");
            return;
        }
        try {
            hi.a().b(str, map);
        } catch (Throwable th) {
            kc.a(f198a, "Failed to signify the end of event: " + str, th);
        }
    }

    @Deprecated
    public static void onError(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String errorId passed to onError was null.");
            return;
        }
        if (str2 == null) {
            kc.b(f198a, "String message passed to onError was null.");
            return;
        }
        if (str3 == null) {
            kc.b(f198a, "String errorClass passed to onError was null.");
            return;
        }
        try {
            hi.a().a(str, str2, str3);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static void onError(String str, String str2, Throwable th) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String errorId passed to onError was null.");
            return;
        }
        if (str2 == null) {
            kc.b(f198a, "String message passed to onError was null.");
            return;
        }
        if (th == null) {
            kc.b(f198a, "Throwable passed to onError was null.");
            return;
        }
        try {
            hi.a().a(str, str2, th);
        } catch (Throwable th2) {
            kc.a(f198a, "", th2);
        }
    }

    @Deprecated
    public static void onEvent(String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to onEvent was null.");
            return;
        }
        try {
            hi.a().c(str);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    @Deprecated
    public static void onEvent(String str, Map<String, String> map) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        if (str == null) {
            kc.b(f198a, "String eventId passed to onEvent was null.");
            return;
        }
        if (map == null) {
            kc.b(f198a, "Parameters Map passed to onEvent was null.");
            return;
        }
        try {
            hi.a().c(str, map);
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    public static void onPageView() {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
            return;
        }
        try {
            hi.a().g();
        } catch (Throwable th) {
            kc.a(f198a, "", th);
        }
    }

    @Deprecated
    public static void setLocationCriteria(Criteria criteria) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        }
    }

    public static void setAge(int i) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (i > 0 && i < 110) {
            lg.a().a("Age", (Object) Long.valueOf(new Date(new Date(System.currentTimeMillis() - (((long) i) * 31449600000L)).getYear(), 1, 1).getTime()));
        }
    }

    public static void setGender(byte b2) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        }
        switch (b2) {
            case 0:
            case 1:
                lg.a().a("Gender", (Object) Byte.valueOf(b2));
                break;
            default:
                lg.a().a("Gender", (Object) (byte) -1);
                break;
        }
    }

    public static void setUserId(String str) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (str == null) {
            kc.b(f198a, "String userId passed to setUserId was null.");
        } else {
            lg.a().a("UserId", (Object) lp.b(str));
        }
    }

    public static void setSessionOrigin(String str, String str2) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (TextUtils.isEmpty(str)) {
            kc.b(f198a, "String originName passed to setSessionOrigin was null or empty.");
        } else {
            jb.a().a(str);
            jb.a().b(str2);
        }
    }

    public static void addSessionProperty(String str, String str2) {
        if (Build.VERSION.SDK_INT < 10) {
            kc.b(f198a, "Device SDK Version older than 10");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            kc.b(f198a, "String name or value passed to addSessionProperty was null or empty.");
        } else {
            jb.a().a(str, str2);
        }
    }
}
