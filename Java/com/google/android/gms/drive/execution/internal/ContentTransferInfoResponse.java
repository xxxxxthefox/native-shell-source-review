package com.google.android.gms.drive.execution.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ContentTransferInfoResponse implements SafeParcelable {
    public static final Parcelable.Creator<ContentTransferInfoResponse> CREATOR = new zza();
    final int zzFG;
    final int zzJp;
    final long zzTc;
    final long zzTd;
    final int zzrX;

    ContentTransferInfoResponse(int versionCode, int type, int status, long bytesTransferred, long totalBytes) {
        this.zzFG = versionCode;
        this.zzJp = type;
        this.zzrX = status;
        this.zzTc = bytesTransferred;
        this.zzTd = totalBytes;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zza.zza(this, dest, flags);
    }
}
