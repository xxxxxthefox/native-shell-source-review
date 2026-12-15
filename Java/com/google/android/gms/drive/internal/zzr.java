package com.google.android.gms.drive.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.DriveEventService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzr extends com.google.android.gms.common.internal.zzk<zzag> {
    private final String zzMh;
    private final Bundle zzTC;
    private final boolean zzTD;
    private DriveId zzTE;
    private DriveId zzTF;
    final GoogleApiClient.ConnectionCallbacks zzTG;
    final Map<DriveId, Map<com.google.android.gms.drive.events.zzc, zzaa>> zzTH;

    public zzr(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, Bundle bundle) {
        super(context, looper, 11, connectionCallbacks, onConnectionFailedListener, zzfVar);
        this.zzTH = new HashMap();
        this.zzMh = zzfVar.zziR();
        this.zzTG = connectionCallbacks;
        this.zzTC = bundle;
        Intent intent = new Intent(DriveEventService.ACTION_HANDLE_EVENT);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        switch (listQueryIntentServices.size()) {
            case 0:
                this.zzTD = false;
                return;
            case 1:
                ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                if (!serviceInfo.exported) {
                    throw new IllegalStateException("Drive event service " + serviceInfo.name + " must be exported in AndroidManifest.xml");
                }
                this.zzTD = true;
                return;
            default:
                throw new IllegalStateException("AndroidManifest.xml can only define one service that handles the " + intent.getAction() + " action");
        }
    }

    PendingResult<Status> cancelPendingActions(GoogleApiClient apiClient, final List<String> pendingTags) {
        com.google.android.gms.common.internal.zzx.zzO(pendingTags != null);
        com.google.android.gms.common.internal.zzx.zzO(pendingTags.isEmpty() ? false : true);
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "Client must be connected");
        return apiClient.zzb(new zzq.zza(apiClient) { // from class: com.google.android.gms.drive.internal.zzr.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new CancelPendingActionsRequest(pendingTags), new zzbl(this));
            }
        });
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.api.Api.zza
    public void disconnect() {
        if (isConnected()) {
            try {
                zzjb().zza(new DisconnectRequest());
            } catch (RemoteException e) {
            }
        }
        super.disconnect();
        this.zzTH.clear();
    }

    PendingResult<Status> zza(GoogleApiClient googleApiClient, final DriveId driveId, final int i) {
        com.google.android.gms.common.internal.zzx.zzb(com.google.android.gms.drive.events.zzd.zza(i, driveId), ShareConstants.WEB_DIALOG_PARAM_ID);
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "Client must be connected");
        if (this.zzTD) {
            return googleApiClient.zzb(new zzq.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzr.3
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
                public void zza(zzr zzrVar) throws RemoteException {
                    zzrVar.zzkF().zza(new AddEventListenerRequest(driveId, i), (zzai) null, (String) null, new zzbl(this));
                }
            });
        }
        throw new IllegalStateException("Application must define an exported DriveEventService subclass in AndroidManifest.xml to add event subscriptions");
    }

    PendingResult<Status> zza(GoogleApiClient googleApiClient, final DriveId driveId, final int i, com.google.android.gms.drive.events.zzc zzcVar) {
        Map<com.google.android.gms.drive.events.zzc, zzaa> map;
        final zzaa zzaaVar;
        PendingResult<Status> zzjVar;
        com.google.android.gms.common.internal.zzx.zzb(com.google.android.gms.drive.events.zzd.zza(i, driveId), ShareConstants.WEB_DIALOG_PARAM_ID);
        com.google.android.gms.common.internal.zzx.zzb(zzcVar, "listener");
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "Client must be connected");
        synchronized (this.zzTH) {
            Map<com.google.android.gms.drive.events.zzc, zzaa> map2 = this.zzTH.get(driveId);
            if (map2 == null) {
                HashMap map3 = new HashMap();
                this.zzTH.put(driveId, map3);
                map = map3;
            } else {
                map = map2;
            }
            zzaa zzaaVar2 = map.get(zzcVar);
            if (zzaaVar2 == null) {
                zzaaVar = new zzaa(getLooper(), getContext(), i, zzcVar);
                map.put(zzcVar, zzaaVar);
            } else if (zzaaVar2.zzbK(i)) {
                zzjVar = new zzp.zzj(googleApiClient, Status.zzNo);
            } else {
                zzaaVar = zzaaVar2;
            }
            zzaaVar.zzbJ(i);
            zzjVar = googleApiClient.zzb(new zzq.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzr.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
                public void zza(zzr zzrVar) throws RemoteException {
                    zzrVar.zzkF().zza(new AddEventListenerRequest(driveId, i), zzaaVar, (String) null, new zzbl(this));
                }
            });
        }
        return zzjVar;
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected void zza(int i, IBinder iBinder, Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(getClass().getClassLoader());
            this.zzTE = (DriveId) bundle.getParcelable("com.google.android.gms.drive.root_id");
            this.zzTF = (DriveId) bundle.getParcelable("com.google.android.gms.drive.appdata_id");
        }
        super.zza(i, iBinder, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzk
    /* JADX INFO: renamed from: zzab, reason: merged with bridge method [inline-methods] */
    public zzag zzp(IBinder iBinder) {
        return zzag.zza.zzac(iBinder);
    }

    PendingResult<Status> zzb(GoogleApiClient googleApiClient, final DriveId driveId, final int i) {
        com.google.android.gms.common.internal.zzx.zzb(com.google.android.gms.drive.events.zzd.zza(i, driveId), ShareConstants.WEB_DIALOG_PARAM_ID);
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "Client must be connected");
        return googleApiClient.zzb(new zzq.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzr.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
            public void zza(zzr zzrVar) throws RemoteException {
                zzrVar.zzkF().zza(new RemoveEventListenerRequest(driveId, i), (zzai) null, (String) null, new zzbl(this));
            }
        });
    }

    PendingResult<Status> zzb(GoogleApiClient googleApiClient, final DriveId driveId, final int i, com.google.android.gms.drive.events.zzc zzcVar) {
        PendingResult<Status> pendingResultZzb;
        com.google.android.gms.common.internal.zzx.zzb(com.google.android.gms.drive.events.zzd.zza(i, driveId), ShareConstants.WEB_DIALOG_PARAM_ID);
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "Client must be connected");
        com.google.android.gms.common.internal.zzx.zzb(zzcVar, "listener");
        synchronized (this.zzTH) {
            Map<com.google.android.gms.drive.events.zzc, zzaa> map = this.zzTH.get(driveId);
            if (map == null) {
                pendingResultZzb = new zzp.zzj(googleApiClient, Status.zzNo);
            } else {
                final zzaa zzaaVarRemove = map.remove(zzcVar);
                if (zzaaVarRemove == null) {
                    pendingResultZzb = new zzp.zzj(googleApiClient, Status.zzNo);
                } else {
                    if (map.isEmpty()) {
                        this.zzTH.remove(driveId);
                    }
                    pendingResultZzb = googleApiClient.zzb(new zzq.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzr.2
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.google.android.gms.common.api.zza.AbstractC0022zza
                        public void zza(zzr zzrVar) throws RemoteException {
                            zzrVar.zzkF().zza(new RemoveEventListenerRequest(driveId, i), zzaaVarRemove, (String) null, new zzbl(this));
                        }
                    });
                }
            }
        }
        return pendingResultZzb;
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcF() {
        return "com.google.android.gms.drive.ApiService.START";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcG() {
        return "com.google.android.gms.drive.internal.IDriveService";
    }

    @Override // com.google.android.gms.common.internal.zzk, com.google.android.gms.common.api.Api.zza
    public boolean zzhc() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected Bundle zzhq() {
        String packageName = getContext().getPackageName();
        com.google.android.gms.common.internal.zzx.zzl(packageName);
        com.google.android.gms.common.internal.zzx.zzl(zziP());
        Bundle bundle = new Bundle();
        if (!packageName.equals(this.zzMh)) {
            bundle.putString("proxy_package_name", this.zzMh);
        }
        bundle.putAll(this.zzTC);
        return bundle;
    }

    public zzag zzkF() throws DeadObjectException {
        return zzjb();
    }

    public DriveId zzkG() {
        return this.zzTE;
    }

    public DriveId zzkH() {
        return this.zzTF;
    }

    public boolean zzkI() {
        return this.zzTD;
    }
}
