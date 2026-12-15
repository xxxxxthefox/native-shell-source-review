package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzx implements Parcelable.Creator<zzw> {
    static void zza(zzw zzwVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzwVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzwVar.statusCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable[]) zzwVar.zzaGj, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfA, reason: merged with bridge method [inline-methods] */
    public zzw createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        com.google.android.gms.wearable.zze[] zzeVarArr = null;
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
                    zzeVarArr = (com.google.android.gms.wearable.zze[]) com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI, com.google.android.gms.wearable.zze.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzw(iZzg2, iZzg, zzeVarArr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzia, reason: merged with bridge method [inline-methods] */
    public zzw[] newArray(int i) {
        return new zzw[i];
    }
}
