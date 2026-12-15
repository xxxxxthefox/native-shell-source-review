package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzln implements Parcelable.Creator<zzlm> {
    static void zza(zzlm zzlmVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzlmVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzlmVar.getTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzlmVar.zzjT(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzlmVar.zzjU(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzlmVar.zzjV(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzlmVar.zzjW(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzlmVar.zzjX(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzlmVar.zzjY(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzlmVar.zzjZ());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzU, reason: merged with bridge method [inline-methods] */
    public zzlm createFromParcel(Parcel parcel) {
        long jZzi = 0;
        String strZzo = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        String strZzo6 = null;
        long jZzi2 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 4:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 5:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 6:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 7:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 9:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzlm(iZzg, jZzi2, strZzo6, strZzo5, strZzo4, strZzo3, strZzo2, strZzo, jZzi);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzba, reason: merged with bridge method [inline-methods] */
    public zzlm[] newArray(int i) {
        return new zzlm[i];
    }
}
