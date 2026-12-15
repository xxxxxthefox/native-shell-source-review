package com.google.ads.interactivemedia.v3.b.a;

import android.util.Log;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public List<Float> adCuePoints;
    public com.google.ads.interactivemedia.v3.b.a.a adData;
    public long adTimeUpdateMs;
    public String adUiStyle;
    public Map<String, c> companions;
    public int errorCode;
    public String errorMessage;
    public String innerError;
    public SortedSet<Float> internalCuePoints;
    public String ln;
    public a logData;
    public String m;
    public String n;
    public String translation;
    public String videoUrl;

    /* JADX INFO: compiled from: IMASDK */
    public class a {
        public int errorCode;
        public String errorMessage;
        public String innerError;
        public String type;

        public Map<String, String> constructMap() {
            HashMap map = new HashMap();
            map.put("type", this.type);
            map.put("errorCode", String.valueOf(this.errorCode));
            map.put("errorMessage", this.errorMessage);
            if (this.innerError != null) {
                map.put("innerError", this.innerError);
            }
            return map;
        }

        public String toString() {
            return String.format("Log[type=%s, errorCode=%s, errorMessage=%s, innerError=%s]", this.type, Integer.valueOf(this.errorCode), this.errorMessage, this.innerError);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("JavaScriptMsgData[");
        for (Field field : e.class.getFields()) {
            try {
                Object obj = field.get(this);
                sb.append(field.getName()).append(":");
                sb.append(obj).append(",");
            } catch (IllegalAccessException e) {
                Log.e("IMASDK", "IllegalAccessException occurred", e);
            } catch (IllegalArgumentException e2) {
                Log.e("IMASDK", "IllegalArgumentException occurred", e2);
            }
        }
        return sb.append("]").toString();
    }
}
