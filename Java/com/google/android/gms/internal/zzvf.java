package com.google.android.gms.internal;

import com.facebook.appevents.AppEventsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class zzvf {
    static zzd.zza zza(int i, JSONArray jSONArray, zzd.zza[] zzaVarArr, Set<Integer> set) throws JSONException, zzvl.zzg {
        int i2 = 0;
        if (set.contains(Integer.valueOf(i))) {
            zzdw("Value cycle detected. Current value reference: " + i + ".  Previous value references: " + set + ".");
        }
        Object objZza = zza(jSONArray, i, "values");
        if (zzaVarArr[i] != null) {
            return zzaVarArr[i];
        }
        set.add(Integer.valueOf(i));
        zzd.zza zzaVar = new zzd.zza();
        if (objZza instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) objZza;
            zzaVar.type = 2;
            zzaVar.zzgF = true;
            zzaVar.zzgw = new zzd.zza[jSONArray2.length()];
            while (i2 < zzaVar.zzgw.length) {
                zzaVar.zzgw[i2] = zza(jSONArray2.getInt(i2), jSONArray, zzaVarArr, set);
                i2++;
            }
        } else if (objZza instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objZza;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("escaping");
            if (jSONArrayOptJSONArray != null) {
                zzaVar.zzgE = new int[jSONArrayOptJSONArray.length()];
                for (int i3 = 0; i3 < zzaVar.zzgE.length; i3++) {
                    zzaVar.zzgE[i3] = jSONArrayOptJSONArray.getInt(i3);
                }
            }
            if (jSONObject.has("function_id")) {
                zzaVar.type = 5;
                zzaVar.zzgA = jSONObject.getString("function_id");
            } else if (jSONObject.has("macro_reference")) {
                zzaVar.type = 4;
                zzaVar.zzgF = true;
                zzaVar.zzgz = com.google.android.gms.tagmanager.zzde.zzg(zza(jSONObject.getInt("macro_reference"), jSONArray, zzaVarArr, set));
            } else if (!jSONObject.has("template_token")) {
                zzaVar.type = 3;
                zzaVar.zzgF = true;
                int length = jSONObject.length();
                zzaVar.zzgx = new zzd.zza[length];
                zzaVar.zzgy = new zzd.zza[length];
                Iterator<String> itKeys = jSONObject.keys();
                while (true) {
                    int i4 = i2;
                    if (!itKeys.hasNext()) {
                        break;
                    }
                    String next = itKeys.next();
                    zzaVar.zzgx[i4] = zza(new Integer(next).intValue(), jSONArray, zzaVarArr, set);
                    zzaVar.zzgy[i4] = zza(jSONObject.getInt(next), jSONArray, zzaVarArr, set);
                    i2 = i4 + 1;
                }
            } else {
                zzaVar.type = 7;
                zzaVar.zzgF = true;
                JSONArray jSONArray3 = jSONObject.getJSONArray("template_token");
                zzaVar.zzgD = new zzd.zza[jSONArray3.length()];
                while (i2 < zzaVar.zzgD.length) {
                    zzaVar.zzgD[i2] = zza(jSONArray3.getInt(i2), jSONArray, zzaVarArr, set);
                    i2++;
                }
            }
        } else if (objZza instanceof String) {
            zzaVar.zzgv = (String) objZza;
            zzaVar.type = 1;
        } else if (objZza instanceof Boolean) {
            zzaVar.zzgC = ((Boolean) objZza).booleanValue();
            zzaVar.type = 8;
        } else if (objZza instanceof Integer) {
            zzaVar.zzgB = ((Integer) objZza).intValue();
            zzaVar.type = 6;
        } else {
            zzdw("Invalid value type: " + objZza);
        }
        zzaVarArr[i] = zzaVar;
        set.remove(Integer.valueOf(i));
        return zzaVar;
    }

    static zzvl.zza zza(JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2, zzd.zza[] zzaVarArr, int i) throws JSONException, zzvl.zzg {
        zzvl.zzb zzbVarZzuu = zzvl.zza.zzuu();
        JSONArray jSONArray3 = jSONObject.getJSONArray("property");
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= jSONArray3.length()) {
                return zzbVarZzuu.zzuw();
            }
            JSONObject jSONObject2 = (JSONObject) zza(jSONArray, jSONArray3.getInt(i3), "properties");
            String str = (String) zza(jSONArray2, jSONObject2.getInt("key"), "key");
            zzd.zza zzaVar = (zzd.zza) zza(zzaVarArr, jSONObject2.getInt("value"), "value");
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzbVarZzuu.zzq(zzaVar);
            } else {
                zzbVarZzuu.zzb(str, zzaVar);
            }
            i2 = i3 + 1;
        }
    }

    static zzvl.zze zza(JSONObject jSONObject, List<zzvl.zza> list, List<zzvl.zza> list2, List<zzvl.zza> list3, zzd.zza[] zzaVarArr) throws JSONException {
        zzvl.zzf zzfVarZzuB = zzvl.zze.zzuB();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("positive_predicate");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("negative_predicate");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("add_tag");
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("remove_tag");
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("add_tag_rule_name");
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("remove_tag_rule_name");
        JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("add_macro");
        JSONArray jSONArrayOptJSONArray8 = jSONObject.optJSONArray("remove_macro");
        JSONArray jSONArrayOptJSONArray9 = jSONObject.optJSONArray("add_macro_rule_name");
        JSONArray jSONArrayOptJSONArray10 = jSONObject.optJSONArray("remove_macro_rule_name");
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= jSONArrayOptJSONArray.length()) {
                    break;
                }
                zzfVarZzuB.zzd(list3.get(jSONArrayOptJSONArray.getInt(i2)));
                i = i2 + 1;
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int i3 = 0;
            while (true) {
                int i4 = i3;
                if (i4 >= jSONArrayOptJSONArray2.length()) {
                    break;
                }
                zzfVarZzuB.zze(list3.get(jSONArrayOptJSONArray2.getInt(i4)));
                i3 = i4 + 1;
            }
        }
        if (jSONArrayOptJSONArray3 != null) {
            int i5 = 0;
            while (true) {
                int i6 = i5;
                if (i6 >= jSONArrayOptJSONArray3.length()) {
                    break;
                }
                zzfVarZzuB.zzf(list.get(jSONArrayOptJSONArray3.getInt(i6)));
                i5 = i6 + 1;
            }
        }
        if (jSONArrayOptJSONArray4 != null) {
            int i7 = 0;
            while (true) {
                int i8 = i7;
                if (i8 >= jSONArrayOptJSONArray4.length()) {
                    break;
                }
                zzfVarZzuB.zzg(list.get(jSONArrayOptJSONArray4.getInt(i8)));
                i7 = i8 + 1;
            }
        }
        if (jSONArrayOptJSONArray5 != null) {
            for (int i9 = 0; i9 < jSONArrayOptJSONArray5.length(); i9++) {
                zzfVarZzuB.zzdz(zzaVarArr[jSONArrayOptJSONArray5.getInt(i9)].zzgv);
            }
        }
        if (jSONArrayOptJSONArray6 != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray6.length(); i10++) {
                zzfVarZzuB.zzdA(zzaVarArr[jSONArrayOptJSONArray6.getInt(i10)].zzgv);
            }
        }
        if (jSONArrayOptJSONArray7 != null) {
            int i11 = 0;
            while (true) {
                int i12 = i11;
                if (i12 >= jSONArrayOptJSONArray7.length()) {
                    break;
                }
                zzfVarZzuB.zzh(list2.get(jSONArrayOptJSONArray7.getInt(i12)));
                i11 = i12 + 1;
            }
        }
        if (jSONArrayOptJSONArray8 != null) {
            int i13 = 0;
            while (true) {
                int i14 = i13;
                if (i14 >= jSONArrayOptJSONArray8.length()) {
                    break;
                }
                zzfVarZzuB.zzi(list2.get(jSONArrayOptJSONArray8.getInt(i14)));
                i13 = i14 + 1;
            }
        }
        if (jSONArrayOptJSONArray9 != null) {
            for (int i15 = 0; i15 < jSONArrayOptJSONArray9.length(); i15++) {
                zzfVarZzuB.zzdB(zzaVarArr[jSONArrayOptJSONArray9.getInt(i15)].zzgv);
            }
        }
        if (jSONArrayOptJSONArray10 != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray10.length(); i16++) {
                zzfVarZzuB.zzdC(zzaVarArr[jSONArrayOptJSONArray10.getInt(i16)].zzgv);
            }
        }
        return zzfVarZzuB.zzuM();
    }

    private static <T> T zza(JSONArray jSONArray, int i, String str) throws zzvl.zzg {
        if (i >= 0 && i < jSONArray.length()) {
            try {
                return (T) jSONArray.get(i);
            } catch (JSONException e) {
            }
        }
        zzdw("Index out of bounds detected: " + i + " in " + str);
        return null;
    }

    private static <T> T zza(T[] tArr, int i, String str) throws zzvl.zzg {
        if (i < 0 || i >= tArr.length) {
            zzdw("Index out of bounds detected: " + i + " in " + str);
        }
        return tArr[i];
    }

    static List<zzvl.zza> zza(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, zzd.zza[] zzaVarArr) throws JSONException, zzvl.zzg {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(zza(jSONArray.getJSONObject(i), jSONArray2, jSONArray3, zzaVarArr, i));
        }
        return arrayList;
    }

    static zzvl.zzc zzdd(String str) throws JSONException, zzvl.zzg {
        JSONObject jSONObject = new JSONObject(str);
        Object obj = jSONObject.get("resource");
        if (!(obj instanceof JSONObject)) {
            throw new zzvl.zzg("Resource map not found");
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        zzvl.zzd zzdVarZzux = zzvl.zzc.zzux();
        zzd.zza[] zzaVarArrZzf = zzf(jSONObject2);
        JSONArray jSONArray = jSONObject2.getJSONArray("properties");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("key");
        List<zzvl.zza> listZza = zza(jSONObject2.getJSONArray("tags"), jSONArray, jSONArray2, zzaVarArrZzf);
        List<zzvl.zza> listZza2 = zza(jSONObject2.getJSONArray("predicates"), jSONArray, jSONArray2, zzaVarArrZzf);
        List<zzvl.zza> listZza3 = zza(jSONObject2.getJSONArray("macros"), jSONArray, jSONArray2, zzaVarArrZzf);
        Iterator<zzvl.zza> it = listZza3.iterator();
        while (it.hasNext()) {
            zzdVarZzux.zzc(it.next());
        }
        JSONArray jSONArray3 = jSONObject2.getJSONArray("rules");
        for (int i = 0; i < jSONArray3.length(); i++) {
            zzdVarZzux.zzb(zza(jSONArray3.getJSONObject(i), listZza, listZza3, listZza2, zzaVarArrZzf));
        }
        zzdVarZzux.zzdy(AppEventsConstants.EVENT_PARAM_VALUE_YES);
        zzdVarZzux.zzhk(1);
        if (jSONObject.optJSONArray("runtime") != null) {
        }
        return zzdVarZzux.zzuA();
    }

    private static void zzdw(String str) throws zzvl.zzg {
        com.google.android.gms.tagmanager.zzbf.zzZ(str);
        throw new zzvl.zzg(str);
    }

    static zzd.zza[] zzf(JSONObject jSONObject) throws JSONException, zzvl.zzg {
        Object objOpt = jSONObject.opt("values");
        if (!(objOpt instanceof JSONArray)) {
            throw new zzvl.zzg("Missing Values list");
        }
        JSONArray jSONArray = (JSONArray) objOpt;
        zzd.zza[] zzaVarArr = new zzd.zza[jSONArray.length()];
        for (int i = 0; i < zzaVarArr.length; i++) {
            zza(i, jSONArray, zzaVarArr, new HashSet(0));
        }
        return zzaVarArr;
    }
}
