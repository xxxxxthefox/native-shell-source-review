package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzok implements SafeParcelable {
    public static final Parcelable.Creator<zzok> CREATOR = new zzol();
    private final int zzFG;
    private final List<DataType> zzYA;

    zzok(int i, List<DataType> list) {
        this.zzFG = i;
        this.zzYA = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DataType> getDataTypes() {
        return Collections.unmodifiableList(this.zzYA);
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("dataTypes", this.zzYA).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzol.zza(this, parcel, flags);
    }
}
