package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzgn extends com.google.android.gms.common.internal.zzk<zzgs> {
    final int zzrQ;

    public zzgn(Context context, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, int i) {
        super(context, context.getMainLooper(), 8, connectionCallbacks, onConnectionFailedListener);
        this.zzrQ = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzk
    /* JADX INFO: renamed from: zzF, reason: merged with bridge method [inline-methods] */
    public zzgs zzp(IBinder iBinder) {
        return zzgs.zza.zzG(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcF() {
        return "com.google.android.gms.ads.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcG() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    public zzgs zzdL() throws DeadObjectException {
        return (zzgs) super.zzjb();
    }
}
