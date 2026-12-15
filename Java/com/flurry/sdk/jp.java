package com.flurry.sdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class jp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f338a = jp.class.getSimpleName();

    public static int a() {
        int iIntValue = ((Integer) lg.a().a("AgentVersion")).intValue();
        kc.a(4, f338a, "getAgentVersion() = " + iIntValue);
        return iIntValue;
    }

    public static int b() {
        return ((Integer) lg.a().a("ReleaseMajorVersion")).intValue();
    }

    public static int c() {
        return ((Integer) lg.a().a("ReleaseMinorVersion")).intValue();
    }

    public static int d() {
        return ((Integer) lg.a().a("ReleasePatchVersion")).intValue();
    }

    public static String e() {
        return (String) lg.a().a("ReleaseBetaVersion");
    }

    public static String f() {
        String str;
        if (e().length() > 0) {
            str = ".";
        } else {
            str = "";
        }
        return String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", Integer.valueOf(a()), Integer.valueOf(b()), Integer.valueOf(c()), Integer.valueOf(d()), str, e());
    }
}
