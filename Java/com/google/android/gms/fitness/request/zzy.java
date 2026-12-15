package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznr;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzy implements SafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new zzz();
    private final int zzFG;
    private final String zzFO;
    private final zznr zzabm;
    private final List<zzh> zzabn;

    zzy(int i, IBinder iBinder, String str, List<zzh> list) {
        this.zzFG = i;
        this.zzabm = zznr.zza.zzaO(iBinder);
        this.zzabn = list;
        this.zzFO = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzz.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        return this.zzabm.asBinder();
    }

    public List<zzh> zzma() {
        return this.zzabn;
    }
}
