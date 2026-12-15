package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.zznv;

/* JADX INFO: loaded from: classes.dex */
public class zzae implements SafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzaf();
    private final PendingIntent mPendingIntent;
    private final int zzFG;
    private final String zzFO;
    private final zznv zzaaN;
    private final com.google.android.gms.fitness.data.zzk zzabp;

    zzae(int i, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, String str) {
        this.zzFG = i;
        this.zzabp = iBinder == null ? null : com.google.android.gms.fitness.data.zzk.zza.zzav(iBinder);
        this.mPendingIntent = pendingIntent;
        this.zzaaN = zznv.zza.zzaS(iBinder2);
        this.zzFO = str;
    }

    public zzae(com.google.android.gms.fitness.data.zzk zzkVar, PendingIntent pendingIntent, zznv zznvVar, String str) {
        this.zzFG = 3;
        this.zzabp = zzkVar;
        this.mPendingIntent = pendingIntent;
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
        return String.format("SensorUnregistrationRequest{%s}", this.zzabp);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzaf.zza(this, parcel, flags);
    }

    public IBinder zzlQ() {
        if (this.zzaaN == null) {
            return null;
        }
        return this.zzaaN.asBinder();
    }

    public PendingIntent zzmb() {
        return this.mPendingIntent;
    }

    IBinder zzmg() {
        if (this.zzabp == null) {
            return null;
        }
        return this.zzabp.asBinder();
    }
}
