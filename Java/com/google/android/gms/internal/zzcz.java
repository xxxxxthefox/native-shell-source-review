package com.google.android.gms.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzcz implements zzcv {
    static final Map<String, Integer> zzrM = new HashMap();
    private final zzu zzrK;
    private final zzeb zzrL;

    static {
        zzrM.put("resize", 1);
        zzrM.put("playVideo", 2);
        zzrM.put("storePicture", 3);
        zzrM.put("createCalendarEvent", 4);
        zzrM.put("setOrientationProperties", 5);
        zzrM.put("closeResizedAd", 6);
    }

    public zzcz(zzu zzuVar, zzeb zzebVar) {
        this.zzrK = zzuVar;
        this.zzrL = zzebVar;
    }

    @Override // com.google.android.gms.internal.zzcv
    public void zza(zzic zzicVar, Map<String, String> map) {
        int iIntValue = zzrM.get(map.get("a")).intValue();
        if (iIntValue != 5 && this.zzrK != null && !this.zzrK.zzaB()) {
            this.zzrK.zzd(null);
        }
        switch (iIntValue) {
            case 1:
                this.zzrL.zzg(map);
                break;
            case 2:
            default:
                zzhx.zzaa("Unknown MRAID command called.");
                break;
            case 3:
                new zzed(zzicVar, map).execute();
                break;
            case 4:
                new zzea(zzicVar, map).execute();
                break;
            case 5:
                new zzec(zzicVar, map).execute();
                break;
            case 6:
                this.zzrL.zzm(true);
                break;
        }
    }
}
