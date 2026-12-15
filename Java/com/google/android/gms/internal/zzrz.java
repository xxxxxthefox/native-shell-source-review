package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public class zzrz implements zzrq {
    public static final Api.zzc<zzry> zzGR = new Api.zzc<>();
    public static final Api.zzb<zzry, Api.ApiOptions.NoOptions> zzGS = new Api.zzb<zzry, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzrz.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
        public zzry zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzry(context, looper, connectionCallbacks, onConnectionFailedListener, zzfVar);
        }
    };
    private static final zzrr zzatj = new zzrr.zza().zzrp();
}
