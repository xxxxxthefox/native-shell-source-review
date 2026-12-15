package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzaz implements SafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new zzba();
    public final int statusCode;
    public final int versionCode;
    public final long zzaGC;
    public final List<zzaq> zzaGE;

    zzaz(int i, int i2, long j, List<zzaq> list) {
        this.versionCode = i;
        this.statusCode = i2;
        this.zzaGC = j;
        this.zzaGE = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzba.zza(this, out, flags);
    }
}
