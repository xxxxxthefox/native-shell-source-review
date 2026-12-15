package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzhb {
    public final int zzwx;
    public final int zzwy;
    public final float zzwz;
    public final int zzxY;
    public final boolean zzxZ;
    public final boolean zzya;
    public final String zzyb;
    public final String zzyc;
    public final boolean zzyd;
    public final boolean zzye;
    public final boolean zzyf;
    public final String zzyg;
    public final String zzyh;
    public final int zzyi;
    public final int zzyj;
    public final int zzyk;
    public final int zzyl;
    public final int zzym;
    public final int zzyn;
    public final double zzyo;
    public final boolean zzyp;
    public final boolean zzyq;
    public final int zzyr;

    public zzhb(Context context) {
        boolean z = true;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Locale locale = Locale.getDefault();
        PackageManager packageManager = context.getPackageManager();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.zzxY = audioManager.getMode();
        this.zzxZ = zza(packageManager, "geo:0,0?q=donuts") != null;
        this.zzya = zza(packageManager, "http://www.google.com") != null;
        this.zzyb = telephonyManager.getNetworkOperator();
        this.zzyc = locale.getCountry();
        this.zzyd = zzbe.zzbD().zzeB();
        this.zzye = audioManager.isMusicActive();
        this.zzyf = audioManager.isSpeakerphoneOn();
        this.zzyg = locale.getLanguage();
        this.zzyh = zza(packageManager);
        this.zzyi = audioManager.getStreamVolume(3);
        this.zzyj = zza(context, connectivityManager, packageManager);
        this.zzyk = telephonyManager.getNetworkType();
        this.zzyl = telephonyManager.getPhoneType();
        this.zzym = audioManager.getRingerMode();
        this.zzyn = audioManager.getStreamVolume(2);
        this.zzwz = displayMetrics.density;
        this.zzwx = displayMetrics.widthPixels;
        this.zzwy = displayMetrics.heightPixels;
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.zzyo = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra != 2 && intExtra != 5) {
                z = false;
            }
            this.zzyp = z;
        } else {
            this.zzyo = -1.0d;
            this.zzyp = false;
        }
        if (Build.VERSION.SDK_INT < 16) {
            this.zzyq = false;
            this.zzyr = -1;
            return;
        }
        this.zzyq = connectivityManager.isActiveNetworkMetered();
        if (connectivityManager.getActiveNetworkInfo() != null) {
            this.zzyr = connectivityManager.getActiveNetworkInfo().getDetailedState().ordinal();
        } else {
            this.zzyr = -1;
        }
    }

    private static int zza(Context context, ConnectivityManager connectivityManager, PackageManager packageManager) {
        if (!zzab.zzaM().zza(packageManager, context.getPackageName(), "android.permission.ACCESS_NETWORK_STATE")) {
            return -2;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.getType();
        }
        return -1;
    }

    private static ResolveInfo zza(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    private static String zza(PackageManager packageManager) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoZza = zza(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoZza == null || (activityInfo = resolveInfoZza.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode + "." + activityInfo.packageName;
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }
}
