package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzc implements Parcelable.Creator<FieldWithSortOrder> {
    static void zza(FieldWithSortOrder fieldWithSortOrder, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, fieldWithSortOrder.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, fieldWithSortOrder.zzVg, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, fieldWithSortOrder.zzWz);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbl, reason: merged with bridge method [inline-methods] */
    public FieldWithSortOrder createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        String strZzo = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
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
        return new FieldWithSortOrder(iZzg, strZzo, zZzc);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcE, reason: merged with bridge method [inline-methods] */
    public FieldWithSortOrder[] newArray(int i) {
        return new FieldWithSortOrder[i];
    }
}
