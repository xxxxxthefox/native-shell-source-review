package com.google.android.gms.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class zzvu implements Runnable {
    private final Context mContext;
    private final zzvj zzaCG;
    private final zzvt zzaCN;
    private final zzvo zzaCO;
    private final zzvs zzazL;

    public zzvu(Context context, zzvj zzvjVar, zzvt zzvtVar) {
        this(context, zzvjVar, zzvtVar, new zzvs(), new zzvo());
    }

    zzvu(Context context, zzvj zzvjVar, zzvt zzvtVar, zzvs zzvsVar, zzvo zzvoVar) {
        com.google.android.gms.common.internal.zzx.zzl(context);
        com.google.android.gms.common.internal.zzx.zzl(zzvtVar);
        this.mContext = context;
        this.zzaCG = zzvjVar;
        this.zzaCN = zzvtVar;
        this.zzazL = zzvsVar;
        this.zzaCO = zzvoVar;
    }

    public zzvu(Context context, zzvj zzvjVar, zzvt zzvtVar, String str) {
        this(context, zzvjVar, zzvtVar, new zzvs(), new zzvo());
        this.zzaCO.zzdx(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        zzdo();
    }

    boolean zzdI(String str) {
        return this.mContext.getPackageManager().checkPermission(str, this.mContext.getPackageName()) == 0;
    }

    void zzdo() {
        if (!zzuQ()) {
            this.zzaCN.zza(zzvt.zza.NOT_AVAILABLE);
            return;
        }
        com.google.android.gms.tagmanager.zzbf.zzab("NetworkLoader: Starting to load resource from Network.");
        zzvr zzvrVarZzuO = this.zzazL.zzuO();
        try {
            String strZzv = this.zzaCO.zzv(this.zzaCG.zzun());
            try {
                InputStream inputStreamZzdG = zzvrVarZzuO.zzdG(strZzv);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    zzlz.zza(inputStreamZzdG, byteArrayOutputStream);
                    this.zzaCN.zzo(byteArrayOutputStream.toByteArray());
                    zzvrVarZzuO.close();
                    com.google.android.gms.tagmanager.zzbf.zzab("NetworkLoader: Resource loaded.");
                } catch (IOException e) {
                    com.google.android.gms.tagmanager.zzbf.zzb("NetworkLoader: Error when parsing downloaded resources from url: " + strZzv + " " + e.getMessage(), e);
                    this.zzaCN.zza(zzvt.zza.SERVER_ERROR);
                    zzvrVarZzuO.close();
                }
            } catch (FileNotFoundException e2) {
                com.google.android.gms.tagmanager.zzbf.zzZ("NetworkLoader: No data is retrieved from the given url: " + strZzv);
                this.zzaCN.zza(zzvt.zza.SERVER_ERROR);
                zzvrVarZzuO.close();
            } catch (IOException e3) {
                com.google.android.gms.tagmanager.zzbf.zzb("NetworkLoader: Error when loading resource from url: " + strZzv + " " + e3.getMessage(), e3);
                this.zzaCN.zza(zzvt.zza.IO_ERROR);
                zzvrVarZzuO.close();
            }
        } catch (Throwable th) {
            zzvrVarZzuO.close();
            throw th;
        }
    }

    boolean zzuQ() {
        if (!zzdI("android.permission.INTERNET")) {
            com.google.android.gms.tagmanager.zzbf.zzZ("Missing android.permission.INTERNET. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.INTERNET\" />");
            return false;
        }
        if (!zzdI("android.permission.ACCESS_NETWORK_STATE")) {
            com.google.android.gms.tagmanager.zzbf.zzZ("Missing android.permission.ACCESS_NETWORK_STATE. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />");
            return false;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        com.google.android.gms.tagmanager.zzbf.zzac("NetworkLoader: No network connectivity - Offline");
        return false;
    }
}
