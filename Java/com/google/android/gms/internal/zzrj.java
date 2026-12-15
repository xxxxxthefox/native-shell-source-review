package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.nearby.connection.AppMetadata;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzrj extends zzrm.zza {
    @Override // com.google.android.gms.internal.zzrm
    public void onConnectionRequest(String remoteEndpointId, String remoteDeviceId, String remoteEndpointName, byte[] payload) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void onDisconnected(String remoteEndpointId) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void onEndpointFound(String endpointId, String deviceId, String applicationId, String name) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void onEndpointLost(String endpointId) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void onMessageReceived(String remoteEndpointId, byte[] payload, boolean isReliable) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zza(String str, int i, byte[] bArr) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zza(String str, String str2, String str3, String str4, AppMetadata appMetadata) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzcw(String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzgs(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzgt(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzgu(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzgv(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzgw(int i) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzrm
    public void zzi(int i, String str) throws RemoteException {
    }
}
