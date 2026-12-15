package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzvl;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class zzay {
    public static zzvl.zzc zzdd(String str) throws JSONException {
        com.google.android.gms.internal.zzd.zza zzaVarZzq = zzq(new JSONObject(str));
        zzvl.zzd zzdVarZzux = zzvl.zzc.zzux();
        for (int i = 0; i < zzaVarZzq.zzgx.length; i++) {
            zzdVarZzux.zzc(zzvl.zza.zzuu().zzb(com.google.android.gms.internal.zzb.INSTANCE_NAME.toString(), zzaVarZzq.zzgx[i]).zzb(com.google.android.gms.internal.zzb.FUNCTION.toString(), zzde.zzdo(zzm.zzsG())).zzb(zzm.zzsH(), zzaVarZzq.zzgy[i]).zzuw());
        }
        return zzdVarZzux.zzuA();
    }

    private static com.google.android.gms.internal.zzd.zza zzq(Object obj) throws JSONException {
        return zzde.zzx(zzr(obj));
    }

    static Object zzr(Object obj) throws JSONException {
        if (obj instanceof JSONArray) {
            throw new RuntimeException("JSONArrays are not supported");
        }
        if (JSONObject.NULL.equals(obj)) {
            throw new RuntimeException("JSON nulls are not supported");
        }
        if (!(obj instanceof JSONObject)) {
            return obj;
        }
        JSONObject jSONObject = (JSONObject) obj;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, zzr(jSONObject.get(next)));
        }
        return map;
    }
}
