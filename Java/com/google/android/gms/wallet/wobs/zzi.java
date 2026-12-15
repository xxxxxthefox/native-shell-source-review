package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzi implements Parcelable.Creator<zzf> {
    static void zza(zzf zzfVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzfVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzfVar.label, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzfVar.zzaFf, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzfVar.type, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, (Parcelable) zzfVar.zzaDG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfm, reason: merged with bridge method [inline-methods] */
    public zzf createFromParcel(Parcel parcel) {
        zzl zzlVar = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        zzg zzgVar = null;
        String strZzo2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    zzgVar = (zzg) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzg.CREATOR);
                    break;
                case 4:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    zzlVar = (zzl) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzl.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzf(iZzg, strZzo2, zzgVar, strZzo, zzlVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhM, reason: merged with bridge method [inline-methods] */
    public zzf[] newArray(int i) {
        return new zzf[i];
    }
}
