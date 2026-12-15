package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzvz implements SafeParcelable {
    public static final Parcelable.Creator<zzvz> CREATOR = new zzwa();
    private final int zzFG;
    String[] zzaEr;
    byte[][] zzaEs;

    zzvz() {
        this(1, new String[0], new byte[0][]);
    }

    zzvz(int i, String[] strArr, byte[][] bArr) {
        this.zzFG = i;
        this.zzaEr = strArr;
        this.zzaEs = bArr;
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
        zzwa.zza(this, out, flags);
    }
}
