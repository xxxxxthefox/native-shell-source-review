package com.google.android.gms.analytics;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CampaignTrackingService extends IntentService {
    public CampaignTrackingService() {
        super("CampaignIntentService");
    }

    public CampaignTrackingService(String name) {
        super(name);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        zza(this, intent);
    }

    public void zza(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("referrer");
        if (stringExtra == null) {
            zzae.zzZ("Campaign data not found.");
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("gaInstallData", 0);
            fileOutputStreamOpenFileOutput.write(stringExtra.getBytes());
            fileOutputStreamOpenFileOutput.close();
            zzae.zzab("Stored campaign information.");
        } catch (IOException e) {
            zzae.zzZ("Error storing install campaign.");
        }
    }
}
