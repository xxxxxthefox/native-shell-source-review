package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzsc implements SafeParcelable {
    public static final Parcelable.Creator<zzsc> CREATOR = new zzsd();
    final int versionCode;
    public zzrr zzatl;
    public zzru zzatm;
    public zzrt zzatn;

    zzsc() {
        this.versionCode = 1;
    }

    zzsc(int i, IBinder iBinder, zzrr zzrrVar, IBinder iBinder2) {
        this.versionCode = i;
        this.zzatn = zzrt.zza.zzcj(iBinder);
        this.zzatl = zzrrVar;
        this.zzatm = zzru.zza.zzck(iBinder2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzsd.zza(this, dest, flags);
    }

    IBinder zzrq() {
        return this.zzatm.asBinder();
    }

    IBinder zzrr() {
        return this.zzatn.asBinder();
    }
}
