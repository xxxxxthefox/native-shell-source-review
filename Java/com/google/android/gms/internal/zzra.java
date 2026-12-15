package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class zzra {
    private static volatile zzra zzarZ;
    private final Context mContext;
    private final List<zzrb> zzasa;
    private final zzqw zzasb;
    private final ScheduledExecutorService zzasc;
    private volatile zzrf zzasd;

    /* JADX INFO: renamed from: com.google.android.gms.internal.zzra$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ zzqx zzase;
        final /* synthetic */ zzra zzasf;

        @Override // java.lang.Runnable
        public void run() {
            this.zzase.zzqT().zzb(this.zzase);
            Iterator it = this.zzasf.zzasa.iterator();
            while (it.hasNext()) {
                ((zzrb) it.next()).zzb(this.zzase);
            }
            this.zzasf.zza(this.zzase);
        }
    }

    private static class zza implements ThreadFactory {
        private static final AtomicInteger zzasg = new AtomicInteger();

        private zza() {
        }

        /* synthetic */ zza(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable target) {
            return new zzb(target, "measurement-" + zzasg.incrementAndGet());
        }
    }

    private static class zzb extends Thread {
        zzb(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    zzra(Context context) {
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.zzx.zzl(applicationContext);
        this.mContext = applicationContext;
        this.zzasc = Executors.newSingleThreadScheduledExecutor(new zza(null));
        this.zzasa = new CopyOnWriteArrayList();
        this.zzasb = new zzqw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(zzqx zzqxVar) {
        com.google.android.gms.common.internal.zzx.zzbe("deliver should be called from worker thread");
        com.google.android.gms.common.internal.zzx.zzb(zzqxVar.zzqS(), "Measurement must be submitted");
        List<zzrc> listZzqR = zzqxVar.zzqR();
        if (listZzqR.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (zzrc zzrcVar : listZzqR) {
            Uri uriZzqP = zzrcVar.zzqP();
            if (!hashSet.contains(uriZzqP)) {
                hashSet.add(uriZzqP);
                zzrcVar.zza(zzqxVar);
            }
        }
    }

    public static zzra zzaf(Context context) {
        com.google.android.gms.common.internal.zzx.zzl(context);
        if (zzarZ == null) {
            synchronized (zzra.class) {
                if (zzarZ == null) {
                    zzarZ = new zzra(context);
                }
            }
        }
        return zzarZ;
    }

    public Context getContext() {
        return this.mContext;
    }

    public <V> Future<V> zza(Callable<V> callable) {
        com.google.android.gms.common.internal.zzx.zzl(callable);
        if (!(Thread.currentThread() instanceof zzb)) {
            return this.zzasc.submit(callable);
        }
        FutureTask futureTask = new FutureTask(callable);
        futureTask.run();
        return futureTask;
    }

    public zzrf zzqU() {
        if (this.zzasd == null) {
            synchronized (this) {
                if (this.zzasd == null) {
                    zzrf zzrfVar = new zzrf();
                    PackageManager packageManager = this.mContext.getPackageManager();
                    String packageName = this.mContext.getPackageName();
                    zzrfVar.setAppId(packageName);
                    zzrfVar.setAppInstallerId(packageManager.getInstallerPackageName(packageName));
                    String str = null;
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(this.mContext.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                packageName = applicationLabel.toString();
                            }
                            str = packageInfo.versionName;
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("GA", "Error retrieving package info: appName set to " + packageName);
                    }
                    zzrfVar.setAppName(packageName);
                    zzrfVar.setAppVersion(str);
                    this.zzasd = zzrfVar;
                }
            }
        }
        return this.zzasd;
    }

    public zzrg zzqV() {
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        zzrg zzrgVar = new zzrg();
        zzrgVar.setLanguage(com.google.android.gms.analytics.zzan.zza(Locale.getDefault()));
        zzrgVar.zzgp(displayMetrics.widthPixels);
        zzrgVar.zzgq(displayMetrics.heightPixels);
        return zzrgVar;
    }
}
