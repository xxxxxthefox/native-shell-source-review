package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;

/* JADX INFO: loaded from: classes.dex */
public class zzjx implements Parcelable.Creator<zzjw> {
    static void zza(zzjw zzjwVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzjwVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzjwVar.zzhs());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzjwVar.zzhA());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzjwVar.zzhB());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, (Parcelable) zzjwVar.getApplicationMetadata(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 6, zzjwVar.zzhC());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzam, reason: merged with bridge method [inline-methods] */
    public zzjw[] newArray(int i) {
        return new zzjw[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public zzjw createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        double dZzm = 0.0d;
        ApplicationMetadata applicationMetadata = null;
        int iZzg2 = 0;
        boolean zZzc = false;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    dZzm = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    break;
                case 3:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    applicationMetadata = (ApplicationMetadata) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, ApplicationMetadata.CREATOR);
                    break;
                case 6:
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
        return new zzjw(iZzg3, dZzm, zZzc, iZzg2, applicationMetadata, iZzg);
    }
}
