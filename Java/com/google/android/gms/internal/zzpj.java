package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzpj implements Parcelable.Creator<zzpi> {
    static void zza(zzpi zzpiVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzpiVar.zzanl);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzpiVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) zzpiVar.zzanm, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzpiVar.zzpz(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzpiVar.mPendingIntent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzpiVar.zzpA(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdw, reason: merged with bridge method [inline-methods] */
    public zzpi createFromParcel(Parcel parcel) {
        IBinder iBinderZzp = null;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        int iZzg2 = 1;
        PendingIntent pendingIntent = null;
        IBinder iBinderZzp2 = null;
        zzpg zzpgVar = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    zzpgVar = (zzpg) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzpg.CREATOR);
                    break;
                case 3:
                    iBinderZzp2 = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZzp = com.google.android.gms.common.internal.safeparcel.zza.zzp(parcel, iZzI);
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
        return new zzpi(iZzg, iZzg2, zzpgVar, iBinderZzp2, pendingIntent, iBinderZzp);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfv, reason: merged with bridge method [inline-methods] */
    public zzpi[] newArray(int i) {
        return new zzpi[i];
    }
}
