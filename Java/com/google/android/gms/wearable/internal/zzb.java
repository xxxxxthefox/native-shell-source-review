package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzb implements SafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new zzc();
    final int zzFG;
    public final zzah zzaFN;
    public final IntentFilter[] zzaFO;

    zzb(int i, IBinder iBinder, IntentFilter[] intentFilterArr) {
        this.zzFG = i;
        if (iBinder != null) {
            this.zzaFN = zzah.zza.zzcQ(iBinder);
        } else {
            this.zzaFN = null;
        }
        this.zzaFO = intentFilterArr;
    }

    public zzb(zzbe zzbeVar) {
        this.zzFG = 1;
        this.zzaFN = zzbeVar;
        this.zzaFO = zzbeVar.zzvm();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzc.zza(this, dest, flags);
    }

    IBinder zzva() {
        if (this.zzaFN == null) {
            return null;
        }
        return this.zzaFN.asBinder();
    }
}
