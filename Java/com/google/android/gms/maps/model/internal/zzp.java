package com.google.android.gms.maps.model.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzp implements SafeParcelable {
    public static final zzq CREATOR = new zzq();
    private final int zzFG;
    private zza zzarR;

    public zzp() {
        this.zzFG = 1;
    }

    zzp(int i, zza zzaVar) {
        this.zzFG = i;
        this.zzarR = zzaVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzq.zza(this, out, flags);
    }

    public zza zzqO() {
        return this.zzarR;
    }
}
