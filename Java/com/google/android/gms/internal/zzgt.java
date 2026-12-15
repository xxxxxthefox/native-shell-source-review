package com.google.android.gms.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.GraphResponse;
import com.facebook.appevents.AppEventsConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgt implements Callable<zzhe> {
    private final Context mContext;
    private final zzt zzrv;
    private final zzhe.zza zzvN;
    private final zzht zzwV;
    private final zzai zzwW;
    private final Object zznh = new Object();
    private boolean zzwX = false;
    private int zzvR = -2;
    private List<String> zzwY = null;

    public interface zza<T extends zzcn.zza> {
        T zza(zzgt zzgtVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException;
    }

    class zzb {
        public zzcv zzxe;

        zzb() {
        }
    }

    public zzgt(Context context, zzt zztVar, zzai zzaiVar, zzht zzhtVar, zzhe.zza zzaVar) {
        this.mContext = context;
        this.zzrv = zztVar;
        this.zzwV = zzhtVar;
        this.zzwW = zzaiVar;
        this.zzvN = zzaVar;
    }

    private zzcn.zza zza(zzah zzahVar, zza zzaVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        if (zzdO()) {
            return null;
        }
        String[] strArrZzb = zzb(jSONObject.getJSONObject("tracking_urls_and_actions"), "impression_tracking_urls");
        this.zzwY = strArrZzb == null ? null : Arrays.asList(strArrZzb);
        zzcn.zza zzaVarZza = zzaVar.zza(this, jSONObject);
        if (zzaVarZza == null) {
            zzhx.zzZ("Failed to retrieve ad assets.");
            return null;
        }
        zzaVarZza.zza(new zzcn(this.zzrv, zzahVar, jSONObject));
        return zzaVarZza;
    }

    private zzhe zza(zzcn.zza zzaVar) {
        int i;
        synchronized (this.zznh) {
            i = this.zzvR;
            if (zzaVar == null && this.zzvR == -2) {
                i = 0;
            }
        }
        return new zzhe(this.zzvN.zzyy.zzwn, null, this.zzvN.zzyz.zzst, i, this.zzvN.zzyz.zzsu, this.zzwY, this.zzvN.zzyz.orientation, this.zzvN.zzyz.zzsx, this.zzvN.zzyy.zzwq, false, null, null, null, null, null, 0L, this.zzvN.zzlV, this.zzvN.zzyz.zzwH, this.zzvN.zzyv, this.zzvN.zzyw, this.zzvN.zzyz.zzwN, this.zzvN.zzys, i != -2 ? null : zzaVar, this.zzvN.zzyy.zzwD);
    }

    private String[] zzb(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArrayOptJSONArray.length()];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            strArr[i] = jSONArrayOptJSONArray.getString(i);
        }
        return strArr;
    }

    private JSONObject zzc(final zzah zzahVar) throws JSONException, TimeoutException {
        if (zzdO()) {
            return null;
        }
        final zzhq zzhqVar = new zzhq();
        final zzb zzbVar = new zzb();
        zzcv zzcvVar = new zzcv() { // from class: com.google.android.gms.internal.zzgt.1
            @Override // com.google.android.gms.internal.zzcv
            public void zza(zzic zzicVar, Map<String, String> map) {
                zzahVar.zzb("/nativeAdPreProcess", zzbVar.zzxe);
                try {
                    String str = map.get(GraphResponse.SUCCESS_KEY);
                    if (!TextUtils.isEmpty(str)) {
                        zzhqVar.zzb(new JSONObject(str).getJSONArray("ads").getJSONObject(0));
                        return;
                    }
                } catch (JSONException e) {
                    zzhx.zzb("Malformed native JSON response.", e);
                }
                zzgt.this.zzx(0);
                com.google.android.gms.common.internal.zzx.zza(zzgt.this.zzdO(), "Unable to set the ad state error!");
                zzhqVar.zzb(null);
            }
        };
        zzbVar.zzxe = zzcvVar;
        zzahVar.zza("/nativeAdPreProcess", zzcvVar);
        zzahVar.zza("google.afma.nativeAds.preProcessJsonGmsg", new JSONObject(this.zzvN.zzyz.zzwG));
        return (JSONObject) zzhqVar.get();
    }

    private zzah zzdN() throws ExecutionException, InterruptedException, CancellationException, TimeoutException {
        if (zzdO()) {
            return null;
        }
        zzah zzahVar = this.zzwW.zza(this.mContext, this.zzvN.zzyy.zzlP, "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html").get();
        zzahVar.zza(this.zzrv, this.zzrv, this.zzrv, this.zzrv, false, this.zzrv, this.zzrv, null, this.zzrv);
        return zzahVar;
    }

    public Future<Drawable> zza(JSONObject jSONObject, String str, final boolean z) throws JSONException {
        JSONObject jSONObject2 = z ? jSONObject.getJSONObject(str) : jSONObject.optJSONObject(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        String string = z ? jSONObject2.getString("url") : jSONObject2.optString("url");
        if (!TextUtils.isEmpty(string)) {
            return this.zzwV.zza(string, new zzht.zza<Drawable>() { // from class: com.google.android.gms.internal.zzgt.2
                @Override // com.google.android.gms.internal.zzht.zza
                /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
                public Drawable zzb(InputStream inputStream) {
                    byte[] bArrZzd;
                    try {
                        bArrZzd = zzlz.zzd(inputStream);
                    } catch (IOException e) {
                        bArrZzd = null;
                    }
                    if (bArrZzd == null) {
                        zzgt.this.zza(2, z);
                        return null;
                    }
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrZzd, 0, bArrZzd.length);
                    if (bitmapDecodeByteArray != null) {
                        return new BitmapDrawable(Resources.getSystem(), bitmapDecodeByteArray);
                    }
                    zzgt.this.zza(2, z);
                    return null;
                }

                @Override // com.google.android.gms.internal.zzht.zza
                /* JADX INFO: renamed from: zzdP, reason: merged with bridge method [inline-methods] */
                public Drawable zzdQ() {
                    zzgt.this.zza(2, z);
                    return null;
                }
            });
        }
        zza(0, z);
        return new zzhr(null);
    }

    public void zza(int i, boolean z) {
        if (z) {
            zzx(i);
        }
    }

    protected zza zzc(JSONObject jSONObject) throws JSONException {
        if (zzdO()) {
            return null;
        }
        String string = jSONObject.getString("template_id");
        if ("2".equals(string)) {
            return new zzgu();
        }
        if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(string)) {
            return new zzgv();
        }
        zzx(0);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: zzdM, reason: merged with bridge method [inline-methods] */
    public zzhe call() {
        try {
            zzah zzahVarZzdN = zzdN();
            JSONObject jSONObjectZzc = zzc(zzahVarZzdN);
            return zza(zza(zzahVarZzdN, zzc(jSONObjectZzc), jSONObjectZzc));
        } catch (InterruptedException e) {
            if (!this.zzwX) {
                zzx(0);
            }
            return zza(null);
        } catch (CancellationException e2) {
            if (!this.zzwX) {
                zzx(0);
            }
            return zza(null);
        } catch (ExecutionException e3) {
            if (!this.zzwX) {
                zzx(0);
            }
            return zza(null);
        } catch (TimeoutException e4) {
            zzhx.zzd("Timeout when loading native ad.", e4);
            if (!this.zzwX) {
                zzx(0);
            }
            return zza(null);
        } catch (JSONException e5) {
            zzhx.zzd("Malformed native JSON response.", e5);
            if (!this.zzwX) {
                zzx(0);
            }
            return zza(null);
        }
    }

    public boolean zzdO() {
        boolean z;
        synchronized (this.zznh) {
            z = this.zzwX;
        }
        return z;
    }

    public void zzx(int i) {
        synchronized (this.zznh) {
            this.zzwX = true;
            this.zzvR = i;
        }
    }
}
