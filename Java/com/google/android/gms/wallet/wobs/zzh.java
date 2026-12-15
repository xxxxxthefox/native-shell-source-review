package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzh implements Parcelable.Creator<zzg> {
    static void zza(zzg zzgVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzgVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzgVar.zzaFg);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzgVar.zzaFh, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzgVar.zzaFi);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzgVar.zzaDo, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzgVar.zzaFj);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzgVar.zzaFk);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfl, reason: merged with bridge method [inline-methods] */
    public zzg createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        double dZzm = 0.0d;
        long jZzi = 0;
        int iZzg2 = -1;
        String strZzo2 = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    dZzm = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    break;
                case 5:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 7:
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
        return new zzg(iZzg3, iZzg, strZzo2, dZzm, strZzo, jZzi, iZzg2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhL, reason: merged with bridge method [inline-methods] */
    public zzg[] newArray(int i) {
        return new zzg[i];
    }
}
