package com.amazon.device.iap.internal.c;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PendingReceipt.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f190a;
    private final String b;
    private final long c;
    private final String d;

    public String a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public c(String str, String str2, String str3, long j) {
        this.f190a = str;
        this.b = str2;
        this.d = str3;
        this.c = j;
    }

    public static c a(String str) throws d {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new c(jSONObject.getString("KEY_USER_ID"), jSONObject.getString("KEY_RECEIPT_STRING"), jSONObject.getString("KEY_REQUEST_ID"), jSONObject.getLong("KEY_TIMESTAMP"));
        } catch (Throwable th) {
            throw new d("Input invalid for PendingReceipt Object:" + str, th);
        }
    }

    public String d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("KEY_USER_ID", this.f190a);
        jSONObject.put("KEY_RECEIPT_STRING", this.b);
        jSONObject.put("KEY_REQUEST_ID", this.d);
        jSONObject.put("KEY_TIMESTAMP", this.c);
        return jSONObject.toString();
    }
}
