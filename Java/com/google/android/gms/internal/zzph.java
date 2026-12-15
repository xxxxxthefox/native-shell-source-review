package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzph implements Parcelable.Creator<zzpg> {
    static void zza(zzpg zzpgVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) zzpgVar.zzabx, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzpgVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzpgVar.zzanh);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzpgVar.zzani);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, zzpgVar.zzanj);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 5, zzpgVar.zzank, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzpgVar.mTag, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdv, reason: merged with bridge method [inline-methods] */
    public zzpg createFromParcel(Parcel parcel) {
        String strZzo = null;
        boolean zZzc = true;
        boolean zZzc2 = false;
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        List<zzox> listZzc = zzpg.zzang;
        boolean zZzc3 = true;
        LocationRequest locationRequest = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    locationRequest = (LocationRequest) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, LocationRequest.CREATOR);
                    break;
                case 2:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 3:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 4:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 5:
                    listZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI, zzox.CREATOR);
                    break;
                case 6:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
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
        return new zzpg(iZzg, locationRequest, zZzc2, zZzc3, zZzc, listZzc, strZzo);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfu, reason: merged with bridge method [inline-methods] */
    public zzpg[] newArray(int i) {
        return new zzpg[i];
    }
}
