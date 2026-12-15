package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.tagmanager.Container;

/* JADX INFO: loaded from: classes.dex */
class zzsz {
    private final Context mContext;
    private final zzta zzmB;

    static class zza implements zzre.zza {
        private final Tracker zzBL;

        zza(Tracker tracker) {
            this.zzBL = tracker;
        }

        @Override // com.google.android.gms.internal.zzre.zza
        public void zza(zzrh zzrhVar) {
            this.zzBL.setScreenName(zzrhVar.zzre());
            HitBuilders.ScreenViewBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
            screenViewBuilder.set("&a", String.valueOf(zzrhVar.zzaF()));
            this.zzBL.send(screenViewBuilder.build());
        }

        @Override // com.google.android.gms.internal.zzre.zza
        public void zza(zzrh zzrhVar, Activity activity) {
        }
    }

    public zzsz(Context context, Container container, zzta zztaVar) {
        this.mContext = context;
        this.zzmB = zza(container, zztaVar);
        zzrw();
    }

    static zzta zza(Container container, zzta zztaVar) {
        if (container == null || container.isDefault()) {
            return zztaVar;
        }
        zzta.zza zzaVar = new zzta.zza(zztaVar.zzrx());
        zzaVar.zzcA(container.getString("trackingId")).zzab(container.getBoolean("trackScreenViews")).zzac(container.getBoolean("collectAdIdentifiers"));
        return zzaVar.zzrA();
    }

    private void zzrw() {
        if (!this.zzmB.zzry() || TextUtils.isEmpty(this.zzmB.zzgL())) {
            return;
        }
        Tracker trackerZzcz = zzcz(this.zzmB.zzgL());
        trackerZzcz.enableAdvertisingIdCollection(this.zzmB.zzrz());
        zzb(new zza(trackerZzcz));
    }

    void zzb(zzre.zza zzaVar) {
        com.google.android.gms.common.internal.zzx.zzl(zzaVar);
        zzre zzreVarZzag = zzre.zzag(this.mContext);
        zzreVarZzag.zzZ(true);
        zzreVarZzag.zza(zzaVar);
    }

    Tracker zzcz(String str) {
        return GoogleAnalytics.getInstance(this.mContext).newTracker(str);
    }

    public zzta zzrv() {
        return this.zzmB;
    }
}
