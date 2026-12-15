package com.google.android.gms.internal;

import com.facebook.appevents.AppEventsConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzcx implements zzcv {
    private final zzcy zzrJ;

    public zzcx(zzcy zzcyVar) {
        this.zzrJ = zzcyVar;
    }

    @Override // com.google.android.gms.internal.zzcv
    public void zza(zzic zzicVar, Map<String, String> map) {
        this.zzrJ.zzd(AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(map.get("transparentBackground")));
    }
}
