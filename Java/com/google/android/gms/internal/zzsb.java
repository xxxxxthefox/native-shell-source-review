package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzsb implements Parcelable.Creator<zzsa> {
    static void zza(zzsa zzsaVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzsaVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzsaVar.zzatk, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzsaVar.zzatl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzsaVar.zzrq(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeo, reason: merged with bridge method [inline-methods] */
    public zzsa createFromParcel(Parcel parcel) {
        IBinder iBinderZzp;
        zzrr zzrrVar;
        zzrw zzrwVar;
        int iZzg;
        IBinder iBinder = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        zzrr zzrrVar2 = null;
        zzrw zzrwVar2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    IBinder iBinder2 = iBinder;
                    zzrrVar = zzrrVar2;
                    zzrwVar = zzrwVar2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    iBinderZzp = iBinder2;
                    break;
                case 2:
                    iZzg = i;
                    zzrr zzrrVar3 = zzrrVar2;
                    zzrwVar = (zzrw) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzrw.CREATOR);
                    iBinderZzp = iBinder;
                    zzrrVar = zzrrVar3;
                    break;
                case 3:
                    zzrwVar = zzrwVar2;
                    iZzg = i;
                    IBinder iBinder3 = iBinder;
                    zzrrVar = (zzrr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzrr.CREATOR);
                    iBinderZzp = iBinder3;
                    break;
                case 4:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    zzrrVar = zzrrVar2;
                    zzrwVar = zzrwVar2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    iBinderZzp = iBinder;
                    zzrrVar = zzrrVar2;
                    zzrwVar = zzrwVar2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            zzrwVar2 = zzrwVar;
            zzrrVar2 = zzrrVar;
            iBinder = iBinderZzp;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzsa(i, zzrwVar2, zzrrVar2, iBinder);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgA, reason: merged with bridge method [inline-methods] */
    public zzsa[] newArray(int i) {
        return new zzsa[i];
    }
}
