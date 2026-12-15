package com.flurry.sdk;

import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jf f321a;

    public static synchronized jf a() {
        if (f321a == null) {
            f321a = new jf();
        }
        return f321a;
    }

    public static void b() {
        f321a = null;
    }

    private jf() {
    }

    public String c() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }

    public String d() {
        return TimeZone.getDefault().getID();
    }
}
