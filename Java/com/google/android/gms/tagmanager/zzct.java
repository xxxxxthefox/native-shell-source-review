package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class zzct extends zzcs {
    private static final Object zzBQ = new Object();
    private static zzct zzaAF;
    private Handler handler;
    private zzbk zzaAD;
    private Context zzaAv;
    private zzat zzaAw;
    private volatile zzar zzaAx;
    private int zzaAy = 1800000;
    private boolean zzaAz = true;
    private boolean zzaAA = false;
    private boolean connected = true;
    private boolean zzaAB = true;
    private zzau zzaAC = new zzau() { // from class: com.google.android.gms.tagmanager.zzct.1
        @Override // com.google.android.gms.tagmanager.zzau
        public void zzD(boolean z) {
            zzct.this.zzb(z, zzct.this.connected);
        }
    };
    private boolean zzaAE = false;

    private zzct() {
    }

    private void zzfF() {
        this.zzaAD = new zzbk(this);
        this.zzaAD.zzD(this.zzaAv);
    }

    private void zzfI() {
        this.handler = new Handler(this.zzaAv.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.tagmanager.zzct.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message msg) {
                if (1 == msg.what && zzct.zzBQ.equals(msg.obj)) {
                    zzct.this.dispatch();
                    if (zzct.this.zzaAy > 0 && !zzct.this.zzaAE) {
                        zzct.this.handler.sendMessageDelayed(zzct.this.handler.obtainMessage(1, zzct.zzBQ), zzct.this.zzaAy);
                    }
                }
                return true;
            }
        });
        if (this.zzaAy > 0) {
            this.handler.sendMessageDelayed(this.handler.obtainMessage(1, zzBQ), this.zzaAy);
        }
    }

    public static zzct zztR() {
        if (zzaAF == null) {
            zzaAF = new zzct();
        }
        return zzaAF;
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    public synchronized void dispatch() {
        if (this.zzaAA) {
            this.zzaAx.zzc(new Runnable() { // from class: com.google.android.gms.tagmanager.zzct.3
                @Override // java.lang.Runnable
                public void run() {
                    zzct.this.zzaAw.dispatch();
                }
            });
        } else {
            zzbf.zzab("Dispatch call queued. Dispatch will run once initialization is complete.");
            this.zzaAz = true;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    synchronized void zzE(boolean z) {
        zzb(this.zzaAE, z);
    }

    synchronized void zza(Context context, zzar zzarVar) {
        if (this.zzaAv == null) {
            this.zzaAv = context.getApplicationContext();
            if (this.zzaAx == null) {
                this.zzaAx = zzarVar;
            }
        }
    }

    synchronized void zzb(boolean z, boolean z2) {
        if (this.zzaAE != z || this.connected != z2) {
            if ((z || !z2) && this.zzaAy > 0) {
                this.handler.removeMessages(1, zzBQ);
            }
            if (!z && z2 && this.zzaAy > 0) {
                this.handler.sendMessageDelayed(this.handler.obtainMessage(1, zzBQ), this.zzaAy);
            }
            zzbf.zzab("PowerSaveMode " + ((z || !z2) ? "initiated." : "terminated."));
            this.zzaAE = z;
            this.connected = z2;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    synchronized void zzfJ() {
        if (!this.zzaAE && this.connected && this.zzaAy > 0) {
            this.handler.removeMessages(1, zzBQ);
            this.handler.sendMessage(this.handler.obtainMessage(1, zzBQ));
        }
    }

    synchronized zzat zztS() {
        if (this.zzaAw == null) {
            if (this.zzaAv == null) {
                throw new IllegalStateException("Cant get a store unless we have a context");
            }
            this.zzaAw = new zzbx(this.zzaAC, this.zzaAv);
        }
        if (this.handler == null) {
            zzfI();
        }
        this.zzaAA = true;
        if (this.zzaAz) {
            dispatch();
            this.zzaAz = false;
        }
        if (this.zzaAD == null && this.zzaAB) {
            zzfF();
        }
        return this.zzaAw;
    }
}
