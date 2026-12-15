package com.flurry.sdk;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public class jj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jj f328a;
    private static final String b = jj.class.getSimpleName();

    public static synchronized jj a() {
        if (f328a == null) {
            f328a = new jj();
        }
        return f328a;
    }

    public static void b() {
        f328a = null;
    }

    private jj() {
    }

    public String c() {
        TelephonyManager telephonyManager = (TelephonyManager) jo.a().c().getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        return telephonyManager.getNetworkOperatorName();
    }

    public String d() {
        TelephonyManager telephonyManager = (TelephonyManager) jo.a().c().getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        return telephonyManager.getNetworkOperator();
    }
}
