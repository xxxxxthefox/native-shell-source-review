package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzse implements SafeParcelable {
    public static final Parcelable.Creator<zzse> CREATOR = new zzsf();
    final int versionCode;
    public zzrw zzatk;
    public zzru zzatm;

    zzse() {
        this.versionCode = 1;
    }

    zzse(int i, zzrw zzrwVar, IBinder iBinder) {
        this.versionCode = i;
        this.zzatk = zzrwVar;
        this.zzatm = zzru.zza.zzck(iBinder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzsf.zza(this, dest, flags);
    }

    IBinder zzrq() {
        return this.zzatm.asBinder();
    }
}
