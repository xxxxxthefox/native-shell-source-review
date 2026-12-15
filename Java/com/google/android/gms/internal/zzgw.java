package com.google.android.gms.internal;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzgw extends zzgs.zza {
    private static final Object zzmz = new Object();
    private static zzgw zzxf;
    private final Context mContext;
    private final zzdf zznr;
    private final zzhc zzxg;
    private final zzdg zzxh;
    private final zzbv zzxi;

    zzgw(Context context, zzbv zzbvVar, zzdg zzdgVar, zzhc zzhcVar) {
        this.mContext = context;
        this.zzxg = zzhcVar;
        this.zzxh = zzdgVar;
        this.zzxi = zzbvVar;
        this.zznr = new zzdf(context.getApplicationContext() != null ? context.getApplicationContext() : context, new zzhy(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE, GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE, true), zzbvVar.zzbV(), new zzia.zzd<zzah>() { // from class: com.google.android.gms.internal.zzgw.5
            @Override // com.google.android.gms.internal.zzia.zzd
            /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
            public void zza(zzah zzahVar) {
                zzahVar.zza("/log", zzcu.zzrG);
            }
        }, new zzia.zzc());
    }

    private static zzgq zza(final Context context, final zzdf zzdfVar, final zzbv zzbvVar, zzdg zzdgVar, zzhc zzhcVar, final zzgo zzgoVar) {
        String string;
        zzhx.zzY("Starting ad request from service.");
        zzab.zzaP().zzb(context, zzgoVar.zzlP);
        zzca.zzl(context);
        final zzcf zzcfVar = new zzcf("load_ad");
        zzce zzceVarZzcq = zzcfVar.zzcq();
        zzdgVar.init();
        zzhb zzhbVar = new zzhb(context);
        if (zzhbVar.zzyj == -1) {
            zzhx.zzY("Device is offline.");
            return new zzgq(2);
        }
        String string2 = zzgoVar.versionCode >= 7 ? zzgoVar.zzwF : UUID.randomUUID().toString();
        final zzgy zzgyVar = new zzgy(string2, zzgoVar.applicationInfo.packageName);
        if (zzgoVar.zzwn.extras != null && (string = zzgoVar.zzwn.extras.getString("_ad")) != null) {
            return zzgx.zza(context, zzgoVar, string);
        }
        JSONObject jSONObjectZza = zzgx.zza(zzgoVar, zzhbVar, zzdgVar.zzb(250L), zzbvVar);
        if (zzgoVar.versionCode < 7) {
            try {
                jSONObjectZza.put("request_id", string2);
            } catch (JSONException e) {
            }
        }
        if (jSONObjectZza == null) {
            return new zzgq(0);
        }
        final String string3 = jSONObjectZza.toString();
        zzcfVar.zza(zzceVarZzcq, "arc");
        final zzce zzceVarZzcq2 = zzcfVar.zzcq();
        if (zzca.zzqm.get().booleanValue()) {
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgw.1
                @Override // java.lang.Runnable
                public void run() {
                    zzia<zzah> zziaVarZzcJ = zzdfVar.zzcJ();
                    zzgyVar.zze(zziaVarZzcJ);
                    zzcfVar.zza(zzceVarZzcq2, "rwc");
                    final zzce zzceVarZzcq3 = zzcfVar.zzcq();
                    zziaVarZzcJ.zza(new zzia.zzd<zzah>() { // from class: com.google.android.gms.internal.zzgw.1.1
                        @Override // com.google.android.gms.internal.zzia.zzd
                        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
                        public void zza(zzah zzahVar) {
                            zzcfVar.zza(zzceVarZzcq3, "jsf");
                            zzahVar.zza("/invalidRequest", zzgyVar.zzxz);
                            zzahVar.zza("/loadAdURL", zzgyVar.zzxA);
                            try {
                                zzahVar.zzb("AFMA_buildAdURL", string3);
                            } catch (Exception e2) {
                                zzhx.zzb("Error requesting an ad url", e2);
                            }
                        }
                    }, new zzia.zza() { // from class: com.google.android.gms.internal.zzgw.1.2
                        @Override // com.google.android.gms.internal.zzia.zza
                        public void run() {
                        }
                    });
                }
            });
        } else {
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgw.2
                @Override // java.lang.Runnable
                public void run() {
                    zzic zzicVarZza = zzab.zzaN().zza(context, new zzba(), false, false, null, zzgoVar.zzlP);
                    if (zzab.zzaP().zzem()) {
                        zzicVarZza.getWebView().clearCache(true);
                    }
                    zzicVarZza.setWillNotDraw(true);
                    zzgyVar.zza(zzicVarZza);
                    zzcfVar.zza(zzceVarZzcq2, "rwc");
                    zzid.zza zzaVarZza = zzgw.zza(string3, zzcfVar, zzcfVar.zzcq());
                    zzid zzidVarZzeG = zzicVarZza.zzeG();
                    zzidVarZzeG.zza("/invalidRequest", zzgyVar.zzxz);
                    zzidVarZzeG.zza("/loadAdURL", zzgyVar.zzxA);
                    zzidVarZzeG.zza("/log", zzcu.zzrG);
                    zzidVarZzeG.zza(zzaVarZza);
                    zzhx.zzY("Loading the JS library.");
                    zzicVarZza.loadUrl(zzbvVar.zzbV());
                }
            });
        }
        try {
            zzha zzhaVar = zzgyVar.zzdS().get(10L, TimeUnit.SECONDS);
            if (zzhaVar == null) {
                return new zzgq(0);
            }
            if (zzhaVar.getErrorCode() != -2) {
                return new zzgq(zzhaVar.getErrorCode());
            }
            if (zzcfVar.zzcu() != null) {
                zzcfVar.zza(zzcfVar.zzcu(), "rur");
            }
            String strZzR = zzhaVar.zzdW() ? zzhcVar.zzR(zzgoVar.zzwo.packageName) : null;
            zzce zzceVarZzcq3 = zzcfVar.zzcq();
            zzgq zzgqVarZza = zza(context, zzgoVar.zzlP.zzzH, zzhaVar.getUrl(), strZzR, zzhaVar);
            zzcfVar.zza(zzceVarZzcq3, "ufe");
            zzcfVar.zza(zzceVarZzcq, "tts");
            if (zzhk.zzeg() != null) {
                zzhk.zzeg().zza(zzcfVar);
            }
            return zzgqVarZza;
        } catch (Exception e2) {
            return new zzgq(0);
        } finally {
            zzhw.zzzG.post(new Runnable() { // from class: com.google.android.gms.internal.zzgw.3
                @Override // java.lang.Runnable
                public void run() {
                    zzgyVar.zzdT();
                    if (zzgyVar.zzdR() != null) {
                        zzgyVar.zzdR().zza(new zzia.zzd<zzah>() { // from class: com.google.android.gms.internal.zzgw.3.1
                            @Override // com.google.android.gms.internal.zzia.zzd
                            /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
                            public void zza(zzah zzahVar) {
                                zzahVar.zzb("/invalidRequest", zzgyVar.zzxz);
                                zzahVar.zzb("/loadAdURL", zzgyVar.zzxA);
                            }
                        }, new zzia.zzb());
                        zzdfVar.zzb(zzgyVar.zzdR());
                    }
                }
            });
        }
    }

    public static zzgq zza(Context context, String str, String str2, String str3, zzha zzhaVar) {
        try {
            zzgz zzgzVar = new zzgz();
            zzhx.zzY("AdRequestServiceImpl: Sending request: " + str2);
            URL url = new URL(str2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            URL url2 = url;
            int i = 0;
            while (true) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
                try {
                    zzab.zzaM().zza(context, str, false, httpURLConnection);
                    if (!TextUtils.isEmpty(str3)) {
                        httpURLConnection.addRequestProperty("x-afma-drt-cookie", str3);
                    }
                    if (zzhaVar != null && !TextUtils.isEmpty(zzhaVar.zzdV())) {
                        httpURLConnection.setDoOutput(true);
                        byte[] bytes = zzhaVar.zzdV().getBytes();
                        httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        bufferedOutputStream.write(bytes);
                        bufferedOutputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    if (responseCode >= 200 && responseCode < 300) {
                        String string = url2.toString();
                        String strZza = zzab.zzaM().zza(new InputStreamReader(httpURLConnection.getInputStream()));
                        zza(string, headerFields, strZza, responseCode);
                        zzgzVar.zza(string, headerFields, strZza);
                        zzgq zzgqVarZzi = zzgzVar.zzi(jElapsedRealtime);
                        httpURLConnection.disconnect();
                        return zzgqVarZzi;
                    }
                    zza(url2.toString(), headerFields, (String) null, responseCode);
                    if (responseCode < 300 || responseCode >= 400) {
                        zzhx.zzac("Received error HTTP response code: " + responseCode);
                        zzgq zzgqVar = new zzgq(0);
                        httpURLConnection.disconnect();
                        return zzgqVar;
                    }
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (TextUtils.isEmpty(headerField)) {
                        zzhx.zzac("No location header to follow redirect.");
                        zzgq zzgqVar2 = new zzgq(0);
                        httpURLConnection.disconnect();
                        return zzgqVar2;
                    }
                    url2 = new URL(headerField);
                    i++;
                    if (i > 5) {
                        zzhx.zzac("Too many redirects.");
                        zzgq zzgqVar3 = new zzgq(0);
                        httpURLConnection.disconnect();
                        return zzgqVar3;
                    }
                    zzgzVar.zzh(headerFields);
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    throw th;
                }
            }
        } catch (IOException e) {
            zzhx.zzac("Error while connecting to ad server: " + e.getMessage());
            return new zzgq(2);
        }
    }

    public static zzgw zza(Context context, zzbv zzbvVar, zzdg zzdgVar, zzhc zzhcVar) {
        zzgw zzgwVar;
        synchronized (zzmz) {
            if (zzxf == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zzxf = new zzgw(context, zzbvVar, zzdgVar, zzhcVar);
            }
            zzgwVar = zzxf;
        }
        return zzgwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzid.zza zza(final String str, final zzcf zzcfVar, final zzce zzceVar) {
        return new zzid.zza() { // from class: com.google.android.gms.internal.zzgw.4
            @Override // com.google.android.gms.internal.zzid.zza
            public void zza(zzic zzicVar, boolean z) {
                zzcfVar.zza(zzceVar, "jsf");
                zzcfVar.zzcr();
                zzicVar.zzb("AFMA_buildAdURL", str);
            }
        };
    }

    private static void zza(String str, Map<String, List<String>> map, String str2, int i) {
        if (zzhx.zzA(2)) {
            zzhx.zzab("Http Response: {\n  URL:\n    " + str + "\n  Headers:");
            if (map != null) {
                for (String str3 : map.keySet()) {
                    zzhx.zzab("    " + str3 + ":");
                    Iterator<String> it = map.get(str3).iterator();
                    while (it.hasNext()) {
                        zzhx.zzab("      " + it.next());
                    }
                }
            }
            zzhx.zzab("  Body:");
            if (str2 != null) {
                for (int i2 = 0; i2 < Math.min(str2.length(), 100000); i2 += 1000) {
                    zzhx.zzab(str2.substring(i2, Math.min(str2.length(), i2 + 1000)));
                }
            } else {
                zzhx.zzab("    null");
            }
            zzhx.zzab("  Response Code:\n    " + i + "\n}");
        }
    }

    @Override // com.google.android.gms.internal.zzgs
    public zzgq zzd(zzgo zzgoVar) {
        zzhk.zzd(this.mContext, zzgoVar.zzlP.zzzH);
        return zza(this.mContext, this.zznr, this.zzxi, this.zzxh, this.zzxg, zzgoVar);
    }
}
