package com.google.android.gms.internal;

import android.location.Location;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@zzgi
public final class zzdu implements MediationAdRequest {
    private final Date zzd;
    private final Set<String> zzf;
    private final boolean zzg;
    private final Location zzh;
    private final int zzpo;
    private final int zzsQ;

    public zzdu(Date date, int i, Set<String> set, Location location, boolean z, int i2) {
        this.zzd = date;
        this.zzpo = i;
        this.zzf = set;
        this.zzh = location;
        this.zzg = z;
        this.zzsQ = i2;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public Date getBirthday() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public int getGender() {
        return this.zzpo;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public Set<String> getKeywords() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public Location getLocation() {
        return this.zzh;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public boolean isTesting() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public int taggedForChildDirectedTreatment() {
        return this.zzsQ;
    }
}
