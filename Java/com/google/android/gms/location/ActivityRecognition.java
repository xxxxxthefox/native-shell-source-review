package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzov;
import com.google.android.gms.internal.zzpf;

/* JADX INFO: loaded from: classes.dex */
public class ActivityRecognition {
    public static final String CLIENT_NAME = "activity_recognition";
    private static final Api.zzc<zzpf> zzGR = new Api.zzc<>();
    private static final Api.zzb<zzpf, Api.ApiOptions.NoOptions> zzGS = new Api.zzb<zzpf, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.location.ActivityRecognition.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
        public zzpf zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzpf(context, looper, context.getPackageName(), connectionCallbacks, onConnectionFailedListener, ActivityRecognition.CLIENT_NAME);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>(zzGS, zzGR, new Scope[0]);
    public static ActivityRecognitionApi ActivityRecognitionApi = new zzov();

    public static abstract class zza<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zzpf> {
        public zza(GoogleApiClient googleApiClient) {
            super(ActivityRecognition.zzGR, googleApiClient);
        }
    }

    private ActivityRecognition() {
    }
}
