package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzqe implements Parcelable.Creator<zzqd> {
    static void zza(zzqd zzqdVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzqdVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzqdVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzqdVar.zzaoQ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzqdVar.zzaoR, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzqdVar.zzaoS, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 5, zzqdVar.zzaoT, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdH, reason: merged with bridge method [inline-methods] */
    public zzqd createFromParcel(Parcel parcel) {
        ArrayList<String> arrayListZzC = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 3:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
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
        return new zzqd(iZzg, strZzo4, strZzo3, strZzo2, strZzo, arrayListZzC);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfK, reason: merged with bridge method [inline-methods] */
    public zzqd[] newArray(int i) {
        return new zzqd[i];
    }
}
