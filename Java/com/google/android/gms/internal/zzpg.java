package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzpg implements SafeParcelable {
    final String mTag;
    private final int zzFG;
    LocationRequest zzabx;
    boolean zzanh;
    boolean zzani;
    boolean zzanj;
    List<zzox> zzank;
    static final List<zzox> zzang = Collections.emptyList();
    public static final zzph CREATOR = new zzph();

    zzpg(int i, LocationRequest locationRequest, boolean z, boolean z2, boolean z3, List<zzox> list, String str) {
        this.zzFG = i;
        this.zzabx = locationRequest;
        this.zzanh = z;
        this.zzani = z2;
        this.zzanj = z3;
        this.zzank = list;
        this.mTag = str;
    }

    private zzpg(String str, LocationRequest locationRequest) {
        this(1, locationRequest, false, true, true, zzang, str);
    }

    public static zzpg zza(String str, LocationRequest locationRequest) {
        return new zzpg(str, locationRequest);
    }

    public static zzpg zzb(LocationRequest locationRequest) {
        return zza(null, locationRequest);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof zzpg)) {
            return false;
        }
        zzpg zzpgVar = (zzpg) other;
        return com.google.android.gms.common.internal.zzw.equal(this.zzabx, zzpgVar.zzabx) && this.zzanh == zzpgVar.zzanh && this.zzani == zzpgVar.zzani && this.zzanj == zzpgVar.zzanj && com.google.android.gms.common.internal.zzw.equal(this.zzank, zzpgVar.zzank);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return this.zzabx.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.zzabx.toString());
        sb.append(" requestNlpDebugInfo=");
        sb.append(this.zzanh);
        sb.append(" restorePendingIntentListeners=");
        sb.append(this.zzani);
        sb.append(" triggerUpdate=");
        sb.append(this.zzanj);
        sb.append(" clients=");
        sb.append(this.zzank);
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzph.zza(this, parcel, flags);
    }
}
