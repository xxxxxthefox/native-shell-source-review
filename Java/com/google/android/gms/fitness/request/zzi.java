package com.google.android.gms.fitness.request;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class zzi implements Parcelable.Creator<zzh> {
    static void zza(zzh zzhVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzhVar.zzYp, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzhVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzhVar.zzHf);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzhVar.zzYH);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzhVar.zzabb);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, zzhVar.zzaaX);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 6, zzhVar.zzabc);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcf, reason: merged with bridge method [inline-methods] */
    public zzh createFromParcel(Parcel parcel) {
        long jZzi = 0;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        DataSource dataSource = null;
        int iZzg2 = 0;
        long jZzi2 = 0;
        long jZzi3 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    dataSource = (DataSource) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataSource.CREATOR);
                    break;
                case 2:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 5:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 6:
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
        return new zzh(iZzg3, dataSource, jZzi3, jZzi2, jZzi, iZzg2, iZzg);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdD, reason: merged with bridge method [inline-methods] */
    public zzh[] newArray(int i) {
        return new zzh[i];
    }
}
