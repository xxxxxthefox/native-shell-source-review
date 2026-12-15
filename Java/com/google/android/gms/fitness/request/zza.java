package com.google.android.gms.fitness.request;

import android.os.RemoteException;
import com.google.android.gms.fitness.data.BleDevice;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zza extends zzt.zza {
    private final BleScanCallback zzaaI;

    /* JADX INFO: renamed from: com.google.android.gms.fitness.request.zza$zza, reason: collision with other inner class name */
    public static class C0054zza {
        private static final C0054zza zzaaJ = new C0054zza();
        private final Map<BleScanCallback, zza> zzaaK = new HashMap();

        private C0054zza() {
        }

        public static C0054zza zzlO() {
            return zzaaJ;
        }

        public zza zza(BleScanCallback bleScanCallback) {
            zza zzaVar;
            synchronized (this.zzaaK) {
                zzaVar = this.zzaaK.get(bleScanCallback);
                if (zzaVar == null) {
                    zzaVar = new zza(bleScanCallback);
                    this.zzaaK.put(bleScanCallback, zzaVar);
                }
            }
            return zzaVar;
        }

        public zza zzb(BleScanCallback bleScanCallback) {
            zza zzaVar;
            synchronized (this.zzaaK) {
                zzaVar = this.zzaaK.get(bleScanCallback);
                if (zzaVar == null) {
                    zzaVar = new zza(bleScanCallback);
                }
            }
            return zzaVar;
        }
    }

    private zza(BleScanCallback bleScanCallback) {
        this.zzaaI = (BleScanCallback) com.google.android.gms.common.internal.zzx.zzl(bleScanCallback);
    }

    @Override // com.google.android.gms.fitness.request.zzt
    public void onDeviceFound(BleDevice device) throws RemoteException {
        this.zzaaI.onDeviceFound(device);
    }

    @Override // com.google.android.gms.fitness.request.zzt
    public void onScanStopped() throws RemoteException {
        this.zzaaI.onScanStopped();
    }
}
