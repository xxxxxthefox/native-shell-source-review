package com.google.android.gms.internal;

import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.panorama.PanoramaApi;

/* JADX INFO: loaded from: classes.dex */
class zzsy implements PanoramaApi.PanoramaResult {
    private final Status zzHb;
    private final Intent zzatA;

    public zzsy(Status status, Intent intent) {
        this.zzHb = (Status) com.google.android.gms.common.internal.zzx.zzl(status);
        this.zzatA = intent;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    @Override // com.google.android.gms.panorama.PanoramaApi.PanoramaResult
    public Intent getViewerIntent() {
        return this.zzatA;
    }
}
