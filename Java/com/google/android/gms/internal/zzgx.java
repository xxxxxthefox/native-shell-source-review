package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.internal.AnalyticsEvents;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzgx {
    private static final SimpleDateFormat zzxu = new SimpleDateFormat("yyyyMMdd");

    public static zzgq zza(Context context, zzgo zzgoVar, String str) {
        zzgq zzgqVar;
        List<String> list;
        List<String> list2;
        List<String> list3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("ad_base_url", null);
            String strOptString2 = jSONObject.optString("ad_url", null);
            String strOptString3 = jSONObject.optString("ad_size", null);
            String strOptString4 = jSONObject.optString("ad_html", null);
            long j = -1;
            String strOptString5 = jSONObject.optString("debug_dialog", null);
            long j2 = jSONObject.has("interstitial_timeout") ? (long) (jSONObject.getDouble("interstitial_timeout") * 1000.0d) : -1L;
            String strOptString6 = jSONObject.optString("orientation", null);
            int iZzex = -1;
            if ("portrait".equals(strOptString6)) {
                iZzex = zzab.zzaO().zzey();
            } else if ("landscape".equals(strOptString6)) {
                iZzex = zzab.zzaO().zzex();
            }
            if (TextUtils.isEmpty(strOptString4)) {
                if (TextUtils.isEmpty(strOptString2)) {
                    zzhx.zzac("Could not parse the mediation config: Missing required ad_html or ad_url field.");
                    return new zzgq(0);
                }
                zzgq zzgqVarZza = zzgw.zza(context, zzgoVar.zzlP.zzzH, strOptString2, null, null);
                strOptString = zzgqVarZza.zzus;
                strOptString4 = zzgqVarZza.zzwG;
                j = zzgqVarZza.zzwM;
                zzgqVar = zzgqVarZza;
            } else {
                if (TextUtils.isEmpty(strOptString)) {
                    zzhx.zzac("Could not parse the mediation config: Missing required ad_base_url field");
                    return new zzgq(0);
                }
                zzgqVar = null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_urls");
            List<String> linkedList = zzgqVar == null ? null : zzgqVar.zzst;
            if (jSONArrayOptJSONArray != null) {
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    linkedList.add(jSONArrayOptJSONArray.getString(i));
                }
                list = linkedList;
            } else {
                list = linkedList;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("impression_urls");
            List<String> linkedList2 = zzgqVar == null ? null : zzgqVar.zzsu;
            if (jSONArrayOptJSONArray2 != null) {
                if (linkedList2 == null) {
                    linkedList2 = new LinkedList<>();
                }
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    linkedList2.add(jSONArrayOptJSONArray2.getString(i2));
                }
                list2 = linkedList2;
            } else {
                list2 = linkedList2;
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("manual_impression_urls");
            List<String> linkedList3 = zzgqVar == null ? null : zzgqVar.zzwK;
            if (jSONArrayOptJSONArray3 != null) {
                if (linkedList3 == null) {
                    linkedList3 = new LinkedList<>();
                }
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    linkedList3.add(jSONArrayOptJSONArray3.getString(i3));
                }
                list3 = linkedList3;
            } else {
                list3 = linkedList3;
            }
            if (zzgqVar != null) {
                if (zzgqVar.orientation != -1) {
                    iZzex = zzgqVar.orientation;
                }
                if (zzgqVar.zzwH > 0) {
                    j2 = zzgqVar.zzwH;
                }
            }
            String strOptString7 = jSONObject.optString("active_view");
            boolean zOptBoolean = jSONObject.optBoolean("ad_is_javascript", false);
            return new zzgq(strOptString, strOptString4, list, list2, j2, jSONObject.optBoolean("mediation", false), jSONObject.optLong("mediation_config_cache_time_milliseconds", -1L), list3, jSONObject.optLong("refresh_interval_milliseconds", -1L), iZzex, strOptString3, j, strOptString5, zOptBoolean, zOptBoolean ? jSONObject.optString("ad_passback_url", null) : null, strOptString7, jSONObject.optBoolean("custom_render_allowed", false), jSONObject.optBoolean(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, false), zzgoVar.zzwv, jSONObject.optBoolean("content_url_opted_out", false), jSONObject.optBoolean("prefetch", false));
        } catch (JSONException e) {
            zzhx.zzac("Could not parse the mediation config: " + e.getMessage());
            return new zzgq(0);
        }
    }

    public static JSONObject zza(zzgo zzgoVar, zzhb zzhbVar, Location location, zzbv zzbvVar) {
        try {
            HashMap map = new HashMap();
            List<String> listZzbW = zzbvVar.zzbW();
            if (listZzbW.size() > 0) {
                map.put("eid", TextUtils.join(",", listZzbW));
            }
            if (zzgoVar.zzwm != null) {
                map.put("ad_pos", zzgoVar.zzwm);
            }
            zza((HashMap<String, Object>) map, zzgoVar.zzwn);
            map.put("format", zzgoVar.zzlV.zzpa);
            if (zzgoVar.zzlV.width == -1) {
                map.put("smart_w", "full");
            }
            if (zzgoVar.zzlV.height == -2) {
                map.put("smart_h", "auto");
            }
            if (zzgoVar.zzlV.zzpc != null) {
                StringBuilder sb = new StringBuilder();
                for (zzba zzbaVar : zzgoVar.zzlV.zzpc) {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    sb.append(zzbaVar.width == -1 ? (int) (zzbaVar.widthPixels / zzhbVar.zzwz) : zzbaVar.width);
                    sb.append("x");
                    sb.append(zzbaVar.height == -2 ? (int) (zzbaVar.heightPixels / zzhbVar.zzwz) : zzbaVar.height);
                }
                map.put("sz", sb);
            }
            if (zzgoVar.zzwt != 0) {
                map.put("native_version", Integer.valueOf(zzgoVar.zzwt));
                map.put("native_templates", zzgoVar.zzmf);
            }
            map.put("slotname", zzgoVar.zzlM);
            map.put("pn", zzgoVar.applicationInfo.packageName);
            if (zzgoVar.zzwo != null) {
                map.put("vc", Integer.valueOf(zzgoVar.zzwo.versionCode));
            }
            map.put("ms", zzgoVar.zzwp);
            map.put("seq_num", zzgoVar.zzwq);
            map.put("session_id", zzgoVar.zzwr);
            map.put("js", zzgoVar.zzlP.zzzH);
            zza((HashMap<String, Object>) map, zzhbVar);
            map.put("fdz", new Integer(zzbvVar.zzbX()));
            if (zzgoVar.zzwn.versionCode >= 2 && zzgoVar.zzwn.zzoT != null) {
                zza((HashMap<String, Object>) map, zzgoVar.zzwn.zzoT);
            }
            if (zzgoVar.versionCode >= 2) {
                map.put("quality_signals", zzgoVar.zzws);
            }
            if (zzgoVar.versionCode >= 4 && zzgoVar.zzwv) {
                map.put("forceHttps", Boolean.valueOf(zzgoVar.zzwv));
            }
            if (zzgoVar.versionCode >= 4 && zzgoVar.zzwu != null) {
                map.put("content_info", zzgoVar.zzwu);
            }
            if (zzgoVar.versionCode >= 5) {
                map.put("u_sd", Float.valueOf(zzgoVar.zzwz));
                map.put("sh", Integer.valueOf(zzgoVar.zzwy));
                map.put("sw", Integer.valueOf(zzgoVar.zzwx));
            } else {
                map.put("u_sd", Float.valueOf(zzhbVar.zzwz));
                map.put("sh", Integer.valueOf(zzhbVar.zzwy));
                map.put("sw", Integer.valueOf(zzhbVar.zzwx));
            }
            if (zzgoVar.versionCode >= 6) {
                if (!TextUtils.isEmpty(zzgoVar.zzwA)) {
                    try {
                        map.put("view_hierarchy", new JSONObject(zzgoVar.zzwA));
                    } catch (JSONException e) {
                        zzhx.zzd("Problem serializing view hierarchy to JSON", e);
                    }
                }
                if (zzca.zzqL.get().booleanValue() && zzgoVar.zzwB) {
                    map.put("ga_hid", Integer.valueOf(zzgoVar.zzwC));
                    map.put("ga_cid", zzgoVar.zzwD);
                }
                map.put("correlation_id", Long.valueOf(zzgoVar.zzwE));
            }
            if (zzgoVar.versionCode >= 7) {
                map.put("request_id", zzgoVar.zzwF);
            }
            if (zzhx.zzA(2)) {
                zzhx.zzab("Ad Request JSON: " + zzab.zzaM().zzw(map).toString(2));
            }
            return zzab.zzaM().zzw(map);
        } catch (JSONException e2) {
            zzhx.zzac("Problem serializing ad request to JSON: " + e2.getMessage());
            return null;
        }
    }

    private static void zza(HashMap<String, Object> map, Location location) {
        HashMap map2 = new HashMap();
        Float fValueOf = Float.valueOf(location.getAccuracy() * 1000.0f);
        Long lValueOf = Long.valueOf(location.getTime() * 1000);
        Long lValueOf2 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
        Long lValueOf3 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
        map2.put("radius", fValueOf);
        map2.put("lat", lValueOf2);
        map2.put("long", lValueOf3);
        map2.put("time", lValueOf);
        map.put("uule", map2);
    }

    private static void zza(HashMap<String, Object> map, zzax zzaxVar) {
        String strZzep = zzhk.zzep();
        if (strZzep != null) {
            map.put("abf", strZzep);
        }
        if (zzaxVar.zzoL != -1) {
            map.put("cust_age", zzxu.format(new Date(zzaxVar.zzoL)));
        }
        if (zzaxVar.extras != null) {
            map.put("extras", zzaxVar.extras);
        }
        if (zzaxVar.zzoM != -1) {
            map.put("cust_gender", Integer.valueOf(zzaxVar.zzoM));
        }
        if (zzaxVar.zzoN != null) {
            map.put("kw", zzaxVar.zzoN);
        }
        if (zzaxVar.zzoP != -1) {
            map.put("tag_for_child_directed_treatment", Integer.valueOf(zzaxVar.zzoP));
        }
        if (zzaxVar.zzoO) {
            map.put("adtest", "on");
        }
        if (zzaxVar.versionCode >= 2) {
            if (zzaxVar.zzoQ) {
                map.put("d_imp_hdr", 1);
            }
            if (!TextUtils.isEmpty(zzaxVar.zzoR)) {
                map.put("ppid", zzaxVar.zzoR);
            }
            if (zzaxVar.zzoS != null) {
                zza(map, zzaxVar.zzoS);
            }
        }
        if (zzaxVar.versionCode >= 3 && zzaxVar.zzoU != null) {
            map.put("url", zzaxVar.zzoU);
        }
        if (zzaxVar.versionCode >= 5) {
            if (zzaxVar.zzoW != null) {
                map.put("custom_targeting", zzaxVar.zzoW);
            }
            if (zzaxVar.zzoX != null) {
                map.put("category_exclusions", zzaxVar.zzoX);
            }
            if (zzaxVar.zzoY != null) {
                map.put("request_agent", zzaxVar.zzoY);
            }
        }
    }

    private static void zza(HashMap<String, Object> map, zzbs zzbsVar) {
        String str;
        String str2 = null;
        if (Color.alpha(zzbsVar.zzpN) != 0) {
            map.put("acolor", zzy(zzbsVar.zzpN));
        }
        if (Color.alpha(zzbsVar.backgroundColor) != 0) {
            map.put("bgcolor", zzy(zzbsVar.backgroundColor));
        }
        if (Color.alpha(zzbsVar.zzpO) != 0 && Color.alpha(zzbsVar.zzpP) != 0) {
            map.put("gradientto", zzy(zzbsVar.zzpO));
            map.put("gradientfrom", zzy(zzbsVar.zzpP));
        }
        if (Color.alpha(zzbsVar.zzpQ) != 0) {
            map.put("bcolor", zzy(zzbsVar.zzpQ));
        }
        map.put("bthick", Integer.toString(zzbsVar.zzpR));
        switch (zzbsVar.zzpS) {
            case 0:
                str = "none";
                break;
            case 1:
                str = "dashed";
                break;
            case 2:
                str = "dotted";
                break;
            case 3:
                str = "solid";
                break;
            default:
                str = null;
                break;
        }
        if (str != null) {
            map.put("btype", str);
        }
        switch (zzbsVar.zzpT) {
            case 0:
                str2 = "light";
                break;
            case 1:
                str2 = "medium";
                break;
            case 2:
                str2 = "dark";
                break;
        }
        if (str2 != null) {
            map.put("callbuttoncolor", str2);
        }
        if (zzbsVar.zzpU != null) {
            map.put("channel", zzbsVar.zzpU);
        }
        if (Color.alpha(zzbsVar.zzpV) != 0) {
            map.put("dcolor", zzy(zzbsVar.zzpV));
        }
        if (zzbsVar.zzpW != null) {
            map.put("font", zzbsVar.zzpW);
        }
        if (Color.alpha(zzbsVar.zzpX) != 0) {
            map.put("hcolor", zzy(zzbsVar.zzpX));
        }
        map.put("headersize", Integer.toString(zzbsVar.zzpY));
        if (zzbsVar.zzpZ != null) {
            map.put("q", zzbsVar.zzpZ);
        }
    }

    private static void zza(HashMap<String, Object> map, zzhb zzhbVar) {
        map.put("am", Integer.valueOf(zzhbVar.zzxY));
        map.put("cog", zzw(zzhbVar.zzxZ));
        map.put("coh", zzw(zzhbVar.zzya));
        if (!TextUtils.isEmpty(zzhbVar.zzyb)) {
            map.put("carrier", zzhbVar.zzyb);
        }
        map.put("gl", zzhbVar.zzyc);
        if (zzhbVar.zzyd) {
            map.put("simulator", 1);
        }
        map.put("ma", zzw(zzhbVar.zzye));
        map.put("sp", zzw(zzhbVar.zzyf));
        map.put("hl", zzhbVar.zzyg);
        if (!TextUtils.isEmpty(zzhbVar.zzyh)) {
            map.put("mv", zzhbVar.zzyh);
        }
        map.put("muv", Integer.valueOf(zzhbVar.zzyi));
        if (zzhbVar.zzyj != -2) {
            map.put("cnt", Integer.valueOf(zzhbVar.zzyj));
        }
        map.put("gnt", Integer.valueOf(zzhbVar.zzyk));
        map.put("pt", Integer.valueOf(zzhbVar.zzyl));
        map.put("rm", Integer.valueOf(zzhbVar.zzym));
        map.put("riv", Integer.valueOf(zzhbVar.zzyn));
        Bundle bundle = new Bundle();
        bundle.putInt("active_network_state", zzhbVar.zzyr);
        bundle.putBoolean("active_network_metered", zzhbVar.zzyq);
        map.put("connectivity", bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("is_charging", zzhbVar.zzyp);
        bundle2.putDouble("battery_level", zzhbVar.zzyo);
        map.put("battery", bundle2);
    }

    private static Integer zzw(boolean z) {
        return Integer.valueOf(z ? 1 : 0);
    }

    private static String zzy(int i) {
        return String.format(Locale.US, "#%06x", Integer.valueOf(16777215 & i));
    }
}
