package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.AutocompletePredictionBuffer;
import com.google.android.gms.location.places.GeoDataApi;
import com.google.android.gms.location.places.PlaceBuffer;
import com.google.android.gms.location.places.Places;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class zzpr implements GeoDataApi {
    private static final String TAG = zzpr.class.getSimpleName();

    @Override // com.google.android.gms.location.places.GeoDataApi
    public PendingResult<PlaceBuffer> addPlace(GoogleApiClient client, final AddPlaceRequest addPlaceRequest) {
        return client.zzb(new com.google.android.gms.location.places.zzi.zzc<zzps>(Places.zzanT, client) { // from class: com.google.android.gms.internal.zzpr.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzps zzpsVar) throws RemoteException {
                zzpsVar.zza(new com.google.android.gms.location.places.zzi(this, zzpsVar.getContext()), addPlaceRequest);
            }
        });
    }

    @Override // com.google.android.gms.location.places.GeoDataApi
    public PendingResult<AutocompletePredictionBuffer> getAutocompletePredictions(GoogleApiClient client, final String query, final LatLngBounds bounds, final AutocompleteFilter filter) {
        return client.zza(new com.google.android.gms.location.places.zzi.zza<zzps>(Places.zzanT, client) { // from class: com.google.android.gms.internal.zzpr.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzps zzpsVar) throws RemoteException {
                zzpsVar.zza(new com.google.android.gms.location.places.zzi(this), query, bounds, filter);
            }
        });
    }

    @Override // com.google.android.gms.location.places.GeoDataApi
    public PendingResult<PlaceBuffer> getPlaceById(GoogleApiClient client, final String... placeIds) {
        com.google.android.gms.common.internal.zzx.zzO(placeIds != null && placeIds.length >= 1);
        return client.zza(new com.google.android.gms.location.places.zzi.zzc<zzps>(Places.zzanT, client) { // from class: com.google.android.gms.internal.zzpr.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzps zzpsVar) throws RemoteException {
                zzpsVar.zza(new com.google.android.gms.location.places.zzi(this, zzpsVar.getContext()), Arrays.asList(placeIds));
            }
        });
    }
}
