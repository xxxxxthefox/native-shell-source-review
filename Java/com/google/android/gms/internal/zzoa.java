package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fitness.BleApi;
import com.google.android.gms.fitness.data.BleDevice;
import com.google.android.gms.fitness.request.BleScanCallback;
import com.google.android.gms.fitness.request.StartBleScanRequest;
import com.google.android.gms.fitness.result.BleDevicesResult;

/* JADX INFO: loaded from: classes.dex */
public class zzoa implements BleApi {

    private static class zza extends zzoj.zza {
        private final com.google.android.gms.common.api.zza.zzb<BleDevicesResult> zzHa;

        private zza(com.google.android.gms.common.api.zza.zzb<BleDevicesResult> zzbVar) {
            this.zzHa = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzoj
        public void zza(BleDevicesResult bleDevicesResult) {
            this.zzHa.zzd(bleDevicesResult);
        }
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> claimBleDevice(GoogleApiClient client, final BleDevice bleDevice) {
        return client.zzb(new zzmz.zzc(client) { // from class: com.google.android.gms.internal.zzoa.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzb(bleDevice.getAddress(), bleDevice, new zzoh(this), zzmzVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> claimBleDevice(GoogleApiClient client, final String deviceAddress) {
        return client.zzb(new zzmz.zzc(client) { // from class: com.google.android.gms.internal.zzoa.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzb(deviceAddress, null, new zzoh(this), zzmzVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<BleDevicesResult> listClaimedBleDevices(GoogleApiClient client) {
        return client.zza(new zzmz.zza<BleDevicesResult>(client) { // from class: com.google.android.gms.internal.zzoa.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzu(new zza(this), zzmzVar.getContext().getPackageName()));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.AbstractPendingResult
            /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
            public BleDevicesResult createFailedResult(Status status) {
                return BleDevicesResult.zzB(status);
            }
        });
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> startBleScan(GoogleApiClient client, final StartBleScanRequest request) {
        return client.zza(new zzmz.zzc(client) { // from class: com.google.android.gms.internal.zzoa.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new StartBleScanRequest(request, new zzoh(this), zzmzVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> stopBleScan(GoogleApiClient client, final BleScanCallback requestCallback) {
        return client.zza(new zzmz.zzc(client) { // from class: com.google.android.gms.internal.zzoa.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzar(requestCallback, new zzoh(this), zzmzVar.getContext().getPackageName()));
            }
        });
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> unclaimBleDevice(GoogleApiClient client, BleDevice bleDevice) {
        return unclaimBleDevice(client, bleDevice.getAddress());
    }

    @Override // com.google.android.gms.fitness.BleApi
    public PendingResult<Status> unclaimBleDevice(GoogleApiClient client, final String deviceAddress) {
        return client.zzb(new zzmz.zzc(client) { // from class: com.google.android.gms.internal.zzoa.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzmz zzmzVar) throws RemoteException {
                ((zznj) zzmzVar.zzjb()).zza(new com.google.android.gms.fitness.request.zzav(deviceAddress, new zzoh(this), zzmzVar.getContext().getPackageName()));
            }
        });
    }
}
