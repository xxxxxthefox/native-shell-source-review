package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.zznq;

/* JADX INFO: loaded from: classes.dex */
public class zzw implements SafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new zzx();
    private final int zzFG;
    private final String zzFO;
    private final DataType zzYo;
    private final zznq zzabl;

    zzw(int i, DataType dataType, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzYo = dataType;
        this.zzabl = iBinder == null ? null : zznq.zza.zzaN(iBinder);
        this.zzFO = str;
    }

    public zzw(DataType dataType, zznq zznqVar, String str) {
        this.zzFG = 2;
        this.zzYo = dataType;
        this.zzabl = zznqVar;
        this.zzFO = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DataType getDataType() {
        return this.zzYo;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzx.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzabl == null) {
            return null;
        }
        return this.zzabl.asBinder();
    }
}
