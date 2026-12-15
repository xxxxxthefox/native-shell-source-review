package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzen implements Parcelable.Creator<zzeo> {
    static void zza(zzeo zzeoVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzeoVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzeoVar.zzun, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzeoVar.zzdi(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzeoVar.zzdj(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzeoVar.zzdk(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzeoVar.zzdl(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzeoVar.zzus, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzeoVar.zzut);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzeoVar.zzuu, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, zzeoVar.zzdn(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 11, zzeoVar.orientation);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 12, zzeoVar.zzuw);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zzeoVar.zztR, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, (Parcelable) zzeoVar.zzlP, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, zzeoVar.zzdm(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 17, (Parcelable) zzeoVar.zzuz, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zzeoVar.zzuy, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public zzeo createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        zzek zzekVar = null;
        IBinder iBinderZzp = null;
        IBinder iBinderZzp2 = null;
        IBinder iBinderZzp3 = null;
        IBinder iBinderZzp4 = null;
        String strZzo = null;
        boolean zZzc = false;
        String strZzo2 = null;
        IBinder iBinderZzp5 = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        String strZzo3 = null;
        zzhy zzhyVar = null;
        IBinder iBinderZzp6 = null;
        String strZzo4 = null;
        zzx zzxVar = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    zzekVar = (zzek) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzek.CREATOR);
                    break;
                case 3:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 4:
                    iBinderZzp2 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 5:
                    iBinderZzp3 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 6:
                    iBinderZzp4 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 7:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 9:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    iBinderZzp5 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 11:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 12:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 13:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 14:
                    zzhyVar = (zzhy) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzhy.CREATOR);
                    break;
                case 15:
                    iBinderZzp6 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 16:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 17:
                    zzxVar = (zzx) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzx.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzeo(iZzg, zzekVar, iBinderZzp, iBinderZzp2, iBinderZzp3, iBinderZzp4, strZzo, zZzc, strZzo2, iBinderZzp5, iZzg2, iZzg3, strZzo3, zzhyVar, iBinderZzp6, strZzo4, zzxVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public zzeo[] newArray(int i) {
        return new zzeo[i];
    }
}
