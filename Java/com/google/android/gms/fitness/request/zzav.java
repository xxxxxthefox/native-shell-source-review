package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzav implements SafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = new zzaw();
    private final int zzFG;
    private final String zzFO;
    private final String zzaaL;
    private final zznv zzaaN;

    zzav(int i, String str, IBinder iBinder, String str2) {
        this.zzFG = i;
        this.zzaaL = str;
        this.zzaaN = iBinder == null ? null : zznv.zza.zzaS(iBinder);
        this.zzFO = str2;
    }

    public zzav(String str, zznv zznvVar, String str2) {
        this.zzFG = 4;
        this.zzaaL = str;
        this.zzaaN = zznvVar;
        this.zzFO = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDeviceAddress() {
        return this.zzaaL;
    }

    public String getPackageName() {
        return this.zzFO;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    public String toString() {
        return String.format("UnclaimBleDeviceRequest{%s}", this.zzaaL);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzaw.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }
}
