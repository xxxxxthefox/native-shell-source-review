package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zzns;

/* JADX INFO: loaded from: classes.dex */
public class zzaa implements SafeParcelable {
    public static final Parcelable.Creator<zzaa> CREATOR = new zzab();
    private final int zzFG;
    private final String zzFO;
    private final zzns zzabo;

    zzaa(int i, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzabo = zzns.zza.zzaP(iBinder);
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
        return String.format("ReadStatsRequest", new Object[0]);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzab.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzabo.asBinder();
    }
}
