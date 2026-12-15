package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableIndexReference implements SafeParcelable {
    public static final Parcelable.Creator<ParcelableIndexReference> CREATOR = new zzq();
    final int mIndex;
    final int zzFG;
    final String zzXc;
    final boolean zzXd;

    ParcelableIndexReference(int versionCode, String objectId, int index, boolean canBeDeleted) {
        this.zzFG = versionCode;
        this.zzXc = objectId;
        this.mIndex = index;
        this.zzXd = canBeDeleted;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzq.zza(this, dest, flags);
    }
}
