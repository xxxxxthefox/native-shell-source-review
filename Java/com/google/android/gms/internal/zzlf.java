package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzlf implements Parcelable.Creator<zzld.zza> {
    static void zza(zzld.zza zzaVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzaVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 2, zzaVar.zzjx());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzaVar.zzjD());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzaVar.zzjy());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzaVar.zzjE());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzaVar.zzjF(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzaVar.zzjG());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzaVar.zzjI(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, (Parcelable) zzaVar.zzjK(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzP, reason: merged with bridge method [inline-methods] */
    public zzld.zza createFromParcel(Parcel parcel) {
        zzky zzkyVar = null;
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        String strZzo = null;
        String strZzo2 = null;
        boolean zZzc = false;
        int iZzg2 = 0;
        boolean zZzc2 = false;
        int iZzg3 = 0;
        int iZzg4 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 3:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 6:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 8:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    zzkyVar = (zzky) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzky.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzld.zza(iZzg4, iZzg3, zZzc2, iZzg2, zZzc, strZzo2, iZzg, strZzo, zzkyVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaV, reason: merged with bridge method [inline-methods] */
    public zzld.zza[] newArray(int i) {
        return new zzld.zza[i];
    }
}
