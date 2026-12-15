package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzn implements SafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zzo();
    private final int zzFG;
    private final String zzFO;
    private final zznv zzaaN;

    zzn(int i, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzaaN = zznv.zza.zzaS(iBinder);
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
        return String.format("DisableFitRequest", new Object[0]);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzo.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzaaN.asBinder();
    }
}
