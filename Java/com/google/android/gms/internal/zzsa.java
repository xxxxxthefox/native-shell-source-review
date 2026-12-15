package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzsa implements SafeParcelable {
    public static final Parcelable.Creator<zzsa> CREATOR = new zzsb();
    final int versionCode;
    public zzrw zzatk;
    public zzrr zzatl;
    public zzru zzatm;

    zzsa() {
        this.versionCode = 1;
    }

    zzsa(int i, zzrw zzrwVar, zzrr zzrrVar, IBinder iBinder) {
        this.versionCode = i;
        this.zzatk = zzrwVar;
        this.zzatl = zzrrVar;
        this.zzatm = zzru.zza.zzck(iBinder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzsb.zza(this, dest, flags);
    }

    IBinder zzrq() {
        return this.zzatm.asBinder();
    }
}
