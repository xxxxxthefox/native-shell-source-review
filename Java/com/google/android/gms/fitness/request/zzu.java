package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zzoj;

/* JADX INFO: loaded from: classes.dex */
public class zzu implements SafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    private final int zzFG;
    private final String zzFO;
    private final zzoj zzabk;

    zzu(int i, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzabk = zzoj.zza.zzaU(iBinder);
        this.zzFO = str;
    }

    public zzu(zzoj zzojVar, String str) {
        this.zzFG = 1;
        this.zzabk = zzojVar;
        this.zzFO = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        return String.format("ListClaimedBleDevicesRequest", new Object[0]);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzv.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzabk.asBinder();
    }
}
