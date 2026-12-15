package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzkw implements SafeParcelable {
    public static final zzkx CREATOR = new zzkx();
    final int zzFG;
    public final String zzQH;
    public final int zzQI;

    public zzkw(int i, String str, int i2) {
        this.zzFG = i;
        this.zzQH = str;
        this.zzQI = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzkx.zza(this, out, flags);
    }
}
