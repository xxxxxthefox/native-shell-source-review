package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzf implements Result, SafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    private final int zzFG;
    private final Status zzHb;
    private final List<zzc> zzabS;

    zzf(int i, Status status, List<zzc> list) {
        this.zzFG = i;
        this.zzHb = status;
        this.zzabS = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzHb;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzg.zza(this, dest, flags);
    }

    List<zzc> zzmr() {
        return this.zzabS;
    }
}
