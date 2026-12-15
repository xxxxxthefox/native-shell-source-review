package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzy implements SafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new zzz();
    public final int statusCode;
    public final int versionCode;
    public final List<zzao> zzaGk;

    zzy(int i, int i2, List<zzao> list) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGk = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzz.zza(this, dest, flags);
    }
}
