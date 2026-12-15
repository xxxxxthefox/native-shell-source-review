package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzjp implements SafeParcelable {
    public static final Parcelable.Creator<zzjp> CREATOR = new zzjq();
    private final int zzFG;
    private String zzJZ;

    public zzjp() {
        this(1, null);
    }

    zzjp(int i, String str) {
        this.zzFG = i;
        this.zzJZ = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzjp) {
            return zzjv.zza(this.zzJZ, ((zzjp) obj).zzJZ);
        }
        return false;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(this.zzJZ);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzjq.zza(this, out, flags);
    }

    public String zzhl() {
        return this.zzJZ;
    }
}
