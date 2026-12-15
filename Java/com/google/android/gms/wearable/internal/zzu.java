package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class zzu implements SafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    public final int statusCode;
    public final int versionCode;
    public final com.google.android.gms.wearable.zze zzaGi;

    zzu(int i, int i2, com.google.android.gms.wearable.zze zzeVar) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGi = zzeVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzv.zza(this, dest, flags);
    }
}
