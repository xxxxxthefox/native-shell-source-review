package com.google.android.gms.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.safetynet.SafetyNet;

/* JADX INFO: loaded from: classes.dex */
abstract class zzuj<R extends Result> extends com.google.android.gms.common.api.zza.AbstractC0022zza<R, zzun> {
    public zzuj(GoogleApiClient googleApiClient) {
        super(SafetyNet.zzGR, googleApiClient);
    }
}
