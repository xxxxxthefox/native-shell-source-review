package com.flurry.sdk;

import android.location.Criteria;
import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
public class lg extends lh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer f423a = 213;
    public static final Integer b = 6;
    public static final Integer c = 1;
    public static final Integer d = 0;
    public static final String e = null;
    public static final Boolean f = true;
    public static final Boolean g = true;
    public static final String h = null;
    public static final Boolean i = true;
    public static final Criteria j = null;
    public static final Location k = null;
    public static final Long l = 10000L;
    public static final Boolean m = true;
    public static final Long n = null;
    public static final Byte o = (byte) -1;
    public static final Boolean p = false;
    public static final String q = null;
    public static final Boolean r = true;
    private static lg s;

    public static synchronized lg a() {
        if (s == null) {
            s = new lg();
        }
        return s;
    }

    public static synchronized void b() {
        if (s != null) {
            s.d();
        }
        s = null;
    }

    private lg() {
        c();
    }

    public void c() {
        a("AgentVersion", (Object) f423a);
        a("ReleaseMajorVersion", (Object) b);
        a("ReleaseMinorVersion", (Object) c);
        a("ReleasePatchVersion", (Object) d);
        a("ReleaseBetaVersion", "");
        a("VersionName", (Object) e);
        a("CaptureUncaughtExceptions", (Object) f);
        a("UseHttps", (Object) g);
        a("ReportUrl", (Object) h);
        a("ReportLocation", (Object) i);
        a("ExplicitLocation", (Object) k);
        a("ContinueSessionMillis", (Object) l);
        a("LogEvents", (Object) m);
        a("Age", (Object) n);
        a("Gender", (Object) o);
        a("UserId", "");
        a("ProtonEnabled", (Object) p);
        a("ProtonConfigUrl", (Object) q);
        a("analyticsEnabled", (Object) r);
    }
}
