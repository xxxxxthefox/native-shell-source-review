package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;

/* JADX INFO: loaded from: classes.dex */
public class zzq implements SafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();
    final int zzFG;
    private final Session zzYs;
    private final DataSet zzZP;

    zzq(int i, Session session, DataSet dataSet) {
        this.zzFG = i;
        this.zzYs = session;
        this.zzZP = dataSet;
    }

    private boolean zza(zzq zzqVar) {
        return zzw.equal(this.zzYs, zzqVar.zzYs) && zzw.equal(this.zzZP, zzqVar.zzZP);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        return o == this || ((o instanceof zzq) && zza((zzq) o));
    }

    public Session getSession() {
        return this.zzYs;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzYs, this.zzZP);
    }

    public String toString() {
        return zzw.zzk(this).zza("session", this.zzYs).zza("dataSet", this.zzZP).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzr.zza(this, dest, flags);
    }

    public DataSet zzlH() {
        return this.zzZP;
    }
}
