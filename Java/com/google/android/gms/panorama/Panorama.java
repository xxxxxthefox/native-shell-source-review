package com.google.android.gms.panorama;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzsw;
import com.google.android.gms.internal.zzsx;

/* JADX INFO: loaded from: classes.dex */
public final class Panorama {
    public static final Api.zzc<zzsx> zzGR = new Api.zzc<>();
    static final Api.zzb<zzsx, Api.ApiOptions.NoOptions> zzGS = new Api.zzb<zzsx, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.panorama.Panorama.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
        public zzsx zza(Context context, Looper looper, zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzsx(context, looper, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>(zzGS, zzGR, new Scope[0]);
    public static final PanoramaApi PanoramaApi = new zzsw();

    private Panorama() {
    }
}
