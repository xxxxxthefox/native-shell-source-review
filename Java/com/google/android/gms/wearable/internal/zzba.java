package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzba implements Parcelable.Creator<zzaz> {
    static void zza(zzaz zzazVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzazVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzazVar.statusCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzazVar.zzaGC);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzazVar.zzaGE, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfL, reason: merged with bridge method [inline-methods] */
    public zzaz createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        long jZzi = 0;
        ArrayList arrayListZzc = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 4:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zzaq.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzaz(iZzg2, iZzg, jZzi, arrayListZzc);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzil, reason: merged with bridge method [inline-methods] */
    public zzaz[] newArray(int i) {
        return new zzaz[i];
    }
}
