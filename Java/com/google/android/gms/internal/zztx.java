package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zztx implements Parcelable.Creator<zztw> {
    static void zza(zztw zztwVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        Set<Integer> set = zztwVar.zzauX;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zztwVar.zzFG);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zztwVar.zzavV, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zztwVar.zzavW, i, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zztwVar.zzavX, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zztwVar.zzavY, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 6, zztwVar.zzavZ);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, (Parcelable) zztwVar.zzawa, i, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zztwVar.zzawb, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zztwVar.zzSJ, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 12, zztwVar.zzpo);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zztwVar.zzFA, true);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, (Parcelable) zztwVar.zzawc, i, true);
        }
        if (set.contains(16)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zztwVar.zzawd);
        }
        if (set.contains(19)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 19, (Parcelable) zztwVar.zzawe, i, true);
        }
        if (set.contains(18)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 18, zztwVar.zzIO, true);
        }
        if (set.contains(21)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 21, zztwVar.zzawg);
        }
        if (set.contains(20)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 20, zztwVar.zzawf, true);
        }
        if (set.contains(23)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 23, zztwVar.zzawi, true);
        }
        if (set.contains(22)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 22, zztwVar.zzawh, true);
        }
        if (set.contains(25)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 25, zztwVar.zzawk);
        }
        if (set.contains(24)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 24, zztwVar.zzawj);
        }
        if (set.contains(27)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 27, zztwVar.zzxX, true);
        }
        if (set.contains(26)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 26, zztwVar.zzawl, true);
        }
        if (set.contains(29)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 29, zztwVar.zzawn);
        }
        if (set.contains(28)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 28, zztwVar.zzawm, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeB, reason: merged with bridge method [inline-methods] */
    public zztw createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        HashSet hashSet = new HashSet();
        int iZzg = 0;
        String strZzo = null;
        zztw.zza zzaVar = null;
        String strZzo2 = null;
        String strZzo3 = null;
        int iZzg2 = 0;
        zztw.zzb zzbVar = null;
        String strZzo4 = null;
        String strZzo5 = null;
        int iZzg3 = 0;
        String strZzo6 = null;
        zztw.zzc zzcVar = null;
        boolean zZzc = false;
        String strZzo7 = null;
        zztw.zzd zzdVar = null;
        String strZzo8 = null;
        int iZzg4 = 0;
        ArrayList arrayListZzc = null;
        ArrayList arrayListZzc2 = null;
        int iZzg5 = 0;
        int iZzg6 = 0;
        String strZzo9 = null;
        String strZzo10 = null;
        ArrayList arrayListZzc3 = null;
        boolean zZzc2 = false;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(1);
                    break;
                case 2:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(2);
                    break;
                case 3:
                    zztw.zza zzaVar2 = (zztw.zza) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztw.zza.CREATOR);
                    hashSet.add(3);
                    zzaVar = zzaVar2;
                    break;
                case 4:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(4);
                    break;
                case 5:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(5);
                    break;
                case 6:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(6);
                    break;
                case 7:
                    zztw.zzb zzbVar2 = (zztw.zzb) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztw.zzb.CREATOR);
                    hashSet.add(7);
                    zzbVar = zzbVar2;
                    break;
                case 8:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(8);
                    break;
                case 9:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(9);
                    break;
                case 10:
                case 11:
                case 13:
                case 17:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 12:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(12);
                    break;
                case 14:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(14);
                    break;
                case 15:
                    zztw.zzc zzcVar2 = (zztw.zzc) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztw.zzc.CREATOR);
                    hashSet.add(15);
                    zzcVar = zzcVar2;
                    break;
                case 16:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    hashSet.add(16);
                    break;
                case 18:
                    strZzo7 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(18);
                    break;
                case 19:
                    zztw.zzd zzdVar2 = (zztw.zzd) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztw.zzd.CREATOR);
                    hashSet.add(19);
                    zzdVar = zzdVar2;
                    break;
                case 20:
                    strZzo8 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(20);
                    break;
                case 21:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(21);
                    break;
                case 22:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztw.zzf.CREATOR);
                    hashSet.add(22);
                    break;
                case 23:
                    arrayListZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztw.zzg.CREATOR);
                    hashSet.add(23);
                    break;
                case 24:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(24);
                    break;
                case 25:
                    iZzg6 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(25);
                    break;
                case 26:
                    strZzo9 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(26);
                    break;
                case 27:
                    strZzo10 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(27);
                    break;
                case 28:
                    arrayListZzc3 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztw.zzh.CREATOR);
                    hashSet.add(28);
                    break;
                case 29:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    hashSet.add(29);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zztw(hashSet, iZzg, strZzo, zzaVar, strZzo2, strZzo3, iZzg2, zzbVar, strZzo4, strZzo5, iZzg3, strZzo6, zzcVar, zZzc, strZzo7, zzdVar, strZzo8, iZzg4, arrayListZzc, arrayListZzc2, iZzg5, iZzg6, strZzo9, strZzo10, arrayListZzc3, zZzc2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgO, reason: merged with bridge method [inline-methods] */
    public zztw[] newArray(int i) {
        return new zztw[i];
    }
}
