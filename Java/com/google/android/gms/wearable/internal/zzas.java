package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzas implements SafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new zzat();
    public final int statusCode;
    public final int versionCode;
    public final zzp zzaGl;

    zzas(int i, int i2, zzp zzpVar) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGl = zzpVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzat.zza(this, dest, flags);
    }
}
