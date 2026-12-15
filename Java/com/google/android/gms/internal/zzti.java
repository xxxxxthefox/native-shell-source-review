package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public class zzti implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private final zztd.zza zzatU;
    private zztl zzatK = null;
    private boolean zzatV = true;

    public zzti(zztd.zza zzaVar) {
        this.zzatU = zzaVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle connectionHint) {
        this.zzatK.zzae(false);
        if (this.zzatV && this.zzatU != null) {
            this.zzatU.zzrE();
        }
        this.zzatV = false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult result) {
        this.zzatK.zzae(true);
        if (this.zzatV && this.zzatU != null) {
            if (result.hasResolution()) {
                this.zzatU.zzf(result.getResolution());
            } else {
                this.zzatU.zzrF();
            }
        }
        this.zzatV = false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int cause) {
        this.zzatK.zzae(true);
    }

    public void zza(zztl zztlVar) {
        this.zzatK = zztlVar;
    }

    public void zzad(boolean z) {
        this.zzatV = z;
    }
}
