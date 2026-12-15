package com.flurry.sdk;

import android.location.Location;
import bolts.MeasurementEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ic extends kh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f232a = ic.class.getSimpleName();

    public String a(String str, Map<String, String> map) {
        String strA = a(str);
        while (strA != null) {
            str = a(str, strA, map);
            strA = a(str);
        }
        return str;
    }

    private String a(String str, String str2, Map<String, String> map) {
        if (a("timestamp_epoch_millis", str2)) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            kc.a(3, f232a, "Replacing param timestamp_epoch_millis with: " + strValueOf);
            return str.replace(str2, lp.c(strValueOf));
        }
        if (a("session_duration_millis", str2)) {
            String string = Long.toString(jb.a().f());
            kc.a(3, f232a, "Replacing param session_duration_millis with: " + string);
            return str.replace(str2, lp.c(string));
        }
        if (a("fg_timespent_millis", str2)) {
            String string2 = Long.toString(jb.a().f());
            kc.a(3, f232a, "Replacing param fg_timespent_millis with: " + string2);
            return str.replace(str2, lp.c(string2));
        }
        if (a("install_referrer", str2)) {
            String strB = new hj().b();
            if (strB == null) {
                strB = "";
            }
            kc.a(3, f232a, "Replacing param install_referrer with: " + strB);
            return str.replace(str2, lp.c(strB));
        }
        if (a("geo_latitude", str2)) {
            Location locationE = jg.a().e();
            String str3 = locationE != null ? "" + lp.a(locationE.getLatitude(), 3) : "";
            kc.a(3, f232a, "Replacing param geo_latitude with: " + str3);
            return str.replace(str2, lp.c(str3));
        }
        if (a("geo_longitude", str2)) {
            Location locationE2 = jg.a().e();
            String str4 = locationE2 != null ? "" + lp.a(locationE2.getLongitude(), 3) : "";
            kc.a(3, f232a, "Replacing param geo_longitude with: " + str4);
            return str.replace(str2, lp.c(str4));
        }
        if (a("publisher_user_id", str2)) {
            String str5 = (String) lg.a().a("UserId");
            kc.a(3, f232a, "Replacing param publisher_user_id with: " + str5);
            return str.replace(str2, lp.c(str5));
        }
        if (a(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY, str2)) {
            if (map != null && map.containsKey(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY)) {
                kc.a(3, f232a, "Replacing param event_name with: " + map.get(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY));
                return str.replace(str2, lp.c(map.get(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY)));
            }
            kc.a(3, f232a, "Replacing param event_name with empty string");
            return str.replace(str2, "");
        }
        if (a("event_time_millis", str2)) {
            if (map != null && map.containsKey("event_time_millis")) {
                kc.a(3, f232a, "Replacing param event_time_millis with: " + map.get("event_time_millis"));
                return str.replace(str2, lp.c(map.get("event_time_millis")));
            }
            kc.a(3, f232a, "Replacing param event_time_millis with empty string");
            return str.replace(str2, "");
        }
        kc.a(3, f232a, "Unknown param: " + str2);
        return str.replace(str2, "");
    }
}
