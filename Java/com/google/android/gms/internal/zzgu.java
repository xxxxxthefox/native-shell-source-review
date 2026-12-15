package com.google.android.gms.internal;

import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgu implements zzgt.zza<zzcl> {
    @Override // com.google.android.gms.internal.zzgt.zza
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public zzcl zza(zzgt zzgtVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        return new zzcl(jSONObject.getString("headline"), zzgtVar.zza(jSONObject, "image", true).get(), jSONObject.getString("body"), zzgtVar.zza(jSONObject, "app_icon", true).get(), jSONObject.getString("call_to_action"), jSONObject.optDouble("rating", -1.0d), jSONObject.optString("store"), jSONObject.optString("price"));
    }
}
