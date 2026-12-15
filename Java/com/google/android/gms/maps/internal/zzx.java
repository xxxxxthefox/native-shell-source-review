package com.google.android.gms.maps.internal;

import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public class zzx {
    private static Context zzaqM;
    private static zzc zzaqN;

    private static Context getRemoteContext(Context context) {
        if (zzaqM == null) {
            if (zzqC()) {
                zzaqM = context.getApplicationContext();
            } else {
                zzaqM = GooglePlayServicesUtil.getRemoteContext(context);
            }
        }
        return zzaqM;
    }

    private static <T> T zza(ClassLoader classLoader, String str) {
        try {
            return (T) zzc(((ClassLoader) com.google.android.gms.common.internal.zzx.zzl(classLoader)).loadClass(str));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Unable to find dynamic class " + str);
        }
    }

    public static zzc zzac(Context context) throws GooglePlayServicesNotAvailableException {
        com.google.android.gms.common.internal.zzx.zzl(context);
        if (zzaqN != null) {
            return zzaqN;
        }
        zzad(context);
        zzaqN = zzae(context);
        try {
            zzaqN.zzb(com.google.android.gms.dynamic.zze.zzn(getRemoteContext(context).getResources()), GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE);
            return zzaqN;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    private static void zzad(Context context) throws GooglePlayServicesNotAvailableException {
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context);
        switch (iIsGooglePlayServicesAvailable) {
            case 0:
                return;
            default:
                throw new GooglePlayServicesNotAvailableException(iIsGooglePlayServicesAvailable);
        }
    }

    private static zzc zzae(Context context) {
        if (zzqC()) {
            Log.i(zzx.class.getSimpleName(), "Making Creator statically");
            return (zzc) zzc(zzqD());
        }
        Log.i(zzx.class.getSimpleName(), "Making Creator dynamically");
        return zzc.zza.zzbt((IBinder) zza(getRemoteContext(context).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl"));
    }

    private static <T> T zzc(Class<?> cls) {
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unable to call the default constructor of " + cls.getName());
        } catch (InstantiationException e2) {
            throw new IllegalStateException("Unable to instantiate the dynamic class " + cls.getName());
        }
    }

    public static boolean zzqC() {
        return false;
    }

    private static Class<?> zzqD() {
        try {
            return Build.VERSION.SDK_INT < 15 ? Class.forName("com.google.android.gms.maps.internal.CreatorImplGmm6") : Class.forName("com.google.android.gms.maps.internal.CreatorImpl");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
