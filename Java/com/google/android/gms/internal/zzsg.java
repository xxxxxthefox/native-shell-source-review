package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzsg implements SafeParcelable {
    public static final Parcelable.Creator<zzsg> CREATOR = new zzsh();
    final int versionCode;
    public zzru zzatm;
    public zzrt zzatn;

    zzsg() {
        this.versionCode = 1;
    }

    zzsg(int i, IBinder iBinder, IBinder iBinder2) {
        this.versionCode = i;
        this.zzatn = zzrt.zza.zzcj(iBinder);
        this.zzatm = zzru.zza.zzck(iBinder2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzsh.zza(this, dest, flags);
    }

    IBinder zzrq() {
        return this.zzatm.asBinder();
    }

    IBinder zzrr() {
        return this.zzatn.asBinder();
    }
}
