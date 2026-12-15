package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zztk implements Parcelable.Creator<zztj> {
    static void zza(zztj zztjVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zztjVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zztjVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 3, zztjVar.zzatW);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zztjVar.zzatX);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zztjVar.zzatY, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zztjVar.zzatZ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zztjVar.zzaua);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zztjVar.zzaub, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzew, reason: merged with bridge method [inline-methods] */
    public zztj createFromParcel(Parcel parcel) {
        int iZzg = 0;
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        boolean zZzc = true;
        String strZzo2 = null;
        String strZzo3 = null;
        int iZzg2 = 0;
        String strZzo4 = null;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 4:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 8:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zztj(iZzg3, strZzo4, iZzg2, iZzg, strZzo3, strZzo2, zZzc, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgI, reason: merged with bridge method [inline-methods] */
    public zztj[] newArray(int i) {
        return new zztj[i];
    }
}
