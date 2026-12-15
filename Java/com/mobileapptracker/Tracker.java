package com.mobileapptracker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
public class Tracker extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (intent != null) {
            try {
                if (!intent.getAction().equals("com.android.vending.INSTALL_REFERRER") || (stringExtra = intent.getStringExtra("referrer")) == null) {
                    return;
                }
                String strDecode = URLDecoder.decode(stringExtra, "UTF-8");
                Log.d("MobileAppTracker", "MAT received referrer " + strDecode);
                context.getSharedPreferences("mat_referrer", 0).edit().putString("referrer", strDecode).commit();
                MobileAppTracker mobileAppTracker = MobileAppTracker.getInstance();
                if (mobileAppTracker != null) {
                    mobileAppTracker.a();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
