package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzp implements SafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();
    private final int zzFG;
    String zzaFl;
    zzl zzaFo;
    zzn zzaFp;
    zzn zzaFq;
    String zzwG;

    zzp() {
        this.zzFG = 1;
    }

    zzp(int i, String str, String str2, zzl zzlVar, zzn zznVar, zzn zznVar2) {
        this.zzFG = i;
        this.zzaFl = str;
        this.zzwG = str2;
        this.zzaFo = zzlVar;
        this.zzaFp = zznVar;
        this.zzaFq = zznVar2;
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
        zzq.zza(this, dest, flags);
    }
}
