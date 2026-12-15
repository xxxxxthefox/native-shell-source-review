package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzs implements SafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new zzt();
    public final int statusCode;
    public final int versionCode;
    public final int zzaGh;

    zzs(int i, int i2, int i3) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGh = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzt.zza(this, dest, flags);
    }
}
