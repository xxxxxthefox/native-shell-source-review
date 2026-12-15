package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzgr implements Parcelable.Creator<zzgq> {
    static void zza(zzgq zzgqVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzgqVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzgqVar.zzus, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzgqVar.zzwG, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 4, zzgqVar.zzst, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, zzgqVar.errorCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 6, zzgqVar.zzsu, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzgqVar.zzwH);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzgqVar.zzwI);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzgqVar.zzwJ);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 10, zzgqVar.zzwK, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, zzgqVar.zzsx);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 12, zzgqVar.orientation);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zzgqVar.zzwL, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zzgqVar.zzwM);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, zzgqVar.zzwN, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 19, zzgqVar.zzwP, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 18, zzgqVar.zzwO);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 21, zzgqVar.zzwQ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 23, zzgqVar.zzwS);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 22, zzgqVar.zzwR);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 25, zzgqVar.zzwT);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 24, zzgqVar.zzwv);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 26, zzgqVar.zzwU);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public zzgq createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        ArrayList<String> arrayListZzC = null;
        int iZzg2 = 0;
        ArrayList<String> arrayListZzC2 = null;
        long jZzi = 0;
        boolean zZzc = false;
        long jZzi2 = 0;
        ArrayList<String> arrayListZzC3 = null;
        long jZzi3 = 0;
        int iZzg3 = 0;
        String strZzo3 = null;
        long jZzi4 = 0;
        String strZzo4 = null;
        boolean zZzc2 = false;
        String strZzo5 = null;
        String strZzo6 = null;
        boolean zZzc3 = false;
        boolean zZzc4 = false;
        boolean zZzc5 = false;
        boolean zZzc6 = false;
        boolean zZzc7 = false;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 5:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 6:
                    arrayListZzC2 = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 7:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 9:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 10:
                    arrayListZzC3 = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 11:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 12:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 13:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 14:
                    jZzi4 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 15:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 16:
                case 17:
                case 20:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 18:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 19:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 21:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 22:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 23:
                    zZzc4 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 24:
                    zZzc5 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 25:
                    zZzc6 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 26:
                    zZzc7 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzgq(iZzg, strZzo, strZzo2, arrayListZzC, iZzg2, arrayListZzC2, jZzi, zZzc, jZzi2, arrayListZzC3, jZzi3, iZzg3, strZzo3, jZzi4, strZzo4, zZzc2, strZzo5, strZzo6, zZzc3, zZzc4, zZzc5, zZzc6, zZzc7);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public zzgq[] newArray(int i) {
        return new zzgq[i];
    }
}
