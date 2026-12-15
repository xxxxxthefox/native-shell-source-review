package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsReceiver extends BroadcastReceiver {
    static PowerManager.WakeLock zzAY;
    static Object zzmz = new Object();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) AnalyticsService.class);
        synchronized (zzmz) {
            context.startService(intent2);
            try {
                zzAY = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "Analytics WakeLock");
                zzAY.acquire(1000L);
            } catch (SecurityException e) {
                zzae.zzac("Analytics service at risk of not starting. For more reliable analytics, add the WAKE_LOCK permission to your manifest. See http://goo.gl/8Rd3yj for instructions.");
            }
        }
    }
}
