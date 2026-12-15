package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzoz;
import com.google.android.gms.internal.zzpa;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpn;

/* JADX INFO: loaded from: classes.dex */
public class LocationServices {
    private static final Api.zzc<zzpf> zzGR = new Api.zzc<>();
    private static final Api.zzb<zzpf, Api.ApiOptions.NoOptions> zzGS = new Api.zzb<zzpf, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.location.LocationServices.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
        public zzpf zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzpf(context, looper, context.getPackageName(), connectionCallbacks, onConnectionFailedListener, "locationServices", zzfVar.getAccountName());
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>(zzGS, zzGR, new Scope[0]);
    public static FusedLocationProviderApi FusedLocationApi = new zzoz();
    public static GeofencingApi GeofencingApi = new zzpa();
    public static SettingsApi SettingsApi = new zzpn();

    public static abstract class zza<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zzpf> {
        public zza(GoogleApiClient googleApiClient) {
            super(LocationServices.zzGR, googleApiClient);
        }
    }

    private LocationServices() {
    }

    public static zzpf zze(GoogleApiClient googleApiClient) {
        zzx.zzb(googleApiClient != null, "GoogleApiClient parameter is required.");
        zzpf zzpfVar = (zzpf) googleApiClient.zza(zzGR);
        zzx.zza(zzpfVar != null, "GoogleApiClient is not configured to use the LocationServices.API Api. Pass thisinto GoogleApiClient.Builder#addApi() to use this feature.");
        return zzpfVar;
    }
}
