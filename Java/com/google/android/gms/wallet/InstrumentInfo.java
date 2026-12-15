package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class InstrumentInfo implements SafeParcelable {
    public static final Parcelable.Creator<InstrumentInfo> CREATOR = new zzi();
    private final int zzFG;
    private String zzaDr;
    private String zzaDs;

    InstrumentInfo(int versionCode, String instrumentType, String instrumentDetails) {
        this.zzFG = versionCode;
        this.zzaDr = instrumentType;
        this.zzaDs = instrumentDetails;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getInstrumentDetails() {
        return this.zzaDs;
    }

    public String getInstrumentType() {
        return this.zzaDr;
    }

    public int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        zzi.zza(this, out, flags);
    }
}
