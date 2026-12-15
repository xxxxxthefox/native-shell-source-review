package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzf implements SafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new zzi();
    String label;
    String type;
    private final int zzFG;
    zzl zzaDG;
    zzg zzaFf;

    zzf() {
        this.zzFG = 1;
    }

    zzf(int i, String str, zzg zzgVar, String str2, zzl zzlVar) {
        this.zzFG = i;
        this.label = str;
        this.zzaFf = zzgVar;
        this.type = str2;
        this.zzaDG = zzlVar;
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
        zzi.zza(this, dest, flags);
    }
}
