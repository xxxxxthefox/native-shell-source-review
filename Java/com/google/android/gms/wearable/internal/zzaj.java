package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.NodeApi;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzaj<T> {
    private final HashMap<T, zzbe> zzaGo = new HashMap<>();

    private static class zza<T> extends zzbc.zza<Status> {
        private WeakReference<Map<T, zzbe>> zzaGp;
        private WeakReference<T> zzaGq;

        zza(Map<T, zzbe> map, T t, com.google.android.gms.common.api.zza.zzb<Status> zzbVar) {
            super(zzbVar);
            this.zzaGp = new WeakReference<>(map);
            this.zzaGq = new WeakReference<>(t);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(Status status) {
            Map<T, zzbe> map = this.zzaGp.get();
            T t = this.zzaGq.get();
            if (!status.getStatus().isSuccess() && map != null && t != null) {
                synchronized (map) {
                    zzbe zzbeVarRemove = map.remove(t);
                    if (zzbeVarRemove != null) {
                        zzbeVarRemove.clear();
                    }
                }
            }
            zzE(status);
        }
    }

    static final class zzb extends zzaj<com.google.android.gms.wearable.zza.InterfaceC0200zza> {
        zzb() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.gms.wearable.internal.zzaj
        public zzbe zza(com.google.android.gms.wearable.zza.InterfaceC0200zza interfaceC0200zza, IntentFilter[] intentFilterArr) {
            return zzbe.zza(interfaceC0200zza);
        }
    }

    static final class zzc extends zzaj<DataApi.DataListener> {
        zzc() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.gms.wearable.internal.zzaj
        public zzbe zza(DataApi.DataListener dataListener, IntentFilter[] intentFilterArr) {
            return zzbe.zzb(dataListener, intentFilterArr);
        }
    }

    static final class zzd extends zzaj<MessageApi.MessageListener> {
        zzd() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.gms.wearable.internal.zzaj
        public zzbe zza(MessageApi.MessageListener messageListener, IntentFilter[] intentFilterArr) {
            return zzbe.zzb(messageListener, intentFilterArr);
        }
    }

    static final class zze extends zzaj<NodeApi.NodeListener> {
        zze() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.gms.wearable.internal.zzaj
        public zzbe zza(NodeApi.NodeListener nodeListener, IntentFilter[] intentFilterArr) {
            return zzbe.zza(nodeListener);
        }
    }

    private static class zzf<T> extends zzbc.zza<Status> {
        private WeakReference<Map<T, zzbe>> zzaGp;
        private WeakReference<T> zzaGq;

        zzf(Map<T, zzbe> map, T t, com.google.android.gms.common.api.zza.zzb<Status> zzbVar) {
            super(zzbVar);
            this.zzaGp = new WeakReference<>(map);
            this.zzaGq = new WeakReference<>(t);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzag
        public void zza(Status status) {
            Map<T, zzbe> map = this.zzaGp.get();
            T t = this.zzaGq.get();
            if (status.getStatus().getStatusCode() == 4002 && map != null && t != null) {
                synchronized (map) {
                    zzbe zzbeVarRemove = map.remove(t);
                    if (zzbeVarRemove != null) {
                        zzbeVarRemove.clear();
                    }
                }
            }
            zzE(status);
        }
    }

    zzaj() {
    }

    abstract zzbe zza(T t, IntentFilter[] intentFilterArr);

    public void zza(zzbd zzbdVar, com.google.android.gms.common.api.zza.zzb<Status> zzbVar, T t) throws RemoteException {
        synchronized (this.zzaGo) {
            zzbe zzbeVarRemove = this.zzaGo.remove(t);
            if (zzbeVarRemove == null) {
                zzbVar.zzd(new Status(4002));
            } else {
                zzbeVarRemove.clear();
                zzbdVar.zzjb().zza(new zzf(this.zzaGo, t, zzbVar), new zzau(zzbeVarRemove));
            }
        }
    }

    public void zza(zzbd zzbdVar, com.google.android.gms.common.api.zza.zzb<Status> zzbVar, T t, IntentFilter[] intentFilterArr) throws RemoteException {
        zzbe zzbeVarZza = zza(t, intentFilterArr);
        synchronized (this.zzaGo) {
            if (this.zzaGo.get(t) != null) {
                zzbVar.zzd(new Status(4001));
                return;
            }
            this.zzaGo.put(t, zzbeVarZza);
            try {
                zzbdVar.zzjb().zza(new zza(this.zzaGo, t, zzbVar), new com.google.android.gms.wearable.internal.zzb(zzbeVarZza));
            } catch (RemoteException e) {
                this.zzaGo.remove(t);
                throw e;
            }
        }
    }

    public void zzb(zzbd zzbdVar) {
        synchronized (this.zzaGo) {
            zzbc.zzh zzhVar = new zzbc.zzh();
            for (Map.Entry<T, zzbe> entry : this.zzaGo.entrySet()) {
                zzbe value = entry.getValue();
                if (value != null) {
                    value.clear();
                    if (zzbdVar.isConnected()) {
                        try {
                            zzbdVar.zzjb().zza(zzhVar, new zzau(value));
                            if (Log.isLoggable("WearableClient", 2)) {
                                Log.d("WearableClient", "disconnect: removed: " + entry.getKey() + "/" + value);
                            }
                        } catch (RemoteException e) {
                            Log.w("WearableClient", "disconnect: Didn't remove: " + entry.getKey() + "/" + value);
                        }
                    }
                }
            }
            this.zzaGo.clear();
        }
    }

    public void zzcS(IBinder iBinder) {
        synchronized (this.zzaGo) {
            zzai zzaiVarZzcR = zzai.zza.zzcR(iBinder);
            zzbc.zzh zzhVar = new zzbc.zzh();
            for (Map.Entry<T, zzbe> entry : this.zzaGo.entrySet()) {
                zzbe value = entry.getValue();
                try {
                    zzaiVarZzcR.zza(zzhVar, new com.google.android.gms.wearable.internal.zzb(value));
                    if (Log.isLoggable("WearableClient", 2)) {
                        Log.d("WearableClient", "onPostInitHandler: added: " + entry.getKey() + "/" + value);
                    }
                } catch (RemoteException e) {
                    Log.d("WearableClient", "onPostInitHandler: Didn't add: " + entry.getKey() + "/" + value);
                }
            }
        }
    }
}
