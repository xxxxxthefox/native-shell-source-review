package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzvx implements SafeParcelable {
    public static final Parcelable.Creator<zzvx> CREATOR = new zzvy();
    private final int zzFG;
    int[] zzaEq;

    zzvx() {
        this(1, null);
    }

    zzvx(int i, int[] iArr) {
        this.zzFG = i;
        this.zzaEq = iArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzvy.zza(this, out, flags);
    }
}
