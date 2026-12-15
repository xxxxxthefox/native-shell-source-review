package com.google.android.gms.drive.realtime.internal.event;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zze implements Parcelable.Creator<ReferenceShiftedDetails> {
    static void zza(ReferenceShiftedDetails referenceShiftedDetails, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, referenceShiftedDetails.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, referenceShiftedDetails.zzXy, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, referenceShiftedDetails.zzXz, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, referenceShiftedDetails.zzXA);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, referenceShiftedDetails.zzXB);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbC, reason: merged with bridge method [inline-methods] */
    public ReferenceShiftedDetails createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg2 = 0;
        String strZzo2 = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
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
        return new ReferenceShiftedDetails(iZzg3, strZzo2, strZzo, iZzg2, iZzg);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcW, reason: merged with bridge method [inline-methods] */
    public ReferenceShiftedDetails[] newArray(int i) {
        return new ReferenceShiftedDetails[i];
    }
}
