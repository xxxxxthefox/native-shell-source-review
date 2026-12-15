package com.flurry.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.flurry.sdk.hj;
import com.flurry.sdk.kc;
import com.flurry.sdk.lp;

/* JADX INFO: loaded from: classes.dex */
public final class FlurryInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f202a = FlurryInstallReceiver.class.getSimpleName();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kc.a(4, f202a, "Received an Install nofication of " + intent.getAction());
        String string = intent.getExtras().getString("referrer");
        kc.a(4, f202a, "Received an Install referrer of " + string);
        if (string == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            kc.a(5, f202a, "referrer is null");
            return;
        }
        if (!string.contains("=")) {
            kc.a(4, f202a, "referrer is before decoding: " + string);
            string = lp.d(string);
            kc.a(4, f202a, "referrer is: " + string);
        }
        new hj(context).a(string);
    }
}
