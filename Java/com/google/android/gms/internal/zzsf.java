package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzsf implements Parcelable.Creator<zzse> {
    static void zza(zzse zzseVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzseVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzseVar.zzatk, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzseVar.zzrq(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeq, reason: merged with bridge method [inline-methods] */
    public zzse createFromParcel(Parcel parcel) {
        IBinder iBinderZzp;
        zzrw zzrwVar;
        int iZzg;
        IBinder iBinder = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        zzrw zzrwVar2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    IBinder iBinder2 = iBinder;
                    zzrwVar = zzrwVar2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    iBinderZzp = iBinder2;
                    break;
                case 2:
                    zzrw zzrwVar3 = (zzrw) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzrw.CREATOR);
                    iZzg = i;
                    iBinderZzp = iBinder;
                    zzrwVar = zzrwVar3;
                    break;
                case 3:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    zzrwVar = zzrwVar2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    iBinderZzp = iBinder;
                    zzrwVar = zzrwVar2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            zzrwVar2 = zzrwVar;
            iBinder = iBinderZzp;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzse(i, zzrwVar2, iBinder);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgC, reason: merged with bridge method [inline-methods] */
    public zzse[] newArray(int i) {
        return new zzse[i];
    }
}
