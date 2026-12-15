package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzj implements Result, SafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    private final int zzFG;
    private final DataHolder zzMd;

    zzj(int i, DataHolder dataHolder) {
        this.zzFG = i;
        this.zzMd = dataHolder;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return new Status(this.zzMd.getStatusCode());
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzk.zza(this, dest, flags);
    }

    DataHolder zzms() {
        return this.zzMd;
    }
}
