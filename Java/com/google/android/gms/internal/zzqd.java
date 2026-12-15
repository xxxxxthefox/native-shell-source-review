package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzqd implements SafeParcelable {
    public static final zzqe CREATOR = new zzqe();
    public final String name;
    public final int versionCode;
    public final String zzaoQ;
    public final String zzaoR;
    public final String zzaoS;
    public final List<String> zzaoT;

    public zzqd(int i, String str, String str2, String str3, String str4, List<String> list) {
        this.versionCode = i;
        this.name = str;
        this.zzaoQ = str2;
        this.zzaoR = str3;
        this.zzaoS = str4;
        this.zzaoT = list;
    }

    public static zzqd zza(String str, String str2, String str3, String str4, List<String> list) {
        return new zzqd(0, str, str2, str3, str4, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzqe zzqeVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof zzqd)) {
            return false;
        }
        zzqd zzqdVar = (zzqd) object;
        return com.google.android.gms.common.internal.zzw.equal(this.name, zzqdVar.name) && com.google.android.gms.common.internal.zzw.equal(this.zzaoQ, zzqdVar.zzaoQ) && com.google.android.gms.common.internal.zzw.equal(this.zzaoR, zzqdVar.zzaoR) && com.google.android.gms.common.internal.zzw.equal(this.zzaoS, zzqdVar.zzaoS) && com.google.android.gms.common.internal.zzw.equal(this.zzaoT, zzqdVar.zzaoT);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.name, this.zzaoQ, this.zzaoR, this.zzaoS);
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("name", this.name).zza("address", this.zzaoQ).zza("internationalPhoneNumber", this.zzaoR).zza("regularOpenHours", this.zzaoS).zza("attributions", this.zzaoT).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzqe zzqeVar = CREATOR;
        zzqe.zza(this, parcel, flags);
    }
}
