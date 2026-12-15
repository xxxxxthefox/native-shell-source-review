package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzq implements Parcelable.Creator<zzp> {
    static void zza(zzp zzpVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzpVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzpVar.zzaFl, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzpVar.zzwG, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzpVar.zzaFo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, (Parcelable) zzpVar.zzaFp, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, (Parcelable) zzpVar.zzaFq, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfq, reason: merged with bridge method [inline-methods] */
    public zzp createFromParcel(Parcel parcel) {
        zzn zznVar = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        zzn zznVar2 = null;
        zzl zzlVar = null;
        String strZzo = null;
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
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    zzlVar = (zzl) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzl.CREATOR);
                    break;
                case 5:
                    zznVar2 = (zzn) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzn.CREATOR);
                    break;
                case 6:
                    zznVar = (zzn) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzn.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzp(iZzg, strZzo2, strZzo, zzlVar, zznVar2, zznVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhQ, reason: merged with bridge method [inline-methods] */
    public zzp[] newArray(int i) {
        return new zzp[i];
    }
}
