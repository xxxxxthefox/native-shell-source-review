package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.facebook.share.internal.ShareConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzey extends Handler {
    private final zzex zzuM;

    public zzey(Context context) {
        this(new zzez(context));
    }

    public zzey(zzex zzexVar) {
        this.zzuM = zzexVar;
    }

    private void zzb(JSONObject jSONObject) {
        try {
            this.zzuM.zza(jSONObject.getString("request_id"), jSONObject.getString("base_url"), jSONObject.getString("html"));
        } catch (Exception e) {
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        try {
            Bundle data = msg.getData();
            if (data == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(data.getString(ShareConstants.WEB_DIALOG_PARAM_DATA));
            if ("fetch_html".equals(jSONObject.getString("message_name"))) {
                zzb(jSONObject);
            }
        } catch (Exception e) {
        }
    }
}
