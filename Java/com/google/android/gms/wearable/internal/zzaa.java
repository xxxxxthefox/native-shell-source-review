package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzaa implements SafeParcelable {
    public static final Parcelable.Creator<zzaa> CREATOR = new zzab();
    public final int statusCode;
    public final int versionCode;
    public final zzp zzaGl;

    zzaa(int i, int i2, zzp zzpVar) {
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
        zzab.zza(this, dest, flags);
    }
}
