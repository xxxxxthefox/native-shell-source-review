package com.google.android.gms.wearable;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzah;
import com.google.android.gms.wearable.internal.zzal;
import com.google.android.gms.wearable.internal.zzao;

/* JADX INFO: loaded from: classes.dex */
public abstract class WearableListenerService extends Service implements DataApi.DataListener, MessageApi.MessageListener, NodeApi.NodeListener {
    public static final String BIND_LISTENER_INTENT_ACTION = "com.google.android.gms.wearable.BIND_LISTENER";
    private String zzFO;
    private IBinder zzPp;
    private Handler zzaFF;
    private boolean zzaFH;
    private volatile int zzPm = -1;
    private Object zzaFG = new Object();

    private class zza extends zzah.zza {
        private zza() {
        }

        @Override // com.google.android.gms.wearable.internal.zzah
        public void zza(final zzal zzalVar) {
            if (Log.isLoggable("WearableLS", 3)) {
                Log.d("WearableLS", "onMessageReceived: " + zzalVar);
            }
            WearableListenerService.this.zzuZ();
            synchronized (WearableListenerService.this.zzaFG) {
                if (WearableListenerService.this.zzaFH) {
                    return;
                }
                WearableListenerService.this.zzaFF.post(new Runnable() { // from class: com.google.android.gms.wearable.WearableListenerService.zza.2
                    @Override // java.lang.Runnable
                    public void run() {
                        WearableListenerService.this.onMessageReceived(zzalVar);
                    }
                });
            }
        }

        @Override // com.google.android.gms.wearable.internal.zzah
        public void zza(final zzao zzaoVar) {
            if (Log.isLoggable("WearableLS", 3)) {
                Log.d("WearableLS", "onPeerConnected: " + WearableListenerService.this.zzFO + ": " + zzaoVar);
            }
            WearableListenerService.this.zzuZ();
            synchronized (WearableListenerService.this.zzaFG) {
                if (WearableListenerService.this.zzaFH) {
                    return;
                }
                WearableListenerService.this.zzaFF.post(new Runnable() { // from class: com.google.android.gms.wearable.WearableListenerService.zza.3
                    @Override // java.lang.Runnable
                    public void run() {
                        WearableListenerService.this.onPeerConnected(zzaoVar);
                    }
                });
            }
        }

        @Override // com.google.android.gms.wearable.internal.zzah
        public void zza(com.google.android.gms.wearable.internal.zze zzeVar) {
            if (Log.isLoggable("WearableLS", 3)) {
                Log.d("WearableLS", "onNotificationReceived: " + zzeVar);
            }
        }

        @Override // com.google.android.gms.wearable.internal.zzah
        public void zzab(final DataHolder dataHolder) {
            if (Log.isLoggable("WearableLS", 3)) {
                Log.d("WearableLS", "onDataItemChanged: " + WearableListenerService.this.zzFO + ": " + dataHolder);
            }
            WearableListenerService.this.zzuZ();
            synchronized (WearableListenerService.this.zzaFG) {
                if (WearableListenerService.this.zzaFH) {
                    dataHolder.close();
                } else {
                    WearableListenerService.this.zzaFF.post(new Runnable() { // from class: com.google.android.gms.wearable.WearableListenerService.zza.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DataEventBuffer dataEventBuffer = new DataEventBuffer(dataHolder);
                            try {
                                WearableListenerService.this.onDataChanged(dataEventBuffer);
                            } finally {
                                dataEventBuffer.release();
                            }
                        }
                    });
                }
            }
        }

        @Override // com.google.android.gms.wearable.internal.zzah
        public void zzb(final zzao zzaoVar) {
            if (Log.isLoggable("WearableLS", 3)) {
                Log.d("WearableLS", "onPeerDisconnected: " + WearableListenerService.this.zzFO + ": " + zzaoVar);
            }
            WearableListenerService.this.zzuZ();
            synchronized (WearableListenerService.this.zzaFG) {
                if (WearableListenerService.this.zzaFH) {
                    return;
                }
                WearableListenerService.this.zzaFF.post(new Runnable() { // from class: com.google.android.gms.wearable.WearableListenerService.zza.4
                    @Override // java.lang.Runnable
                    public void run() {
                        WearableListenerService.this.onPeerDisconnected(zzaoVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzuZ() throws SecurityException {
        int callingUid = Binder.getCallingUid();
        if (callingUid == this.zzPm) {
            return;
        }
        if (!GooglePlayServicesUtil.zzd(this, callingUid)) {
            throw new SecurityException("Caller is not GooglePlayServices");
        }
        this.zzPm = callingUid;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (BIND_LISTENER_INTENT_ACTION.equals(intent.getAction())) {
            return this.zzPp;
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: " + getPackageName());
        }
        this.zzFO = getPackageName();
        HandlerThread handlerThread = new HandlerThread("WearableListenerService");
        handlerThread.start();
        this.zzaFF = new Handler(handlerThread.getLooper());
        this.zzPp = new zza();
    }

    @Override // com.google.android.gms.wearable.DataApi.DataListener
    public void onDataChanged(DataEventBuffer dataEvents) {
    }

    @Override // android.app.Service
    public void onDestroy() {
        synchronized (this.zzaFG) {
            this.zzaFH = true;
            this.zzaFF.getLooper().quit();
        }
        super.onDestroy();
    }

    @Override // com.google.android.gms.wearable.MessageApi.MessageListener
    public void onMessageReceived(MessageEvent messageEvent) {
    }

    @Override // com.google.android.gms.wearable.NodeApi.NodeListener
    public void onPeerConnected(Node peer) {
    }

    @Override // com.google.android.gms.wearable.NodeApi.NodeListener
    public void onPeerDisconnected(Node peer) {
    }
}
