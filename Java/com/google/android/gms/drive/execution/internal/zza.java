package com.google.android.gms.drive.execution.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zza implements Parcelable.Creator<ContentTransferInfoResponse> {
    static void zza(ContentTransferInfoResponse contentTransferInfoResponse, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, contentTransferInfoResponse.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, contentTransferInfoResponse.zzJp);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, contentTransferInfoResponse.zzrX);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, contentTransferInfoResponse.zzTc);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, contentTransferInfoResponse.zzTd);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public ContentTransferInfoResponse createFromParcel(Parcel parcel) {
        long jZzi = 0;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        long jZzi2 = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 5:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new ContentTransferInfoResponse(iZzg3, iZzg2, iZzg, jZzi2, jZzi);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbu, reason: merged with bridge method [inline-methods] */
    public ContentTransferInfoResponse[] newArray(int i) {
        return new ContentTransferInfoResponse[i];
    }
}
