package com.google.android.gms.tagmanager;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.analytics.CampaignTrackingService;

/* JADX INFO: loaded from: classes.dex */
public final class InstallReferrerService extends IntentService {
    CampaignTrackingService zzayQ;
    Context zzayR;

    public InstallReferrerService() {
        super("InstallReferrerService");
    }

    public InstallReferrerService(String name) {
        super(name);
    }

    private void zzc(Context context, Intent intent) {
        if (this.zzayQ == null) {
            this.zzayQ = new CampaignTrackingService();
        }
        this.zzayQ.zza(context, intent);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        String stringExtra = intent.getStringExtra("referrer");
        Context applicationContext = this.zzayR != null ? this.zzayR : getApplicationContext();
        zzaw.zzh(applicationContext, stringExtra);
        zzc(applicationContext, intent);
    }
}
