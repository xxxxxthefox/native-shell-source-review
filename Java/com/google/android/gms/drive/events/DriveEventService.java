package com.google.android.gms.drive.events;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.drive.internal.OnEventResponse;
import com.google.android.gms.drive.internal.zzai;
import com.google.android.gms.drive.internal.zzw;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class DriveEventService extends Service implements ChangeListener, CompletionListener {
    public static final String ACTION_HANDLE_EVENT = "com.google.android.gms.drive.events.HANDLE_EVENT";
    private final String mName;
    int zzPm;
    private CountDownLatch zzSX;
    zza zzSY;
    boolean zzSZ;

    final class zza extends Handler {
        zza() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Message zzb(OnEventResponse onEventResponse) {
            return obtainMessage(1, onEventResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Message zzkC() {
            return obtainMessage(2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            zzw.zzq("DriveEventService", "handleMessage message type:" + msg.what);
            switch (msg.what) {
                case 1:
                    DriveEventService.this.zza((OnEventResponse) msg.obj);
                    break;
                case 2:
                    getLooper().quit();
                    break;
                default:
                    zzw.zzr("DriveEventService", "Unexpected message type:" + msg.what);
                    break;
            }
        }
    }

    final class zzb extends zzai.zza {
        zzb() {
        }

        @Override // com.google.android.gms.drive.internal.zzai
        public void zzc(OnEventResponse onEventResponse) throws RemoteException {
            synchronized (DriveEventService.this) {
                zzw.zzq("DriveEventService", "onEvent: " + onEventResponse);
                DriveEventService.this.zzkB();
                if (DriveEventService.this.zzSY != null) {
                    DriveEventService.this.zzSY.sendMessage(DriveEventService.this.zzSY.zzb(onEventResponse));
                } else {
                    zzw.zzs("DriveEventService", "Receiving event before initialize is completed.");
                }
            }
        }
    }

    protected DriveEventService() {
        this("DriveEventService");
    }

    protected DriveEventService(String name) {
        this.zzSZ = false;
        this.zzPm = -1;
        this.mName = name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(OnEventResponse onEventResponse) {
        DriveEvent driveEventZzkQ = onEventResponse.zzkQ();
        zzw.zzq("DriveEventService", "handleEventMessage: " + driveEventZzkQ);
        try {
            switch (driveEventZzkQ.getType()) {
                case 1:
                    onChange((ChangeEvent) driveEventZzkQ);
                    break;
                case 2:
                    onCompletion((CompletionEvent) driveEventZzkQ);
                    break;
                default:
                    zzw.zzr(this.mName, "Unhandled event: " + driveEventZzkQ);
                    break;
            }
        } catch (Exception e) {
            zzw.zza(this.mName, e, "Error handling event: " + driveEventZzkQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzkB() throws SecurityException {
        int callingUid = getCallingUid();
        if (callingUid == this.zzPm) {
            return;
        }
        if (!GooglePlayServicesUtil.zzd(this, callingUid)) {
            throw new SecurityException("Caller is not GooglePlayServices");
        }
        this.zzPm = callingUid;
    }

    protected int getCallingUid() {
        return Binder.getCallingUid();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.drive.events.DriveEventService$1] */
    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        IBinder iBinderAsBinder;
        if (ACTION_HANDLE_EVENT.equals(intent.getAction())) {
            if (this.zzSY == null && !this.zzSZ) {
                this.zzSZ = true;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                this.zzSX = new CountDownLatch(1);
                new Thread() { // from class: com.google.android.gms.drive.events.DriveEventService.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Looper.prepare();
                            DriveEventService.this.zzSY = DriveEventService.this.new zza();
                            DriveEventService.this.zzSZ = false;
                            countDownLatch.countDown();
                            zzw.zzq("DriveEventService", "Bound and starting loop");
                            Looper.loop();
                            zzw.zzq("DriveEventService", "Finished loop");
                        } finally {
                            if (DriveEventService.this.zzSX != null) {
                                DriveEventService.this.zzSX.countDown();
                            }
                        }
                    }
                }.start();
                try {
                    if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                        zzw.zzs("DriveEventService", "Failed to synchronously initialize event handler.");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException("Unable to start event handler", e);
                }
            }
            iBinderAsBinder = new zzb().asBinder();
        } else {
            iBinderAsBinder = null;
        }
        return iBinderAsBinder;
    }

    @Override // com.google.android.gms.drive.events.ChangeListener
    public void onChange(ChangeEvent event) {
        zzw.zzr(this.mName, "Unhandled change event: " + event);
    }

    @Override // com.google.android.gms.drive.events.CompletionListener
    public void onCompletion(CompletionEvent event) {
        zzw.zzr(this.mName, "Unhandled completion event: " + event);
    }

    @Override // android.app.Service
    public synchronized void onDestroy() {
        zzw.zzq("DriveEventService", "onDestroy");
        if (this.zzSY != null) {
            this.zzSY.sendMessage(this.zzSY.zzkC());
            this.zzSY = null;
            try {
                if (!this.zzSX.await(5000L, TimeUnit.MILLISECONDS)) {
                    zzw.zzr("DriveEventService", "Failed to synchronously quit event handler. Will quit itself");
                }
            } catch (InterruptedException e) {
            }
            this.zzSX = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return true;
    }
}
