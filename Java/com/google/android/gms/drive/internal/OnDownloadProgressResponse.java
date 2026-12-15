package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class OnDownloadProgressResponse implements SafeParcelable {
    public static final Parcelable.Creator<OnDownloadProgressResponse> CREATOR = new zzar();
    final int zzFG;
    final long zzUR;
    final long zzUS;

    OnDownloadProgressResponse(int versionCode, long bytesLoaded, long bytesExpected) {
        this.zzFG = versionCode;
        this.zzUR = bytesLoaded;
        this.zzUS = bytesExpected;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzar.zza(this, dest, flags);
    }

    public long zzkO() {
        return this.zzUR;
    }

    public long zzkP() {
        return this.zzUS;
    }
}
