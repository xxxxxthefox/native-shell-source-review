package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzh implements SafeParcelable {
    private final int zzFG;
    List<Location> zzaml;
    static final List<Location> zzamk = Collections.emptyList();
    public static final zzi CREATOR = new zzi();

    zzh(int i, List<Location> list) {
        this.zzFG = i;
        this.zzaml = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) other;
        if (zzhVar.zzaml.size() != this.zzaml.size()) {
            return false;
        }
        Iterator<Location> it = zzhVar.zzaml.iterator();
        Iterator<Location> it2 = this.zzaml.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        int i = 17;
        Iterator<Location> it = this.zzaml.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2;
            }
            long time = it.next().getTime();
            i = ((int) (time ^ (time >>> 32))) + (i2 * 31);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LocationResult[success: ").append(zzpr());
        sb.append(", locations: ").append(this.zzaml);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzi.zza(this, parcel, flags);
    }

    public boolean zzpr() {
        return !this.zzaml.isEmpty();
    }
}
