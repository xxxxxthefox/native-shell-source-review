package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzss implements SafeParcelable {
    public static final Parcelable.Creator<zzss> CREATOR = new zzst();
    final int versionCode;
    public long zzatv;
    public zzsm zzatw;

    zzss() {
        this.versionCode = 1;
    }

    zzss(int i, long j, IBinder iBinder) {
        this.versionCode = i;
        this.zzatv = j;
        this.zzatw = zzsm.zza.zzco(iBinder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzst.zza(this, dest, flags);
    }

    IBinder zzrq() {
        return this.zzatw.asBinder();
    }
}
