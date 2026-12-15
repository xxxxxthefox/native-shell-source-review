package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzdd extends com.google.android.gms.common.internal.zzk<zzde> {
    final int zzrQ;

    public zzdd(Context context, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, int i) {
        super(context, context.getMainLooper(), 46, connectionCallbacks, onConnectionFailedListener);
        this.zzrQ = i;
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcF() {
        return "com.google.android.gms.ads.gservice.START";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcG() {
        return "com.google.android.gms.ads.internal.gservice.IGservicesValueService";
    }

    public zzde zzcH() throws DeadObjectException {
        return (zzde) super.zzjb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzk
    /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
    public zzde zzp(IBinder iBinder) {
        return zzde.zza.zzq(iBinder);
    }
}
