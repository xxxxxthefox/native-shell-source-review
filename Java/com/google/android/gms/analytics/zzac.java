package com.google.android.gms.analytics;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzac {
    public static String encode(String input) {
        try {
            return URLEncoder.encode(input, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("URL encoding failed for: " + input);
        }
    }

    static Map<String, String> zzC(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().startsWith("&") && entry.getValue() != null) {
                String strSubstring = entry.getKey().substring(1);
                if (!TextUtils.isEmpty(strSubstring)) {
                    map2.put(strSubstring, entry.getValue());
                }
            }
        }
        return map2;
    }

    public static String zza(zzab zzabVar, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(zzabVar.zzgr());
        if (zzabVar.zzgt() > 0) {
            long jZzgt = j - zzabVar.zzgt();
            if (jZzgt >= 0) {
                sb.append("&qt").append("=").append(jZzgt);
            }
        }
        sb.append("&z").append("=").append(zzabVar.zzgs());
        return sb.toString();
    }
}
