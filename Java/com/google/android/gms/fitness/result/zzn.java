package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzw;

/* JADX INFO: loaded from: classes.dex */
public class zzn implements Result, SafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zzo();
    private final int zzFG;
    private final Status zzHb;
    private final long zzLk;

    zzn(int i, Status status, long j) {
        this.zzFG = i;
        this.zzHb = status;
        this.zzLk = j;
    }

    private boolean zzb(zzn zznVar) {
        return this.zzHb.equals(zznVar.zzHb) && zzw.equal(Long.valueOf(this.zzLk), Long.valueOf(zznVar.zzLk));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object that) {
        return this == that || ((that instanceof zzn) && zzb((zzn) that));
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public int hashCode() {
        return zzw.hashCode(this.zzHb, Long.valueOf(this.zzLk));
    }

    public String toString() {
        return zzw.zzk(this).zza("status", this.zzHb).zza("timestamp", Long.valueOf(this.zzLk)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzo.zza(this, dest, flags);
    }

    public long zzmu() {
        return this.zzLk;
    }
}
