package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzqb implements Parcelable.Creator<zzqa> {
    static void zza(zzqa zzqaVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzqaVar.zzaoO, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzqaVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzqaVar.zzaoP);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdG, reason: merged with bridge method [inline-methods] */
    public zzqa createFromParcel(Parcel parcel) {
        float fZzl;
        zzpy zzpyVar;
        int iZzg;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        zzpy zzpyVar2 = null;
        float f = 0.0f;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    zzpy zzpyVar3 = (zzpy) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzpy.CREATOR);
                    iZzg = i;
                    fZzl = f;
                    zzpyVar = zzpyVar3;
                    break;
                case 2:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, iZzI);
                    zzpyVar = zzpyVar2;
                    iZzg = i;
                    break;
                case 1000:
                    float f2 = f;
                    zzpyVar = zzpyVar2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    fZzl = f2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    fZzl = f;
                    zzpyVar = zzpyVar2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            zzpyVar2 = zzpyVar;
            f = fZzl;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzqa(i, zzpyVar2, f);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfJ, reason: merged with bridge method [inline-methods] */
    public zzqa[] newArray(int i) {
        return new zzqa[i];
    }
}
