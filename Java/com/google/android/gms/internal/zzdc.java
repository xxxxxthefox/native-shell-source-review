package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdc {

    public static final class zza implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private final Object zznh;
        private final zzb zzrO;
        private final zzdd zzrP;

        public zza(Context context, zzb zzbVar) {
            this(context, zzbVar, false);
        }

        zza(Context context, zzb zzbVar, boolean z) {
            this.zznh = new Object();
            this.zzrO = zzbVar;
            this.zzrP = new zzdd(context, this, this, GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE);
            if (z) {
                return;
            }
            this.zzrP.connect();
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle connectionHint) {
            Bundle bundleZzcI;
            Bundle bundle = new Bundle();
            synchronized (this.zznh) {
                try {
                    try {
                        try {
                            zzde zzdeVarZzcH = this.zzrP.zzcH();
                            bundleZzcI = zzdeVarZzcH != null ? zzdeVarZzcH.zzcI() : bundle;
                            if (this.zzrP.isConnected() || this.zzrP.isConnecting()) {
                                this.zzrP.disconnect();
                            }
                        } catch (IllegalStateException e) {
                            zzhx.zzd("Error when get Gservice values", e);
                            if (this.zzrP.isConnected() || this.zzrP.isConnecting()) {
                                this.zzrP.disconnect();
                                bundleZzcI = bundle;
                            } else {
                                bundleZzcI = bundle;
                            }
                        }
                    } catch (RemoteException e2) {
                        zzhx.zzd("Error when get Gservice values", e2);
                        if (this.zzrP.isConnected() || this.zzrP.isConnecting()) {
                            this.zzrP.disconnect();
                            bundleZzcI = bundle;
                        } else {
                            bundleZzcI = bundle;
                        }
                    }
                } catch (Throwable th) {
                    if (this.zzrP.isConnected() || this.zzrP.isConnecting()) {
                        this.zzrP.disconnect();
                    }
                    throw th;
                }
            }
            this.zzrO.zze(bundleZzcI);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult result) {
            this.zzrO.zze(new Bundle());
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
            zzhx.zzY("Disconnected from remote ad request service.");
        }
    }

    public interface zzb {
        void zze(Bundle bundle);
    }

    public static void zza(Context context, zzb zzbVar) {
        if (zzbe.zzbD().zzA(context)) {
            new zza(context, zzbVar);
        } else {
            zzbVar.zze(new Bundle());
        }
    }
}
