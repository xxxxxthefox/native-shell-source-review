package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes.dex */
public class zzow extends com.google.android.gms.common.internal.zzk<zzpc> {
    private final String zzamE;
    protected final zzpm<zzpc> zzamz;

    public zzow(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str) {
        super(context, looper, 23, connectionCallbacks, onConnectionFailedListener);
        this.zzamz = new zzpm<zzpc>() { // from class: com.google.android.gms.internal.zzow.1
            @Override // com.google.android.gms.internal.zzpm
            public void zzfc() {
                zzow.this.zzfc();
            }

            @Override // com.google.android.gms.internal.zzpm
            /* JADX INFO: renamed from: zzpu, reason: merged with bridge method [inline-methods] */
            public zzpc zzjb() throws DeadObjectException {
                return zzow.this.zzjb();
            }
        };
        this.zzamE = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzk
    /* JADX INFO: renamed from: zzbi, reason: merged with bridge method [inline-methods] */
    public zzpc zzp(IBinder iBinder) {
        return zzpc.zza.zzbk(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcF() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected String zzcG() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.zzk
    protected Bundle zzhq() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.zzamE);
        return bundle;
    }
}
