package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzau implements SafeParcelable {
    public static final Parcelable.Creator<zzau> CREATOR = new zzav();
    final int zzFG;
    public final zzah zzaFN;

    zzau(int i, IBinder iBinder) {
        this.zzFG = i;
        if (iBinder != null) {
            this.zzaFN = zzah.zza.zzcQ(iBinder);
        } else {
            this.zzaFN = null;
        }
    }

    public zzau(zzah zzahVar) {
        this.zzFG = 1;
        this.zzaFN = zzahVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzav.zza(this, dest, flags);
    }

    IBinder zzva() {
        if (this.zzaFN == null) {
            return null;
        }
        return this.zzaFN.asBinder();
    }
}
