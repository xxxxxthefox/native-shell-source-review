package com.google.android.gms.maps.model.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzc implements SafeParcelable {
    public static final zzd CREATOR = new zzd();
    private int type;
    private final int zzFG;
    private Bundle zzarO;

    zzc(int i, int i2, Bundle bundle) {
        this.zzFG = i;
        this.type = i2;
        this.zzarO = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getType() {
        return this.type;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzd.zza(this, out, flags);
    }

    public Bundle zzqL() {
        return this.zzarO;
    }
}
