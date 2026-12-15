package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzqi implements Parcelable.Creator<zzqh> {
    static void zza(zzqh zzqhVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzqhVar.zzapb, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzqhVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzqhVar.zzapc, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzqhVar.zzapd, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzqhVar.zzaob, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzqhVar.zzape, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdI, reason: merged with bridge method [inline-methods] */
    public zzqh createFromParcel(Parcel parcel) {
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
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
        return new zzqh(iZzg, strZzo5, strZzo4, strZzo3, strZzo2, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfL, reason: merged with bridge method [inline-methods] */
    public zzqh[] newArray(int i) {
        return new zzqh[i];
    }
}
