package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzqo implements SafeParcelable {
    public static final zzqp CREATOR = new zzqp();
    public static final zzqo zzaph = new zzqo(0, "Home");
    public static final zzqo zzapi = new zzqo(0, "Work");
    final int zzFG;
    private final String zzapj;

    zzqo(int i, String str) {
        this.zzFG = i;
        this.zzapj = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzqp zzqpVar = CREATOR;
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof zzqo) {
            return com.google.android.gms.common.internal.zzw.equal(this.zzapj, ((zzqo) object).zzapj);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzapj);
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("alias", this.zzapj).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzqp zzqpVar = CREATOR;
        zzqp.zza(this, parcel, flags);
    }

    public String zzpY() {
        return this.zzapj;
    }
}
