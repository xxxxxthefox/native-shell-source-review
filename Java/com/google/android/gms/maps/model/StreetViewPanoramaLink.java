package com.google.android.gms.maps.model;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaLink implements SafeParcelable {
    public static final zzr CREATOR = new zzr();
    public final float bearing;
    public final String panoId;
    private final int zzFG;

    StreetViewPanoramaLink(int versionCode, String panoId, float bearing) {
        this.zzFG = versionCode;
        this.panoId = panoId;
        this.bearing = (((double) bearing) <= 0.0d ? (bearing % 360.0f) + 360.0f : bearing) % 360.0f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) o;
        return this.panoId.equals(streetViewPanoramaLink.panoId) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(streetViewPanoramaLink.bearing);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.panoId, Float.valueOf(this.bearing));
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("panoId", this.panoId).zza("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzr.zza(this, out, flags);
    }
}
