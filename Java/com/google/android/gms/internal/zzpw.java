package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.places.PlaceDetectionApi;
import com.google.android.gms.location.places.PlaceFilter;
import com.google.android.gms.location.places.PlaceLikelihoodBuffer;
import com.google.android.gms.location.places.PlaceReport;
import com.google.android.gms.location.places.Places;

/* JADX INFO: loaded from: classes.dex */
public class zzpw implements PlaceDetectionApi {
    @Override // com.google.android.gms.location.places.PlaceDetectionApi
    public PendingResult<PlaceLikelihoodBuffer> getCurrentPlace(GoogleApiClient client, final PlaceFilter filter) {
        return client.zza(new com.google.android.gms.location.places.zzi.zzd<zzpx>(Places.zzanU, client) { // from class: com.google.android.gms.internal.zzpw.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzpx zzpxVar) throws RemoteException {
                zzpxVar.zza(new com.google.android.gms.location.places.zzi(this, zzpxVar.getContext()), filter);
            }
        });
    }

    @Override // com.google.android.gms.location.places.PlaceDetectionApi
    public PendingResult<Status> reportDeviceAtPlace(GoogleApiClient client, final PlaceReport report) {
        return client.zzb(new com.google.android.gms.location.places.zzi.zzg<zzpx>(Places.zzanU, client) { // from class: com.google.android.gms.internal.zzpw.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzpx zzpxVar) throws RemoteException {
                zzpxVar.zza(new com.google.android.gms.location.places.zzi(this), report);
            }
        });
    }
}
