package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzja implements Parcelable.Creator<zziz> {
    static void zza(zziz zzizVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzizVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzizVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzizVar.zzGh, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzizVar.zzGi);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzizVar.weight);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzizVar.zzGj);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzizVar.zzGk, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, (Parcelable[]) zzizVar.zzGl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzizVar.zzGm, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, zzizVar.zzGn, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzX, reason: merged with bridge method [inline-methods] */
    public zziz[] newArray(int i) {
        return new zziz[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zziz createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 1;
        int[] iArrZzu = null;
        zzit[] zzitVarArr = null;
        String strZzo2 = null;
        boolean zZzc2 = false;
        String strZzo3 = null;
        String strZzo4 = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 6:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    zzitVarArr = (zzit[]) com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI, zzit.CREATOR);
                    break;
                case 8:
                    iArrZzu = com.google.android.gms.common.internal.safeparcel.zza.zzu(parcel, iZzI);
                    break;
                case 11:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 1000:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zziz(iZzg2, strZzo4, strZzo3, zZzc2, iZzg, zZzc, strZzo2, zzitVarArr, iArrZzu, strZzo);
    }
}
