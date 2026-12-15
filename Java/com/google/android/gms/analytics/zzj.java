package com.google.android.gms.analytics;

import com.google.android.gms.wallet.WalletConstants;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzj implements zzo {
    private final Set<Integer> zzBn = new HashSet();

    zzj() {
        this.zzBn.add(302);
        this.zzBn.add(Integer.valueOf(WalletConstants.ERROR_CODE_INVALID_PARAMETERS));
        this.zzBn.add(502);
    }

    @Override // com.google.android.gms.analytics.zzo
    public int zzfl() {
        return 2036;
    }

    @Override // com.google.android.gms.analytics.zzo
    public int zzfm() {
        return 8192;
    }

    @Override // com.google.android.gms.analytics.zzo
    public int zzfn() {
        return 8192;
    }

    @Override // com.google.android.gms.analytics.zzo
    public int zzfo() {
        return 20;
    }

    @Override // com.google.android.gms.analytics.zzo
    public long zzfp() {
        return 3600L;
    }

    @Override // com.google.android.gms.analytics.zzo
    public String zzfq() {
        return "/collect";
    }

    @Override // com.google.android.gms.analytics.zzo
    public String zzfr() {
        return "/batch";
    }

    @Override // com.google.android.gms.analytics.zzo
    public zzi zzfs() {
        return zzi.BATCH_BY_SESSION;
    }

    @Override // com.google.android.gms.analytics.zzo
    public zzl zzft() {
        return zzl.GZIP;
    }

    @Override // com.google.android.gms.analytics.zzo
    public Set<Integer> zzfu() {
        return this.zzBn;
    }
}
