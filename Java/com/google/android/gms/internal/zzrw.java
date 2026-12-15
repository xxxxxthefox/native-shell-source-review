package com.google.android.gms.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzrw implements SafeParcelable {
    public static final zzrx CREATOR = new zzrx();
    final int versionCode;
    public final zzro zzati;

    zzrw(int i, zzro zzroVar) {
        this.versionCode = i;
        this.zzati = (zzro) com.google.android.gms.common.internal.zzx.zzl(zzroVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zzrx zzrxVar = CREATOR;
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzrx zzrxVar = CREATOR;
        zzrx.zza(this, out, flags);
    }
}
