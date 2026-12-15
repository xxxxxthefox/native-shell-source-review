package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznw;

/* JADX INFO: loaded from: classes.dex */
public class zzr implements SafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();
    private final int zzFG;
    private final String zzFO;
    private final zznw zzabj;

    zzr(int i, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzabj = zznw.zza.zzaT(iBinder);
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
        return String.format("GetSyncInfoRequest {%d, %s, %s}", Integer.valueOf(this.zzFG), this.zzabj, this.zzFO);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzs.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzabj.asBinder();
    }
}
