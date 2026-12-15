package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.panorama.Panorama;
import com.google.android.gms.panorama.PanoramaApi;

/* JADX INFO: loaded from: classes.dex */
public class zzsw implements PanoramaApi {

    private static abstract class zza extends zzc<PanoramaApi.PanoramaResult> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.AbstractPendingResult
        /* JADX INFO: renamed from: zzaH, reason: merged with bridge method [inline-methods] */
        public PanoramaApi.PanoramaResult createFailedResult(Status status) {
            return new zzsy(status, null);
        }
    }

    private static final class zzb extends zzsu.zza {
        private final com.google.android.gms.common.api.zza.zzb<PanoramaApi.PanoramaResult> zzHa;

        public zzb(com.google.android.gms.common.api.zza.zzb<PanoramaApi.PanoramaResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzsu
        public void zza(int i, Bundle bundle, int i2, Intent intent) {
            this.zzHa.zzd(new zzsy(new Status(i, null, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null), intent));
        }
    }

    private static abstract class zzc<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zzsx> {
        protected zzc(GoogleApiClient googleApiClient) {
            super(Panorama.zzGR, googleApiClient);
        }

        protected abstract void zza(Context context, zzsv zzsvVar) throws RemoteException;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
        public final void zza(zzsx zzsxVar) throws RemoteException {
            zza(zzsxVar.getContext(), zzsxVar.zzjb());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Context context, Uri uri) {
        context.revokeUriPermission(uri, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(final Context context, zzsv zzsvVar, final zzsu zzsuVar, final Uri uri, Bundle bundle) throws RemoteException {
        context.grantUriPermission(GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_PACKAGE, uri, 1);
        try {
            zzsvVar.zza(new zzsu.zza() { // from class: com.google.android.gms.internal.zzsw.3
                @Override // com.google.android.gms.internal.zzsu
                public void zza(int i, Bundle bundle2, int i2, Intent intent) throws RemoteException {
                    zzsw.zza(context, uri);
                    zzsuVar.zza(i, bundle2, i2, intent);
                }
            }, uri, bundle, true);
        } catch (RemoteException e) {
            zza(context, uri);
            throw e;
        } catch (RuntimeException e2) {
            zza(context, uri);
            throw e2;
        }
    }

    @Override // com.google.android.gms.panorama.PanoramaApi
    public PendingResult<PanoramaApi.PanoramaResult> loadPanoramaInfo(GoogleApiClient client, final Uri uri) {
        return client.zza(new zza(client) { // from class: com.google.android.gms.internal.zzsw.1
            @Override // com.google.android.gms.internal.zzsw.zzc
            protected void zza(Context context, zzsv zzsvVar) throws RemoteException {
                zzsvVar.zza(new zzb(this), uri, null, false);
            }
        });
    }

    @Override // com.google.android.gms.panorama.PanoramaApi
    public PendingResult<PanoramaApi.PanoramaResult> loadPanoramaInfoAndGrantAccess(GoogleApiClient client, final Uri uri) {
        return client.zza(new zza(client) { // from class: com.google.android.gms.internal.zzsw.2
            @Override // com.google.android.gms.internal.zzsw.zzc
            protected void zza(Context context, zzsv zzsvVar) throws RemoteException {
                zzsw.zza(context, zzsvVar, new zzb(this), uri, null);
            }
        });
    }
}
