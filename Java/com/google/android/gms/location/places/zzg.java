package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzg implements Parcelable.Creator<zzf> {
    static void zza(zzf zzfVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzfVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzfVar.zzpH(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzfVar.getInterval());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzfVar.getPriority());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzfVar.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdC, reason: merged with bridge method [inline-methods] */
    public zzf createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        PlaceFilter placeFilter = null;
        long jZzi = zzf.zzanO;
        int iZzg2 = 102;
        long jZzi2 = Long.MAX_VALUE;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 2:
                    placeFilter = (PlaceFilter) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, PlaceFilter.CREATOR);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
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
        return new zzf(iZzg, placeFilter, jZzi, iZzg2, jZzi2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfE, reason: merged with bridge method [inline-methods] */
    public zzf[] newArray(int i) {
        return new zzf[i];
    }
}
