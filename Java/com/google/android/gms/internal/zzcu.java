package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.share.internal.ShareConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzcu {
    public static final zzcv zzrz = new zzcv() { // from class: com.google.android.gms.internal.zzcu.1
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
        }
    };
    public static final zzcv zzrA = new zzcv() { // from class: com.google.android.gms.internal.zzcu.2
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            String str = map.get("urls");
            if (TextUtils.isEmpty(str)) {
                zzhx.zzac("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzicVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                map2.put(str2, Boolean.valueOf(packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) != null));
            }
            zzicVar.zzb("openableURLs", map2);
        }
    };
    public static final zzcv zzrB = new zzcv() { // from class: com.google.android.gms.internal.zzcu.3
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            PackageManager packageManager = zzicVar.getContext().getPackageManager();
            try {
                try {
                    JSONArray jSONArray = new JSONObject(map.get(ShareConstants.WEB_DIALOG_PARAM_DATA)).getJSONArray("intents");
                    JSONObject jSONObject = new JSONObject();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject2.optString(ShareConstants.WEB_DIALOG_PARAM_ID);
                            String strOptString2 = jSONObject2.optString("u");
                            String strOptString3 = jSONObject2.optString("i");
                            String strOptString4 = jSONObject2.optString("m");
                            String strOptString5 = jSONObject2.optString("p");
                            String strOptString6 = jSONObject2.optString("c");
                            jSONObject2.optString("f");
                            jSONObject2.optString("e");
                            Intent intent = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                intent.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                intent.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                intent.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                intent.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    intent.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                            try {
                                jSONObject.put(strOptString, packageManager.resolveActivity(intent, 65536) != null);
                            } catch (JSONException e) {
                                zzhx.zzb("Error constructing openable urls response.", e);
                            }
                        } catch (JSONException e2) {
                            zzhx.zzb("Error parsing the intent data.", e2);
                        }
                    }
                    zzicVar.zzb("openableIntents", jSONObject);
                } catch (JSONException e3) {
                    zzicVar.zzb("openableIntents", new JSONObject());
                }
            } catch (JSONException e4) {
                zzicVar.zzb("openableIntents", new JSONObject());
            }
        }
    };
    public static final zzcv zzrC = new zzcv() { // from class: com.google.android.gms.internal.zzcu.4
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            Uri uriZza;
            String str = map.get("u");
            if (str == null) {
                zzhx.zzac("URL missing from click GMSG.");
                return;
            }
            Uri uri = Uri.parse(str);
            try {
                zzk zzkVarZzeI = zzicVar.zzeI();
                uriZza = (zzkVarZzeI == null || !zzkVarZzeI.zzb(uri)) ? uri : zzkVarZzeI.zza(uri, zzicVar.getContext());
            } catch (zzl e) {
                zzhx.zzac("Unable to append parameter to URL: " + str);
            }
            new zzhu(zzicVar.getContext(), zzicVar.zzeJ().zzzH, uriZza.toString()).start();
        }
    };
    public static final zzcv zzrD = new zzcv() { // from class: com.google.android.gms.internal.zzcu.5
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            zzel zzelVarZzeF = zzicVar.zzeF();
            if (zzelVarZzeF == null) {
                zzhx.zzac("A GMSG tried to close something that wasn't an overlay.");
            } else {
                zzelVarZzeF.close();
            }
        }
    };
    public static final zzcv zzrE = new zzcv() { // from class: com.google.android.gms.internal.zzcu.6
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            zzicVar.zzB(AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(map.get("custom_close")));
        }
    };
    public static final zzcv zzrF = new zzcv() { // from class: com.google.android.gms.internal.zzcu.7
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            String str = map.get("u");
            if (str == null) {
                zzhx.zzac("URL missing from httpTrack GMSG.");
            } else {
                new zzhu(zzicVar.getContext(), zzicVar.zzeJ().zzzH, str).start();
            }
        }
    };
    public static final zzcv zzrG = new zzcv() { // from class: com.google.android.gms.internal.zzcu.8
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            zzhx.zzaa("Received log message: " + map.get("string"));
        }
    };
    public static final zzcv zzrH = new zzcv() { // from class: com.google.android.gms.internal.zzcu.9
        @Override // com.google.android.gms.internal.zzcv
        public void zza(zzic zzicVar, Map<String, String> map) {
            String str = map.get("tx");
            String str2 = map.get("ty");
            String str3 = map.get("td");
            try {
                int i = Integer.parseInt(str);
                int i2 = Integer.parseInt(str2);
                int i3 = Integer.parseInt(str3);
                zzk zzkVarZzeI = zzicVar.zzeI();
                if (zzkVarZzeI != null) {
                    zzkVarZzeI.zzC().zza(i, i2, i3);
                }
            } catch (NumberFormatException e) {
                zzhx.zzac("Could not parse touch parameters from gmsg.");
            }
        }
    };
    public static final zzcv zzrI = new zzdb();
}
