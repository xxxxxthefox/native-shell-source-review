package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fitness.data.Subscription;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzat implements SafeParcelable {
    public static final Parcelable.Creator<zzat> CREATOR = new zzau();
    private final int zzFG;
    private final String zzFO;
    private final zznv zzaaN;
    private final Subscription zzabJ;
    private final boolean zzabK;

    zzat(int i, Subscription subscription, boolean z, IBinder iBinder, String str) {
        this.zzFG = i;
        this.zzabJ = subscription;
        this.zzabK = z;
        this.zzaaN = iBinder == null ? null : zznv.zza.zzaS(iBinder);
        this.zzFO = str;
    }

    public zzat(Subscription subscription, boolean z, zznv zznvVar, String str) {
        this.zzFG = 2;
        this.zzabJ = subscription;
        this.zzabK = z;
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

    public String toString() {
        return com.google.android.gms.common.internal.zzw.zzk(this).zza("subscription", this.zzabJ).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        zzau.zza(this, dest, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }

    public Subscription zzml() {
        return this.zzabJ;
    }

    public boolean zzmm() {
        return this.zzabK;
    }
}
