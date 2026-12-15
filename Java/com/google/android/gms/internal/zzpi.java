package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzpi implements SafeParcelable {
    public static final zzpj CREATOR = new zzpj();
    PendingIntent mPendingIntent;
    private final int zzFG;
    int zzanl;
    zzpg zzanm;
    com.google.android.gms.location.zzd zzann;
    com.google.android.gms.location.zze zzano;

    zzpi(int i, int i2, zzpg zzpgVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2) {
        this.zzFG = i;
        this.zzanl = i2;
        this.zzanm = zzpgVar;
        this.zzann = iBinder == null ? null : com.google.android.gms.location.zzd.zza.zzbg(iBinder);
        this.mPendingIntent = pendingIntent;
        this.zzano = iBinder2 != null ? com.google.android.gms.location.zze.zza.zzbh(iBinder2) : null;
    }

    public static zzpi zza(com.google.android.gms.location.zze zzeVar) {
        return new zzpi(1, 2, null, null, null, zzeVar.asBinder());
    }

    public static zzpi zzb(zzpg zzpgVar, PendingIntent pendingIntent) {
        return new zzpi(1, 1, zzpgVar, null, pendingIntent, null);
    }

    public static zzpi zzb(zzpg zzpgVar, com.google.android.gms.location.zzd zzdVar) {
        return new zzpi(1, 1, zzpgVar, zzdVar.asBinder(), null, null);
    }

    public static zzpi zzb(com.google.android.gms.location.zzd zzdVar) {
        return new zzpi(1, 2, null, zzdVar.asBinder(), null, null);
    }

    public static zzpi zze(PendingIntent pendingIntent) {
        return new zzpi(1, 2, null, null, pendingIntent, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    int getVersionCode() {
        return this.zzFG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        zzpj.zza(this, parcel, flags);
    }

    IBinder zzpA() {
        if (this.zzano == null) {
            return null;
        }
        return this.zzano.asBinder();
    }

    IBinder zzpz() {
        if (this.zzann == null) {
            return null;
        }
        return this.zzann.asBinder();
    }
}
