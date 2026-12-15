package com.mobileapptracker;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface MATResponse {
    void didFailWithError(JSONObject jSONObject);

    void didSucceedWithData(JSONObject jSONObject);

    void enqueuedActionWithRefId(String str);
}
