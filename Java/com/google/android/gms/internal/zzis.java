package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzis implements Parcelable.Creator<zzir> {
    static void zza(zzir zzirVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzirVar.zzFT, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzirVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzirVar.zzFU, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzirVar.zzFV);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzirVar.zzFW, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzR, reason: merged with bridge method [inline-methods] */
    public zzir[] newArray(int i) {
        return new zzir[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public zzir createFromParcel(Parcel parcel) {
        byte[] bArrZzr = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        int iZzg2 = -1;
        zziz zzizVar = null;
        String strZzo = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    zzizVar = (zziz) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zziz.CREATOR);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    bArrZzr = com.google.android.gms.common.internal.safeparcel.zza.zzr(parcel, iZzI);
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
        return new zzir(iZzg, strZzo, zzizVar, iZzg2, bArrZzr);
    }
}
