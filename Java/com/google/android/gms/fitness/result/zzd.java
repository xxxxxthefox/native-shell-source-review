package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fitness.data.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class zzd implements Parcelable.Creator<zzc> {
    static void zza(zzc zzcVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzcVar.zzYp, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzcVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzcVar.zzHf);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzcVar.zzabP);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzcVar.zzabQ);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzcVar.zzabR);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcF, reason: merged with bridge method [inline-methods] */
    public zzc createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        long jZzi = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        DataSource dataSource = null;
        long jZzi2 = 0;
        long jZzi3 = 0;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    dataSource = (DataSource) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, DataSource.CREATOR);
                    break;
                case 2:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 5:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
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
        return new zzc(iZzg, dataSource, jZzi3, zZzc, jZzi2, jZzi);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzee, reason: merged with bridge method [inline-methods] */
    public zzc[] newArray(int i) {
        return new zzc[i];
    }
}
