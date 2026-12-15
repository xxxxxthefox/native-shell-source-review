package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;

/* JADX INFO: loaded from: classes.dex */
public class zze implements SafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new zzf();
    private final String mName;
    final int zzFG;
    private final int zzJp;
    private final String zzYy;
    private final int zzaFt;
    private final boolean zzaFu;
    private boolean zzaFv;
    private String zzaFw;

    zze(int i, String str, String str2, int i2, int i3, boolean z, boolean z2, String str3) {
        this.zzFG = i;
        this.mName = str;
        this.zzYy = str2;
        this.zzJp = i2;
        this.zzaFt = i3;
        this.zzaFu = z;
        this.zzaFv = z2;
        this.zzaFw = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (!(o instanceof zze)) {
            return false;
        }
        zze zzeVar = (zze) o;
        return zzw.equal(Integer.valueOf(this.zzFG), Integer.valueOf(zzeVar.zzFG)) && zzw.equal(this.mName, zzeVar.mName) && zzw.equal(this.zzYy, zzeVar.zzYy) && zzw.equal(Integer.valueOf(this.zzJp), Integer.valueOf(zzeVar.zzJp)) && zzw.equal(Integer.valueOf(this.zzaFt), Integer.valueOf(zzeVar.zzaFt)) && zzw.equal(Boolean.valueOf(this.zzaFu), Boolean.valueOf(zzeVar.zzaFu));
    }

    public String getAddress() {
        return this.zzYy;
    }

    public String getName() {
        return this.mName;
    }

    public int getRole() {
        return this.zzaFt;
    }

    public int getType() {
        return this.zzJp;
    }

    public int hashCode() {
        return zzw.hashCode(Integer.valueOf(this.zzFG), this.mName, this.zzYy, Integer.valueOf(this.zzJp), Integer.valueOf(this.zzaFt), Boolean.valueOf(this.zzaFu));
    }

    public boolean isConnected() {
        return this.zzaFv;
    }

    public boolean isEnabled() {
        return this.zzaFu;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ConnectionConfiguration[ ");
        sb.append("mName=" + this.mName);
        sb.append(", mAddress=" + this.zzYy);
        sb.append(", mType=" + this.zzJp);
        sb.append(", mRole=" + this.zzaFt);
        sb.append(", mEnabled=" + this.zzaFu);
        sb.append(", mIsConnected=" + this.zzaFv);
        sb.append(", mEnabled=" + this.zzaFw);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzf.zza(this, dest, flags);
    }

    public String zzuX() {
        return this.zzaFw;
    }
}
