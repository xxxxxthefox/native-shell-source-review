package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.SettingsApi;

/* JADX INFO: loaded from: classes.dex */
public class zzpn implements SettingsApi {
    @Override // com.google.android.gms.location.SettingsApi
    public PendingResult<LocationSettingsResult> checkLocationSettings(GoogleApiClient client, LocationSettingsRequest request) {
        return zza(client, request, null);
    }

    public PendingResult<LocationSettingsResult> zza(GoogleApiClient googleApiClient, final LocationSettingsRequest locationSettingsRequest, final String str) {
        return googleApiClient.zza(new LocationServices.zza<LocationSettingsResult>(googleApiClient) { // from class: com.google.android.gms.internal.zzpn.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzpf zzpfVar) throws RemoteException {
                zzpfVar.zza(locationSettingsRequest, this, str);
            }

            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzax, reason: merged with bridge method [inline-methods] */
            public LocationSettingsResult createFailedResult(Status status) {
                return new LocationSettingsResult(status);
            }
        });
    }
}
