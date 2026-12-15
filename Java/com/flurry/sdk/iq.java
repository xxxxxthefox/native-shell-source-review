package com.flurry.sdk;

import android.text.TextUtils;
import bolts.MeasurementEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class iq implements kx<hq> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f279a = iq.class.getSimpleName();

    @Override // com.flurry.sdk.kx
    public void a(OutputStream outputStream, hq hqVar) throws IOException {
        throw new IOException("Serialize not supported for response");
    }

    @Override // com.flurry.sdk.kx
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public hq b(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        String str = new String(lp.a(inputStream));
        kc.a(5, f279a, "Proton response string: " + str);
        hq hqVar = new hq();
        try {
            JSONObject jSONObject = new JSONObject(str);
            hqVar.f219a = jSONObject.optLong("issued_at", -1L);
            hqVar.b = jSONObject.optLong("refresh_ttl", 3600L);
            hqVar.c = jSONObject.optLong("expiration_ttl", 86400L);
            a(hqVar, jSONObject);
            b(hqVar, jSONObject);
            c(hqVar, jSONObject);
            return hqVar;
        } catch (JSONException e) {
            throw new IOException("Exception while deserialize: ", e);
        }
    }

    private void a(hq hqVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global_settings");
        hqVar.d = new hx();
        if (jSONObjectOptJSONObject != null) {
            hqVar.d.f225a = b(jSONObjectOptJSONObject.optString("log_level"));
        }
    }

    private void b(hq hqVar, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pulse");
        ho hoVar = new ho();
        if (jSONObjectOptJSONObject != null) {
            a(hoVar, jSONObjectOptJSONObject.optJSONArray("callbacks"));
            hoVar.b = jSONObjectOptJSONObject.optInt("max_callback_retries", 3);
            hoVar.c = jSONObjectOptJSONObject.optInt("max_callback_attempts_per_report", 15);
            hoVar.d = jSONObjectOptJSONObject.optInt("max_report_delay_seconds", 600);
            hoVar.e = jSONObjectOptJSONObject.optString("agent_report_url", "");
        }
        hqVar.e = hoVar;
    }

    private void c(hq hqVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("analytics");
        hqVar.f = new ia();
        if (jSONObjectOptJSONObject != null) {
            hqVar.f.b = jSONObjectOptJSONObject.optBoolean("analytics_enabled", true);
            hqVar.f.f228a = jSONObjectOptJSONObject.optInt("max_session_properties", 10);
        }
    }

    private void a(ho hoVar, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    hn hnVar = new hn();
                    hnVar.b = jSONObjectOptJSONObject2.optString("partner", "");
                    a(hnVar, jSONObjectOptJSONObject2.optJSONArray("events"));
                    hnVar.d = a(jSONObjectOptJSONObject2.optString("method"));
                    hnVar.e = jSONObjectOptJSONObject2.optString("uri_template", "");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("body_template");
                    if (jSONObjectOptJSONObject3 != null) {
                        String strOptString = jSONObjectOptJSONObject3.optString("string", "null");
                        if (!strOptString.equals("null")) {
                            hnVar.f = strOptString;
                        }
                    }
                    hnVar.g = jSONObjectOptJSONObject2.optInt("max_redirects", 5);
                    hnVar.h = jSONObjectOptJSONObject2.optInt("connect_timeout", 20);
                    hnVar.i = jSONObjectOptJSONObject2.optInt("request_timeout", 20);
                    hnVar.f216a = jSONObjectOptJSONObject2.optLong("callback_id", -1L);
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("headers");
                    if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("map")) != null) {
                        hnVar.j = lq.a(jSONObjectOptJSONObject);
                    }
                    arrayList.add(hnVar);
                }
            }
            hoVar.f217a = arrayList;
        }
    }

    private void a(hn hnVar, JSONArray jSONArray) {
        String[] strArr;
        if (jSONArray != null) {
            ArrayList arrayList = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("string")) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        ht htVar = new ht();
                        htVar.f222a = jSONObjectOptJSONObject.optString("string", "");
                        arrayList.add(htVar);
                    } else if (jSONObjectOptJSONObject.has("com.flurry.proton.generated.avro.v2.EventParameterCallbackTrigger")) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("com.flurry.proton.generated.avro.v2.EventParameterCallbackTrigger");
                        if (jSONObjectOptJSONObject2 != null) {
                            hu huVar = new hu();
                            huVar.f222a = jSONObjectOptJSONObject2.optString(MeasurementEvent.MEASUREMENT_EVENT_NAME_KEY, "");
                            huVar.c = jSONObjectOptJSONObject2.optString("event_parameter_name", "");
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("event_parameter_values");
                            if (jSONArrayOptJSONArray != null) {
                                String[] strArr2 = new String[jSONArrayOptJSONArray.length()];
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    strArr2[i2] = jSONArrayOptJSONArray.optString(i2, "");
                                }
                                strArr = strArr2;
                            } else {
                                strArr = new String[0];
                            }
                            huVar.d = strArr;
                            arrayList.add(huVar);
                        }
                    }
                }
            }
            hnVar.c = arrayList;
        }
    }

    private in a(String str) {
        in inVar = in.GET;
        try {
            return !TextUtils.isEmpty(str) ? (in) Enum.valueOf(in.class, str) : inVar;
        } catch (Exception e) {
            return inVar;
        }
    }

    private hy b(String str) {
        hy hyVar = hy.OFF;
        try {
            return !TextUtils.isEmpty(str) ? (hy) Enum.valueOf(hy.class, str) : hyVar;
        } catch (Exception e) {
            return hyVar;
        }
    }
}
