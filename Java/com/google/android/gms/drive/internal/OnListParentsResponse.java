package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class OnListParentsResponse extends com.google.android.gms.drive.zzk implements SafeParcelable {
    public static final Parcelable.Creator<OnListParentsResponse> CREATOR = new zzax();
    final int zzFG;
    final DataHolder zzUZ;

    OnListParentsResponse(int versionCode, DataHolder parents) {
        this.zzFG = versionCode;
        this.zzUZ = parents;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.drive.zzk
    protected void zzI(Parcel parcel, int i) {
        zzax.zza(this, parcel, i);
    }

    public DataHolder zzkT() {
        return this.zzUZ;
    }
}
