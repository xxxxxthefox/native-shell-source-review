package com.google.android.gms.plus.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzi implements Parcelable.Creator<zzh> {
    static void zza(zzh zzhVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzhVar.getAccountName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzhVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzhVar.zzrS(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzhVar.zzrT(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzhVar.zzrU(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzhVar.zzrV(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzhVar.zzrW(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzhVar.zzrX(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzhVar.zzrY(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, (Parcelable) zzhVar.zzrZ(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzey, reason: merged with bridge method [inline-methods] */
    public zzh createFromParcel(Parcel parcel) {
        PlusCommonExtras plusCommonExtras = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String[] strArrZzA = null;
        String[] strArrZzA2 = null;
        String[] strArrZzA3 = null;
        String strZzo5 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    strArrZzA3 = com.google.android.gms.common.internal.safeparcel.zza.zzA(parcel, iZzI);
                    break;
                case 3:
                    strArrZzA2 = com.google.android.gms.common.internal.safeparcel.zza.zzA(parcel, iZzI);
                    break;
                case 4:
                    strArrZzA = com.google.android.gms.common.internal.safeparcel.zza.zzA(parcel, iZzI);
                    break;
                case 5:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    plusCommonExtras = (PlusCommonExtras) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, PlusCommonExtras.CREATOR);
                    break;
                case 1000:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzh(iZzg, strZzo5, strArrZzA3, strArrZzA2, strArrZzA, strZzo4, strZzo3, strZzo2, strZzo, plusCommonExtras);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgL, reason: merged with bridge method [inline-methods] */
    public zzh[] newArray(int i) {
        return new zzh[i];
    }
}
