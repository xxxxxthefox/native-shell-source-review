package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzjw implements SafeParcelable {
    public static final Parcelable.Creator<zzjw> CREATOR = new zzjx();
    private final int zzFG;
    private double zzJm;
    private boolean zzJn;
    private ApplicationMetadata zzKD;
    private int zzKr;
    private int zzKs;

    public zzjw() {
        this(3, Double.NaN, false, -1, null, -1);
    }

    zzjw(int i, double d, boolean z, int i2, ApplicationMetadata applicationMetadata, int i3) {
        this.zzFG = i;
        this.zzJm = d;
        this.zzJn = z;
        this.zzKr = i2;
        this.zzKD = applicationMetadata;
        this.zzKs = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjw)) {
            return false;
        }
        zzjw zzjwVar = (zzjw) obj;
        return this.zzJm == zzjwVar.zzJm && this.zzJn == zzjwVar.zzJn && this.zzKr == zzjwVar.zzKr && zzjv.zza(this.zzKD, zzjwVar.zzKD) && this.zzKs == zzjwVar.zzKs;
    }

    public ApplicationMetadata getApplicationMetadata() {
        return this.zzKD;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzw.hashCode(Double.valueOf(this.zzJm), Boolean.valueOf(this.zzJn), Integer.valueOf(this.zzKr), this.zzKD, Integer.valueOf(this.zzKs));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzjx.zza(this, out, flags);
    }

    public boolean zzhA() {
        return this.zzJn;
    }

    public int zzhB() {
        return this.zzKr;
    }

    public int zzhC() {
        return this.zzKs;
    }

    public double zzhs() {
        return this.zzJm;
    }
}
