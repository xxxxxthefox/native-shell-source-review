package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzp implements SafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();
    private final int zzFG;
    private final String zzFO;
    private final zznv zzaaN;

    zzp(int i, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzaaN = zznv.zza.zzaS(iBinder);
        this.zzFO = str;
    }

    public zzp(zznv zznvVar, String str) {
        this.zzFG = 1;
        this.zzaaN = zznvVar;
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
        zzq.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzaaN.asBinder();
    }
}
