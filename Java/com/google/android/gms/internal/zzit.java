package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzit implements SafeParcelable {
    public static final zziu CREATOR = new zziu();
    public final int id;
    final int zzFG;
    final Bundle zzFX;

    zzit(int i, int i2, Bundle bundle) {
        this.zzFG = i;
        this.id = i2;
        this.zzFX = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        zziu zziuVar = CREATOR;
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zziu zziuVar = CREATOR;
        zziu.zza(this, dest, flags);
    }
}
