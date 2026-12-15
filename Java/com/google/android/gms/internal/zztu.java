package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zztu implements Parcelable.Creator<zztt> {
    static void zza(zztt zzttVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        Set<Integer> set = zzttVar.zzauX;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzttVar.zzFG);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzttVar.zzFA, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzttVar.zzavS, i, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzttVar.zzavK, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, (Parcelable) zzttVar.zzavT, i, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzttVar.zzxV, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeA, reason: merged with bridge method [inline-methods] */
    public zztt createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        HashSet hashSet = new HashSet();
        int iZzg = 0;
        zztr zztrVar = null;
        String strZzo2 = null;
        zztr zztrVar2 = null;
        String strZzo3 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    hashSet.add(1);
                    break;
                case 2:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(2);
                    break;
                case 3:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 4:
                    zztr zztrVar3 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(4);
                    zztrVar2 = zztrVar3;
                    break;
                case 5:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(5);
                    break;
                case 6:
                    zztr zztrVar4 = (zztr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zztr.CREATOR);
                    hashSet.add(6);
                    zztrVar = zztrVar4;
                    break;
                case 7:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    hashSet.add(7);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zztt(hashSet, iZzg, strZzo3, zztrVar2, strZzo2, zztrVar, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgN, reason: merged with bridge method [inline-methods] */
    public zztt[] newArray(int i) {
        return new zztt[i];
    }
}
