package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.common.images.WebImage;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class zzkh {
    private static final zzkc zzKh = new zzkc("MetadataUtils");
    private static final String[] zzLn = {"Z", "+hh", "+hhmm", "+hh:mm"};
    private static final String zzLo = "yyyyMMdd'T'HHmmss" + zzLn[0];

    public static String zza(Calendar calendar) {
        if (calendar == null) {
            zzKh.zzb("Calendar object cannot be null", new Object[0]);
            return null;
        }
        String str = zzLo;
        if (calendar.get(11) == 0 && calendar.get(12) == 0 && calendar.get(13) == 0) {
            str = "yyyyMMdd";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        simpleDateFormat.setTimeZone(calendar.getTimeZone());
        String str2 = simpleDateFormat.format(calendar.getTime());
        return str2.endsWith("+0000") ? str2.replace("+0000", zzLn[0]) : str2;
    }

    public static void zza(List<WebImage> list, JSONObject jSONObject) {
        try {
            list.clear();
            JSONArray jSONArray = jSONObject.getJSONArray("images");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    list.add(new WebImage(jSONArray.getJSONObject(i)));
                } catch (IllegalArgumentException e) {
                }
            }
        } catch (JSONException e2) {
        }
    }

    public static void zza(JSONObject jSONObject, List<WebImage> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<WebImage> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJson());
        }
        try {
            jSONObject.put("images", jSONArray);
        } catch (JSONException e) {
        }
    }

    public static Calendar zzaQ(String str) {
        if (TextUtils.isEmpty(str)) {
            zzKh.zzb("Input string is empty or null", new Object[0]);
            return null;
        }
        String strZzaR = zzaR(str);
        if (TextUtils.isEmpty(strZzaR)) {
            zzKh.zzb("Invalid date format", new Object[0]);
            return null;
        }
        String strZzaS = zzaS(str);
        String str2 = "yyyyMMdd";
        if (!TextUtils.isEmpty(strZzaS)) {
            strZzaR = strZzaR + "T" + strZzaS;
            str2 = strZzaS.length() == "HHmmss".length() ? "yyyyMMdd'T'HHmmss" : zzLo;
        }
        Calendar gregorianCalendar = GregorianCalendar.getInstance();
        try {
            gregorianCalendar.setTime(new SimpleDateFormat(str2).parse(strZzaR));
            return gregorianCalendar;
        } catch (ParseException e) {
            zzKh.zzb("Error parsing string: %s", e.getMessage());
            return null;
        }
    }

    private static String zzaR(String str) {
        if (TextUtils.isEmpty(str)) {
            zzKh.zzb("Input string is empty or null", new Object[0]);
            return null;
        }
        try {
            return str.substring(0, "yyyyMMdd".length());
        } catch (IndexOutOfBoundsException e) {
            zzKh.zzc("Error extracting the date: %s", e.getMessage());
            return null;
        }
    }

    private static String zzaS(String str) {
        if (TextUtils.isEmpty(str)) {
            zzKh.zzb("string is empty or null", new Object[0]);
            return null;
        }
        int iIndexOf = str.indexOf(84);
        int i = iIndexOf + 1;
        if (iIndexOf != "yyyyMMdd".length()) {
            zzKh.zzb("T delimeter is not found", new Object[0]);
            return null;
        }
        try {
            String strSubstring = str.substring(i);
            if (strSubstring.length() == "HHmmss".length()) {
                return strSubstring;
            }
            switch (strSubstring.charAt("HHmmss".length())) {
                case '+':
                case '-':
                    if (zzaT(strSubstring)) {
                        return strSubstring.replaceAll("([\\+\\-]\\d\\d):(\\d\\d)", "$1$2");
                    }
                    return null;
                case 'Z':
                    if (strSubstring.length() == "HHmmss".length() + zzLn[0].length()) {
                        return strSubstring.substring(0, strSubstring.length() - 1) + "+0000";
                    }
                    return null;
                default:
                    return null;
            }
        } catch (IndexOutOfBoundsException e) {
            zzKh.zzb("Error extracting the time substring: %s", e.getMessage());
            return null;
        }
    }

    private static boolean zzaT(String str) {
        int length = str.length();
        int length2 = "HHmmss".length();
        return length == zzLn[1].length() + length2 || length == zzLn[2].length() + length2 || length == length2 + zzLn[3].length();
    }
}
