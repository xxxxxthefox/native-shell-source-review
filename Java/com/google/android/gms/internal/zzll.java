package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzll implements Parcelable.Creator<zzlk> {
    static void zza(zzlk zzlkVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzlkVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzlkVar.zzjR(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzlkVar.zzjS(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzT, reason: merged with bridge method [inline-methods] */
    public zzlk createFromParcel(Parcel parcel) {
        zzlh zzlhVar = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        Parcel parcelZzD = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    parcelZzD = com.google.android.gms.common.internal.safeparcel.zza.zzD(parcel, iZzI);
                    break;
                case 3:
                    zzlhVar = (zzlh) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzlh.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzlk(iZzg, parcelZzD, zzlhVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaZ, reason: merged with bridge method [inline-methods] */
    public zzlk[] newArray(int i) {
        return new zzlk[i];
    }
}
