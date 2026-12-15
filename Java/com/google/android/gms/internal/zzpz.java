package com.google.android.gms.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class zzpz implements Parcelable.Creator<zzpy> {
    static void zza(zzpy zzpyVar, Parcel parcel, int i) {
        int iZzK = com.google.android.gms.common.internal.safeparcel.zzb.zzK(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, zzpyVar.getId(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, zzpyVar.zzpS(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, (Parcelable) zzpyVar.zzpU(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) zzpyVar.getLatLng(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, zzpyVar.zzpO());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, (Parcelable) zzpyVar.getViewport(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 7, zzpyVar.zzpT(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, (Parcelable) zzpyVar.getWebsiteUri(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 9, zzpyVar.zzpI());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 10, zzpyVar.getRating());
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 11, zzpyVar.getPriceLevel());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 12, zzpyVar.zzpR());
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 13, zzpyVar.zzpN(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 14, zzpyVar.getAddress(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 15, zzpyVar.getPhoneNumber(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 17, zzpyVar.zzpQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 16, zzpyVar.zzpP(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, zzpyVar.zzFG);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 19, zzpyVar.getName(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 18, zzpyVar.zzaoI);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 20, zzpyVar.getPlaceTypes(), false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, iZzK);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdF, reason: merged with bridge method [inline-methods] */
    public zzpy createFromParcel(Parcel parcel) {
        int iZzJ = com.google.android.gms.common.internal.safeparcel.zza.zzJ(parcel);
        int iZzg = 0;
        String strZzo = null;
        ArrayList<Integer> arrayListZzB = null;
        ArrayList<Integer> arrayListZzB2 = null;
        Bundle bundleZzq = null;
        String strZzo2 = null;
        String strZzo3 = null;
        String strZzo4 = null;
        String strZzo5 = null;
        ArrayList<String> arrayListZzC = null;
        LatLng latLng = null;
        float fZzl = 0.0f;
        LatLngBounds latLngBounds = null;
        String strZzo6 = null;
        Uri uri = null;
        boolean zZzc = false;
        float fZzl2 = 0.0f;
        int iZzg2 = 0;
        long jZzi = 0;
        boolean zZzc2 = false;
        zzqd zzqdVar = null;
        while (parcel.dataPosition() < iZzJ) {
            int iZzI = com.google.android.gms.common.internal.safeparcel.zza.zzI(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzaP(iZzI)) {
                case 1:
                    strZzo = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 2:
                    bundleZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzI);
                    break;
                case 3:
                    zzqdVar = (zzqd) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, zzqd.CREATOR);
                    break;
                case 4:
                    latLng = (LatLng) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, LatLng.CREATOR);
                    break;
                case 5:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, iZzI);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, LatLngBounds.CREATOR);
                    break;
                case 7:
                    strZzo6 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 8:
                    uri = (Uri) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzI, Uri.CREATOR);
                    break;
                case 9:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 10:
                    fZzl2 = com.google.android.gms.common.internal.safeparcel.zza.zzl(parcel, iZzI);
                    break;
                case 11:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzI);
                    break;
                case 12:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zza.zzi(parcel, iZzI);
                    break;
                case 13:
                    arrayListZzB2 = com.google.android.gms.common.internal.safeparcel.zza.zzB(parcel, iZzI);
                    break;
                case 14:
                    strZzo3 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 15:
                    strZzo4 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 16:
                    strZzo5 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 17:
                    arrayListZzC = com.google.android.gms.common.internal.safeparcel.zza.zzC(parcel, iZzI);
                    break;
                case 18:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzI);
                    break;
                case 19:
                    strZzo2 = com.google.android.gms.common.internal.safeparcel.zza.zzo(parcel, iZzI);
                    break;
                case 20:
                    arrayListZzB = com.google.android.gms.common.internal.safeparcel.zza.zzB(parcel, iZzI);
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
        return new zzpy(iZzg, strZzo, arrayListZzB, arrayListZzB2, bundleZzq, strZzo2, strZzo3, strZzo4, strZzo5, arrayListZzC, latLng, fZzl, latLngBounds, strZzo6, uri, zZzc, fZzl2, iZzg2, jZzi, zZzc2, zzqdVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfI, reason: merged with bridge method [inline-methods] */
    public zzpy[] newArray(int i) {
        return new zzpy[i];
    }
}
