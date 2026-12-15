package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzlo {
    private static zzlo zzRr;
    private final List<String> zzRs;
    private final List<String> zzRt;
    private final List<String> zzRu;
    private final List<String> zzRv;
    private zzlr zzRx;
    private static final Object zzQc = new Object();
    private static final ComponentName zzRw = new ComponentName(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE, "com.google.android.gms.common.stats.GmsCoreStatsService");

    private zzlo() {
        if (getLogLevel() == zzlq.zzRF) {
            this.zzRs = Collections.EMPTY_LIST;
            this.zzRt = Collections.EMPTY_LIST;
            this.zzRu = Collections.EMPTY_LIST;
            this.zzRv = Collections.EMPTY_LIST;
            return;
        }
        String str = zzlp.zza.zzRA.get();
        this.zzRs = str == null ? Collections.EMPTY_LIST : Arrays.asList(str.split(","));
        String str2 = zzlp.zza.zzRB.get();
        this.zzRt = str2 == null ? Collections.EMPTY_LIST : Arrays.asList(str2.split(","));
        String str3 = zzlp.zza.zzRC.get();
        this.zzRu = str3 == null ? Collections.EMPTY_LIST : Arrays.asList(str3.split(","));
        String str4 = zzlp.zza.zzRD.get();
        this.zzRv = str4 == null ? Collections.EMPTY_LIST : Arrays.asList(str4.split(","));
        this.zzRx = new zzlr(1024, zzlp.zza.zzRE.get().longValue());
    }

    private int getLogLevel() {
        try {
            return (com.google.android.gms.common.internal.zze.zzPq && zzki.isInitialized() && zzki.zzis() == Process.myUid()) ? zzlp.zza.zzRz.get().intValue() : zzlq.zzRF;
        } catch (SecurityException e) {
            return zzlq.zzRF;
        }
    }

    private void zza(Context context, ServiceConnection serviceConnection, String str, Intent intent, String str2) {
        zzlm zzlmVar;
        if (com.google.android.gms.common.internal.zze.zzPq) {
            long jZzb = zzb(serviceConnection);
            if (zza(context, str, intent, jZzb, str2)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strZzl = zzmf.zzl(3, 5);
                if (str2.equals("UNBIND") || str2.equals("DISCONNECT")) {
                    zzlmVar = new zzlm(jCurrentTimeMillis, str2, null, null, null, null, strZzl, jZzb);
                } else {
                    ServiceInfo serviceInfoZzb = zzb(context, intent);
                    zzlmVar = new zzlm(jCurrentTimeMillis, str2, zzmf.zzR(context), str, serviceInfoZzb.processName, serviceInfoZzb.name, strZzl, jZzb);
                }
                context.startService(new Intent().setComponent(zzRw).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", zzlmVar));
            }
        }
    }

    private boolean zza(Context context, String str, Intent intent, long j, String str2) {
        int logLevel = getLogLevel();
        if (logLevel == zzlq.zzRF || this.zzRx == null) {
            return false;
        }
        if (str2 == "DISCONNECT" || str2 == "UNBIND") {
            return this.zzRx.zzr(j);
        }
        ServiceInfo serviceInfoZzb = zzb(context, intent);
        if (serviceInfoZzb == null) {
            return false;
        }
        String strZzR = zzmf.zzR(context);
        String str3 = serviceInfoZzb.processName;
        String str4 = serviceInfoZzb.name;
        if (this.zzRs.contains(strZzR) || this.zzRt.contains(str) || this.zzRu.contains(str3) || this.zzRv.contains(str4)) {
            return false;
        }
        if (str3.equals(strZzR) && (logLevel & zzlq.zzRJ) != 0) {
            return false;
        }
        this.zzRx.zza(Long.valueOf(j));
        return true;
    }

    private long zzb(ServiceConnection serviceConnection) {
        return (((long) Process.myPid()) << 32) | ((long) System.identityHashCode(serviceConnection));
    }

    private static ServiceInfo zzb(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
            Log.w("ConnectionTracker", "There are no handler of this intent: " + intent.toUri(0));
            return null;
        }
        if (listQueryIntentServices.size() > 1) {
            Log.w("ConnectionTracker", "There are multiple handlers for this intent: " + intent.toUri(0));
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                Log.w("ConnectionTracker", it.next().serviceInfo.name);
                return null;
            }
        }
        return listQueryIntentServices.get(0).serviceInfo;
    }

    public static zzlo zzka() {
        synchronized (zzQc) {
            if (zzRr == null) {
                zzRr = new zzlo();
            }
        }
        return zzRr;
    }

    public void zza(Context context, ServiceConnection serviceConnection) {
        zza(context, serviceConnection, (String) null, (Intent) null, "UNBIND");
        context.unbindService(serviceConnection);
    }

    public void zza(Context context, ServiceConnection serviceConnection, String str, Intent intent) {
        zza(context, serviceConnection, str, intent, "CONNECT");
    }

    public boolean zza(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return zza(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    public boolean zza(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        zza(context, serviceConnection, str, intent, "BIND");
        return context.bindService(intent, serviceConnection, i);
    }

    public void zzb(Context context, ServiceConnection serviceConnection) {
        zza(context, serviceConnection, (String) null, (Intent) null, "DISCONNECT");
    }
}
