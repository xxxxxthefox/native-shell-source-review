package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzar implements SafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new zzas();
    private final int zzFG;
    private final String zzFO;
    private final zznv zzaaN;
    private final zzt zzabH;

    zzar(int i, IBinder iBinder, IBinder iBinder2, String str) {
        this.zzFG = i;
        this.zzabH = zzt.zza.zzaV(iBinder);
        this.zzaaN = iBinder2 == null ? null : zznv.zza.zzaS(iBinder2);
        this.zzFO = str;
    }

    public zzar(BleScanCallback bleScanCallback, zznv zznvVar, String str) {
        this(zza.C0054zza.zzlO().zzb(bleScanCallback), zznvVar, str);
    }

    public zzar(zzt zztVar, zznv zznvVar, String str) {
        this.zzFG = 2;
        this.zzabH = zztVar;
        this.zzaaN = zznvVar;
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
        zzas.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }

    public IBinder zzmk() {
        return this.zzabH.asBinder();
    }
}
