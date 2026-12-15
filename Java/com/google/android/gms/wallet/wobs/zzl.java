package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzl implements SafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new zzm();
    private final int zzFG;
    long zzaFm;
    long zzaFn;

    zzl() {
        this.zzFG = 1;
    }

    zzl(int i, long j, long j2) {
        this.zzFG = i;
        this.zzaFm = j;
        this.zzaFn = j2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzm.zza(this, dest, flags);
    }
}
