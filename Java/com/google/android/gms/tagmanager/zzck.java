package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.zzvl;
import com.google.android.gms.internal.zzvr;
import com.google.android.gms.internal.zzvs;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class zzck implements Runnable {
    private final Context mContext;
    private volatile String zzaxT;
    private final String zzaxw;
    private final zzvs zzazL;
    private final String zzazM;
    private zzbe<com.google.android.gms.internal.zzc.zzj> zzazN;
    private volatile zzr zzazO;
    private volatile String zzazP;

    zzck(Context context, String str, zzvs zzvsVar, zzr zzrVar) {
        this.mContext = context;
        this.zzazL = zzvsVar;
        this.zzaxw = str;
        this.zzazO = zzrVar;
        this.zzazM = "/r?id=" + str;
        this.zzaxT = this.zzazM;
        this.zzazP = null;
    }

    public zzck(Context context, String str, zzr zzrVar) {
        this(context, str, new zzvs(), zzrVar);
    }

    private boolean zztA() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzbf.zzab("...no network connectivity");
        return false;
    }

    private void zztB() {
        if (!zztA()) {
            this.zzazN.zza(zzbe.zza.NOT_AVAILABLE);
            return;
        }
        zzbf.zzab("Start loading resource from network ...");
        String strZztC = zztC();
        zzvr zzvrVarZzuO = this.zzazL.zzuO();
        try {
            try {
                InputStream inputStreamZzdG = zzvrVarZzuO.zzdG(strZztC);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    zzvl.zzc(inputStreamZzdG, byteArrayOutputStream);
                    com.google.android.gms.internal.zzc.zzj zzjVarZzb = com.google.android.gms.internal.zzc.zzj.zzb(byteArrayOutputStream.toByteArray());
                    zzbf.zzab("Successfully loaded supplemented resource: " + zzjVarZzb);
                    if (zzjVarZzb.zzgs == null && zzjVarZzb.zzgr.length == 0) {
                        zzbf.zzab("No change for container: " + this.zzaxw);
                    }
                    this.zzazN.zzo(zzjVarZzb);
                    zzvrVarZzuO.close();
                    zzbf.zzab("Load resource from network finished.");
                } catch (IOException e) {
                    zzbf.zzd("Error when parsing downloaded resources from url: " + strZztC + " " + e.getMessage(), e);
                    this.zzazN.zza(zzbe.zza.SERVER_ERROR);
                    zzvrVarZzuO.close();
                }
            } catch (FileNotFoundException e2) {
                zzbf.zzac("No data is retrieved from the given url: " + strZztC + ". Make sure container_id: " + this.zzaxw + " is correct.");
                this.zzazN.zza(zzbe.zza.SERVER_ERROR);
                zzvrVarZzuO.close();
            } catch (IOException e3) {
                zzbf.zzd("Error when loading resources from url: " + strZztC + " " + e3.getMessage(), e3);
                this.zzazN.zza(zzbe.zza.IO_ERROR);
                zzvrVarZzuO.close();
            }
        } catch (Throwable th) {
            zzvrVarZzuO.close();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.zzazN == null) {
            throw new IllegalStateException("callback must be set before execute");
        }
        this.zzazN.zzsR();
        zztB();
    }

    void zza(zzbe<com.google.android.gms.internal.zzc.zzj> zzbeVar) {
        this.zzazN = zzbeVar;
    }

    void zzcT(String str) {
        if (str == null) {
            this.zzaxT = this.zzazM;
        } else {
            zzbf.zzY("Setting CTFE URL path: " + str);
            this.zzaxT = str;
        }
    }

    void zzdg(String str) {
        zzbf.zzY("Setting previous container version: " + str);
        this.zzazP = str;
    }

    String zztC() {
        String str = this.zzazO.zzsT() + this.zzaxT + "&v=a65833898";
        if (this.zzazP != null && !this.zzazP.trim().equals("")) {
            str = str + "&pv=" + this.zzazP;
        }
        return zzca.zztx().zzty().equals(zzca.zza.CONTAINER_DEBUG) ? str + "&gtm_debug=x" : str;
    }
}
