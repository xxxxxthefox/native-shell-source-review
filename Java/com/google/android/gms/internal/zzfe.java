package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import com.amazon.device.iap.model.Product;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzfe extends zzfn.zza {
    private Context mContext;
    private String zznf;
    private String zzvf;
    private ArrayList<String> zzvg;

    public zzfe(String str, ArrayList<String> arrayList, Context context, String str2) {
        this.zzvf = str;
        this.zzvg = arrayList;
        this.zznf = str2;
        this.mContext = context;
    }

    @Override // com.google.android.gms.internal.zzfn
    public String getProductId() {
        return this.zzvf;
    }

    @Override // com.google.android.gms.internal.zzfn
    public void recordPlayBillingResolution(int billingResponseCode) {
        if (billingResponseCode == 0) {
            zzdy();
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("google_play_status", String.valueOf(billingResponseCode));
        map.put(Product.SKU, this.zzvf);
        map.put("status", String.valueOf(zzs(billingResponseCode)));
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = this.zzvg.iterator();
        while (it.hasNext()) {
            linkedList.add(zza(it.next(), map));
        }
        zzab.zzaM().zza(this.mContext, this.zznf, linkedList);
    }

    @Override // com.google.android.gms.internal.zzfn
    public void recordResolution(int resolution) {
        if (resolution == 1) {
            zzdy();
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("status", String.valueOf(resolution));
        map.put(Product.SKU, this.zzvf);
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = this.zzvg.iterator();
        while (it.hasNext()) {
            linkedList.add(zza(it.next(), map));
        }
        zzab.zzaM().zza(this.mContext, this.zznf, linkedList);
    }

    protected String zza(String str, HashMap<String, String> map) {
        String str2;
        String packageName = this.mContext.getPackageName();
        try {
            str2 = this.mContext.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            zzhx.zzd("Error to retrieve app version", e);
            str2 = "";
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - zzab.zzaP().zzef().zzeo();
        for (String str3 : map.keySet()) {
            str = str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", str3), String.format("$1%s$2", map.get(str3)));
        }
        return str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "sessionid"), String.format("$1%s$2", zzab.zzaP().getSessionId())).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "appid"), String.format("$1%s$2", packageName)).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "osversion"), String.format("$1%s$2", String.valueOf(Build.VERSION.SDK_INT))).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "sdkversion"), String.format("$1%s$2", this.zznf)).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "appversion"), String.format("$1%s$2", str2)).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "timestamp"), String.format("$1%s$2", String.valueOf(jElapsedRealtime))).replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "[^@]+"), String.format("$1%s$2", "")).replaceAll("@@", "@");
    }

    void zzdy() {
        try {
            this.mContext.getClassLoader().loadClass("com.google.ads.conversiontracking.IAPConversionReporter").getDeclaredMethod("reportWithProductId", Context.class, String.class, String.class, Boolean.TYPE).invoke(null, this.mContext, this.zzvf, "", true);
        } catch (ClassNotFoundException e) {
            zzhx.zzac("Google Conversion Tracking SDK 1.2.0 or above is required to report a conversion.");
        } catch (NoSuchMethodException e2) {
            zzhx.zzac("Google Conversion Tracking SDK 1.2.0 or above is required to report a conversion.");
        } catch (Exception e3) {
            zzhx.zzd("Fail to report a conversion.", e3);
        }
    }

    protected int zzs(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        return i == 4 ? 3 : 0;
    }
}
