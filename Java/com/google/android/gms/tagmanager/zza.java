package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Process;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.internal.zzlv;
import com.google.android.gms.internal.zzlx;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class zza {
    private static Object zzaxj = new Object();
    private static zza zzaxk;
    private volatile boolean mClosed;
    private final Context mContext;
    private volatile AdvertisingIdClient.Info zzAO;
    private volatile long zzaxf;
    private volatile long zzaxg;
    private volatile long zzaxh;
    private InterfaceC0195zza zzaxi;
    private final zzlv zzmW;
    private final Thread zzzi;

    /* JADX INFO: renamed from: com.google.android.gms.tagmanager.zza$zza, reason: collision with other inner class name */
    public interface InterfaceC0195zza {
        AdvertisingIdClient.Info zzsC();
    }

    private zza(Context context) {
        this(context, null, zzlx.zzkc());
    }

    zza(Context context, InterfaceC0195zza interfaceC0195zza, zzlv zzlvVar) {
        this.zzaxf = 900000L;
        this.zzaxg = 30000L;
        this.mClosed = false;
        this.zzaxi = new InterfaceC0195zza() { // from class: com.google.android.gms.tagmanager.zza.1
            @Override // com.google.android.gms.tagmanager.zza.InterfaceC0195zza
            public AdvertisingIdClient.Info zzsC() {
                try {
                    return AdvertisingIdClient.getAdvertisingIdInfo(zza.this.mContext);
                } catch (GooglePlayServicesNotAvailableException e) {
                    zzbf.zzac("GooglePlayServicesNotAvailableException getting Advertising Id Info");
                    return null;
                } catch (GooglePlayServicesRepairableException e2) {
                    zzbf.zzac("GooglePlayServicesRepairableException getting Advertising Id Info");
                    return null;
                } catch (IOException e3) {
                    zzbf.zzac("IOException getting Ad Id Info");
                    return null;
                } catch (IllegalStateException e4) {
                    zzbf.zzac("IllegalStateException getting Advertising Id Info");
                    return null;
                } catch (Exception e5) {
                    zzbf.zzac("Unknown exception. Could not get the Advertising Id Info.");
                    return null;
                }
            }
        };
        this.zzmW = zzlvVar;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        } else {
            this.mContext = context;
        }
        if (interfaceC0195zza != null) {
            this.zzaxi = interfaceC0195zza;
        }
        this.zzzi = new Thread(new Runnable() { // from class: com.google.android.gms.tagmanager.zza.2
            @Override // java.lang.Runnable
            public void run() {
                zza.this.zzsA();
            }
        });
    }

    static zza zzaj(Context context) {
        if (zzaxk == null) {
            synchronized (zzaxj) {
                if (zzaxk == null) {
                    zzaxk = new zza(context);
                    zzaxk.start();
                }
            }
        }
        return zzaxk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzsA() {
        Process.setThreadPriority(10);
        while (!this.mClosed) {
            try {
                this.zzAO = this.zzaxi.zzsC();
                Thread.sleep(this.zzaxf);
            } catch (InterruptedException e) {
                zzbf.zzaa("sleep interrupted in AdvertiserDataPoller thread; continuing");
            }
        }
    }

    private void zzsB() {
        if (this.zzmW.currentTimeMillis() - this.zzaxh < this.zzaxg) {
            return;
        }
        interrupt();
        this.zzaxh = this.zzmW.currentTimeMillis();
    }

    void interrupt() {
        this.zzzi.interrupt();
    }

    public boolean isLimitAdTrackingEnabled() {
        zzsB();
        if (this.zzAO == null) {
            return true;
        }
        return this.zzAO.isLimitAdTrackingEnabled();
    }

    void start() {
        this.zzzi.start();
    }

    public String zzsz() {
        zzsB();
        if (this.zzAO == null) {
            return null;
        }
        return this.zzAO.getId();
    }
}
