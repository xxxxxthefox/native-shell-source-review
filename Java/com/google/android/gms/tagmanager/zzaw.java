package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzaw {
    private static String zzayS;
    static Map<String, String> zzayT = new HashMap();

    zzaw() {
    }

    static String zzA(String str, String str2) {
        if (str2 != null) {
            return Uri.parse("http://hostname/?" + str).getQueryParameter(str2);
        }
        if (str.length() > 0) {
            return str;
        }
        return null;
    }

    static void zzdc(String str) {
        synchronized (zzaw.class) {
            zzayS = str;
        }
    }

    static String zzf(Context context, String str, String str2) {
        String string = zzayT.get(str);
        if (string == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            string = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
            zzayT.put(str, string);
        }
        return zzA(string, str2);
    }

    static void zzh(Context context, String str) {
        zzcu.zza(context, "gtm_install_referrer", "referrer", str);
        zzj(context, str);
    }

    static String zzi(Context context, String str) {
        if (zzayS == null) {
            synchronized (zzaw.class) {
                if (zzayS == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                    if (sharedPreferences != null) {
                        zzayS = sharedPreferences.getString("referrer", "");
                    } else {
                        zzayS = "";
                    }
                }
            }
        }
        return zzA(zzayS, str);
    }

    static void zzj(Context context, String str) {
        String strZzA = zzA(str, "conv");
        if (strZzA == null || strZzA.length() <= 0) {
            return;
        }
        zzayT.put(strZzA, str);
        zzcu.zza(context, "gtm_click_referrers", strZzA, str);
    }
}
