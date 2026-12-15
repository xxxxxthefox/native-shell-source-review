package com.google.android.gms.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public class zzec {
    private final zzic zzmu;
    private final boolean zztv;
    private final String zztw;

    public zzec(zzic zzicVar, Map<String, String> map) {
        this.zzmu = zzicVar;
        this.zztw = map.get("forceOrientation");
        if (map.containsKey("allowOrientationChange")) {
            this.zztv = Boolean.parseBoolean(map.get("allowOrientationChange"));
        } else {
            this.zztv = true;
        }
    }

    public void execute() {
        int iZzez;
        if (this.zzmu == null) {
            zzhx.zzac("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(this.zztw)) {
            iZzez = zzab.zzaO().zzey();
        } else if ("landscape".equalsIgnoreCase(this.zztw)) {
            iZzez = zzab.zzaO().zzex();
        } else {
            iZzez = this.zztv ? -1 : zzab.zzaO().zzez();
        }
        this.zzmu.setRequestedOrientation(iZzez);
    }
}
