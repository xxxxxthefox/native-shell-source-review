package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zzts implements Parcelable.Creator<zztr> {
    static void zza(zztr zztrVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        Set<Integer> set = zztrVar.zzauX;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zztrVar.zzFG);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zztrVar.zzauY, i, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 3, zztrVar.zzauZ, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zztrVar.zzava, i, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zztrVar.zzavb, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zztrVar.zzavc, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zztrVar.zzavd, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 8, zztrVar.zzave, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 9, zztrVar.zzavf);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 10, zztrVar.zzavg, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, (Parcelable) zztrVar.zzavh, i, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 12, zztrVar.zzavi, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zztrVar.zzavj, true);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zztrVar.zzavk, true);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, (Parcelable) zztrVar.zzavl, i, true);
        }
        if (set.contains(17)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 17, zztrVar.zzavn, true);
        }
        if (set.contains(16)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zztrVar.zzavm, true);
        }
        if (set.contains(19)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 19, zztrVar.zzavo, true);
        }
        if (set.contains(18)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 18, zztrVar.zzpn, true);
        }
        if (set.contains(21)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 21, zztrVar.zzavq, true);
        }
        if (set.contains(20)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 20, zztrVar.zzavp, true);
        }
        if (set.contains(23)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 23, zztrVar.zzZO, true);
        }
        if (set.contains(22)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 22, zztrVar.zzavr, true);
        }
        if (set.contains(25)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 25, zztrVar.zzavt, true);
        }
        if (set.contains(24)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 24, zztrVar.zzavs, true);
        }
        if (set.contains(27)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 27, zztrVar.zzavv, true);
        }
        if (set.contains(26)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 26, zztrVar.zzavu, true);
        }
        if (set.contains(29)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 29, (Parcelable) zztrVar.zzavx, i, true);
        }
        if (set.contains(28)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 28, zztrVar.zzavw, true);
        }
        if (set.contains(31)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 31, zztrVar.zzavz, true);
        }
        if (set.contains(30)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 30, zztrVar.zzavy, true);
        }
        if (set.contains(34)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 34, (Parcelable) zztrVar.zzavB, i, true);
        }
        if (set.contains(32)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 32, zztrVar.zzFA, true);
        }
        if (set.contains(33)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 33, zztrVar.zzavA, true);
        }
        if (set.contains(38)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 38, zztrVar.zzalR);
        }
        if (set.contains(39)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 39, zztrVar.mName, true);
        }
        if (set.contains(36)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 36, zztrVar.zzalQ);
        }
        if (set.contains(37)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 37, (Parcelable) zztrVar.zzavC, i, true);
        }
        if (set.contains(42)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 42, zztrVar.zzavF, true);
        }
        if (set.contains(43)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 43, zztrVar.zzavG, true);
        }
        if (set.contains(40)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 40, (Parcelable) zztrVar.zzavD, i, true);
        }
        if (set.contains(41)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 41, zztrVar.zzavE, true);
        }
        if (set.contains(46)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 46, (Parcelable) zztrVar.zzavJ, i, true);
        }
        if (set.contains(47)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 47, zztrVar.zzavK, true);
        }
        if (set.contains(44)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 44, zztrVar.zzavH, true);
        }
        if (set.contains(45)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 45, zztrVar.zzavI, true);
        }
        if (set.contains(51)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 51, zztrVar.zzavO, true);
        }
        if (set.contains(50)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 50, (Parcelable) zztrVar.zzavN, i, true);
        }
        if (set.contains(49)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 49, zztrVar.zzavM, true);
        }
        if (set.contains(48)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 48, zztrVar.zzavL, true);
        }
        if (set.contains(55)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 55, zztrVar.zzavQ, true);
        }
        if (set.contains(54)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 54, zztrVar.zzxX, true);
        }
        if (set.contains(53)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 53, zztrVar.zzxV, true);
        }
        if (set.contains(52)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 52, zztrVar.zzavP, true);
        }
        if (set.contains(56)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 56, zztrVar.zzavR, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzez, reason: merged with bridge method [inline-methods] */
    public zztr createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        HashSet hashSet = new HashSet();
        int iZzg = 0;
        zztr zztrVar = null;
        ArrayList<String> arrayListZzC = null;
        zztr zztrVar2 = null;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        ArrayList arrayListZzc = null;
        int iZzg2 = 0;
        ArrayList arrayListZzc2 = null;
        zztr zztrVar3 = null;
        ArrayList arrayListZzc3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        zztr zztrVar4 = null;
        String strZzo6 = null;
        String strZzo7 = null;
        String strZzo8 = null;
        ArrayList arrayListZzc4 = null;
        String strZzo9 = null;
        String strZzo10 = null;
        String strZzo11 = null;
        String strZzo12 = null;
        String strZzo13 = null;
        String strZzo14 = null;
        String strZzo15 = null;
        String strZzo16 = null;
        String strZzo17 = null;
        zztr zztrVar5 = null;
        String strZzo18 = null;
        String strZzo19 = null;
        String strZzo20 = null;
        String strZzo21 = null;
        zztr zztrVar6 = null;
        double dZzm = 0.0d;
        zztr zztrVar7 = null;
        double dZzm2 = 0.0d;
        String strZzo22 = null;
        zztr zztrVar8 = null;
        ArrayList arrayListZzc5 = null;
        String strZzo23 = null;
        String strZzo24 = null;
        String strZzo25 = null;
        String strZzo26 = null;
        zztr zztrVar9 = null;
        String strZzo27 = null;
        String strZzo28 = null;
        String strZzo29 = null;
        zztr zztrVar10 = null;
        String strZzo30 = null;
        String strZzo31 = null;
        String strZzo32 = null;
        String strZzo33 = null;
        String strZzo34 = null;
        String strZzo35 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(1);
                    break;
                case 2:
                    zztr zztrVar11 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(2);
                    zztrVar = zztrVar11;
                    break;
                case 3:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    hashSet.add(3);
                    break;
                case 4:
                    zztr zztrVar12 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(4);
                    zztrVar2 = zztrVar12;
                    break;
                case 5:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(5);
                    break;
                case 6:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(6);
                    break;
                case 7:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(7);
                    break;
                case 8:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(8);
                    break;
                case 9:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(9);
                    break;
                case 10:
                    arrayListZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(10);
                    break;
                case 11:
                    zztr zztrVar13 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(11);
                    zztrVar3 = zztrVar13;
                    break;
                case 12:
                    arrayListZzc3 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(12);
                    break;
                case 13:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(13);
                    break;
                case 14:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(14);
                    break;
                case 15:
                    zztr zztrVar14 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(15);
                    zztrVar4 = zztrVar14;
                    break;
                case 16:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(16);
                    break;
                case 17:
                    strZzo7 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(17);
                    break;
                case 18:
                    strZzo8 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(18);
                    break;
                case 19:
                    arrayListZzc4 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(19);
                    break;
                case 20:
                    strZzo9 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(20);
                    break;
                case 21:
                    strZzo10 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(21);
                    break;
                case 22:
                    strZzo11 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(22);
                    break;
                case 23:
                    strZzo12 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(23);
                    break;
                case 24:
                    strZzo13 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(24);
                    break;
                case 25:
                    strZzo14 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(25);
                    break;
                case 26:
                    strZzo15 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(26);
                    break;
                case 27:
                    strZzo16 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(27);
                    break;
                case 28:
                    strZzo17 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(28);
                    break;
                case 29:
                    zztr zztrVar15 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(29);
                    zztrVar5 = zztrVar15;
                    break;
                case 30:
                    strZzo18 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(30);
                    break;
                case 31:
                    strZzo19 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(31);
                    break;
                case 32:
                    strZzo20 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(32);
                    break;
                case 33:
                    strZzo21 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(33);
                    break;
                case 34:
                    zztr zztrVar16 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(34);
                    zztrVar6 = zztrVar16;
                    break;
                case 35:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 36:
                    dZzm = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    hashSet.add(36);
                    break;
                case 37:
                    zztr zztrVar17 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(37);
                    zztrVar7 = zztrVar17;
                    break;
                case 38:
                    dZzm2 = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    hashSet.add(38);
                    break;
                case 39:
                    strZzo22 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(39);
                    break;
                case 40:
                    zztr zztrVar18 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(40);
                    zztrVar8 = zztrVar18;
                    break;
                case 41:
                    arrayListZzc5 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(41);
                    break;
                case 42:
                    strZzo23 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(42);
                    break;
                case 43:
                    strZzo24 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(43);
                    break;
                case 44:
                    strZzo25 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(44);
                    break;
                case 45:
                    strZzo26 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(45);
                    break;
                case 46:
                    zztr zztrVar19 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(46);
                    zztrVar9 = zztrVar19;
                    break;
                case 47:
                    strZzo27 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(47);
                    break;
                case 48:
                    strZzo28 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(48);
                    break;
                case 49:
                    strZzo29 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(49);
                    break;
                case 50:
                    zztr zztrVar20 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(50);
                    zztrVar10 = zztrVar20;
                    break;
                case 51:
                    strZzo30 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(51);
                    break;
                case 52:
                    strZzo31 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(52);
                    break;
                case 53:
                    strZzo32 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(53);
                    break;
                case 54:
                    strZzo33 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(54);
                    break;
                case 55:
                    strZzo34 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(55);
                    break;
                case 56:
                    strZzo35 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(56);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zztr(hashSet, iZzg, zztrVar, arrayListZzC, zztrVar2, strZzo, strZzo2, strZzo3, arrayListZzc, iZzg2, arrayListZzc2, zztrVar3, arrayListZzc3, strZzo4, strZzo5, zztrVar4, strZzo6, strZzo7, strZzo8, arrayListZzc4, strZzo9, strZzo10, strZzo11, strZzo12, strZzo13, strZzo14, strZzo15, strZzo16, strZzo17, zztrVar5, strZzo18, strZzo19, strZzo20, strZzo21, zztrVar6, dZzm, zztrVar7, dZzm2, strZzo22, zztrVar8, arrayListZzc5, strZzo23, strZzo24, strZzo25, strZzo26, zztrVar9, strZzo27, strZzo28, strZzo29, zztrVar10, strZzo30, strZzo31, strZzo32, strZzo33, strZzo34, strZzo35);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgM, reason: merged with bridge method [inline-methods] */
    public zztr[] newArray(int i) {
        return new zztr[i];
    }
}
