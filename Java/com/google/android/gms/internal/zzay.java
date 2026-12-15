package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzay implements Parcelable.Creator<zzax> {
    static void zza(zzax zzaxVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, zzaxVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzaxVar.zzoL);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, zzaxVar.extras, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, zzaxVar.zzoM);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 5, zzaxVar.zzoN, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, zzaxVar.zzoO);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, zzaxVar.zzoP);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, zzaxVar.zzoQ);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzaxVar.zzoR, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, (Parcelable) zzaxVar.zzoS, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 11, (Parcelable) zzaxVar.zzoT, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzaxVar.zzoU, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zzaxVar.zzoV, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zzaxVar.zzoW, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 15, zzaxVar.zzoX, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zzaxVar.zzoY, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public zzax createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        long jZzi = 0;
        Bundle bundleZzq = null;
        int iZzg2 = 0;
        ArrayList<String> arrayListZzC = null;
        boolean zZzc = false;
        int iZzg3 = 0;
        boolean zZzc2 = false;
        String strZzo = null;
        zzbs zzbsVar = null;
        Location location = null;
        String strZzo2 = null;
        Bundle bundleZzq2 = null;
        Bundle bundleZzq3 = null;
        ArrayList<String> arrayListZzC2 = null;
        String strZzo3 = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 3:
                    bundleZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 5:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 7:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 8:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 9:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 10:
                    zzbsVar = (zzbs) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzbs.CREATOR);
                    break;
                case 11:
                    location = (Location) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Location.CREATOR);
                    break;
                case 12:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 13:
                    bundleZzq2 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 14:
                    bundleZzq3 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 15:
                    arrayListZzC2 = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 16:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzI);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzJ) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0026zza("Overread allowed size end=" + iZzJ, parcel);
        }
        return new zzax(iZzg, jZzi, bundleZzq, iZzg2, arrayListZzC, zZzc, iZzg3, zZzc2, strZzo, zzbsVar, location, strZzo2, bundleZzq2, bundleZzq3, arrayListZzC2, strZzo3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public zzax[] newArray(int i) {
        return new zzax[i];
    }
}
