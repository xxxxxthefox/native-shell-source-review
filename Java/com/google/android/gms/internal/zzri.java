package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.facebook.share.internal.ShareConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzri implements Application.ActivityLifecycleCallbacks {
    private final zzre zzasy;
    private final Map<Activity, zzrh> zzasz;

    public zzri(zzre zzreVar) {
        com.google.android.gms.common.internal.zzx.zzl(zzreVar);
        this.zzasy = zzreVar;
        this.zzasz = new ArrayMap();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Bundle bundle;
        if (savedInstanceState == null || (bundle = savedInstanceState.getBundle("com.google.android.gms.measurement.screen_view")) == null) {
            return;
        }
        int i = bundle.getInt(ShareConstants.WEB_DIALOG_PARAM_ID);
        if (i <= 0) {
            Log.w("com.google.android.gms.measurement.internal.ActivityLifecycleTracker", "Invalid screenId in saved activity state");
            return;
        }
        zzrh zzrhVarZza = zza(activity, i);
        zzrhVarZza.setScreenName(bundle.getString("name"));
        zzrhVarZza.zzgr(bundle.getInt("referrer_id"));
        zzrhVarZza.zzcv(bundle.getString("referrer_name"));
        zzrhVarZza.zzaa(bundle.getBoolean("interstitial"));
        zzrhVarZza.zzrh();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.zzasz.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        zzrh zzrhVar;
        if (outState == null || (zzrhVar = this.zzasz.get(activity)) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ShareConstants.WEB_DIALOG_PARAM_ID, zzrhVar.zzaF());
        bundle.putString("name", zzrhVar.zzre());
        bundle.putInt("referrer_id", zzrhVar.zzrf());
        bundle.putString("referrer_name", zzrhVar.zzrg());
        bundle.putBoolean("interstitial", zzrhVar.zzri());
        outState.putBundle("com.google.android.gms.measurement.screen_view", bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.zzasy.zzb(zza(activity, 0), activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    zzrh zza(Activity activity, int i) {
        com.google.android.gms.common.internal.zzx.zzl(activity);
        zzrh zzrhVar = this.zzasz.get(activity);
        if (zzrhVar == null) {
            zzrhVar = i == 0 ? new zzrh(true) : new zzrh(true, i);
            zzrhVar.setScreenName(activity.getClass().getCanonicalName());
            this.zzasz.put(activity, zzrhVar);
        }
        return zzrhVar;
    }
}
