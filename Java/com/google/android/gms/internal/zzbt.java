package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzbt implements Parcelable.Creator<zzbs> {
    static void zza(zzbs zzbsVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzbsVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzbsVar.zzpN);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, zzbsVar.backgroundColor);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzbsVar.zzpO);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, zzbsVar.zzpP);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 6, zzbsVar.zzpQ);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzbsVar.zzpR);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 8, zzbsVar.zzpS);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 9, zzbsVar.zzpT);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, zzbsVar.zzpU, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 11, zzbsVar.zzpV);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzbsVar.zzpW, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 13, zzbsVar.zzpX);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 14, zzbsVar.zzpY);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, zzbsVar.zzpZ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public zzbs createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
        int iZzg5 = 0;
        int iZzg6 = 0;
        int iZzg7 = 0;
        int iZzg8 = 0;
        int iZzg9 = 0;
        String strZzo = null;
        int iZzg10 = 0;
        String strZzo2 = null;
        int iZzg11 = 0;
        int iZzg12 = 0;
        String strZzo3 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 6:
                    iZzg6 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 7:
                    iZzg7 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 8:
                    iZzg8 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 9:
                    iZzg9 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 10:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 11:
                    iZzg10 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 12:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 13:
                    iZzg11 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 14:
                    iZzg12 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 15:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzbs(iZzg, iZzg2, iZzg3, iZzg4, iZzg5, iZzg6, iZzg7, iZzg8, iZzg9, strZzo, iZzg10, strZzo2, iZzg11, iZzg12, strZzo3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public zzbs[] newArray(int i) {
        return new zzbs[i];
    }
}
