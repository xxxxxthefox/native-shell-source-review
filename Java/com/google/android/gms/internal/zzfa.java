package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzfa implements Parcelable.Creator<zzfb> {
    static void zza(zzfb zzfbVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzfbVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzfbVar.zzdt(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzfbVar.zzdu(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzfbVar.zzdv(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzfbVar.zzds(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public zzfb createFromParcel(Parcel parcel) {
        IBinder iBinderZzp = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        IBinder iBinderZzp2 = null;
        IBinder iBinderZzp3 = null;
        IBinder iBinderZzp4 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
                case 3:
                    iBinderZzp4 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 4:
                    iBinderZzp3 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 5:
                    iBinderZzp2 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 6:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzfb(iZzg, iBinderZzp4, iBinderZzp3, iBinderZzp2, iBinderZzp);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zzfb[] newArray(int i) {
        return new zzfb[i];
    }
}
