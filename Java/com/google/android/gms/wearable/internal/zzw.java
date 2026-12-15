package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzw implements SafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new zzx();
    public final int statusCode;
    public final int versionCode;
    public final com.google.android.gms.wearable.zze[] zzaGj;

    zzw(int i, int i2, com.google.android.gms.wearable.zze[] zzeVarArr) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGj = zzeVarArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzx.zza(this, dest, flags);
    }
}
