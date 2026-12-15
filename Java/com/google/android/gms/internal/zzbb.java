package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzbb implements Parcelable.Creator<zzba> {
    static void zza(zzba zzbaVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzbaVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzbaVar.zzpa, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, zzbaVar.height);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzbaVar.heightPixels);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzbaVar.zzpb);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 6, zzbaVar.width);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzbaVar.widthPixels);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, (Parcelable[]) zzbaVar.zzpc, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public zzba createFromParcel(Parcel parcel) {
        zzba[] zzbaVarArr = null;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg2 = 0;
        boolean zZzc = false;
        int iZzg3 = 0;
        int iZzg4 = 0;
        String strZzo = null;
        int iZzg5 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 6:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 8:
                    zzbaVarArr = (zzba[]) com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI, zzba.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzba(iZzg5, strZzo, iZzg4, iZzg3, zZzc, iZzg2, iZzg, zzbaVarArr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public zzba[] newArray(int i) {
        return new zzba[i];
    }
}
