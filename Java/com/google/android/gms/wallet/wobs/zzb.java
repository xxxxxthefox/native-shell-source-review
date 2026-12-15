package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzb implements SafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new zzc();
    String label;
    String value;
    private final int zzFG;

    zzb() {
        this.zzFG = 1;
    }

    zzb(int i, String str, String str2) {
        this.zzFG = i;
        this.label = str;
        this.value = str2;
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
        zzc.zza(this, dest, flags);
    }
}
