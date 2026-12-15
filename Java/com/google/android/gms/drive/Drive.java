package com.google.android.gms.drive;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v7.widget.ActivityChooserView;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.drive.internal.zzp;
import com.google.android.gms.drive.internal.zzr;
import com.google.android.gms.drive.internal.zzu;
import com.google.android.gms.drive.internal.zzx;
import com.google.android.gms.drive.internal.zzz;

/* JADX INFO: loaded from: classes.dex */
public final class Drive {
    public static final Api.zzc<zzr> zzGR = new Api.zzc<>();
    public static final Scope SCOPE_FILE = new Scope(Scopes.DRIVE_FILE);
    public static final Scope SCOPE_APPFOLDER = new Scope(Scopes.DRIVE_APPFOLDER);
    public static final Scope zzSc = new Scope("https://www.googleapis.com/auth/drive");
    public static final Scope zzSd = new Scope("https://www.googleapis.com/auth/drive.apps");
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>(new zza<Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.drive.Drive.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.Drive.zza
        public Bundle zza(Api.ApiOptions.NoOptions noOptions) {
            return new Bundle();
        }
    }, zzGR, new Scope[0]);
    public static final Api<zzb> zzSe = new Api<>(new zza<zzb>() { // from class: com.google.android.gms.drive.Drive.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.Drive.zza
        public Bundle zza(zzb zzbVar) {
            return zzbVar == null ? new Bundle() : zzbVar.zzkp();
        }
    }, zzGR, new Scope[0]);
    public static final DriveApi DriveApi = new zzp();
    public static final zzc zzSf = new zzu();
    public static final zzf zzSg = new zzz();
    public static final DrivePreferencesApi DrivePreferencesApi = new zzx();

    public static abstract class zza<O extends Api.ApiOptions> implements Api.zzb<zzr, O> {
        @Override // com.google.android.gms.common.api.Api.zzb
        public int getPriority() {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        protected abstract Bundle zza(O o);

        @Override // com.google.android.gms.common.api.Api.zzb
        public zzr zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, O o, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzr(context, looper, zzfVar, connectionCallbacks, onConnectionFailedListener, zza(o));
        }
    }

    public static class zzb implements Api.ApiOptions.Optional {
        private final Bundle zzGK;

        private zzb() {
            this(new Bundle());
        }

        private zzb(Bundle bundle) {
            this.zzGK = bundle;
        }

        public Bundle zzkp() {
            return this.zzGK;
        }
    }

    private Drive() {
    }
}
