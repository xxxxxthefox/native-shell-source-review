package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class zzpl implements Parcelable.Creator<zzpk> {
    static void zza(zzpk zzpkVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzpkVar.getRequestId(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzpkVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzpkVar.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzpkVar.zzpB());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzpkVar.getLatitude());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzpkVar.getLongitude());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzpkVar.zzpC());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzpkVar.zzpD());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 8, zzpkVar.getNotificationResponsiveness());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 9, zzpkVar.zzpE());
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdx, reason: merged with bridge method [inline-methods] */
    public zzpk createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        int iZzg2 = 0;
        short sZzf = 0;
        double dZzm = 0.0d;
        double dZzm2 = 0.0d;
        float fZzl = 0.0f;
        long jZzi = 0;
        int iZzg3 = 0;
        int iZzg4 = -1;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    sZzf = com.google.android.gms.common.internal.safeparcel.zza.zzf(parcel, iZzI);
                    break;
                case 4:
                    dZzm = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    break;
                case 5:
                    dZzm2 = com.google.android.gms.common.internal.safeparcel.zza.zzm(parcel, iZzI);
                    break;
                case 6:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, iZzI);
                    break;
                case 7:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 8:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 9:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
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
        return new zzpk(iZzg, strZzo, iZzg2, sZzf, dZzm, dZzm2, fZzl, jZzi, iZzg3, iZzg4);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfy, reason: merged with bridge method [inline-methods] */
    public zzpk[] newArray(int i) {
        return new zzpk[i];
    }
}
