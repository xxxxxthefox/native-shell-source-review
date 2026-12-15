package com.google.android.gms.location;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;

/* JADX INFO: loaded from: classes.dex */
public class zzl implements SafeParcelable {
    public static final zzm CREATOR = new zzm();
    private final int zzFG;
    int zzamw;
    int zzamx;
    long zzamy;

    public zzl(int i, int i2, int i3, long j) {
        this.zzFG = i;
        this.zzamw = i2;
        this.zzamx = i3;
        this.zzamy = j;
    }

    private String zzfp(int i) {
        switch (i) {
            case 0:
                return "STATUS_SUCCESSFUL";
            case 1:
            default:
                return "STATUS_UNKNOWN";
            case 2:
                return "STATUS_TIMED_OUT_ON_SCAN";
            case 3:
                return "STATUS_NO_INFO_IN_DATABASE";
            case 4:
                return "STATUS_INVALID_SCAN";
            case 5:
                return "STATUS_UNABLE_TO_QUERY_DATABASE";
            case 6:
                return "STATUS_SCANS_DISABLED_IN_SETTINGS";
            case 7:
                return "STATUS_LOCATION_DISABLED_IN_SETTINGS";
            case 8:
                return "STATUS_IN_PROGRESS";
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof zzl)) {
            return false;
        }
        zzl zzlVar = (zzl) other;
        return this.zzamw == zzlVar.zzamw && this.zzamx == zzlVar.zzamx && this.zzamy == zzlVar.zzamy;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(Integer.valueOf(this.zzamw), Integer.valueOf(this.zzamx), Long.valueOf(this.zzamy));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LocationStatus[cell status: ").append(zzfp(this.zzamw));
        sb.append(", wifi status: ").append(zzfp(this.zzamx));
        sb.append(", elapsed realtime ns: ").append(this.zzamy);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzm.zza(this, parcel, flags);
    }
}
