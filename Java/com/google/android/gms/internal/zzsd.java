package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzsd implements Parcelable.Creator<zzsc> {
    static void zza(zzsc zzscVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzscVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzscVar.zzrr(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzscVar.zzatl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzscVar.zzrq(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzep, reason: merged with bridge method [inline-methods] */
    public zzsc createFromParcel(Parcel parcel) {
        IBinder iBinderZzp;
        zzrr zzrrVar;
        IBinder iBinderZzp2;
        int iZzg;
        IBinder iBinder = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int i = 0;
        zzrr zzrrVar2 = null;
        IBinder iBinder2 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    IBinder iBinder3 = iBinder;
                    zzrrVar = zzrrVar2;
                    iBinderZzp2 = iBinder2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    iBinderZzp = iBinder3;
                    break;
                case 2:
                    iZzg = i;
                    zzrr zzrrVar3 = zzrrVar2;
                    iBinderZzp2 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    iBinderZzp = iBinder;
                    zzrrVar = zzrrVar3;
                    break;
                case 3:
                    iBinderZzp2 = iBinder2;
                    iZzg = i;
                    IBinder iBinder4 = iBinder;
                    zzrrVar = (zzrr) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzrr.CREATOR);
                    iBinderZzp = iBinder4;
                    break;
                case 4:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    zzrrVar = zzrrVar2;
                    iBinderZzp2 = iBinder2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    iBinderZzp = iBinder;
                    zzrrVar = zzrrVar2;
                    iBinderZzp2 = iBinder2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            iBinder2 = iBinderZzp2;
            zzrrVar2 = zzrrVar;
            iBinder = iBinderZzp;
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzsc(i, iBinder2, zzrrVar2, iBinder);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgB, reason: merged with bridge method [inline-methods] */
    public zzsc[] newArray(int i) {
        return new zzsc[i];
    }
}
