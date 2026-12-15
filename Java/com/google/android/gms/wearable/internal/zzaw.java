package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzaw implements SafeParcelable {
    public static final Parcelable.Creator<zzaw> CREATOR = new zzax();
    public final int statusCode;
    public final int versionCode;
    public final int zzaGD;

    zzaw(int i, int i2, int i3) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGD = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzax.zza(this, dest, flags);
    }
}
