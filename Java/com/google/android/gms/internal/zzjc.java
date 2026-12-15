package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzjc implements Parcelable.Creator<zzjb> {
    static void zza(zzjb zzjbVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzjbVar.zzGw, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzjbVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzjbVar.zzGx);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, zzjbVar.zzGy);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzjbVar.zzpZ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, (Parcelable) zzjbVar.zzGz, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzjbVar.zzGA);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzjbVar.zzGB);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzY, reason: merged with bridge method [inline-methods] */
    public zzjb[] newArray(int i) {
        return new zzjb[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzjb createFromParcel(Parcel parcel) {
        zzin zzinVar = null;
        boolean zZzc = false;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        long jZzi = 0;
        int iZzg = -1;
        String strZzo = null;
        int iZzg2 = 0;
        zzip zzipVar = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    zzipVar = (zzip) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzip.CREATOR);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    zzinVar = (zzin) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzin.CREATOR);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 1000:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzjb(iZzg3, zzipVar, jZzi, iZzg2, strZzo, zzinVar, zZzc, iZzg);
    }
}
