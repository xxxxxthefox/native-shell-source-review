package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public final class zzsr implements zzsk {
    public static final Api.zzc<zzso> zzGR = new Api.zzc<>();
    public static final Api.zzb<zzso, Api.ApiOptions.NoOptions> zzGS = new Api.zzb<zzso, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzsr.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
        public zzso zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzso(context, looper, connectionCallbacks, onConnectionFailedListener, zzfVar);
        }
    };
}
