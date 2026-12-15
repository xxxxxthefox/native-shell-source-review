package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class zzup {
    public static final Api.zzc<zzvc> zzGR = new Api.zzc<>();
    public static final Api.zzb<zzvc, zzus> zzGS = new Api.zzb<zzvc, zzus>() { // from class: com.google.android.gms.internal.zzup.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        public zzvc zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, zzus zzusVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzvc(context, looper, zzfVar, zzusVar == null ? zzus.zzawP : zzusVar, connectionCallbacks, onConnectionFailedListener, Executors.newSingleThreadExecutor());
        }
    };
    public static final Api<zzus> API = new Api<>(zzGS, zzGR, new Scope[0]);
    public static final zzuq zzawO = new zzvb();
}
