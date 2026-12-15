package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzqu extends zzqt implements SafeParcelable {
    public static final zzqv CREATOR = new zzqv();
    final int zzFG;
    private final String zzapn;

    zzqu(int i, String str) {
        this.zzFG = i;
        this.zzapn = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzqv zzqvVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof zzqu) {
            return this.zzapn.equals(((zzqu) object).zzapn);
        }
        return false;
    }

    public int hashCode() {
        return this.zzapn.hashCode();
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("testName", this.zzapn).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzqv zzqvVar = CREATOR;
        zzqv.zza(this, parcel, flags);
    }

    public String zzqd() {
        return this.zzapn;
    }
}
