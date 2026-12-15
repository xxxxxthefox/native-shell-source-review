package com.google.android.gms.fitness.service;

import android.app.AppOpsManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.result.DataSourcesResult;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zznh;
import com.google.android.gms.internal.zznv;
import com.google.android.gms.internal.zzok;
import com.google.android.gms.internal.zzom;
import com.google.android.gms.internal.zzoo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FitnessSensorService extends Service {
    public static final String SERVICE_INTERFACE = "com.google.android.gms.fitness.service.FitnessSensorService";
    private zza zzabV;

    private static class zza extends zzoo.zza {
        private final FitnessSensorService zzabW;

        private zza(FitnessSensorService fitnessSensorService) {
            this.zzabW = fitnessSensorService;
        }

        @Override // com.google.android.gms.internal.zzoo
        public void zza(FitnessSensorServiceRequest fitnessSensorServiceRequest, zznv zznvVar) throws RemoteException {
            this.zzabW.zzmv();
            if (this.zzabW.onRegister(fitnessSensorServiceRequest)) {
                zznvVar.zzi(Status.zzNo);
            } else {
                zznvVar.zzi(new Status(13));
            }
        }

        @Override // com.google.android.gms.internal.zzoo
        public void zza(zzok zzokVar, zznh zznhVar) throws RemoteException {
            this.zzabW.zzmv();
            zznhVar.zza(new DataSourcesResult(this.zzabW.onFindDataSources(zzokVar.getDataTypes()), Status.zzNo));
        }

        @Override // com.google.android.gms.internal.zzoo
        public void zza(zzom zzomVar, zznv zznvVar) throws RemoteException {
            this.zzabW.zzmv();
            if (this.zzabW.onUnregister(zzomVar.getDataSource())) {
                zznvVar.zzi(Status.zzNo);
            } else {
                zznvVar.zzi(new Status(13));
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!SERVICE_INTERFACE.equals(intent.getAction())) {
            return null;
        }
        if (Log.isLoggable("FitnessSensorService", 3)) {
            Log.d("FitnessSensorService", "Intent " + intent + " received by " + getClass().getName());
        }
        return this.zzabV.asBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.zzabV = new zza();
    }

    public abstract List<DataSource> onFindDataSources(List<DataType> list);

    public abstract boolean onRegister(FitnessSensorServiceRequest fitnessSensorServiceRequest);

    public abstract boolean onUnregister(DataSource dataSource);

    protected void zzmv() throws SecurityException {
        int callingUid = Binder.getCallingUid();
        if (zzme.zzkj()) {
            ((AppOpsManager) getSystemService("appops")).checkPackage(callingUid, GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE);
            return;
        }
        String[] packagesForUid = getPackageManager().getPackagesForUid(callingUid);
        if (packagesForUid != null) {
            for (String str : packagesForUid) {
                if (str.equals(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE)) {
                    return;
                }
            }
        }
        throw new SecurityException("Unauthorized caller");
    }
}
