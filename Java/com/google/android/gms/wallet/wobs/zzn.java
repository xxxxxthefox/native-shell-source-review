package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzn implements SafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zzo();
    String description;
    private final int zzFG;
    String zzatp;

    zzn() {
        this.zzFG = 1;
    }

    zzn(int i, String str, String str2) {
        this.zzFG = i;
        this.zzatp = str;
        this.description = str2;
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
        zzo.zza(this, dest, flags);
    }
}
