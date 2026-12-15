package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzf implements Parcelable.Creator<zze> {
    static void zza(zze zzeVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzeVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzeVar.getId());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzeVar.zznE(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzeVar.zzvb(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzeVar.zzvc(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzeVar.getTitle(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzeVar.zzmV(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzeVar.getDisplayName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzeVar.zzvd());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, zzeVar.zzve());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, zzeVar.zzvf());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzeVar.zzvg());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfv, reason: merged with bridge method [inline-methods] */
    public zze createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        int iZzg2 = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        String strZzo6 = null;
        byte bZze = 0;
        byte bZze2 = 0;
        byte bZze3 = 0;
        byte bZze4 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    bZze = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 10:
                    bZze2 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 11:
                    bZze3 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                case 12:
                    bZze4 = com.google.android.gms.common.internal.safeparcel.zza.zze(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zze(iZzg, iZzg2, strZzo, strZzo2, strZzo3, strZzo4, strZzo5, strZzo6, bZze, bZze2, bZze3, bZze4);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhV, reason: merged with bridge method [inline-methods] */
    public zze[] newArray(int i) {
        return new zze[i];
    }
}
