package com.google.android.gms.drive.execution.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes.dex */
public class GetContentTransferInfoRequest implements SafeParcelable {
    public static final Parcelable.Creator<GetContentTransferInfoRequest> CREATOR = new zzb();
    final int zzFG;
    final int zzJp;
    final DriveId zzRX;

    GetContentTransferInfoRequest(int versionCode, DriveId driveId, int type) {
        this.zzFG = versionCode;
        this.zzRX = driveId;
        this.zzJp = type;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzb.zza(this, dest, flags);
    }
}
