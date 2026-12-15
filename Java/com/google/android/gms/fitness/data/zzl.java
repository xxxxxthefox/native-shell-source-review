package com.google.android.gms.fitness.data;

import android.os.RemoteException;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.fitness.request.OnDataPointListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzl extends zzk.zza {
    private final OnDataPointListener zzZF;

    public static class zza {
        private static final zza zzZG = new zza();
        private final Map<OnDataPointListener, zzl> zzZH = new HashMap();

        private zza() {
        }

        public static zza zzlG() {
            return zzZG;
        }

        public zzl zza(OnDataPointListener onDataPointListener) {
            zzl zzlVar;
            synchronized (this.zzZH) {
                zzlVar = this.zzZH.get(onDataPointListener);
                if (zzlVar == null) {
                    zzlVar = new zzl(onDataPointListener);
                    this.zzZH.put(onDataPointListener, zzlVar);
                }
            }
            return zzlVar;
        }

        public zzl zzb(OnDataPointListener onDataPointListener) {
            zzl zzlVar;
            synchronized (this.zzZH) {
                zzlVar = this.zzZH.get(onDataPointListener);
            }
            return zzlVar;
        }

        public zzl zzc(OnDataPointListener onDataPointListener) {
            zzl zzlVarRemove;
            synchronized (this.zzZH) {
                zzlVarRemove = this.zzZH.remove(onDataPointListener);
                if (zzlVarRemove == null) {
                    zzlVarRemove = new zzl(onDataPointListener);
                }
            }
            return zzlVarRemove;
        }
    }

    private zzl(OnDataPointListener onDataPointListener) {
        this.zzZF = (OnDataPointListener) zzx.zzl(onDataPointListener);
    }

    @Override // com.google.android.gms.fitness.data.zzk
    public void zzc(DataPoint dataPoint) throws RemoteException {
        this.zzZF.onDataPoint(dataPoint);
    }
}
