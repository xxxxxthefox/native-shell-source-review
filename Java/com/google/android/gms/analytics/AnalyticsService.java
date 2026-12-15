package com.google.android.gms.analytics;

import android.app.IntentService;
import android.content.Intent;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsService extends IntentService {
    static int zzAZ = 1800;

    public AnalyticsService() {
        super("AnalyticsService");
    }

    public AnalyticsService(String name) {
        super(name);
    }

    static void zzC(int i) {
        zzAZ = i;
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        try {
            synchronized (AnalyticsReceiver.zzmz) {
                if (AnalyticsReceiver.zzAY != null && AnalyticsReceiver.zzAY.isHeld()) {
                    AnalyticsReceiver.zzAY.release();
                }
            }
        } catch (SecurityException e) {
        }
        GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(this);
        zzae.zzab("Analytics Service called.");
        Pair<Long, Long> pairZzfg = googleAnalytics.zzgl().zzfg();
        if (pairZzfg != null && pairZzfg.first != null && pairZzfg.second != null && Math.abs(System.currentTimeMillis() - ((Long) pairZzfg.first).longValue()) >= zzAZ * 1000) {
            googleAnalytics.dispatchLocalHits();
        }
        stopSelf();
    }
}
