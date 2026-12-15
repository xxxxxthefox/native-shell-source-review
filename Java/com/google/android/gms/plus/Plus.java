package com.google.android.gms.plus;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zztm;
import com.google.android.gms.internal.zztn;
import com.google.android.gms.internal.zzto;
import com.google.android.gms.internal.zztp;
import com.google.android.gms.internal.zztq;
import com.google.android.gms.plus.internal.PlusCommonExtras;
import com.google.android.gms.plus.internal.zze;
import com.google.android.gms.plus.internal.zzh;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Plus {
    public static final Api.zzc<zze> zzGR = new Api.zzc<>();
    static final Api.zzb<zze, PlusOptions> zzGS = new Api.zzb<zze, PlusOptions>() { // from class: com.google.android.gms.plus.Plus.1
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return 2;
        }

        @Override // com.google.android.gms.common.api.Api.zzb
        public zze zza(Context context, Looper looper, zzf zzfVar, PlusOptions plusOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            if (plusOptions == null) {
                plusOptions = new PlusOptions();
            }
            return new zze(context, looper, zzfVar, new zzh(zzfVar.zziM(), zzfVar.zziQ(), (String[]) plusOptions.zzaui.toArray(new String[0]), new String[0], context.getPackageName(), context.getPackageName(), null, new PlusCommonExtras()), connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<PlusOptions> API = new Api<>(zzGS, zzGR, new Scope[0]);
    public static final Scope SCOPE_PLUS_LOGIN = new Scope(Scopes.PLUS_LOGIN);
    public static final Scope SCOPE_PLUS_PROFILE = new Scope(Scopes.PLUS_ME);
    public static final Moments MomentsApi = new zztp();
    public static final People PeopleApi = new zztq();
    public static final Account AccountApi = new zztm();
    public static final zzb zzauf = new zzto();
    public static final com.google.android.gms.plus.zza zzaug = new zztn();

    public static final class PlusOptions implements Api.ApiOptions.Optional {
        final String zzauh;
        final Set<String> zzaui;

        public static final class Builder {
            String zzauh;
            final Set<String> zzaui = new HashSet();

            public Builder addActivityTypes(String... activityTypes) {
                zzx.zzb(activityTypes, "activityTypes may not be null.");
                for (String str : activityTypes) {
                    this.zzaui.add(str);
                }
                return this;
            }

            public PlusOptions build() {
                return new PlusOptions(this);
            }

            public Builder setServerClientId(String clientId) {
                this.zzauh = clientId;
                return this;
            }
        }

        private PlusOptions() {
            this.zzauh = null;
            this.zzaui = new HashSet();
        }

        private PlusOptions(Builder builder) {
            this.zzauh = builder.zzauh;
            this.zzaui = builder.zzaui;
        }

        public static Builder builder() {
            return new Builder();
        }
    }

    public static abstract class zza<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zze> {
        public zza(GoogleApiClient googleApiClient) {
            super(Plus.zzGR, googleApiClient);
        }
    }

    private Plus() {
    }

    public static zze zzf(GoogleApiClient googleApiClient, boolean z) {
        zzx.zzb(googleApiClient != null, "GoogleApiClient parameter is required.");
        zzx.zza(googleApiClient.isConnected(), "GoogleApiClient must be connected.");
        zzx.zza(googleApiClient.zza(API), "GoogleApiClient is not configured to use the Plus.API Api. Pass this into GoogleApiClient.Builder#addApi() to use this feature.");
        boolean zZzb = googleApiClient.zzb(API);
        if (z && !zZzb) {
            throw new IllegalStateException("GoogleApiClient has an optional Plus.API and is not connected to Plus. Use GoogleApiClient.hasConnectedApi(Plus.API) to guard this call.");
        }
        if (zZzb) {
            return (zze) googleApiClient.zza(zzGR);
        }
        return null;
    }
}
